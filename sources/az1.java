// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class az1 implements x15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ az1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // x15
    public final void b(Canvas canvas) {
        yr1 yr1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                oya oyaVar = chatActivityEnterView.b2;
                oyaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = oyaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                zv1 zv1Var = chatActivityEnterView.E3;
                yr1Var = zv1Var != null ? zv1Var.B0 : null;
                if (yr1Var != null && yr1Var.getWidth() > 0) {
                    canvas.translate(yr1Var.getX(), yr1Var.getY());
                    yr1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                oya oyaVar2 = chatActivityEnterView2.b2;
                oyaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = oyaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                zv1 zv1Var2 = chatActivityEnterView2.E3;
                yr1Var = zv1Var2 != null ? zv1Var2.B0 : null;
                if (yr1Var != null && yr1Var.getWidth() > 0) {
                    canvas.translate(yr1Var.getX(), yr1Var.getY());
                    yr1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
