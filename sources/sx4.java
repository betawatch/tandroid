// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay4 b;

    public /* synthetic */ sx4(ay4 ay4Var, byte b) {
        this.a = b;
        this.b = ay4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ay4 ay4Var = this.b;
        switch (b) {
            case 0:
                d6d d6dVar = ay4Var.q1;
                db2 db2Var = ay4Var.p1;
                if (db2Var != null) {
                    db2Var.d();
                }
                yx4 yx4Var = ay4Var.B1;
                if (yx4Var != null) {
                    yx4Var.setTranslationY(-d6dVar.d());
                }
                jo joVar = ay4Var.v1;
                if (joVar != null) {
                    joVar.setTranslationY(-d6dVar.d());
                }
                ay4Var.E0();
                break;
            case 1:
                ay4Var.B1.performClick();
                break;
            case 2:
                ay4Var.r1.r1();
                break;
            default:
                ay4Var.dismiss();
                break;
        }
    }
}
