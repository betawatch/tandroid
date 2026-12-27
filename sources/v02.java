// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v02 implements r65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ v02(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // r65
    public final void b(Canvas canvas) {
        ot1 ot1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                c5b c5bVar = chatActivityEnterView.e2;
                c5bVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = c5bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                qx1 qx1Var = chatActivityEnterView.H3;
                ot1Var = qx1Var != null ? qx1Var.E0 : null;
                if (ot1Var != null && ot1Var.getWidth() > 0) {
                    canvas.translate(ot1Var.getX(), ot1Var.getY());
                    ot1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                c5b c5bVar2 = chatActivityEnterView2.e2;
                c5bVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = c5bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                qx1 qx1Var2 = chatActivityEnterView2.H3;
                ot1Var = qx1Var2 != null ? qx1Var2.E0 : null;
                if (ot1Var != null && ot1Var.getWidth() > 0) {
                    canvas.translate(ot1Var.getX(), ot1Var.getY());
                    ot1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
