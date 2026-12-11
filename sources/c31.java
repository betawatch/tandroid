// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c31 extends co4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c31(byte b) {
        this.a = b;
    }

    @Override // co4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((i31) obj).inOutOffset;
            case 1:
                return ((ep6) obj).O;
            default:
                return ((ep6) obj).N;
        }
    }

    @Override // co4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((i31) obj).setInOutOffset(f);
                break;
            case 1:
                ep6 ep6Var = (ep6) obj;
                ep6Var.O = f;
                ep6Var.invalidate();
                break;
            default:
                ep6 ep6Var2 = (ep6) obj;
                ep6Var2.N = f;
                ep6Var2.invalidate();
                break;
        }
    }
}
