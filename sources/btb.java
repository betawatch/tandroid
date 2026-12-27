// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class btb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ktb b;

    public /* synthetic */ btb(ktb ktbVar, byte b) {
        this.a = b;
        this.b = ktbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ktb ktbVar = this.b;
        switch (b) {
            case 0:
                ktbVar.b0 = false;
                break;
            case 1:
                ptb ptbVar = ktbVar.d0;
                q51.h(ptbVar.c);
                super/*d01*/.dismiss();
                break;
            case 2:
                ktbVar.w.setLoading(false);
                ptb ptbVar2 = ktbVar.d0;
                ptbVar2.B0();
                ptbVar2.k1.E(0);
                break;
            case 3:
                ptb ptbVar3 = ktbVar.d0;
                ptbVar3.F1 = 6;
                ptbVar3.k1.E(1);
                break;
            case 4:
                ktbVar.n.g(2);
                ktbVar.f.forceLayout();
                ktbVar.k();
                break;
            default:
                int i = ktbVar.a;
                ptb ptbVar4 = ktbVar.d0;
                if (i != 0) {
                    ptbVar4.onBackPressed();
                    break;
                } else {
                    ptbVar4.dismiss();
                    break;
                }
        }
    }
}
