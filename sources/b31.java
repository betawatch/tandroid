// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b31 extends bn4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ b31(byte b) {
        this.a = b;
    }

    @Override // bn4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((h31) obj).inOutOffset;
            case 1:
                return ((jn6) obj).R;
            default:
                return ((jn6) obj).Q;
        }
    }

    @Override // bn4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((h31) obj).setInOutOffset(f);
                break;
            case 1:
                jn6 jn6Var = (jn6) obj;
                jn6Var.R = f;
                jn6Var.invalidate();
                break;
            default:
                jn6 jn6Var2 = (jn6) obj;
                jn6Var2.Q = f;
                jn6Var2.invalidate();
                break;
        }
    }
}
