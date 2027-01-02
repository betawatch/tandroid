// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h15 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ by9 c;
    public final /* synthetic */ n15 d;

    public h15(n15 n15Var, by9 by9Var) {
        this.d = n15Var;
        this.c = by9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        by9 by9Var = this.c;
        int scrollX = by9Var.getScrollX();
        int scrollY = by9Var.getScrollY();
        n15 n15Var = this.d;
        n15Var.k = (scrollX - this.a) + n15Var.k;
        n15Var.l = (scrollY - this.b) + n15Var.l;
        this.a = scrollX;
        this.b = scrollY;
        n15Var.g++;
    }
}
