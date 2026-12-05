// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz1 implements qz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ cz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // qz4
    public final void a(Canvas canvas) {
        wr1 wr1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                bua buaVar = chatActivityEnterView.b2;
                buaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = buaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                bw1 bw1Var = chatActivityEnterView.E3;
                wr1Var = bw1Var != null ? bw1Var.A0 : null;
                if (wr1Var != null && wr1Var.getWidth() > 0) {
                    canvas.translate(wr1Var.getX(), wr1Var.getY());
                    wr1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                bua buaVar2 = chatActivityEnterView2.b2;
                buaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = buaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                bw1 bw1Var2 = chatActivityEnterView2.E3;
                wr1Var = bw1Var2 != null ? bw1Var2.A0 : null;
                if (wr1Var != null && wr1Var.getWidth() > 0) {
                    canvas.translate(wr1Var.getX(), wr1Var.getY());
                    wr1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
