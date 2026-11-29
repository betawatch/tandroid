// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz1 implements qx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ bz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // qx4
    public final void b(Canvas canvas) {
        wr1 wr1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                rpa rpaVar = chatActivityEnterView.b2;
                rpaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = rpaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                zv1 zv1Var = chatActivityEnterView.E3;
                wr1Var = zv1Var != null ? zv1Var.A0 : null;
                if (wr1Var != null && wr1Var.getWidth() > 0) {
                    canvas.translate(wr1Var.getX(), wr1Var.getY());
                    wr1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                rpa rpaVar2 = chatActivityEnterView2.b2;
                rpaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = rpaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                zv1 zv1Var2 = chatActivityEnterView2.E3;
                wr1Var = zv1Var2 != null ? zv1Var2.A0 : null;
                if (wr1Var != null && wr1Var.getWidth() > 0) {
                    canvas.translate(wr1Var.getX(), wr1Var.getY());
                    wr1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
