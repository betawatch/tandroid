// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uma extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ tna d;

    public /* synthetic */ uma(tna tnaVar, byte b) {
        this.c = b;
        this.d = tnaVar;
    }

    @Override // yp
    public final int i(int i) {
        byte b = this.c;
        tna tnaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return tnaVar.y1.J;
                }
                return 1;
            case 1:
                qna qnaVar = tnaVar.D1;
                return (i == qnaVar.x || i == qnaVar.y || i == qnaVar.E || i == qnaVar.G || qnaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return tnaVar.z1.J;
                }
                return 1;
        }
    }
}
