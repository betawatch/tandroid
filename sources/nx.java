// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nx extends View {
    public final /* synthetic */ ox a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx(ox oxVar, Activity activity) {
        super(activity);
        this.a = oxVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        ox oxVar = this.a;
        if (oxVar.e == null) {
            return;
        }
        int b = oxVar.c.b();
        int M = cn.M(4.0f) + dg9.y(6.0f, b - 1, cn.M(7.0f) * b);
        float f = oxVar.x + oxVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = cn.M(4.0f);
            int M3 = cn.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - cn.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < oxVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(cn.M(4.0f) + i + (cn.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (cn.M(1.0f) * max) + cn.M(2.0f), o.G1);
        }
        canvas.restore();
    }
}
