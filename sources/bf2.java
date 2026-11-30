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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf2 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bf2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01a6  */
    @Override // zec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                jf2 jf2Var = (jf2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                TL_account.Themes themes = (TL_account.Themes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (themes instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) themes;
                    jf2Var.c = tL_themes.hash;
                    jf2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = jf2Var.f().edit();
                    edit.clear();
                    edit.putLong("hash", jf2Var.c);
                    edit.putLong("lastReload", jf2Var.d);
                    edit.putInt("count", tL_themes.themes.size());
                    ArrayList arrayList2 = new ArrayList(tL_themes.themes.size());
                    for (int i = 0; i < tL_themes.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i);
                        yv3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        nz3 nz3Var = new nz3(jf2Var.currentAccount, tL_theme);
                        nz3Var.p(0, null);
                        nz3Var.p(1, null);
                        nz3Var.n(0, null);
                        nz3Var.n(1, null);
                        arrayList2.add(nz3Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(themes instanceof TL_account.TL_themesNotModified)) {
                    gl.d3(new la2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        gl.d3(new kg((Object) jf2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = jf2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                kg2 kg2Var = (kg2) this.c;
                hnb hnbVar = (hnb) this.d;
                boolean z2 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    kg2Var.getMessagesController().Y3(updates, false);
                    break;
                } else {
                    kg2Var.getClass();
                    if (tL_error2 != null) {
                        hnbVar.setChecked(z2);
                        e31.b0(kg2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            default:
                d29 d29Var = (d29) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = (TLRPC.TL_exportedNoPaidMessagesToken) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                n29 n29Var = d29Var.b;
                if (d29Var.n == iArr[0] && !d29Var.F) {
                    d29Var.n = 0;
                    if (tL_exportedNoPaidMessagesToken == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        yc4.d("QrShare: exportNoPaidMessagesToken " + str);
                        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken2 = d29Var.f;
                        if (tL_exportedNoPaidMessagesToken2 != null) {
                            if ((tL_exportedNoPaidMessagesToken2.expires != 0) == z3) {
                                if (str != null) {
                                    n29Var.getClass();
                                    n29Var.d1(R.drawable.msg_warning, sc6.M0(2131751062, null), null);
                                    break;
                                }
                            }
                        }
                        d29Var.d = (byte) 0;
                        d29Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (n29Var.w0) {
                            n29Var.U0(str != null ? sc6.M0(2131751062, null) : null);
                            break;
                        } else if (str != null) {
                            n29Var.d1(R.drawable.msg_warning, sc6.M0(2131751062, null), null);
                            break;
                        }
                    } else {
                        byte b = d29Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (tL_exportedNoPaidMessagesToken.expires == 0) {
                                    d29Var.f().edit().putString("qrNoPaidToken", tL_exportedNoPaidMessagesToken.token).putString("qrNoPaidUrl", tL_exportedNoPaidMessagesToken.url).apply();
                                }
                                d29Var.f = tL_exportedNoPaidMessagesToken;
                                d29Var.h = SystemClock.elapsedRealtime();
                                n29Var.setFreeLink(d29Var.d(tL_exportedNoPaidMessagesToken));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
