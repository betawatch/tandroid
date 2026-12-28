// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz1 implements r25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ bz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // r25
    public final void b(Canvas canvas) {
        cs1 cs1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                zua zuaVar = chatActivityEnterView.e2;
                zuaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = zuaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                yv1 yv1Var = chatActivityEnterView.H3;
                cs1Var = yv1Var != null ? yv1Var.E0 : null;
                if (cs1Var != null && cs1Var.getWidth() > 0) {
                    canvas.translate(cs1Var.getX(), cs1Var.getY());
                    cs1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                zua zuaVar2 = chatActivityEnterView2.e2;
                zuaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = zuaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                yv1 yv1Var2 = chatActivityEnterView2.H3;
                cs1Var = yv1Var2 != null ? yv1Var2.E0 : null;
                if (cs1Var != null && cs1Var.getWidth() > 0) {
                    canvas.translate(cs1Var.getX(), cs1Var.getY());
                    cs1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
