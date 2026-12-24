// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class v36 implements l64 {
    public static final t36 f;
    public static final t36 g;
    public final HashMap a;
    public final HashMap b;
    public final s36 c;
    public boolean d;
    public static final s36 e = new s36((byte) 0);
    public static final u36 h = new u36();

    /* JADX WARN: Type inference failed for: r0v1, types: [t36] */
    /* JADX WARN: Type inference failed for: r0v2, types: [t36] */
    static {
        final byte b = 0;
        f = new lqc() { // from class: t36
            @Override // k64
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((mqc) obj2).b((String) obj);
                        break;
                    default:
                        ((mqc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new lqc() { // from class: t36
            @Override // k64
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((mqc) obj2).b((String) obj);
                        break;
                    default:
                        ((mqc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public v36() {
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

    @Override // l64
    public final l64 a(Class cls, m08 m08Var) {
        this.a.put(cls, m08Var);
        this.b.remove(cls);
        return this;
    }
}
