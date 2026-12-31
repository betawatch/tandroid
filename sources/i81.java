// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class i81 implements vjf {
    public final /* synthetic */ j81 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i81(j81 j81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = j81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // vjf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        j81 j81Var = this.a;
        j81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (j81Var.d == null) {
                j81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            j81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (j81Var instanceof ff7) {
                j81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            j81Var.a(pair, obj5);
            pm.h3(new gi((Object) j81Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                j81Var.g(this.d, this.e, obj2);
                j81Var.a(pair, obj2);
            }
            pm.h3(new gi((Object) j81Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}
