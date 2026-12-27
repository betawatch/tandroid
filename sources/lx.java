// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lx extends View {
    public final /* synthetic */ mx a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx(mx mxVar, Activity activity) {
        super(activity);
        this.a = mxVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        mx mxVar = this.a;
        if (mxVar.e == null) {
            return;
        }
        int b = mxVar.c.b();
        int M = an.M(4.0f) + de9.x(6.0f, b - 1, an.M(7.0f) * b);
        float f = mxVar.x + mxVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = an.M(4.0f);
            int M3 = an.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - an.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < mxVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(an.M(4.0f) + i + (an.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (an.M(1.0f) * max) + an.M(2.0f), o.G1);
        }
        canvas.restore();
    }
}
