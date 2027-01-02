// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class th9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ th9(kg9 kg9Var, int i, byte b) {
        this.a = b;
        this.b = kg9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kg9 kg9Var = this.b;
        switch (b) {
            case 0:
                kg9Var.P();
                kg9Var.setSelection(Math.max(0, Math.min(i, kg9Var.length())));
                break;
            case 1:
                kg9Var.P();
                kg9Var.setSelection(Math.max(0, Math.min(i, kg9Var.length())));
                break;
            case 2:
                kg9Var.P();
                kg9Var.setSelection(Math.max(0, Math.min(i, kg9Var.length())));
                break;
            case 3:
                kg9Var.P();
                kg9Var.setSelection(Math.min(i, kg9Var.length()));
                break;
            default:
                kg9Var.P();
                kg9Var.setSelection(Math.max(0, Math.min(i, kg9Var.length())));
                break;
        }
    }
}
