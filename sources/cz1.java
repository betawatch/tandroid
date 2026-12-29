// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz1 implements s25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ cz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // s25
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
                uwa uwaVar = chatActivityEnterView.e2;
                uwaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = uwaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                yv1 yv1Var = chatActivityEnterView.H3;
                es1Var = yv1Var != null ? yv1Var.E0 : null;
                if (es1Var != null && es1Var.getWidth() > 0) {
                    canvas.translate(es1Var.getX(), es1Var.getY());
                    es1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                uwa uwaVar2 = chatActivityEnterView2.e2;
                uwaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = uwaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                yv1 yv1Var2 = chatActivityEnterView2.H3;
                es1Var = yv1Var2 != null ? yv1Var2.E0 : null;
                if (es1Var != null && es1Var.getWidth() > 0) {
                    canvas.translate(es1Var.getX(), es1Var.getY());
                    es1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
