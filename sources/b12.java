// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class b12 implements v65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ b12(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // v65
    public final void b(Canvas canvas) {
        tt1 tt1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                j5b j5bVar = chatActivityEnterView.e2;
                j5bVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = j5bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                wx1 wx1Var = chatActivityEnterView.H3;
                tt1Var = wx1Var != null ? wx1Var.E0 : null;
                if (tt1Var != null && tt1Var.getWidth() > 0) {
                    canvas.translate(tt1Var.getX(), tt1Var.getY());
                    tt1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                j5b j5bVar2 = chatActivityEnterView2.e2;
                j5bVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = j5bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                wx1 wx1Var2 = chatActivityEnterView2.H3;
                tt1Var = wx1Var2 != null ? wx1Var2.E0 : null;
                if (tt1Var != null && tt1Var.getWidth() > 0) {
                    canvas.translate(tt1Var.getX(), tt1Var.getY());
                    tt1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
