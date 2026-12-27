// default package

import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class r20 implements n09 {
    public final /* synthetic */ byte a;

    public /* synthetic */ r20(byte b) {
        this.a = b;
    }

    @Override // n09
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((s20) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((se4) obj).b != null;
            case 4:
                return ((se4) obj).c != null;
            case 5:
                e46 e46Var = (e46) obj;
                return e46Var.b.equals("com.apple.iTunes") && e46Var.c.equals("iTunSMPB");
            case 6:
                return hyg.a(((m14) obj).a, new r20((byte) 9));
            case 7:
                return hyg.a(((m14) obj).a, new r20((byte) 8));
            case 8:
                return !((l14) obj).f.b.isEmpty();
            default:
                return !((l14) obj).f.a.isEmpty();
        }
    }
}
