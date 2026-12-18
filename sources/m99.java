// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ m99(aa9 aa9Var, int i, byte b) {
        this.a = b;
        this.b = aa9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        aa9 aa9Var = this.b;
        switch (b) {
            case 0:
                aa9Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = aa9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
