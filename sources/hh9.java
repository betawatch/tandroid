// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class hh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hh9(ni9 ni9Var, int i, byte b) {
        this.a = b;
        this.b = ni9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ni9 ni9Var = this.b;
        switch (b) {
            case 0:
                ni9Var.n4(i);
                break;
            case 1:
                ni9Var.m4(i);
                break;
            case 2:
                ni9Var.o4(i);
                break;
            default:
                ni9Var.scrollBy(0, i);
                break;
        }
    }
}
