// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class lv5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public gv5 a;
    public kv5 b;
    public jv5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract iv5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(gv5 gv5Var) {
        this.a = gv5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(jv5 jv5Var) {
        this.c = jv5Var;
        if (jv5Var != null) {
            boolean z = this.d;
            ts1 ts1Var = ((gw1) ((v35) jv5Var).b).a0;
            if (ts1Var != null) {
                ts1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(kv5 kv5Var) {
        this.b = kv5Var;
    }
}
