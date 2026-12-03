// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi6 implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl6 b;

    public /* synthetic */ mi6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                sl6Var.b[sl6Var.a].e();
                sl6Var.y1(true, true);
                break;
            default:
                sl6Var.m0 = true;
                if (sl6Var.a != 0) {
                    sl6Var.J1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
