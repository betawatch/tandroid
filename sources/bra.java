// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
