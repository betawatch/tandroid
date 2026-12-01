// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a32 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // yt3
    public final void a(tua tuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                d32 d32Var = (d32) obj;
                d32Var.w = null;
                if (!z) {
                    d32Var.f = f3;
                    d32Var.c();
                    break;
                } else {
                    d32Var.h = f3;
                    break;
                }
            case 1:
                wv9 wv9Var = (wv9) obj;
                xv9 xv9Var = wv9Var.P;
                if (xv9Var.l0 == tuaVar) {
                    xv9Var.l0 = null;
                    if (!z) {
                        wv9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                ugb ugbVar = (ugb) obj;
                if (!z) {
                    ugbVar.N0.setTranslationY(f3);
                    ugbVar.N0.L = false;
                    ugbVar.p2 = null;
                    ugbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
