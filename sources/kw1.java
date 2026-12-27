// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ kw1(wf2 wf2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = wf2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        wf2 wf2Var = this.b;
        switch (b) {
            case 0:
                an.i3(new kw1(wf2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (wf2Var.getScrimBlockBounds() == rectF) {
                    wf2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
