// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class t12 extends View implements xue {
    public final kka a;
    public final Paint b;
    public float c;
    public eoa d;
    public final ave e;

    public t12(Context context, ave aveVar) {
        super(context);
        kka kkaVar = new kka(new nw1((byte) 3), new nw1((byte) 4));
        kkaVar.c = 100.0f;
        this.a = kkaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = aveVar;
        paint.setColor(eve.u0(eve.xi, aveVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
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
        eoa eoaVar = new eoa(this, this.a);
        foa foaVar = new foa();
        foaVar.b(400.0f);
        foaVar.a(1.0f);
        eoaVar.m = foaVar;
        this.d = eoaVar;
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
        eoa eoaVar = this.d;
        if (eoaVar == null) {
            setLoadProgress(f);
            return;
        }
        eoaVar.m.i = f * 100.0f;
        eoaVar.h();
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.b.setColor(eve.u0(eve.xi, this.e));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
