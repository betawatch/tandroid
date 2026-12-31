// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class by1 implements c05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ by1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // c05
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
                cqa cqaVar = chatActivityEnterView.e2;
                cqaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = cqaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                wu1 wu1Var = chatActivityEnterView.H3;
                jr1Var = wu1Var != null ? wu1Var.E0 : null;
                if (jr1Var != null && jr1Var.getWidth() > 0) {
                    canvas.translate(jr1Var.getX(), jr1Var.getY());
                    jr1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                cqa cqaVar2 = chatActivityEnterView2.e2;
                cqaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = cqaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                wu1 wu1Var2 = chatActivityEnterView2.H3;
                jr1Var = wu1Var2 != null ? wu1Var2.E0 : null;
                if (jr1Var != null && jr1Var.getWidth() > 0) {
                    canvas.translate(jr1Var.getX(), jr1Var.getY());
                    jr1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
