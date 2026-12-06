// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class g16 implements u54 {
    public static final e16 f;
    public static final e16 g;
    public final HashMap a;
    public final HashMap b;
    public final d16 c;
    public boolean d;
    public static final d16 e = new d16((byte) 0);
    public static final f16 h = new f16();

    /* JADX WARN: Type inference failed for: r0v1, types: [e16] */
    /* JADX WARN: Type inference failed for: r0v2, types: [e16] */
    static {
        final byte b = 0;
        f = new vkc() { // from class: e16
            @Override // t54
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((wkc) obj2).b((String) obj);
                        break;
                    default:
                        ((wkc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new vkc() { // from class: e16
            @Override // t54
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((wkc) obj2).b((String) obj);
                        break;
                    default:
                        ((wkc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public g16() {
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

    @Override // u54
    public final u54 a(Class cls, nx7 nx7Var) {
        this.a.put(cls, nx7Var);
        this.b.remove(cls);
        return this;
    }
}
