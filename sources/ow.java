// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ow extends View {
    public final /* synthetic */ pw a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow(pw pwVar, Activity activity) {
        super(activity);
        this.a = pwVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        pw pwVar = this.a;
        if (pwVar.e == null) {
            return;
        }
        int b = pwVar.c.b();
        int L = hm.L(4.0f) + mk9.y(6.0f, b - 1, hm.L(7.0f) * b);
        float f = pwVar.x + pwVar.w;
        if (L < getMeasuredWidth()) {
            i = (getMeasuredWidth() - L) / 2.0f;
        } else {
            float L2 = hm.L(4.0f);
            int L3 = hm.L(13.0f);
            i = L2 - (Utilities.i(f - (((getMeasuredWidth() - hm.L(8.0f)) / 2) / L3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * L3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < pwVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(hm.L(4.0f) + i + (hm.L(13.0f) * i2), getMeasuredHeight() / 2.0f, (hm.L(1.0f) * max) + hm.L(2.0f), o.D1);
        }
        canvas.restore();
    }
}
