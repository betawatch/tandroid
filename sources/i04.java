// default package

import android.os.Bundle;
import android.util.Pair;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i04 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i04(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int i;
        byte b = this.a;
        byte b2 = 17;
        byte b3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nm.h3(new u03((j04) obj2, (String) obj, tLObject, (byte) 18));
                break;
            case 1:
                tg tgVar = (tg) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (tL_error != null) {
                    str = tL_error.text;
                    i = tL_error.code;
                } else {
                    str = null;
                    i = 0;
                }
                boolean d = emb.d(hqb.b, tLObject);
                int i2 = -3;
                if (str == null) {
                    if (d) {
                        i2 = -1;
                    }
                } else if (str.equals("ACCESS_DENIED")) {
                    i2 = -2;
                } else {
                    if (i == 420) {
                        try {
                            i2 = Math.max(0, Integer.parseInt(str.substring(str.lastIndexOf(95) + 1)));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (i < 0 || i >= 500 || str.contains("TIMEOUT") || str.equals("ENGINE_SWITCHED") || str.equals("TL_VERIFICATION_ERROR")) {
                        i2 = -4;
                    }
                }
                ue4.e.postRunnable(new ll7((Object) tgVar, i2, (Object) arrayList, (byte) 25), 0L);
                break;
            case 2:
                nm.h3(new b04((cj4) obj2, (ze) obj, (byte) 29));
                break;
            case 3:
                nm.h3(new mj4((hk4) obj2, (ze) obj, (byte) 3));
                break;
            case 4:
                nm.h3(new rj4((bk4) obj2, tL_error, (ak4) obj, b3));
                break;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                nm.h3(new mj4(filtersSetupActivity, (s3e) obj, (byte) 7));
                break;
            case 6:
                nm.h3(new mp1((is4) obj2, tL_error, tLObject, (d8f) obj, (byte) 18));
                break;
            case 7:
                nm.h3(new mj4((is4) obj2, (Pair) obj, b2));
                break;
            case 8:
                nm.h3(new rj4((bz4) obj2, tLObject, (gj7) obj));
                break;
            case 9:
                nm.h3(new rj4(obj2, obj, (Object) tLObject, (byte) 10));
                break;
            case 10:
                nm.h3(new ke5(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 2));
                break;
            case 11:
                yj5 yj5Var = (yj5) obj2;
                if (Objects.equals(yj5Var.a.e, (String) obj)) {
                    nm.h3(new va5(yj5Var, tLObject, (byte) 9));
                    break;
                }
                break;
            case 12:
                nm.h3(new ke5(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 5));
                break;
            case 13:
                az5 az5Var = (az5) obj2;
                String str2 = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        pac pacVar = (pac) vector.objects.get(0);
                        if (pacVar instanceof qac) {
                            nm.h3(new rj4((Object) az5Var, pacVar, (Object) str2, (byte) 28));
                            break;
                        }
                    }
                }
                break;
            case 14:
                String str3 = LaunchActivity.I1;
                nm.h3(new ke5(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 8));
                break;
            case 15:
                String str4 = LaunchActivity.I1;
                nm.h3(new oz5(obj2, (Object) tLObject, obj, (byte) 5));
                break;
            case 16:
                nm.h3(new ke5(obj2, obj, (Object) tL_error, (Object) tLObject, (byte) 10));
                break;
            case 17:
                nm.h3(new oz5(obj2, (Object) tLObject, obj, (byte) 14));
                break;
            case 18:
                nm.h3(new oz5(obj2, (Object) tLObject, (qzc) obj, b2));
                break;
            case 19:
                nm.h3(new ke5((xc6) obj2, tLObject, (HashSet) obj, tL_error));
                break;
            case 20:
                po6 po6Var = (po6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((r5d) tLObject).type instanceof w5d)) {
                    nm.h3(new oz5((Object) po6Var, (Object) bundle, (Object) tLObject, (byte) 26));
                    break;
                } else {
                    nm.h3(new fl6(po6Var, (byte) 2));
                    break;
                }
                break;
            case 21:
                nm.h3(new ke5((tm6) obj2, tLObject, (String) obj, tL_error));
                break;
            case 22:
                nm.h3(new in6(obj2, (Object) tL_error, obj, b3));
                break;
            case 23:
                nm.h3(new in6(obj2, tLObject, obj, (byte) 6));
                break;
            case 24:
                nm.h3(new ke5(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 20));
                break;
            case 25:
                sy6 sy6Var = (sy6) obj2;
                l2e l2eVar = (l2e) obj;
                if (tL_error != null && qh4.r(tL_error.text)) {
                    sy6Var.getFileRefController().u(new Object[]{l2eVar}, "gif");
                    break;
                }
                break;
            case 26:
                nm.h3(new in6(obj2, tLObject, obj, (byte) 12));
                break;
            case 27:
                sy6 sy6Var2 = (sy6) obj2;
                i35 i35Var = (i35) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof xpb) {
                    sy6Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof wpb) {
                    wpb wpbVar = (wpb) tLObject;
                    sy6Var2.y1(wpbVar, wpbVar.hash, currentTimeMillis, false);
                }
                if (i35Var != null) {
                    nm.h3(i35Var);
                    break;
                }
                break;
            case 28:
                nm.h3(new in6(obj2, obj, (Object) tLObject, (byte) 20));
                break;
            default:
                nm.h3(new in6(obj2, tLObject, obj, (byte) 24));
                break;
        }
    }
}
