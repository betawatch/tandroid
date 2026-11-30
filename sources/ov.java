// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ov extends View {
    public final /* synthetic */ pv a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov(pv pvVar, Activity activity) {
        super(activity);
        this.a = pvVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        pv pvVar = this.a;
        if (pvVar.e == null) {
            return;
        }
        int b = pvVar.c.b();
        int M = gl.M(4.0f) + ck9.y(6.0f, b - 1, gl.M(7.0f) * b);
        float f = pvVar.x + pvVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = gl.M(4.0f);
            int M3 = gl.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - gl.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < pvVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(gl.M(4.0f) + i + (gl.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (gl.M(1.0f) * max) + gl.M(2.0f), o.D1);
        }
        canvas.restore();
    }
}
