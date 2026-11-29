// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ uu1(bd2 bd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = bd2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        bd2 bd2Var = this.b;
        switch (b) {
            case 0:
                hm.d3(new uu1(bd2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (bd2Var.getScrimBlockBounds() == rectF) {
                    bd2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
