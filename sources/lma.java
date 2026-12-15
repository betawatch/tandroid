// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qna b;

    public /* synthetic */ lma(qna qnaVar, byte b) {
        this.a = b;
        this.b = qnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qna qnaVar = this.b;
        switch (b) {
            case 0:
                qnaVar.r2 = true;
                mu4 mu4Var = qnaVar.p2;
                mu4Var.r.setText("");
                bm.H3(mu4Var.r);
                break;
            default:
                in6 in6Var = new in6((byte) 24);
                if (!qnaVar.d) {
                    in6Var.run();
                    break;
                } else {
                    mu4 mu4Var2 = qnaVar.p2;
                    if (mu4Var2 != null) {
                        bm.w1(mu4Var2.r);
                    }
                    bm.g3(in6Var, 300L);
                    break;
                }
        }
    }
}
