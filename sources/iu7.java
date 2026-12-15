// default package

import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu7 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu7 b;

    public /* synthetic */ iu7(mu7 mu7Var, byte b) {
        this.a = b;
        this.b = mu7Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        mu7 mu7Var = this.b;
        switch (b) {
            case 0:
                mu7Var.g0((HashSet) obj);
                break;
            case 1:
                mu7Var.m0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = mu7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                mu7Var.e0();
                break;
            case 3:
                mu7Var.h0((String) obj);
                break;
            case 4:
                mu7Var.i0((String) obj);
                break;
            default:
                mu7Var.f = true;
                mu7Var.I = ((Integer) obj).intValue();
                break;
        }
    }
}
