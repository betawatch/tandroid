// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;
    public final /* synthetic */ yq7 c;

    public /* synthetic */ iq7(xq7 xq7Var, yq7 yq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = yq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yq7 yq7Var = this.c;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.o0(yq7Var.g);
                break;
            case 1:
                xq7Var.o0(yq7Var.h);
                break;
            case 2:
                xq7Var.o0(yq7Var.d);
                break;
            default:
                xq7Var.getClass();
                if (!yq7Var.j) {
                    yq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        tq7 tq7Var = xq7Var.b[i].g;
                        if (tq7Var != null) {
                            tq7Var.g3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
