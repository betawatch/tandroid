// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class crb extends FrameLayout {
    public final ImageView a;
    public final era b;
    public final atb c;
    public boolean d;

    public crb(Context context, atb atbVar) {
        super(context);
        this.c = atbVar;
        era eraVar = new era(context);
        this.b = eraVar;
        cub.W(eraVar, etb.j5, atbVar);
        eraVar.setTextSize(16);
        eraVar.setGravity(19);
        addView(eraVar, vxe.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        cub.s(imageView, etb.C6, atbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, vxe.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = etb.h5;
        int i2 = wsb.a;
        int w0 = etb.w0(null, i, false);
        setBackground(wsb.d(w0, wsb.b(w0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            atb atbVar = this.c;
            Paint e = atbVar != null ? atbVar.e("paintDivider") : null;
            if (e == null) {
                e = etb.j0;
            }
            canvas.drawLine(gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
