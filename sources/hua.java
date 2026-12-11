// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hua extends co4 {
    public final fua a;
    public final gua b;
    public float c = 1.0f;

    public hua(fua fuaVar, gua guaVar) {
        this.a = fuaVar;
        this.b = guaVar;
    }

    @Override // co4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // co4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
