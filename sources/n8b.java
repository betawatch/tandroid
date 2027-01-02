// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n8b implements cl4 {
    public final /* synthetic */ e9b a;

    public n8b(e9b e9bVar) {
        this.a = e9bVar;
    }

    @Override // cl4
    public final void setInvert(float f) {
        e9b e9bVar = this.a;
        pm.o3(e9bVar.n, f > 0.5f);
        pm.r3(e9bVar.n, f > 0.5f);
    }

    @Override // cl4
    public final void invalidate() {
    }
}
