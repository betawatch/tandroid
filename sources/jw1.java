// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ jw1(vf2 vf2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = vf2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        vf2 vf2Var = this.b;
        switch (b) {
            case 0:
                an.i3(new jw1(vf2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (vf2Var.getScrimBlockBounds() == rectF) {
                    vf2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
