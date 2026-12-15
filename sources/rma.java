// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rma extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ qna d;

    public /* synthetic */ rma(qna qnaVar, byte b) {
        this.c = b;
        this.d = qnaVar;
    }

    @Override // yp
    public final int i(int i) {
        byte b = this.c;
        qna qnaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return qnaVar.y1.J;
                }
                return 1;
            case 1:
                nna nnaVar = qnaVar.D1;
                return (i == nnaVar.x || i == nnaVar.y || i == nnaVar.E || i == nnaVar.G || nnaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return qnaVar.z1.J;
                }
                return 1;
        }
    }
}
