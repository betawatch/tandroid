// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m31 extends mp4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m31(byte b) {
        this.a = b;
    }

    @Override // mp4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((s31) obj).inOutOffset;
            case 1:
                return ((fq6) obj).R;
            default:
                return ((fq6) obj).Q;
        }
    }

    @Override // mp4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((s31) obj).setInOutOffset(f);
                break;
            case 1:
                fq6 fq6Var = (fq6) obj;
                fq6Var.R = f;
                fq6Var.invalidate();
                break;
            default:
                fq6 fq6Var2 = (fq6) obj;
                fq6Var2.Q = f;
                fq6Var2.invalidate();
                break;
        }
    }
}
