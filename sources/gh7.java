// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph7 b;

    public /* synthetic */ gh7(ph7 ph7Var, byte b) {
        this.a = b;
        this.b = ph7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ph7 ph7Var = this.b;
        switch (b) {
            case 0:
                boolean z = ph7Var.g0.d.r;
                ev evVar = ph7Var.f;
                if (!z) {
                    evVar.D0(evVar.computeVerticalScrollRange() - (evVar.computeVerticalScrollExtent() + evVar.computeVerticalScrollOffset()), v18.Y3, fe2.V);
                    break;
                } else {
                    evVar.D0(-evVar.computeVerticalScrollOffset(), v18.Y3, fe2.V);
                    break;
                }
            default:
                ph7Var.g(true, false);
                break;
        }
    }
}
