// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
