// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gw extends View {
    public final /* synthetic */ hw a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw(hw hwVar, Activity activity) {
        super(activity);
        this.a = hwVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        hw hwVar = this.a;
        if (hwVar.e == null) {
            return;
        }
        int b = hwVar.c.b();
        int M = ul.M(4.0f) + to9.y(6.0f, b - 1, ul.M(7.0f) * b);
        float f = hwVar.x + hwVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = ul.M(4.0f);
            int M3 = ul.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - ul.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < hwVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(ul.M(4.0f) + i + (ul.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (ul.M(1.0f) * max) + ul.M(2.0f), o.D1);
        }
        canvas.restore();
    }
}
