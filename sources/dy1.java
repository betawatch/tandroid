// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy1 implements qx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ dy1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // qx4
    public final void a(Canvas canvas) {
        yq1 yq1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                rqa rqaVar = chatActivityEnterView.b2;
                rqaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = rqaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                cv1 cv1Var = chatActivityEnterView.E3;
                yq1Var = cv1Var != null ? cv1Var.A0 : null;
                if (yq1Var != null && yq1Var.getWidth() > 0) {
                    canvas.translate(yq1Var.getX(), yq1Var.getY());
                    yq1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                rqa rqaVar2 = chatActivityEnterView2.b2;
                rqaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = rqaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                cv1 cv1Var2 = chatActivityEnterView2.E3;
                yq1Var = cv1Var2 != null ? cv1Var2.A0 : null;
                if (yq1Var != null && yq1Var.getWidth() > 0) {
                    canvas.translate(yq1Var.getX(), yq1Var.getY());
                    yq1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
