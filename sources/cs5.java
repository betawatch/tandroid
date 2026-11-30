// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class cs5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public xr5 a;
    public bs5 b;
    public as5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract zr5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(xr5 xr5Var) {
        this.a = xr5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(as5 as5Var) {
        this.c = as5Var;
        if (as5Var != null) {
            boolean z = this.d;
            pr1 pr1Var = ((cv1) ((wj6) as5Var).b).a0;
            if (pr1Var != null) {
                pr1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(bs5 bs5Var) {
        this.b = bs5Var;
    }
}
