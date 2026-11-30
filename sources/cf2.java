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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf2 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cf2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01a6  */
    @Override // ggc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                kf2 kf2Var = (kf2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    kf2Var.c = tL_themes.hash;
                    kf2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = kf2Var.f().edit();
                    edit.clear();
                    edit.putLong("hash", kf2Var.c);
                    edit.putLong("lastReload", kf2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        bw3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        qz3 qz3Var = new qz3(kf2Var.currentAccount, tL_theme);
                        qz3Var.p(0, null);
                        qz3Var.p(1, null);
                        qz3Var.n(0, null);
                        qz3Var.n(1, null);
                        arrayList2.add(qz3Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    hl.d3(new ma2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        hl.d3(new lg((Object) kf2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = kf2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                lg2 lg2Var = (lg2) this.c;
                pob pobVar = (pob) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    lg2Var.getMessagesController().Y3(updates, false);
                    break;
                } else {
                    lg2Var.getClass();
                    if (tL_error2 != null) {
                        pobVar.setChecked(z2);
                        e31.b0(lg2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                l39 l39Var = (l39) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                v39 v39Var = l39Var.b;
                if (l39Var.n == iArr[0] && !l39Var.F) {
                    l39Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        ed4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = l39Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    v39Var.getClass();
                                    v39Var.d1(R.drawable.msg_warning, xd6.M0(2131751062, null), null);
                                    break;
                                }
                            }
                        }
                        l39Var.d = (byte) 0;
                        l39Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (v39Var.w0) {
                            v39Var.U0(str != null ? xd6.M0(2131751062, null) : null);
                            break;
                        } else if (str != null) {
                            v39Var.d1(R.drawable.msg_warning, xd6.M0(2131751062, null), null);
                            break;
                        }
                    } else {
                        byte b = l39Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    l39Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                l39Var.f = tL_exportedNoPaidMessagesToken;
                                l39Var.h = SystemClock.elapsedRealtime();
                                v39Var.setFreeLink(l39Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
