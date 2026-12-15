// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class i36 implements n64 {
    public static final g36 f;
    public static final g36 g;
    public final HashMap a;
    public final HashMap b;
    public final f36 c;
    public boolean d;
    public static final f36 e = new f36((byte) 0);
    public static final h36 h = new h36();

    /* JADX WARN: Type inference failed for: r0v1, types: [g36] */
    /* JADX WARN: Type inference failed for: r0v2, types: [g36] */
    static {
        final byte b = 0;
        f = new inc() { // from class: g36
            @Override // m64
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((jnc) obj2).b((String) obj);
                        break;
                    default:
                        ((jnc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new inc() { // from class: g36
            @Override // m64
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((jnc) obj2).b((String) obj);
                        break;
                    default:
                        ((jnc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public i36() {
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

    @Override // n64
    public final n64 a(Class cls, gz7 gz7Var) {
        this.a.put(cls, gz7Var);
        this.b.remove(cls);
        return this;
    }
}
