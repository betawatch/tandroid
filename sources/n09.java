// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b19 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n09(b19 b19Var, int i, byte b) {
        this.a = b;
        this.b = b19Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                b19Var.f.scrollBy(0, i);
                break;
            default:
                ya yaVar = b19Var.f;
                if (yaVar != null) {
                    yaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
