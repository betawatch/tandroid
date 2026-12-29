// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u81 implements rbf {
    public final /* synthetic */ v81 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u81(v81 v81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = v81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // rbf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        v81 v81Var = this.a;
        v81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (v81Var.d == null) {
                v81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            v81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (v81Var instanceof lj7) {
                v81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            v81Var.a(pair, obj5);
            nm.h3(new di((Object) v81Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                v81Var.g(this.d, this.e, obj2);
                v81Var.a(pair, obj2);
            }
            nm.h3(new di((Object) v81Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}
