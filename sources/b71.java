// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b71 implements kgc {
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

    @Override // kgc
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
            if (c71Var instanceof ee7) {
                c71Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            c71Var.a(pair, obj5);
            hl.d3(new lg((Object) c71Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                c71Var.g(this.d, this.e, obj2);
                c71Var.a(pair, obj2);
            }
            hl.d3(new lg((Object) c71Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}
