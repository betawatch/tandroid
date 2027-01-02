// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qca extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ lda d;

    public /* synthetic */ qca(lda ldaVar, byte b) {
        this.c = b;
        this.d = ldaVar;
    }

    @Override // mq
    public final int i(int i) {
        byte b = this.c;
        lda ldaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ldaVar.B1.J;
                }
                return 1;
            case 1:
                ida idaVar = ldaVar.G1;
                return (i == idaVar.x || i == idaVar.y || i == idaVar.H || i == idaVar.J || idaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return ldaVar.C1.J;
                }
                return 1;
        }
    }
}
