// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t96 implements ma4 {
    public static final r96 f;
    public static final r96 h;
    public final HashMap a;
    public final HashMap b;
    public final q96 c;
    public boolean d;
    public static final q96 e = new q96((byte) 0);
    public static final s96 n = new s96();

    /* JADX WARN: Type inference failed for: r0v1, types: [r96] */
    /* JADX WARN: Type inference failed for: r0v2, types: [r96] */
    static {
        final byte b = 0;
        f = new lxc() { // from class: r96
            @Override // la4
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((mxc) obj2).b((String) obj);
                        break;
                    default:
                        ((mxc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new lxc() { // from class: r96
            @Override // la4
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((mxc) obj2).b((String) obj);
                        break;
                    default:
                        ((mxc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public t96() {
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

    @Override // ma4
    public final ma4 c(Class cls, k68 k68Var) {
        this.a.put(cls, k68Var);
        this.b.remove(cls);
        return this;
    }
}
