// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ey9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy9 b;

    public /* synthetic */ ey9(gy9 gy9Var, byte b) {
        this.a = b;
        this.b = gy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gy9 gy9Var = this.b;
        switch (b) {
            case 0:
                gy9Var.o = false;
                gy9Var.l = false;
                break;
            case 1:
                gy9Var.o = false;
                break;
            case 2:
                gy9Var.k();
                break;
            case 3:
                gy9Var.g(false);
                break;
            default:
                if (!gy9Var.o) {
                    gy9Var.o = true;
                    ArrayList arrayList = new ArrayList(gy9Var.j);
                    vi7 a0 = vi7.a0(gy9Var.a);
                    a0.a.c(new os9((Object) gy9Var, (Object) a0, (Object) arrayList, (byte) 6));
                    break;
                }
                break;
        }
    }
}
