// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class v2d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ s8b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ v2d(s8b s8bVar, int i, long j) {
        this.b = s8bVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                x2d x2dVar = (x2d) s8bVar.c;
                String str = ayc.a;
                nf3 nf3Var = ((ud4) x2dVar).a.s;
                pl R = nf3Var.R((fd7) nf3Var.d.e);
                nf3Var.V(R, 1018, new jf3(R, i, j));
                break;
            default:
                x2d x2dVar2 = (x2d) s8bVar.c;
                String str2 = ayc.a;
                nf3 nf3Var2 = ((ud4) x2dVar2).a.s;
                pl R2 = nf3Var2.R((fd7) nf3Var2.d.e);
                nf3Var2.V(R2, 1021, new jf3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ v2d(s8b s8bVar, long j, int i) {
        this.b = s8bVar;
        this.c = j;
        this.d = i;
    }
}
