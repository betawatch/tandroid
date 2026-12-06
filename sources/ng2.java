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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ng2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                vg2 vg2Var = (vg2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    vg2Var.c = tL_themes.hash;
                    vg2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = vg2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", vg2Var.getUserConfig().e());
                    edit.putLong("hash", vg2Var.c);
                    edit.putLong("lastReload", vg2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        yx3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        m14 m14Var = new m14(vg2Var.currentAccount, tL_theme);
                        m14Var.p(0, null);
                        m14Var.p(1, null);
                        m14Var.n(0, null);
                        m14Var.n(1, null);
                        arrayList2.add(m14Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    ul.e3(new cc2(resultCallback, tL_error, (byte) 10));
                    arrayList = null;
                    if (r2) {
                        ul.e3(new zg((Object) vg2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = vg2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                wh2 wh2Var = (wh2) this.c;
                ksb ksbVar = (ksb) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    wh2Var.getMessagesController().Z3(updates, false);
                    break;
                } else {
                    wh2Var.getClass();
                    if (tL_error2 != null) {
                        ksbVar.setChecked(z2);
                        h41.b0(wh2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                y69 y69Var = (y69) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                i79 i79Var = y69Var.b;
                if (y69Var.n == iArr[0] && !y69Var.F) {
                    y69Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        if4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = y69Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    i79Var.getClass();
                                    i79Var.d1(R.drawable.msg_warning, fg6.M0(2131751063, null), null);
                                    break;
                                }
                            }
                        }
                        y69Var.d = (byte) 0;
                        y69Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (i79Var.w0) {
                            i79Var.U0(str != null ? fg6.M0(2131751063, null) : null);
                            break;
                        } else if (str != null) {
                            i79Var.d1(R.drawable.msg_warning, fg6.M0(2131751063, null), null);
                            break;
                        }
                    } else {
                        byte b = y69Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    y69Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                y69Var.f = tL_exportedNoPaidMessagesToken;
                                y69Var.h = SystemClock.elapsedRealtime();
                                i79Var.setFreeLink(y69Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
