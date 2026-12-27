// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o96 implements ia4 {
    public static final m96 f;
    public static final m96 h;
    public final HashMap a;
    public final HashMap b;
    public final l96 c;
    public boolean d;
    public static final l96 e = new l96((byte) 0);
    public static final n96 n = new n96();

    /* JADX WARN: Type inference failed for: r0v1, types: [m96] */
    /* JADX WARN: Type inference failed for: r0v2, types: [m96] */
    static {
        final byte b = 0;
        f = new zhe() { // from class: m96
            @Override // ha4
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((aie) obj2).b((String) obj);
                        break;
                    default:
                        ((aie) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new zhe() { // from class: m96
            @Override // ha4
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((aie) obj2).b((String) obj);
                        break;
                    default:
                        ((aie) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public o96() {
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

    @Override // ia4
    public final ia4 c(Class cls, t68 t68Var) {
        this.a.put(cls, t68Var);
        this.b.remove(cls);
        return this;
    }
}
