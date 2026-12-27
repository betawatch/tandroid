// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class o36 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public j36 a;
    public n36 b;
    public m36 c;
    public boolean d;

    public final void a(boolean z) {
        du1 du1Var;
        if (this.d != z) {
            this.d = z;
            m36 m36Var = this.c;
            if (m36Var == null || (du1Var = ((qx1) ((vv6) m36Var).a).e0) == null) {
                return;
            }
            du1Var.setRoundVideoUiFrameClockActive(z);
        }
    }

    public abstract View getButtonsLayout();

    public abstract l36 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(j36 j36Var) {
        this.a = j36Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(m36 m36Var) {
        this.c = m36Var;
        if (m36Var != null) {
            boolean z = this.d;
            du1 du1Var = ((qx1) ((vv6) m36Var).a).e0;
            if (du1Var != null) {
                du1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(n36 n36Var) {
        this.b = n36Var;
    }
}
