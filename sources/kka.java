// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kka extends hl4 {
    public final ika a;
    public final jka b;
    public float c = 1.0f;

    public kka(ika ikaVar, jka jkaVar) {
        this.a = ikaVar;
        this.b = jkaVar;
    }

    @Override // hl4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // hl4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
