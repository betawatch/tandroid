// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o86 implements h94 {
    public static final m86 f;
    public static final m86 h;
    public final HashMap a;
    public final HashMap b;
    public final l86 c;
    public boolean d;
    public static final l86 e = new l86((byte) 0);
    public static final n86 n = new n86();

    /* JADX WARN: Type inference failed for: r0v1, types: [m86] */
    /* JADX WARN: Type inference failed for: r0v2, types: [m86] */
    static {
        final byte b = 0;
        f = new hwc() { // from class: m86
            @Override // g94
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((iwc) obj2).b((String) obj);
                        break;
                    default:
                        ((iwc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new hwc() { // from class: m86
            @Override // g94
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((iwc) obj2).b((String) obj);
                        break;
                    default:
                        ((iwc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public o86() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        this.c = e;
        this.d = false;
        hashMap2.put(String.class, f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, h);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, n);
        hashMap.remove(Date.class);
    }

    @Override // h94
    public final h94 a(Class cls, j58 j58Var) {
        this.a.put(cls, j58Var);
        this.b.remove(cls);
        return this;
    }
}
