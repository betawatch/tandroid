// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p97 b;

    public /* synthetic */ g97(p97 p97Var, byte b) {
        this.a = b;
        this.b = p97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p97 p97Var = this.b;
        switch (b) {
            case 0:
                boolean z = p97Var.d0.d.r;
                ru ruVar = p97Var.f;
                if (!z) {
                    ruVar.B0(ruVar.computeVerticalScrollRange() - (ruVar.computeVerticalScrollExtent() + ruVar.computeVerticalScrollOffset()), es7.Y3, pc2.V);
                    break;
                } else {
                    ruVar.B0(-ruVar.computeVerticalScrollOffset(), es7.Y3, pc2.V);
                    break;
                }
            default:
                p97Var.g(true, false);
                break;
        }
    }
}
