// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy1 implements vw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ dy1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // vw4
    public final void b(Canvas canvas) {
        yq1 yq1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                jpa jpaVar = chatActivityEnterView.b2;
                jpaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = jpaVar.getBackgroundImage();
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
                jpa jpaVar2 = chatActivityEnterView2.b2;
                jpaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = jpaVar2.getBackgroundImage();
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
