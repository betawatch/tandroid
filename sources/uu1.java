// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ uu1(yd2 yd2Var, RectF rectF, byte b) {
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
                bm.h3(new uu1(yd2Var, rectF, (byte) 1), 400L);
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
