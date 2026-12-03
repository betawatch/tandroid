// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ uy8(jz8 jz8Var, int i, byte b) {
        this.a = b;
        this.b = jz8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jz8 jz8Var = this.b;
        switch (b) {
            case 0:
                jz8Var.f.scrollBy(0, i);
                break;
            default:
                wa waVar = jz8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
