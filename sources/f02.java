// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f02 implements r55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ f02(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // r55
    public final void b(Canvas canvas) {
        xs1 xs1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                l4b l4bVar = chatActivityEnterView.e2;
                l4bVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = l4bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                zw1 zw1Var = chatActivityEnterView.H3;
                xs1Var = zw1Var != null ? zw1Var.D0 : null;
                if (xs1Var != null && xs1Var.getWidth() > 0) {
                    canvas.translate(xs1Var.getX(), xs1Var.getY());
                    xs1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                l4b l4bVar2 = chatActivityEnterView2.e2;
                l4bVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = l4bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                zw1 zw1Var2 = chatActivityEnterView2.H3;
                xs1Var = zw1Var2 != null ? zw1Var2.D0 : null;
                if (xs1Var != null && xs1Var.getWidth() > 0) {
                    canvas.translate(xs1Var.getX(), xs1Var.getY());
                    xs1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
