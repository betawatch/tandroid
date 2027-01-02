// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fy5 implements d34 {
    public static final dy5 f;
    public static final dy5 h;
    public final HashMap a;
    public final HashMap b;
    public final cy5 c;
    public boolean d;
    public static final cy5 e = new cy5((byte) 0);
    public static final ey5 n = new ey5();

    /* JADX WARN: Type inference failed for: r0v1, types: [dy5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [dy5] */
    static {
        final byte b = 0;
        f = new gkf() { // from class: dy5
            @Override // c34
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((hkf) obj2).b((String) obj);
                        break;
                    default:
                        ((hkf) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new gkf() { // from class: dy5
            @Override // c34
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((hkf) obj2).b((String) obj);
                        break;
                    default:
                        ((hkf) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public fy5() {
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

    @Override // d34
    public final d34 a(Class cls, vt7 vt7Var) {
        this.a.put(cls, vt7Var);
        this.b.remove(cls);
        return this;
    }
}
