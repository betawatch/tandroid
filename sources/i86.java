// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i86 {
    public final f86 a;
    public final ikf b = new ikf(0.0f);
    public final ikf c = new ikf(0.0f);
    public final ikf d = new ikf(0.0f);
    public final ikf e = new ikf(0.0f);
    public final ikf f = new ikf(0.0f);
    public final ikf g = new ikf(0.0f);

    public i86(j86 j86Var, f86 f86Var) {
        this.a = f86Var;
    }

    public final void a(int i, boolean z) {
        ikf ikfVar = this.c;
        ikf ikfVar2 = this.b;
        if (z) {
            ikfVar2.c = i;
            ikfVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            ikfVar2.d(i);
            ikfVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
