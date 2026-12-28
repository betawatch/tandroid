// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j2f implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2f b;

    public /* synthetic */ j2f(q2f q2fVar, byte b) {
        this.a = b;
        this.b = q2fVar;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        q2f q2fVar = this.b;
        switch (b) {
            case 0:
                q2fVar.J0();
                q2fVar.finishFragment();
                break;
            case 1:
                q2fVar.U = "";
                q2fVar.M0(false);
                break;
            case 2:
                q2fVar.q0();
                break;
            case 3:
                q2fVar.w0();
                break;
            default:
                q2fVar.finishFragment();
                break;
        }
    }
}
