// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        int M = hl.M(4.0f) + jl9.y(6.0f, b - 1, hl.M(7.0f) * b);
        float f = pvVar.x + pvVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = hl.M(4.0f);
            int M3 = hl.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - hl.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < pvVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(hl.M(4.0f) + i + (hl.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (hl.M(1.0f) * max) + hl.M(2.0f), o.D1);
        }
        canvas.restore();
    }
}
