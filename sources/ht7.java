// default package

import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht7 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt7 b;

    public /* synthetic */ ht7(lt7 lt7Var, byte b) {
        this.a = b;
        this.b = lt7Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        lt7 lt7Var = this.b;
        switch (b) {
            case 0:
                lt7Var.g0((HashSet) obj);
                break;
            case 1:
                lt7Var.m0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = lt7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                lt7Var.e0();
                break;
            case 3:
                lt7Var.h0((String) obj);
                break;
            case 4:
                lt7Var.i0((String) obj);
                break;
            default:
                lt7Var.f = true;
                lt7Var.I = ((Integer) obj).intValue();
                break;
        }
    }
}
