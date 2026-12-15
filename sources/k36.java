// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k36 implements n64 {
    public static final i36 f;
    public static final i36 g;
    public final HashMap a;
    public final HashMap b;
    public final h36 c;
    public boolean d;
    public static final h36 e = new h36((byte) 0);
    public static final j36 h = new j36();

    /* JADX WARN: Type inference failed for: r0v1, types: [i36] */
    /* JADX WARN: Type inference failed for: r0v2, types: [i36] */
    static {
        final byte b = 0;
        f = new lnc() { // from class: i36
            @Override // m64
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((mnc) obj2).b((String) obj);
                        break;
                    default:
                        ((mnc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new lnc() { // from class: i36
            @Override // m64
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((mnc) obj2).b((String) obj);
                        break;
                    default:
                        ((mnc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public k36() {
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
    public final n64 a(Class cls, iz7 iz7Var) {
        this.a.put(cls, iz7Var);
        this.b.remove(cls);
        return this;
    }
}
