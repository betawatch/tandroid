// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class pw5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public kw5 a;
    public ow5 b;
    public nw5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract mw5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(kw5 kw5Var) {
        this.a = kw5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(nw5 nw5Var) {
        this.c = nw5Var;
        if (nw5Var != null) {
            boolean z = this.d;
            ys1 ys1Var = ((kw1) ((a55) nw5Var).b).a0;
            if (ys1Var != null) {
                ys1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(ow5 ow5Var) {
        this.b = ow5Var;
    }
}
