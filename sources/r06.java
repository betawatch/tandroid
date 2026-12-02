// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class r06 implements p54 {
    public static final p06 f;
    public static final p06 g;
    public final HashMap a;
    public final HashMap b;
    public final o06 c;
    public boolean d;
    public static final o06 e = new o06((byte) 0);
    public static final q06 h = new q06();

    /* JADX WARN: Type inference failed for: r0v1, types: [p06] */
    /* JADX WARN: Type inference failed for: r0v2, types: [p06] */
    static {
        final byte b = 0;
        f = new zic() { // from class: p06
            @Override // o54
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((ajc) obj2).b((String) obj);
                        break;
                    default:
                        ((ajc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new zic() { // from class: p06
            @Override // o54
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((ajc) obj2).b((String) obj);
                        break;
                    default:
                        ((ajc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public r06() {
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
    public final p54 a(Class cls, xv7 xv7Var) {
        this.a.put(cls, xv7Var);
        this.b.remove(cls);
        return this;
    }
}
