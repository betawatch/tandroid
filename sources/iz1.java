// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz1 implements v05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ iz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // v05
    public final void b(Canvas canvas) {
        fs1 fs1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                bva bvaVar = chatActivityEnterView.b2;
                bvaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = bvaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                hw1 hw1Var = chatActivityEnterView.E3;
                fs1Var = hw1Var != null ? hw1Var.A0 : null;
                if (fs1Var != null && fs1Var.getWidth() > 0) {
                    canvas.translate(fs1Var.getX(), fs1Var.getY());
                    fs1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                bva bvaVar2 = chatActivityEnterView2.b2;
                bvaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = bvaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                hw1 hw1Var2 = chatActivityEnterView2.E3;
                fs1Var = hw1Var2 != null ? hw1Var2.A0 : null;
                if (fs1Var != null && fs1Var.getWidth() > 0) {
                    canvas.translate(fs1Var.getX(), fs1Var.getY());
                    fs1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
