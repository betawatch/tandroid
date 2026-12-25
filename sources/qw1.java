// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dg2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ qw1(dg2 dg2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = dg2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        dg2 dg2Var = this.b;
        switch (b) {
            case 0:
                cn.h3(new qw1(dg2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (dg2Var.getScrimBlockBounds() == rectF) {
                    dg2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
