// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bw extends View {
    public final /* synthetic */ cw a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw(cw cwVar, Activity activity) {
        super(activity);
        this.a = cwVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        cw cwVar = this.a;
        if (cwVar.e == null) {
            return;
        }
        int b = cwVar.c.b();
        int M = pl.M(4.0f) + io9.y(6.0f, b - 1, pl.M(7.0f) * b);
        float f = cwVar.x + cwVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = pl.M(4.0f);
            int M3 = pl.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - pl.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < cwVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(pl.M(4.0f) + i + (pl.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (pl.M(1.0f) * max) + pl.M(2.0f), o.D1);
        }
        canvas.restore();
    }
}
