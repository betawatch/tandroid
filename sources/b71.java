// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class b71 implements dfc {
    public final /* synthetic */ c71 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b71(c71 c71Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = c71Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // dfc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        c71 c71Var = this.a;
        c71Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (c71Var.d == null) {
                c71Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            c71Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (c71Var instanceof cd7) {
                c71Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            c71Var.a(pair, obj5);
            gl.d3(new kg((Object) c71Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                c71Var.g(this.d, this.e, obj2);
                c71Var.a(pair, obj2);
            }
            gl.d3(new kg((Object) c71Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}
