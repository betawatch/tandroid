// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uvb extends FrameLayout {
    public final ImageView a;
    public final sva b;
    public final rxb c;
    public boolean d;

    public uvb(Context context, rxb rxbVar) {
        super(context);
        this.c = rxbVar;
        sva svaVar = new sva(context);
        this.b = svaVar;
        xyb.W(svaVar, vxb.d5, rxbVar);
        svaVar.setTextSize(16);
        svaVar.setGravity(19);
        addView(svaVar, x2f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        xyb.s(imageView, vxb.w6, rxbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, x2f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = vxb.b5;
        int i2 = nxb.a;
        int v0 = vxb.v0(null, i, false);
        setBackground(nxb.d(v0, nxb.b(v0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            rxb rxbVar = this.c;
            Paint c = rxbVar != null ? rxbVar.c("paintDivider") : null;
            if (c == null) {
                c = vxb.h0;
            }
            canvas.drawLine(bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
