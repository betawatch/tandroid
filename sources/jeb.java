// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ teb b;

    public /* synthetic */ jeb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                tebVar.V = false;
                break;
            case 1:
                yeb yebVar = tebVar.a0;
                h31.h(yebVar.c);
                super/*yx0*/.dismiss();
                break;
            case 2:
                tebVar.w.setLoading(false);
                yeb yebVar2 = tebVar.a0;
                yebVar2.A0();
                yebVar2.h1.E(0);
                break;
            case 3:
                yeb yebVar3 = tebVar.a0;
                yebVar3.C1 = 6;
                yebVar3.h1.E(1);
                break;
            case 4:
                tebVar.n.g(2);
                tebVar.f.forceLayout();
                tebVar.k();
                break;
            default:
                int i = tebVar.a;
                yeb yebVar4 = tebVar.a0;
                if (i != 0) {
                    yebVar4.onBackPressed();
                    break;
                } else {
                    yebVar4.dismiss();
                    break;
                }
        }
    }
}
