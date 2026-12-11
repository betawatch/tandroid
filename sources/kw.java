// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kw extends View {
    public final /* synthetic */ lw a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw(lw lwVar, Activity activity) {
        super(activity);
        this.a = lwVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        lw lwVar = this.a;
        if (lwVar.e == null) {
            return;
        }
        int b = lwVar.c.b();
        int M = am.M(4.0f) + gp9.y(6.0f, b - 1, am.M(7.0f) * b);
        float f = lwVar.x + lwVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = am.M(4.0f);
            int M3 = am.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - am.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < lwVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(am.M(4.0f) + i + (am.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (am.M(1.0f) * max) + am.M(2.0f), o.D1);
        }
        canvas.restore();
    }
}
