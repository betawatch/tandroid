// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class myb extends FrameLayout {
    public final ImageView a;
    public final xxa b;
    public final k0c c;
    public boolean d;

    public myb(Context context, k0c k0cVar) {
        super(context);
        this.c = k0cVar;
        xxa xxaVar = new xxa(context);
        this.b = xxaVar;
        r1c.W(xxaVar, p0c.d5, k0cVar);
        xxaVar.setTextSize(16);
        xxaVar.setGravity(19);
        addView(xxaVar, n6f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        r1c.s(imageView, p0c.w6, k0cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, n6f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = p0c.b5;
        int i2 = g0c.a;
        int v0 = p0c.v0(null, i, false);
        setBackground(g0c.d(v0, g0c.b(v0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            k0c k0cVar = this.c;
            Paint c = k0cVar != null ? k0cVar.c("paintDivider") : null;
            if (c == null) {
                c = p0c.h0;
            }
            canvas.drawLine(bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
