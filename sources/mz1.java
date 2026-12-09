// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz1 implements v05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ mz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // v05
    public final void b(Canvas canvas) {
        hs1 hs1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                hva hvaVar = chatActivityEnterView.b2;
                hvaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = hvaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                kw1 kw1Var = chatActivityEnterView.E3;
                hs1Var = kw1Var != null ? kw1Var.A0 : null;
                if (hs1Var != null && hs1Var.getWidth() > 0) {
                    canvas.translate(hs1Var.getX(), hs1Var.getY());
                    hs1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                hva hvaVar2 = chatActivityEnterView2.b2;
                hvaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = hvaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                kw1 kw1Var2 = chatActivityEnterView2.E3;
                hs1Var = kw1Var2 != null ? kw1Var2.A0 : null;
                if (hs1Var != null && hs1Var.getWidth() > 0) {
                    canvas.translate(hs1Var.getX(), hs1Var.getY());
                    hs1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
