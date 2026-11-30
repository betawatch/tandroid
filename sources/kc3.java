// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kc3 implements h46 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public kc3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        vi2 vi2Var = vi2.c;
        Class<?> cls = obj.getClass();
        ti2 ti2Var = (ti2) vi2Var.a.get(cls);
        this.c = ti2Var == null ? vi2Var.a(cls, null) : ti2Var;
    }

    @Override // h46
    public final void b(k46 k46Var, a46 a46Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qx3 qx3Var = (qx3) obj;
                int i = jc3.a[a46Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? vr2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new sv((byte) 7), 500L);
                    qx3Var.a.b(qx3Var);
                } else if (i == 7) {
                    kr5.i("ON_ANY must not been send by anybody");
                    break;
                }
                h46 h46Var = (h46) obj2;
                if (h46Var != null) {
                    h46Var.b(k46Var, a46Var);
                    break;
                }
                break;
            case 1:
                if (a46Var == a46.ON_START) {
                    ((c46) obj).b(this);
                    ((oo) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((ti2) obj2).a;
                ti2.a((List) hashMap.get(a46Var), k46Var, a46Var, obj);
                ti2.a((List) hashMap.get(a46.ON_ANY), k46Var, a46Var, obj);
                break;
        }
    }

    public /* synthetic */ kc3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
