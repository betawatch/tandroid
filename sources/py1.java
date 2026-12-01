// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py1 implements ny4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ py1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // ny4
    public final void b(Canvas canvas) {
        jr1 jr1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                vra vraVar = chatActivityEnterView.b2;
                vraVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = vraVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                ov1 ov1Var = chatActivityEnterView.E3;
                jr1Var = ov1Var != null ? ov1Var.A0 : null;
                if (jr1Var != null && jr1Var.getWidth() > 0) {
                    canvas.translate(jr1Var.getX(), jr1Var.getY());
                    jr1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                vra vraVar2 = chatActivityEnterView2.b2;
                vraVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = vraVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                ov1 ov1Var2 = chatActivityEnterView2.E3;
                jr1Var = ov1Var2 != null ? ov1Var2.A0 : null;
                if (jr1Var != null && jr1Var.getWidth() > 0) {
                    canvas.translate(jr1Var.getX(), jr1Var.getY());
                    jr1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
