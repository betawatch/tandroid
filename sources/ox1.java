// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox1 implements hy4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ ox1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // hy4
    public final void b(Canvas canvas) {
        cr1 cr1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                gla glaVar = chatActivityEnterView.e2;
                glaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = glaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                ku1 ku1Var = chatActivityEnterView.H3;
                cr1Var = ku1Var != null ? ku1Var.E0 : null;
                if (cr1Var != null && cr1Var.getWidth() > 0) {
                    canvas.translate(cr1Var.getX(), cr1Var.getY());
                    cr1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                gla glaVar2 = chatActivityEnterView2.e2;
                glaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = glaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                ku1 ku1Var2 = chatActivityEnterView2.H3;
                cr1Var = ku1Var2 != null ? ku1Var2.E0 : null;
                if (cr1Var != null && cr1Var.getWidth() > 0) {
                    canvas.translate(cr1Var.getX(), cr1Var.getY());
                    cr1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
