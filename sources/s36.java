// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s36 implements t64 {
    public static final q36 f;
    public static final q36 g;
    public final HashMap a;
    public final HashMap b;
    public final p36 c;
    public boolean d;
    public static final p36 e = new p36((byte) 0);
    public static final r36 h = new r36();

    /* JADX WARN: Type inference failed for: r0v1, types: [q36] */
    /* JADX WARN: Type inference failed for: r0v2, types: [q36] */
    static {
        final byte b = 0;
        f = new dcf() { // from class: q36
            @Override // s64
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((ecf) obj2).b((String) obj);
                        break;
                    default:
                        ((ecf) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new dcf() { // from class: q36
            @Override // s64
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((ecf) obj2).b((String) obj);
                        break;
                    default:
                        ((ecf) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public s36() {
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

    @Override // t64
    public final t64 a(Class cls, s08 s08Var) {
        this.a.put(cls, s08Var);
        this.b.remove(cls);
        return this;
    }
}
