// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class m71 implements phc {
    public final /* synthetic */ n71 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m71(n71 n71Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = n71Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // phc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        n71 n71Var = this.a;
        n71Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (n71Var.d == null) {
                n71Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            n71Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (n71Var instanceof ff7) {
                n71Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            n71Var.a(pair, obj5);
            gl.d3(new kg((Object) n71Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                n71Var.g(this.d, this.e, obj2);
                n71Var.a(pair, obj2);
            }
            gl.d3(new kg((Object) n71Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}
