// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ara extends um4 {
    public final yqa a;
    public final zqa b;
    public float c = 1.0f;

    public ara(yqa yqaVar, zqa zqaVar) {
        this.a = yqaVar;
        this.b = zqaVar;
    }

    @Override // um4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // um4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
