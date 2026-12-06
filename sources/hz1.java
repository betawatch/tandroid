// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz1 implements wz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ hz1(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // wz4
    public final void a(Canvas canvas) {
        cs1 cs1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                kua kuaVar = chatActivityEnterView.b2;
                kuaVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = kuaVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                gw1 gw1Var = chatActivityEnterView.E3;
                cs1Var = gw1Var != null ? gw1Var.A0 : null;
                if (cs1Var != null && cs1Var.getWidth() > 0) {
                    canvas.translate(cs1Var.getX(), cs1Var.getY());
                    cs1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                kua kuaVar2 = chatActivityEnterView2.b2;
                kuaVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = kuaVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                gw1 gw1Var2 = chatActivityEnterView2.E3;
                cs1Var = gw1Var2 != null ? gw1Var2.A0 : null;
                if (cs1Var != null && cs1Var.getWidth() > 0) {
                    canvas.translate(cs1Var.getX(), cs1Var.getY());
                    cs1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
