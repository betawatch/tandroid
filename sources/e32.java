// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class e32 extends View implements tqb {
    public final voa a;
    public final Paint b;
    public float c;
    public qsa d;
    public final wqb e;

    public e32(Context context, wqb wqbVar) {
        super(context);
        voa voaVar = new voa(new d32((byte) 0), new d32((byte) 1));
        voaVar.c = 100.0f;
        this.a = voaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = wqbVar;
        paint.setColor(brb.v0(brb.Fi, wqbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(2.0f));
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
        qsa qsaVar = new qsa(this, this.a);
        rsa rsaVar = new rsa();
        rsaVar.b(400.0f);
        rsaVar.a(1.0f);
        qsaVar.m = rsaVar;
        this.d = qsaVar;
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
        qsa qsaVar = this.d;
        if (qsaVar == null) {
            setLoadProgress(f);
            return;
        }
        qsaVar.m.i = f * 100.0f;
        qsaVar.h();
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.b.setColor(brb.v0(brb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
