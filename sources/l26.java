// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l26 implements y54 {
    public static final j26 f;
    public static final j26 g;
    public final HashMap a;
    public final HashMap b;
    public final i26 c;
    public boolean d;
    public static final i26 e = new i26((byte) 0);
    public static final k26 h = new k26();

    /* JADX WARN: Type inference failed for: r0v1, types: [j26] */
    /* JADX WARN: Type inference failed for: r0v2, types: [j26] */
    static {
        final byte b = 0;
        f = new plc() { // from class: j26
            @Override // x54
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((qlc) obj2).b((String) obj);
                        break;
                    default:
                        ((qlc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new plc() { // from class: j26
            @Override // x54
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((qlc) obj2).b((String) obj);
                        break;
                    default:
                        ((qlc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public l26() {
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

    @Override // y54
    public final y54 a(Class cls, sy7 sy7Var) {
        this.a.put(cls, sy7Var);
        this.b.remove(cls);
        return this;
    }
}
