// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class q36 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public l36 a;
    public p36 b;
    public o36 c;
    public boolean d;

    public final void a(boolean z) {
        eu1 eu1Var;
        if (this.d != z) {
            this.d = z;
            o36 o36Var = this.c;
            if (o36Var == null || (eu1Var = ((rx1) ((xv6) o36Var).a).e0) == null) {
                return;
            }
            eu1Var.setRoundVideoUiFrameClockActive(z);
        }
    }

    public abstract View getButtonsLayout();

    public abstract n36 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(l36 l36Var) {
        this.a = l36Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(o36 o36Var) {
        this.c = o36Var;
        if (o36Var != null) {
            boolean z = this.d;
            eu1 eu1Var = ((rx1) ((xv6) o36Var).a).e0;
            if (eu1Var != null) {
                eu1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(p36 p36Var) {
        this.b = p36Var;
    }
}
