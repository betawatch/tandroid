// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ba9(pa9 pa9Var, int i, byte b) {
        this.a = b;
        this.b = pa9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                pa9Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = pa9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
