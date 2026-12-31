// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hpa extends bn4 {
    public final fpa a;
    public final gpa b;
    public float c = 1.0f;

    public hpa(fpa fpaVar, gpa gpaVar) {
        this.a = fpaVar;
        this.b = gpaVar;
    }

    @Override // bn4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // bn4
    public final void b(Object obj, float f) {
        this.b.c(obj, f / this.c);
    }
}
