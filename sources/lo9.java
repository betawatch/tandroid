// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp9 b;
    public final /* synthetic */ yo9 c;

    public /* synthetic */ lo9(bp9 bp9Var, yo9 yo9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = bp9Var;
        this.c = yo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e.c(this.c.a);
                return;
            case 1:
                this.b.e.c(this.c.a);
                return;
            default:
                bp9 bp9Var = this.b;
                yo9 yo9Var = this.c;
                jre jreVar = bp9Var.e;
                long j = yo9Var.a;
                synchronized (jreVar) {
                    jreVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ lo9(bp9 bp9Var, yo9 yo9Var, int i, byte b) {
        this.a = b;
        this.b = bp9Var;
        this.c = yo9Var;
    }
}
