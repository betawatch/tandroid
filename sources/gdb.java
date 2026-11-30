// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdb b;

    public /* synthetic */ gdb(pdb pdbVar, byte b) {
        this.a = b;
        this.b = pdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pdb pdbVar = this.b;
        switch (b) {
            case 0:
                pdbVar.V = false;
                break;
            case 1:
                udb udbVar = pdbVar.a0;
                w21.h(udbVar.c);
                super/*nx0*/.dismiss();
                break;
            case 2:
                pdbVar.w.setLoading(false);
                udb udbVar2 = pdbVar.a0;
                udbVar2.G0();
                udbVar2.l1.F(0);
                break;
            case 3:
                udb udbVar3 = pdbVar.a0;
                udbVar3.G1 = 6;
                udbVar3.l1.F(1);
                break;
            case 4:
                pdbVar.n.g(2);
                pdbVar.f.forceLayout();
                pdbVar.k();
                break;
            default:
                int i = pdbVar.a;
                udb udbVar4 = pdbVar.a0;
                if (i != 0) {
                    udbVar4.onBackPressed();
                    break;
                } else {
                    udbVar4.dismiss();
                    break;
                }
        }
    }
}
