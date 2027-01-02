// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ucf implements fla {
    public int a;
    public boolean b;
    public final /* synthetic */ vcf c;

    public ucf(vcf vcfVar) {
        this.c = vcfVar;
    }

    @Override // fla
    public final void R(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > pm.M(20.0f)) {
            vcf vcfVar = this.c;
            if (vcfVar.b0) {
                return;
            }
            vcfVar.i0.s0 = false;
            vcfVar.b0 = true;
        }
    }
}
