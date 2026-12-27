// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class csb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lsb b;

    public /* synthetic */ csb(lsb lsbVar, byte b) {
        this.a = b;
        this.b = lsbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lsb lsbVar = this.b;
        switch (b) {
            case 0:
                lsbVar.b0 = false;
                break;
            case 1:
                qsb qsbVar = lsbVar.d0;
                p51.h(qsbVar.c);
                super/*d01*/.dismiss();
                break;
            case 2:
                lsbVar.w.setLoading(false);
                qsb qsbVar2 = lsbVar.d0;
                qsbVar2.B0();
                qsbVar2.k1.E(0);
                break;
            case 3:
                qsb qsbVar3 = lsbVar.d0;
                qsbVar3.F1 = 6;
                qsbVar3.k1.E(1);
                break;
            case 4:
                lsbVar.n.g(2);
                lsbVar.f.forceLayout();
                lsbVar.k();
                break;
            default:
                int i = lsbVar.a;
                qsb qsbVar4 = lsbVar.d0;
                if (i != 0) {
                    qsbVar4.onBackPressed();
                    break;
                } else {
                    qsbVar4.dismiss();
                    break;
                }
        }
    }
}
