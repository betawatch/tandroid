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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg2 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rg2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // zkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                zg2 zg2Var = (zg2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    zg2Var.c = tL_themes.hash;
                    zg2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = zg2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", zg2Var.getUserConfig().e());
                    edit.putLong("hash", zg2Var.c);
                    edit.putLong("lastReload", zg2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        dy3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        r14 r14Var = new r14(zg2Var.currentAccount, tL_theme);
                        r14Var.p(0, null);
                        r14Var.p(1, null);
                        r14Var.n(0, null);
                        r14Var.n(1, null);
                        arrayList2.add(r14Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    bm.f3(new dc2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        bm.f3(new fh((Object) zg2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = zg2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                ai2 ai2Var = (ai2) this.c;
                gtb gtbVar = (gtb) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ai2Var.getMessagesController().Z3(updates, false);
                    break;
                } else {
                    ai2Var.getClass();
                    if (tL_error2 != null) {
                        gtbVar.setChecked(z2);
                        m41.b0(ai2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                e89 e89Var = (e89) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                o89 o89Var = e89Var.b;
                if (e89Var.n == iArr[0] && !e89Var.F) {
                    e89Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        mf4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = e89Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    o89Var.getClass();
                                    o89Var.d1(R.drawable.msg_warning, kh6.M0(2131751063, null), null);
                                    break;
                                }
                            }
                        }
                        e89Var.d = (byte) 0;
                        e89Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (o89Var.w0) {
                            o89Var.U0(str != null ? kh6.M0(2131751063, null) : null);
                            break;
                        } else if (str != null) {
                            o89Var.d1(R.drawable.msg_warning, kh6.M0(2131751063, null), null);
                            break;
                        }
                    } else {
                        byte b = e89Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    e89Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                e89Var.f = tL_exportedNoPaidMessagesToken;
                                e89Var.h = SystemClock.elapsedRealtime();
                                o89Var.setFreeLink(e89Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
