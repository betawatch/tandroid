// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class c81 implements ujf {
    public final /* synthetic */ d81 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ c81(d81 d81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = d81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // ujf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        d81 d81Var = this.a;
        d81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (d81Var.d == null) {
                d81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            d81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (d81Var instanceof qc7) {
                d81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            d81Var.a(pair, obj5);
            pm.h3(new hi((Object) d81Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                d81Var.g(this.d, this.e, obj2);
                d81Var.a(pair, obj2);
            }
            pm.h3(new hi((Object) d81Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}
