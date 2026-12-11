// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class j26 implements w54 {
    public static final h26 f;
    public static final h26 g;
    public final HashMap a;
    public final HashMap b;
    public final g26 c;
    public boolean d;
    public static final g26 e = new g26((byte) 0);
    public static final i26 h = new i26();

    /* JADX WARN: Type inference failed for: r0v1, types: [h26] */
    /* JADX WARN: Type inference failed for: r0v2, types: [h26] */
    static {
        final byte b = 0;
        f = new glc() { // from class: h26
            @Override // v54
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((hlc) obj2).b((String) obj);
                        break;
                    default:
                        ((hlc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new glc() { // from class: h26
            @Override // v54
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((hlc) obj2).b((String) obj);
                        break;
                    default:
                        ((hlc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public j26() {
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

    @Override // w54
    public final w54 a(Class cls, fy7 fy7Var) {
        this.a.put(cls, fy7Var);
        this.b.remove(cls);
        return this;
    }
}
