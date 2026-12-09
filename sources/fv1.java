// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ fv1(vd2 vd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = vd2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        vd2 vd2Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new fv1(vd2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (vd2Var.getScrimBlockBounds() == rectF) {
                    vd2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
