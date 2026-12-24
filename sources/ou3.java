// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu3 b;

    public /* synthetic */ ou3(xu3 xu3Var, byte b) {
        this.a = b;
        this.b = xu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xu3 xu3Var = this.b;
        switch (b) {
            case 0:
                xu3Var.h = true;
                xu3Var.d(null);
                break;
            case 1:
                xu3Var.d(null);
                break;
            case 2:
                xu3Var.d(null);
                break;
            default:
                xu3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
