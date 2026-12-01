// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class du5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public yt5 a;
    public cu5 b;
    public bu5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract au5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(yt5 yt5Var) {
        this.a = yt5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(bu5 bu5Var) {
        this.c = bu5Var;
        if (bu5Var != null) {
            boolean z = this.d;
            as1 as1Var = ((ov1) ((yl6) bu5Var).b).a0;
            if (as1Var != null) {
                as1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(cu5 cu5Var) {
        this.b = cu5Var;
    }
}
