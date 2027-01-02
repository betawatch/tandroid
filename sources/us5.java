// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class us5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public ps5 a;
    public ts5 b;
    public ss5 c;
    public boolean d;

    public final void a(boolean z) {
        pr1 pr1Var;
        if (this.d != z) {
            this.d = z;
            ss5 ss5Var = this.c;
            if (ss5Var == null || (pr1Var = ((sq1) ss5Var).a.e0) == null) {
                return;
            }
            pr1Var.setRoundVideoUiFrameClockActive(z);
        }
    }

    public abstract View getButtonsLayout();

    public abstract rs5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(ps5 ps5Var) {
        this.a = ps5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(ss5 ss5Var) {
        this.c = ss5Var;
        if (ss5Var != null) {
            boolean z = this.d;
            pr1 pr1Var = ((sq1) ss5Var).a.e0;
            if (pr1Var != null) {
                pr1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(ts5 ts5Var) {
        this.b = ts5Var;
    }
}
