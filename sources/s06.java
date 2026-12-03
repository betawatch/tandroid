// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class s06 implements q54 {
    public static final q06 f;
    public static final q06 g;
    public final HashMap a;
    public final HashMap b;
    public final p06 c;
    public boolean d;
    public static final p06 e = new p06((byte) 0);
    public static final r06 h = new r06();

    /* JADX WARN: Type inference failed for: r0v1, types: [q06] */
    /* JADX WARN: Type inference failed for: r0v2, types: [q06] */
    static {
        final byte b = 0;
        f = new zic() { // from class: q06
            @Override // p54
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
        g = new zic() { // from class: q06
            @Override // p54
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

    public s06() {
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

    @Override // q54
    public final q54 a(Class cls, xv7 xv7Var) {
        this.a.put(cls, xv7Var);
        this.b.remove(cls);
        return this;
    }
}
