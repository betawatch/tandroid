// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ru1 extends r97 {
    public final /* synthetic */ yx1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru1(yx1 yx1Var, vt1 vt1Var, yt1 yt1Var) {
        super(vt1Var, yt1Var);
        this.l = yx1Var;
    }

    @Override // r97
    public final void e(int i) {
        if (this.l.yb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
