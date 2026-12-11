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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg2 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qg2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // qkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                yg2 yg2Var = (yg2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    yg2Var.c = tL_themes.hash;
                    yg2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = yg2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", yg2Var.getUserConfig().e());
                    edit.putLong("hash", yg2Var.c);
                    edit.putLong("lastReload", yg2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        ay3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        p14 p14Var = new p14(yg2Var.currentAccount, tL_theme);
                        p14Var.p(0, null);
                        p14Var.p(1, null);
                        p14Var.n(0, null);
                        p14Var.n(1, null);
                        arrayList2.add(p14Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    am.f3(new bc2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        am.f3(new eh((Object) yg2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = yg2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                zh2 zh2Var = (zh2) this.c;
                btb btbVar = (btb) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    zh2Var.getMessagesController().Z3(updates, false);
                    break;
                } else {
                    zh2Var.getClass();
                    if (tL_error2 != null) {
                        btbVar.setChecked(z2);
                        m41.b0(zh2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                v79 v79Var = (v79) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                f89 f89Var = v79Var.b;
                if (v79Var.n == iArr[0] && !v79Var.F) {
                    v79Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        lf4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = v79Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    f89Var.getClass();
                                    f89Var.d1(R.drawable.msg_warning, jh6.M0(2131751064, null), null);
                                    break;
                                }
                            }
                        }
                        v79Var.d = (byte) 0;
                        v79Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (f89Var.w0) {
                            f89Var.U0(str != null ? jh6.M0(2131751064, null) : null);
                            break;
                        } else if (str != null) {
                            f89Var.d1(R.drawable.msg_warning, jh6.M0(2131751064, null), null);
                            break;
                        }
                    } else {
                        byte b = v79Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    v79Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                v79Var.f = tL_exportedNoPaidMessagesToken;
                                v79Var.h = SystemClock.elapsedRealtime();
                                f89Var.setFreeLink(v79Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
