// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class urb extends FrameLayout {
    public final ImageView a;
    public final tra b;
    public final rtb c;
    public boolean d;

    public urb(Context context, rtb rtbVar) {
        super(context);
        this.c = rtbVar;
        tra traVar = new tra(context);
        this.b = traVar;
        uub.W(traVar, wtb.j5, rtbVar);
        traVar.setTextSize(16);
        traVar.setGravity(19);
        addView(traVar, sye.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        uub.s(imageView, wtb.C6, rtbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, sye.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = wtb.h5;
        int i2 = ntb.a;
        int w0 = wtb.w0(null, i, false);
        setBackground(ntb.d(w0, ntb.b(w0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            rtb rtbVar = this.c;
            Paint e = rtbVar != null ? rtbVar.e("paintDivider") : null;
            if (e == null) {
                e = wtb.j0;
            }
            canvas.drawLine(ol.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
