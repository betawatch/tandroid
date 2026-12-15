// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ bv1(yd2 yd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = yd2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new bv1(yd2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (yd2Var.getScrimBlockBounds() == rectF) {
                    yd2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
