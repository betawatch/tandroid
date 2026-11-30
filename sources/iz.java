// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class iz extends py4 {
    public final /* synthetic */ lz A0;
    public final RectF x0;
    public final RectF y0;
    Path z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz(lz lzVar, Context context, int i, kqb kqbVar) {
        super(i, kqbVar, context);
        this.A0 = lzVar;
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lz lzVar = this.A0;
        gz gzVar = lzVar.V1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = gzVar.b;
            fz fzVar = lzVar.T1;
            RectF rectF = this.x0;
            if (!plc.c(frameLayout2, fzVar, rectF)) {
                return true;
            }
            RectF rectF2 = this.y0;
            if (!plc.c(frameLayout, this, rectF2)) {
                return true;
            }
            float centerX = rectF2.centerX() - gl.M(40.0f);
            float centerY = rectF2.centerY() - gl.M(40.0f);
            if (!rectF.isEmpty()) {
                canvas.save();
                canvas.clipPath(this.z0);
                canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                ck9.n(gzVar.getHeight(), 2.0f, rectF2.centerY(), rectF2.centerX() - (gzVar.getWidth() / 2.0f), canvas);
                gzVar.b(gzVar.getWidth() / 2.0f, gl.M(104.0f), gzVar.getWidth(), gzVar.getHeight(), canvas);
                gzVar.c(gzVar.getWidth() / 2.0f, gl.M(104.0f), gzVar.getWidth(), gzVar.getHeight(), canvas);
                canvas.restore();
                canvas.save();
                canvas.translate(centerX, centerY);
                canvas.scale(gl.M(80.0f) / rectF.width(), gl.M(80.0f) / rectF.height());
                gzVar.b.draw(canvas);
                canvas.restore();
            }
        }
        return drawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.z0.rewind();
        RectF rectF = this.x0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(gl.M(3.33f), gl.M(4.0f));
        this.z0.addRoundRect(rectF, gl.M(11.0f), gl.M(11.0f), Path.Direction.CW);
    }
}
