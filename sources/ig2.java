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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig2 implements iic {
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
    @Override // iic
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
                pqb pqbVar = (pqb) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    rh2Var.getMessagesController().X3(updates, false);
                    break;
                } else {
                    rh2Var.getClass();
                    if (tL_error2 != null) {
                        pqbVar.setChecked(z2);
                        b41.b0(rh2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                f59 f59Var = (f59) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                p59 p59Var = f59Var.b;
                if (f59Var.n == iArr[0] && !f59Var.F) {
                    f59Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        ue4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = f59Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    p59Var.getClass();
                                    p59Var.d1(R.drawable.msg_warning, of6.M0(2131751062, null), null);
                                    break;
                                }
                            }
                        }
                        f59Var.d = (byte) 0;
                        f59Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (p59Var.w0) {
                            p59Var.U0(str != null ? of6.M0(2131751062, null) : null);
                            break;
                        } else if (str != null) {
                            p59Var.d1(R.drawable.msg_warning, of6.M0(2131751062, null), null);
                            break;
                        }
                    } else {
                        byte b = f59Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    f59Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                f59Var.f = tL_exportedNoPaidMessagesToken;
                                f59Var.h = SystemClock.elapsedRealtime();
                                p59Var.setFreeLink(f59Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
