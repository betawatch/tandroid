// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mpd extends FrameLayout {
    public final ImageView a;
    public final i5b b;
    public final krd c;
    public boolean d;

    public mpd(Context context, krd krdVar) {
        super(context);
        this.c = krdVar;
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        qsd.W(i5bVar, ord.d5, krdVar);
        i5bVar.setTextSize(16);
        i5bVar.setGravity(19);
        addView(i5bVar, tzg.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        qsd.s(imageView, ord.w6, krdVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, tzg.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = ord.b5;
        int i2 = grd.a;
        int v0 = ord.v0(null, i, false);
        setBackground(grd.d(v0, grd.b(v0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            krd krdVar = this.c;
            Paint c = krdVar != null ? krdVar.c("paintDivider") : null;
            if (c == null) {
                c = ord.h0;
            }
            canvas.drawLine(an.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
