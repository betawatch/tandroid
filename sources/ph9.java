// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ph9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ ph9(ni9 ni9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ni9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d2(this.c, this.d);
                break;
            default:
                this.b.p4(this.c, this.d);
                break;
        }
    }
}
