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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj2 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                oj2 oj2Var = (oj2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    oj2Var.c = tL_themes.hash;
                    oj2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = oj2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", oj2Var.getUserConfig().e());
                    edit.putLong("hash", oj2Var.c);
                    edit.putLong("lastReload", oj2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        u24.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        h64 h64Var = new h64(oj2Var.currentAccount, tL_theme);
                        h64Var.q(0, null);
                        h64Var.q(1, null);
                        h64Var.o(0, null);
                        h64Var.o(1, null);
                        arrayList2.add(h64Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    cn.g3(new ke2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        cn.g3(new gi((Object) oj2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = oj2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                qk2 qk2Var = (qk2) this.c;
                c5c c5cVar = (c5c) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    qk2Var.getMessagesController().d4(updates, false);
                    break;
                } else {
                    qk2Var.getClass();
                    if (tL_error2 != null) {
                        c5cVar.setChecked(z2);
                        d61.b0(qk2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                qh9 qh9Var = (qh9) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                bi9 bi9Var = qh9Var.b;
                if (qh9Var.n == iArr[0] && !qh9Var.I) {
                    qh9Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        tk4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = qh9Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    bi9Var.getClass();
                                    bi9Var.d1(R.drawable.msg_warning, xo6.M0(2131751028, null), null);
                                    break;
                                }
                            }
                        }
                        qh9Var.d = (byte) 0;
                        qh9Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (bi9Var.z0) {
                            bi9Var.U0(str != null ? xo6.M0(2131751028, null) : null);
                            break;
                        } else if (str != null) {
                            bi9Var.d1(R.drawable.msg_warning, xo6.M0(2131751028, null), null);
                            break;
                        }
                    } else {
                        byte b = qh9Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    qh9Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                qh9Var.f = tL_exportedNoPaidMessagesToken;
                                qh9Var.h = SystemClock.elapsedRealtime();
                                bi9Var.setFreeLink(qh9Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
