// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r36 implements s64 {
    public static final p36 f;
    public static final p36 g;
    public final HashMap a;
    public final HashMap b;
    public final o36 c;
    public boolean d;
    public static final o36 e = new o36((byte) 0);
    public static final q36 h = new q36();

    /* JADX WARN: Type inference failed for: r0v1, types: [p36] */
    /* JADX WARN: Type inference failed for: r0v2, types: [p36] */
    static {
        final byte b = 0;
        f = new m8f() { // from class: p36
            @Override // r64
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((n8f) obj2).b((String) obj);
                        break;
                    default:
                        ((n8f) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new m8f() { // from class: p36
            @Override // r64
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((n8f) obj2).b((String) obj);
                        break;
                    default:
                        ((n8f) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public r36() {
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

    @Override // s64
    public final s64 a(Class cls, mz7 mz7Var) {
        this.a.put(cls, mz7Var);
        this.b.remove(cls);
        return this;
    }
}
