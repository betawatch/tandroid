// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ry5 implements r44 {
    public static final py5 f;
    public static final py5 h;
    public final HashMap a;
    public final HashMap b;
    public final oy5 c;
    public boolean d;
    public static final oy5 e = new oy5((byte) 0);
    public static final qy5 n = new qy5();

    /* JADX WARN: Type inference failed for: r0v1, types: [py5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [py5] */
    static {
        final byte b = 0;
        f = new agc() { // from class: py5
            @Override // q44
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((bgc) obj2).b((String) obj);
                        break;
                    default:
                        ((bgc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new agc() { // from class: py5
            @Override // q44
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((bgc) obj2).b((String) obj);
                        break;
                    default:
                        ((bgc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public ry5() {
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

    @Override // r44
    public final r44 a(Class cls, et7 et7Var) {
        this.a.put(cls, et7Var);
        this.b.remove(cls);
        return this;
    }
}
