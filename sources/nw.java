// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nw extends View {
    public final /* synthetic */ ow a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw(ow owVar, Activity activity) {
        super(activity);
        this.a = owVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        ow owVar = this.a;
        if (owVar.e == null) {
            return;
        }
        int b = owVar.c.b();
        int M = cm.M(4.0f) + le9.y(6.0f, b - 1, cm.M(7.0f) * b);
        float f = owVar.x + owVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = cm.M(4.0f);
            int M3 = cm.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - cm.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < owVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(cm.M(4.0f) + i + (cm.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (cm.M(1.0f) * max) + cm.M(2.0f), o.G1);
        }
        canvas.restore();
    }
}
