// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class upb extends FrameLayout {
    public final ImageView a;
    public final xpa b;
    public final trb c;
    public boolean d;

    public upb(Context context, trb trbVar) {
        super(context);
        this.c = trbVar;
        xpa xpaVar = new xpa(context);
        this.b = xpaVar;
        vsb.W(xpaVar, xrb.j5, trbVar);
        xpaVar.setTextSize(16);
        xpaVar.setGravity(19);
        addView(xpaVar, rwe.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        vsb.s(imageView, xrb.C6, trbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, rwe.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = xrb.h5;
        int i2 = prb.a;
        int w0 = xrb.w0(null, i, false);
        setBackground(prb.d(w0, prb.b(w0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            trb trbVar = this.c;
            Paint d = trbVar != null ? trbVar.d("paintDivider") : null;
            if (d == null) {
                d = xrb.j0;
            }
            canvas.drawLine(hl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
