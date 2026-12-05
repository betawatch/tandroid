// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dta extends xn4 {
    public final bta a;
    public final cta b;
    public float c = 1.0f;

    public dta(bta btaVar, cta ctaVar) {
        this.a = btaVar;
        this.b = ctaVar;
    }

    @Override // xn4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // xn4
    public final void b(Object obj, float f) {
        this.b.d(obj, f / this.c);
    }
}
