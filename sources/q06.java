// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q06 implements p54 {
    public static final o06 f;
    public static final o06 g;
    public final HashMap a;
    public final HashMap b;
    public final n06 c;
    public boolean d;
    public static final n06 e = new n06((byte) 0);
    public static final p06 h = new p06();

    /* JADX WARN: Type inference failed for: r0v1, types: [o06] */
    /* JADX WARN: Type inference failed for: r0v2, types: [o06] */
    static {
        final byte b = 0;
        f = new yic() { // from class: o06
            @Override // o54
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((zic) obj2).b((String) obj);
                        break;
                    default:
                        ((zic) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new yic() { // from class: o06
            @Override // o54
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((zic) obj2).b((String) obj);
                        break;
                    default:
                        ((zic) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public q06() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        this.c = e;
        this.d = false;
        hashMap2.put(String.class, f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, g);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, h);
        hashMap.remove(Date.class);
    }

    @Override // p54
    public final p54 a(Class cls, wv7 wv7Var) {
        this.a.put(cls, wv7Var);
        this.b.remove(cls);
        return this;
    }
}
