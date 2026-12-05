// default package

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class b16 implements q54 {
    public static final z06 f;
    public static final z06 g;
    public final HashMap a;
    public final HashMap b;
    public final y06 c;
    public boolean d;
    public static final y06 e = new y06((byte) 0);
    public static final a16 h = new a16();

    /* JADX WARN: Type inference failed for: r0v1, types: [z06] */
    /* JADX WARN: Type inference failed for: r0v2, types: [z06] */
    static {
        final byte b = 0;
        f = new okc() { // from class: z06
            @Override // p54
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((pkc) obj2).b((String) obj);
                        break;
                    default:
                        ((pkc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new okc() { // from class: z06
            @Override // p54
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((pkc) obj2).b((String) obj);
                        break;
                    default:
                        ((pkc) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public b16() {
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
    public final q54 a(Class cls, gx7 gx7Var) {
        this.a.put(cls, gx7Var);
        this.b.remove(cls);
        return this;
    }
}
