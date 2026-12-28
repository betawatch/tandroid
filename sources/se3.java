// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class se3 implements aa6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public se3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        hk2 hk2Var = hk2.c;
        Class<?> cls = obj.getClass();
        fk2 fk2Var = (fk2) hk2Var.a.get(cls);
        this.c = fk2Var == null ? hk2Var.a(cls, null) : fk2Var;
    }

    @Override // aa6
    public final void b(da6 da6Var, t96 t96Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                d14 d14Var = (d14) obj;
                int i = re3.a[t96Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? ot2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new bx((byte) 7), 500L);
                    d14Var.a.b(d14Var);
                } else if (i == 7) {
                    ji6.l("ON_ANY must not been send by anybody");
                    break;
                }
                aa6 aa6Var = (aa6) obj2;
                if (aa6Var != null) {
                    aa6Var.b(da6Var, t96Var);
                    break;
                }
                break;
            case 1:
                if (t96Var == t96.ON_START) {
                    ((v96) obj).b(this);
                    ((aq) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((fk2) obj2).a;
                fk2.a((List) hashMap.get(t96Var), da6Var, t96Var, obj);
                fk2.a((List) hashMap.get(t96.ON_ANY), da6Var, t96Var, obj);
                break;
        }
    }

    public /* synthetic */ se3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
