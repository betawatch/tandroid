// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class h36 implements m64 {
    public static final f36 f;
    public static final f36 g;
    public final HashMap a;
    public final HashMap b;
    public final e36 c;
    public boolean d;
    public static final e36 e = new e36((byte) 0);
    public static final g36 h = new g36();

    /* JADX WARN: Type inference failed for: r0v1, types: [f36] */
    /* JADX WARN: Type inference failed for: r0v2, types: [f36] */
    static {
        final byte b = 0;
        f = new gnc() { // from class: f36
            @Override // l64
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((hnc) obj2).b((String) obj);
                        break;
                    default:
                        ((hnc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new gnc() { // from class: f36
            @Override // l64
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((hnc) obj2).b((String) obj);
                        break;
                    default:
                        ((hnc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public h36() {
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

    @Override // m64
    public final m64 a(Class cls, fz7 fz7Var) {
        this.a.put(cls, fz7Var);
        this.b.remove(cls);
        return this;
    }
}
