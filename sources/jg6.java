// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pj6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jg6(pj6 pj6Var, int i, boolean z, boolean z2) {
        this.b = pj6Var;
        this.c = i;
        this.d = z;
        this.e = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        boolean z2 = this.d;
        boolean z3 = this.c;
        pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                pj6Var.c2(z3, z2, z);
                break;
            default:
                boolean z4 = pj6Var.N;
                pj6Var.N = z3;
                pj6Var.c2(z2, z, true);
                pj6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ jg6(pj6 pj6Var, boolean z, boolean z2, boolean z3) {
        this.b = pj6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
