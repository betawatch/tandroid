// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz1 implements iz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ dz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // iz4
    public final void a(Canvas canvas) {
        xr1 xr1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                psa psaVar = chatActivityEnterView.b2;
                psaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = psaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                cw1 cw1Var = chatActivityEnterView.E3;
                xr1Var = cw1Var != null ? cw1Var.A0 : null;
                if (xr1Var != null && xr1Var.getWidth() > 0) {
                    canvas.translate(xr1Var.getX(), xr1Var.getY());
                    xr1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                psa psaVar2 = chatActivityEnterView2.b2;
                psaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = psaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                cw1 cw1Var2 = chatActivityEnterView2.E3;
                xr1Var = cw1Var2 != null ? cw1Var2.A0 : null;
                if (xr1Var != null && xr1Var.getWidth() > 0) {
                    canvas.translate(xr1Var.getX(), xr1Var.getY());
                    xr1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
