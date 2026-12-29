// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class k32 extends View implements rle {
    public final yva a;
    public final Paint b;
    public float c;
    public sza d;
    public final ule e;

    public k32(Context context, ule uleVar) {
        super(context);
        yva yvaVar = new yva(new ay1((byte) 3), new ay1((byte) 4));
        yvaVar.c = 100.0f;
        this.a = yvaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = uleVar;
        paint.setColor(yle.u0(yle.xi, uleVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.c > 0.0f) {
            float height = getHeight();
            Paint paint = this.b;
            float strokeWidth = height - (paint.getStrokeWidth() / 2.0f);
            canvas.drawLine(0.0f, strokeWidth, getWidth() * this.c, strokeWidth, paint);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sza szaVar = new sza(this, this.a);
        tza tzaVar = new tza();
        tzaVar.b(400.0f);
        tzaVar.a(1.0f);
        szaVar.m = tzaVar;
        this.d = szaVar;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.d();
        this.d = null;
    }

    public void setLoadProgress(float f) {
        this.c = f;
        invalidate();
    }

    public void setLoadProgressAnimated(float f) {
        sza szaVar = this.d;
        if (szaVar == null) {
            setLoadProgress(f);
            return;
        }
        szaVar.m.i = f * 100.0f;
        szaVar.h();
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.b.setColor(yle.u0(yle.xi, this.e));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
