// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc7 b;

    public /* synthetic */ oc7(wc7 wc7Var, byte b) {
        this.a = b;
        this.b = wc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wc7 wc7Var = this.b;
        switch (b) {
            case 0:
                boolean z = wc7Var.g0.d.r;
                ov ovVar = wc7Var.f;
                if (!z) {
                    ovVar.D0(ovVar.computeVerticalScrollRange() - (ovVar.computeVerticalScrollExtent() + ovVar.computeVerticalScrollOffset()), ex7.Y3, rc2.V);
                    break;
                } else {
                    ovVar.D0(-ovVar.computeVerticalScrollOffset(), ex7.Y3, rc2.V);
                    break;
                }
            default:
                wc7Var.g(true, false);
                break;
        }
    }
}
