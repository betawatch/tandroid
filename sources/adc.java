// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class adc implements aua {
    public int a;
    public boolean b;
    public final /* synthetic */ bdc c;

    public adc(bdc bdcVar) {
        this.c = bdcVar;
    }

    @Override // aua
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > pl.M(20.0f)) {
            bdc bdcVar = this.c;
            if (bdcVar.r0) {
                return;
            }
            bdcVar.y0.p0 = false;
            bdcVar.r0 = true;
        }
    }
}
