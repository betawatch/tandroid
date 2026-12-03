// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig2 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ig2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // jic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                qg2 qg2Var = (qg2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    qg2Var.c = tL_themes.hash;
                    qg2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = qg2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", qg2Var.getUserConfig().e());
                    edit.putLong("hash", qg2Var.c);
                    edit.putLong("lastReload", qg2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        sx3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        h14 h14Var = new h14(qg2Var.currentAccount, tL_theme);
                        h14Var.p(0, null);
                        h14Var.p(1, null);
                        h14Var.n(0, null);
                        h14Var.n(1, null);
                        arrayList2.add(h14Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    ol.d3(new xb2(resultCallback, tL_error, (byte) 10));
                    arrayList = null;
                    if (r2) {
                        ol.d3(new sg((Object) qg2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = qg2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                rh2 rh2Var = (rh2) this.c;
                qqb qqbVar = (qqb) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    rh2Var.getMessagesController().X3(updates, false);
                    break;
                } else {
                    rh2Var.getClass();
                    if (tL_error2 != null) {
                        qqbVar.setChecked(z2);
                        b41.b0(rh2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                g59 g59Var = (g59) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                q59 q59Var = g59Var.b;
                if (g59Var.n == iArr[0] && !g59Var.F) {
                    g59Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        ve4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = g59Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    q59Var.getClass();
                                    q59Var.d1(R.drawable.msg_warning, pf6.M0(2131751062, null), null);
                                    break;
                                }
                            }
                        }
                        g59Var.d = (byte) 0;
                        g59Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (q59Var.w0) {
                            q59Var.U0(str != null ? pf6.M0(2131751062, null) : null);
                            break;
                        } else if (str != null) {
                            q59Var.d1(R.drawable.msg_warning, pf6.M0(2131751062, null), null);
                            break;
                        }
                    } else {
                        byte b = g59Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    g59Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                g59Var.f = tL_exportedNoPaidMessagesToken;
                                g59Var.h = SystemClock.elapsedRealtime();
                                q59Var.setFreeLink(g59Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
