// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ft5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public at5 a;
    public et5 b;
    public dt5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract ct5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(at5 at5Var) {
        this.a = at5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(dt5 dt5Var) {
        this.c = dt5Var;
        if (dt5Var != null) {
            boolean z = this.d;
            pr1 pr1Var = ((cv1) ((al6) dt5Var).b).a0;
            if (pr1Var != null) {
                pr1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(et5 et5Var) {
        this.b = et5Var;
    }
}
