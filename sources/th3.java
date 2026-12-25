// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class th3 implements hg6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public th3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        bn2 bn2Var = bn2.c;
        Class<?> cls = obj.getClass();
        zm2 zm2Var = (zm2) bn2Var.a.get(cls);
        this.c = zm2Var == null ? bn2Var.a(cls, null) : zm2Var;
    }

    @Override // hg6
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j44 j44Var = (j44) obj;
                int i = sh3.a[ag6Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? jw2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new rx((byte) 7), 500L);
                    j44Var.a.b(j44Var);
                } else if (i == 7) {
                    to6.k("ON_ANY must not been send by anybody");
                    break;
                }
                hg6 hg6Var = (hg6) obj2;
                if (hg6Var != null) {
                    hg6Var.b(kg6Var, ag6Var);
                    break;
                }
                break;
            case 1:
                if (ag6Var == ag6.ON_START) {
                    ((cg6) obj).b(this);
                    ((pq) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((zm2) obj2).a;
                zm2.a((List) hashMap.get(ag6Var), kg6Var, ag6Var, obj);
                zm2.a((List) hashMap.get(ag6.ON_ANY), kg6Var, ag6Var, obj);
                break;
        }
    }

    public /* synthetic */ th3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
