// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ca5 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ tfa c;
    public final /* synthetic */ ia5 d;

    public ca5(ia5 ia5Var, tfa tfaVar) {
        this.d = ia5Var;
        this.c = tfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tfa tfaVar = this.c;
        int scrollX = tfaVar.getScrollX();
        int scrollY = tfaVar.getScrollY();
        ia5 ia5Var = this.d;
        ia5Var.k = (scrollX - this.a) + ia5Var.k;
        ia5Var.l = (scrollY - this.b) + ia5Var.l;
        this.a = scrollX;
        this.b = scrollY;
        ia5Var.g++;
    }
}
