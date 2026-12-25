// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f02 extends k2d {
    public long n0;
    public final /* synthetic */ ChatActivityEnterView o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.o0 = chatActivityEnterView;
    }

    @Override // k2d, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.o0;
        boolean p3 = chatActivityEnterView.p3();
        this.a0 = p3;
        if (p3) {
            this.b0 = chatActivityEnterView.G2;
            if (getVideoLength() > 1000) {
                setMinProgressDiff(1000.0f / getVideoLength());
            }
        }
        if (!this.a0) {
            this.n0 = 0L;
            super.onDraw(canvas);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.n0 == 0 || getAlpha() <= 0.0f) {
            this.n0 = uptimeMillis;
        }
        float interpolation = k93.g.getInterpolation(Utilities.i((uptimeMillis - this.n0) / 180.0f, 1.0f, 0.0f));
        if (interpolation < 1.0f) {
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (interpolation * 255.0f));
        } else {
            canvas2 = canvas;
            i = -1;
        }
        super.onDraw(canvas2);
        chatActivityEnterView.B0(canvas2, this);
        if (i >= 0) {
            canvas2.restoreToCount(i);
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            this.n0 = 0L;
        }
    }
}
