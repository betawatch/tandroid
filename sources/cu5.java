// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class cu5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public xt5 a;
    public bu5 b;
    public au5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract zt5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(xt5 xt5Var) {
        this.a = xt5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(au5 au5Var) {
        this.c = au5Var;
        if (au5Var != null) {
            boolean z = this.d;
            as1 as1Var = ((ov1) ((xl6) au5Var).b).a0;
            if (as1Var != null) {
                as1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(bu5 bu5Var) {
        this.b = bu5Var;
    }
}
