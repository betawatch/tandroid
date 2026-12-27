// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mh3 implements ag6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public mh3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        um2 um2Var = um2.c;
        Class<?> cls = obj.getClass();
        sm2 sm2Var = (sm2) um2Var.a.get(cls);
        this.c = sm2Var == null ? um2Var.a(cls, null) : sm2Var;
    }

    @Override // ag6
    public final void b(dg6 dg6Var, tf6 tf6Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                f44 f44Var = (f44) obj;
                int i = lh3.a[tf6Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? cw2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new px((byte) 7), 500L);
                    f44Var.a.b(f44Var);
                } else if (i == 7) {
                    no6.j("ON_ANY must not been send by anybody");
                    break;
                }
                ag6 ag6Var = (ag6) obj2;
                if (ag6Var != null) {
                    ag6Var.b(dg6Var, tf6Var);
                    break;
                }
                break;
            case 1:
                if (tf6Var == tf6.ON_START) {
                    ((vf6) obj).b(this);
                    ((nq) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((sm2) obj2).a;
                sm2.a((List) hashMap.get(tf6Var), dg6Var, tf6Var, obj);
                sm2.a((List) hashMap.get(tf6.ON_ANY), dg6Var, tf6Var, obj);
                break;
        }
    }

    public /* synthetic */ mh3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
