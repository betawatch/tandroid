// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class qo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qo9(en9 en9Var, int i, byte b) {
        this.a = b;
        this.b = en9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                en9Var.P();
                en9Var.setSelection(Math.max(0, Math.min(i, en9Var.length())));
                break;
            case 1:
                en9Var.P();
                en9Var.setSelection(Math.max(0, Math.min(i, en9Var.length())));
                break;
            case 2:
                en9Var.P();
                en9Var.setSelection(Math.max(0, Math.min(i, en9Var.length())));
                break;
            case 3:
                en9Var.P();
                en9Var.setSelection(Math.min(i, en9Var.length()));
                break;
            default:
                en9Var.P();
                en9Var.setSelection(Math.max(0, Math.min(i, en9Var.length())));
                break;
        }
    }
}
