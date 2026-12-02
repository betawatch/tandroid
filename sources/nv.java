// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nv extends View {
    public final /* synthetic */ ov a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv(ov ovVar, Activity activity) {
        super(activity);
        this.a = ovVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        ov ovVar = this.a;
        if (ovVar.e == null) {
            return;
        }
        int b = ovVar.c.b();
        int M = gl.M(4.0f) + nm9.y(6.0f, b - 1, gl.M(7.0f) * b);
        float f = ovVar.x + ovVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = gl.M(4.0f);
            int M3 = gl.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - gl.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < ovVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(gl.M(4.0f) + i + (gl.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (gl.M(1.0f) * max) + gl.M(2.0f), o.D1);
        }
        canvas.restore();
    }
}
