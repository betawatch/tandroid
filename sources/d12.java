// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d12 implements y65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ d12(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // y65
    public final void b(Canvas canvas) {
        vt1 vt1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                i6b i6bVar = chatActivityEnterView.e2;
                i6bVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = i6bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                yx1 yx1Var = chatActivityEnterView.H3;
                vt1Var = yx1Var != null ? yx1Var.E0 : null;
                if (vt1Var != null && vt1Var.getWidth() > 0) {
                    canvas.translate(vt1Var.getX(), vt1Var.getY());
                    vt1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                i6b i6bVar2 = chatActivityEnterView2.e2;
                i6bVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = i6bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                yx1 yx1Var2 = chatActivityEnterView2.H3;
                vt1Var = yx1Var2 != null ? yx1Var2.E0 : null;
                if (vt1Var != null && vt1Var.getWidth() > 0) {
                    canvas.translate(vt1Var.getX(), vt1Var.getY());
                    vt1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
