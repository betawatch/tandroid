// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dod extends FrameLayout {
    public final ImageView a;
    public final j4b b;
    public final bqd c;
    public boolean d;

    public dod(Context context, bqd bqdVar) {
        super(context);
        this.c = bqdVar;
        j4b j4bVar = new j4b(context);
        this.b = j4bVar;
        hrd.W(j4bVar, fqd.d5, bqdVar);
        j4bVar.setTextSize(16);
        j4bVar.setGravity(19);
        addView(j4bVar, hyg.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        hrd.s(imageView, fqd.w6, bqdVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, hyg.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = fqd.b5;
        int i2 = xpd.a;
        int v0 = fqd.v0(null, i, false);
        setBackground(xpd.d(v0, xpd.b(v0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            bqd bqdVar = this.c;
            Paint c = bqdVar != null ? bqdVar.c("paintDivider") : null;
            if (c == null) {
                c = fqd.h0;
            }
            canvas.drawLine(an.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
