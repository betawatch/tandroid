// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ ju1(yc2 yc2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = yc2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        yc2 yc2Var = this.b;
        switch (b) {
            case 0:
                gl.e3(new ju1(yc2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (yc2Var.getScrimBlockBounds() == rectF) {
                    yc2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
