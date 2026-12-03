// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class j6c extends FrameLayout {
    public final af0 a;
    public final Paint b;
    public final RectF c;
    public final tm d;
    public i6c e;
    public String f;
    public dm h;
    public int n;
    public boolean r;
    public final /* synthetic */ l6c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6c(l6c l6cVar, Context context) {
        super(context);
        this.s = l6cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new tm(this, 0L, 260L, j63.h);
        setWillNotDraw(false);
        e5f.a(this);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        addView(af0Var, tye.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        i6c i6cVar = this.e;
        if (i6cVar != null) {
            long j = i6cVar.a;
            l6c l6cVar = this.s;
            if (j == 0 ? i6cVar.b.equals(l6cVar.W) : j == l6cVar.V) {
                z2 = true;
                this.r = z2;
                if (!z) {
                    this.d.e(true, z2 ? 1.0f : 0.0f);
                }
                invalidate();
            }
        }
        z2 = false;
        this.r = z2;
        if (!z) {
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        l6c l6cVar = this.s;
        TextPaint textPaint = l6cVar.l0;
        stb stbVar = l6cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int v0 = xtb.v0(xtb.tk, stbVar);
        RectF rectF = this.c;
        rectF.set(ol.M(3.0f), (getHeight() - ol.M(28.0f)) / 2.0f, getWidth() - ol.M(3.0f), (ol.M(28.0f) + getHeight()) / 2.0f);
        int f = lo2.f(e, xtb.v0(xtb.O5, stbVar), v0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), paint);
        int f2 = lo2.f(e, xtb.v0(xtb.G6, stbVar), xtb.v0(xtb.wk, stbVar));
        dm dmVar = this.h;
        if (dmVar != null && this.n != f2) {
            this.n = f2;
            dmVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, ol.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = ol.M(44.0f);
        } else {
            M = ol.M(15.0f) + ol.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
