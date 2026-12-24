// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gk6 {
    public final dk6 a;
    public final vyc b = new vyc(0.0f);
    public final vyc c = new vyc(0.0f);
    public final vyc d = new vyc(0.0f);
    public final vyc e = new vyc(0.0f);
    public final vyc f = new vyc(0.0f);
    public final vyc g = new vyc(0.0f);

    public gk6(hk6 hk6Var, dk6 dk6Var) {
        this.a = dk6Var;
    }

    public final void a(int i, boolean z) {
        vyc vycVar = this.c;
        vyc vycVar2 = this.b;
        if (z) {
            vycVar2.c = i;
            vycVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            vycVar2.d(i);
            vycVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
