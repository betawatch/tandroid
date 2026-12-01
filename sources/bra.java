// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bra extends tm4 {
    public final zqa a;
    public final ara b;
    public float c = 1.0f;

    public bra(zqa zqaVar, ara araVar) {
        this.a = zqaVar;
        this.b = araVar;
    }

    @Override // tm4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // tm4
    public final void b(Object obj, float f) {
        this.b.d(obj, f / this.c);
    }
}
