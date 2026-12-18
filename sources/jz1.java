// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jz1 extends l1d {
    public long n0;
    public final /* synthetic */ ChatActivityEnterView o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.o0 = chatActivityEnterView;
    }

    @Override // l1d, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.o0;
        boolean i3 = chatActivityEnterView.i3();
        this.a0 = i3;
        if (i3) {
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
        float interpolation = i83.g.getInterpolation(Utilities.i((uptimeMillis - this.n0) / 180.0f, 1.0f, 0.0f));
        if (interpolation < 1.0f) {
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (interpolation * 255.0f));
        } else {
            canvas2 = canvas;
            i = -1;
        }
        super.onDraw(canvas2);
        chatActivityEnterView.A0(canvas2, this);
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
