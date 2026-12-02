// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ae3 implements c76 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ae3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        ck2 ck2Var = ck2.c;
        Class<?> cls = obj.getClass();
        ak2 ak2Var = (ak2) ck2Var.a.get(cls);
        this.c = ak2Var == null ? ck2Var.a(cls, null) : ak2Var;
    }

    @Override // c76
    public final void b(f76 f76Var, v66 v66Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                kz3 kz3Var = (kz3) obj;
                int i = zd3.a[v66Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? ht2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new ew((byte) 7), 500L);
                    kz3Var.a.b(kz3Var);
                } else if (i == 7) {
                    of6.i("ON_ANY must not been send by anybody");
                    break;
                }
                c76 c76Var = (c76) obj2;
                if (c76Var != null) {
                    c76Var.b(f76Var, v66Var);
                    break;
                }
                break;
            case 1:
                if (v66Var == v66.ON_START) {
                    ((x66) obj).b(this);
                    ((ap) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((ak2) obj2).a;
                ak2.a((List) hashMap.get(v66Var), f76Var, v66Var, obj);
                ak2.a((List) hashMap.get(v66.ON_ANY), f76Var, v66Var, obj);
                break;
        }
    }

    public /* synthetic */ ae3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
