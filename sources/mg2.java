// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg2 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mg2(boolean z, dc7 dc7Var, x2f x2fVar) {
        this.a = (byte) 3;
        this.b = z;
        this.c = dc7Var;
        this.d = x2fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01cd  */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                tg2 tg2Var = (tg2) this.c;
                ResultCallback resultCallback = (ResultCallback) this.d;
                boolean z = this.b;
                g7d g7dVar = (g7d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (g7dVar instanceof h7d) {
                    h7d h7dVar = (h7d) g7dVar;
                    tg2Var.c = h7dVar.hash;
                    tg2Var.d = System.currentTimeMillis();
                    SharedPreferences.Editor edit = tg2Var.f().edit();
                    edit.clear();
                    edit.putLong("userId", tg2Var.getUserConfig().e());
                    edit.putLong("hash", tg2Var.c);
                    edit.putLong("lastReload", tg2Var.d);
                    edit.putInt("count", h7dVar.themes.size());
                    ArrayList arrayList2 = new ArrayList(h7dVar.themes.size());
                    for (int i = 0; i < h7dVar.themes.size(); i++) {
                        TLRPC.TL_theme tL_theme = h7dVar.themes.get(i);
                        oz3.k(tL_theme.emoticon);
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        tL_theme.serializeToStream(serializedData);
                        edit.putString("theme_" + i, Utilities.f(serializedData.toByteArray()));
                        y24 y24Var = new y24(tg2Var.currentAccount, tL_theme);
                        y24Var.q(0, null);
                        y24Var.q(1, null);
                        y24Var.o(0, null);
                        y24Var.o(1, null);
                        arrayList2.add(y24Var);
                    }
                    edit.apply();
                    arrayList = arrayList2;
                } else if (!(g7dVar instanceof i7d)) {
                    nm.h3(new ac2(resultCallback, tL_error, (byte) 11));
                    arrayList = null;
                    if (r2) {
                        nm.h3(new di((Object) tg2Var, (Object) arrayList, (Object) resultCallback, z, (byte) 13));
                        break;
                    }
                } else {
                    arrayList = tg2Var.b();
                }
                r2 = false;
                if (r2) {
                }
                break;
            case 1:
                vh2 vh2Var = (vh2) this.c;
                pie pieVar = (pie) this.d;
                boolean z2 = this.b;
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (y1dVar != null) {
                    vh2Var.getMessagesController().d4(y1dVar, false);
                    break;
                } else {
                    vh2Var.getClass();
                    if (tL_error2 != null) {
                        pieVar.setChecked(z2);
                        v41.b0(vh2Var).g0(tL_error2, false);
                        break;
                    }
                }
                break;
            case 2:
                fa9 fa9Var = (fa9) this.c;
                int[] iArr = (int[]) this.d;
                boolean z3 = this.b;
                u2c u2cVar = (u2c) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                pa9 pa9Var = fa9Var.b;
                if (fa9Var.n == iArr[0] && !fa9Var.I) {
                    fa9Var.n = 0;
                    if (u2cVar == null) {
                        String str = tL_error3 != null ? tL_error3.text : null;
                        ug4.d("QrShare: exportNoPaidMessagesToken " + str);
                        u2c u2cVar2 = fa9Var.f;
                        if (u2cVar2 != null) {
                            if ((u2cVar2.expires != 0) == z3) {
                                if (str != null) {
                                    pa9Var.getClass();
                                    pa9Var.d1(R.drawable.msg_warning, fj6.M0(2131751028, null), null);
                                    break;
                                }
                            }
                        }
                        fa9Var.d = (byte) 0;
                        fa9Var.f().edit().putBoolean("qrNoPaidPermanent", false).apply();
                        if (pa9Var.z0) {
                            pa9Var.U0(str != null ? fj6.M0(2131751028, null) : null);
                            break;
                        } else if (str != null) {
                            pa9Var.d1(R.drawable.msg_warning, fj6.M0(2131751028, null), null);
                            break;
                        }
                    } else {
                        byte b = fa9Var.d;
                        if (b != 0) {
                            if (z3 == (b == 1)) {
                                if (u2cVar.expires == 0) {
                                    fa9Var.f().edit().putString("qrNoPaidToken", u2cVar.token).putString("qrNoPaidUrl", u2cVar.url).apply();
                                }
                                fa9Var.f = u2cVar;
                                fa9Var.h = SystemClock.elapsedRealtime();
                                pa9Var.setFreeLink(fa9Var.d(u2cVar));
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                boolean z4 = this.b;
                dc7 dc7Var = (dc7) this.c;
                x2f x2fVar = (x2f) this.d;
                String str2 = (String) obj;
                Float f = (Float) obj2;
                if (str2 != null && !z4) {
                    dc7Var.k.originalLanguage = str2;
                }
                x2fVar.a(str2, f);
                break;
        }
    }

    public /* synthetic */ mg2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }
}
