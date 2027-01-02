// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s62 b;
    public final /* synthetic */ int c;

    public /* synthetic */ a62(s62 s62Var, int i, byte b) {
        this.a = b;
        this.b = s62Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s62 s62Var = this.b;
        switch (b) {
            case 0:
                s62Var.w0(i, null);
                break;
            case 1:
                s62Var.s0(i);
                break;
            default:
                s62Var.w0(i, null);
                break;
        }
    }
}
