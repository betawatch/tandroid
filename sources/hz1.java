// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz1 implements o15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ hz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // o15
    public final void b(Canvas canvas) {
        es1 es1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                nwa nwaVar = chatActivityEnterView.b2;
                nwaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = nwaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                gw1 gw1Var = chatActivityEnterView.E3;
                es1Var = gw1Var != null ? gw1Var.A0 : null;
                if (es1Var != null && es1Var.getWidth() > 0) {
                    canvas.translate(es1Var.getX(), es1Var.getY());
                    es1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                nwa nwaVar2 = chatActivityEnterView2.b2;
                nwaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = nwaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                gw1 gw1Var2 = chatActivityEnterView2.E3;
                es1Var = gw1Var2 != null ? gw1Var2.A0 : null;
                if (es1Var != null && es1Var.getWidth() > 0) {
                    canvas.translate(es1Var.getX(), es1Var.getY());
                    es1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
