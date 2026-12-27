// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m96 implements ha4 {
    public static final k96 f;
    public static final k96 h;
    public final HashMap a;
    public final HashMap b;
    public final j96 c;
    public boolean d;
    public static final j96 e = new j96((byte) 0);
    public static final l96 n = new l96();

    /* JADX WARN: Type inference failed for: r0v1, types: [k96] */
    /* JADX WARN: Type inference failed for: r0v2, types: [k96] */
    static {
        final byte b = 0;
        f = new nge() { // from class: k96
            @Override // ga4
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((oge) obj2).b((String) obj);
                        break;
                    default:
                        ((oge) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new nge() { // from class: k96
            @Override // ga4
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((oge) obj2).b((String) obj);
                        break;
                    default:
                        ((oge) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public m96() {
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

    @Override // ha4
    public final ha4 c(Class cls, f68 f68Var) {
        this.a.put(cls, f68Var);
        this.b.remove(cls);
        return this;
    }
}
