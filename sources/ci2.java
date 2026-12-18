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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ci2 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ci2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                ki2 ki2Var = (ki2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    ki2Var.c = tL_themes.hash;
                    ki2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = ki2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", ki2Var.getUserConfig().e());
                    edit.putLong("hash", ki2Var.c);
                    edit.putLong("lastReload", ki2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        m14.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        a54 a54Var = new a54(ki2Var.currentAccount, tL_theme);
                        a54Var.p(0, null);
                        a54Var.p(1, null);
                        a54Var.n(0, null);
                        a54Var.n(1, null);
                        arrayList2.add(a54Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    cm.f3(new nd2(resultCallback, tL_error, (byte) 10));
                    arrayList = null;
                    if (r2) {
                        cm.f3(new gh((Object) ki2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = ki2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                mj2 mj2Var = (mj2) this.c;
                b3c b3cVar = (b3c) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    mj2Var.getMessagesController().Z3(updates, false);
                    break;
                } else {
                    mj2Var.getClass();
                    if (tL_error2 != null) {
                        b3cVar.setChecked(z2);
                        d51.b0(mj2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                xf9 xf9Var = (xf9) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                hg9 hg9Var = xf9Var.b;
                if (xf9Var.n == iArr[0] && !xf9Var.I) {
                    xf9Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        pj4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = xf9Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    hg9Var.getClass();
                                    hg9Var.d1(R.drawable.msg_warning, on6.M0(2131751064, null), null);
                                    break;
                                }
                            }
                        }
                        xf9Var.d = (byte) 0;
                        xf9Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (hg9Var.z0) {
                            hg9Var.U0(str != null ? on6.M0(2131751064, null) : null);
                            break;
                        } else if (str != null) {
                            hg9Var.d1(R.drawable.msg_warning, on6.M0(2131751064, null), null);
                            break;
                        }
                    } else {
                        byte b = xf9Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    xf9Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                xf9Var.f = tL_exportedNoPaidMessagesToken;
                                xf9Var.h = SystemClock.elapsedRealtime();
                                hg9Var.setFreeLink(xf9Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
