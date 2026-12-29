// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n25 b;

    public /* synthetic */ d25(n25 n25Var, byte b) {
        this.a = b;
        this.b = n25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n25 n25Var = this.b;
        switch (b) {
            case 0:
                n25Var.n.setVisibility(8);
                break;
            case 1:
                if (!n25Var.B) {
                    n25Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                n25Var.b.presentFragment(new l9b());
                break;
            case 3:
                n25Var.b.presentFragment(new wfe());
                break;
            case 4:
                if (!n25Var.A) {
                    n25Var.i.setVisibility(8);
                }
                ((hn9) n25Var.f.b).C0();
                break;
            default:
                n25Var.f();
                break;
        }
    }
}
