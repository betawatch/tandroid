// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f36 implements k64 {
    public static final d36 f;
    public static final d36 h;
    public final HashMap a;
    public final HashMap b;
    public final c36 c;
    public boolean d;
    public static final c36 e = new c36((byte) 0);
    public static final e36 n = new e36();

    /* JADX WARN: Type inference failed for: r0v1, types: [d36] */
    /* JADX WARN: Type inference failed for: r0v2, types: [d36] */
    static {
        final byte b = 0;
        f = new zmc() { // from class: d36
            @Override // j64
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((anc) obj2).b((String) obj);
                        break;
                    default:
                        ((anc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new zmc() { // from class: d36
            @Override // j64
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((anc) obj2).b((String) obj);
                        break;
                    default:
                        ((anc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public f36() {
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

    @Override // k64
    public final k64 a(Class cls, cz7 cz7Var) {
        this.a.put(cls, cz7Var);
        this.b.remove(cls);
        return this;
    }
}
