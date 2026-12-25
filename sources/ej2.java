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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej2 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ej2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // vwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                mj2 mj2Var = (mj2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    mj2Var.c = tL_themes.hash;
                    mj2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = mj2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", mj2Var.getUserConfig().e());
                    edit.putLong("hash", mj2Var.c);
                    edit.putLong("lastReload", mj2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        s24.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        f64 f64Var = new f64(mj2Var.currentAccount, tL_theme);
                        f64Var.q(0, null);
                        f64Var.q(1, null);
                        f64Var.o(0, null);
                        f64Var.o(1, null);
                        arrayList2.add(f64Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    cn.g3(new je2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        cn.g3(new gi((Object) mj2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = mj2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                ok2 ok2Var = (ok2) this.c;
                w3c w3cVar = (w3c) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ok2Var.getMessagesController().e4(updates, false);
                    break;
                } else {
                    ok2Var.getClass();
                    if (tL_error2 != null) {
                        w3cVar.setChecked(z2);
                        b61.b0(ok2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                rg9 rg9Var = (rg9) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                bh9 bh9Var = rg9Var.b;
                if (rg9Var.n == iArr[0] && !rg9Var.I) {
                    rg9Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        rk4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = rg9Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    bh9Var.getClass();
                                    bh9Var.d1(R.drawable.msg_warning, uo6.M0(2131751028, null), null);
                                    break;
                                }
                            }
                        }
                        rg9Var.d = (byte) 0;
                        rg9Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (bh9Var.z0) {
                            bh9Var.U0(str != null ? uo6.M0(2131751028, null) : null);
                            break;
                        } else if (str != null) {
                            bh9Var.d1(R.drawable.msg_warning, uo6.M0(2131751028, null), null);
                            break;
                        }
                    } else {
                        byte b = rg9Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    rg9Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                rg9Var.f = tL_exportedNoPaidMessagesToken;
                                rg9Var.h = SystemClock.elapsedRealtime();
                                bh9Var.setFreeLink(rg9Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
