// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rsd extends View {
    public vmd a;
    public vmd b;
    public boolean c;
    public final go d;
    public final f3a e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final hqa r;
    public final /* synthetic */ atd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsd(atd atdVar, Context context) {
        super(context);
        this.s = atdVar;
        this.d = new go(this, 0L, 350L, c93.h);
        f3a W = fqd.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new hqa(atdVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        an.i(colorMatrix, 0.35f);
        an.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        vmd vmdVar = this.a;
        if (vmdVar != null) {
            return vmdVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new vmd(spannableStringBuilder, 12.0f, null);
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (!z) {
            this.d.g(z2, true);
        }
        invalidate();
    }

    public final void c(CharSequence charSequence) {
        this.a = new vmd(charSequence, 14.0f, an.o());
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        atd atdVar = this.s;
        qsd qsdVar = atdVar.C0;
        hqa hqaVar = this.r;
        fqd.H1(this, qsdVar, hqaVar);
        Paint paint = this.f;
        hqaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (atdVar.R1) {
            float f = atdVar.s1;
            if (f > 0.0f) {
                int p = fr2.p(-16777216, (int) (f * 255.0f * atdVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        vmd vmdVar = this.a;
        if (vmdVar != null) {
            vmdVar.p = getWidth() - an.M(14.0f);
            vmdVar.c((getWidth() - this.a.j()) / 2.0f, ((an.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (an.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + an.M(11.0f));
            vmd vmdVar2 = this.b;
            vmdVar2.p = getWidth() - an.M(14.0f);
            vmdVar2.c((getWidth() - this.b.j()) / 2.0f, an.M(11.0f) + (0.0f * an.M(24.0f)) + (getHeight() / 2.0f), 1.0f, fqd.q1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        f3a f3aVar = this.e;
        f3aVar.setBounds(0, 0, width, height2);
        f3aVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        f3a f3aVar = this.e;
        if (action == 0) {
            f3aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            f3aVar.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                f3aVar.setState(StateSet.NOTHING);
            }
            z = false;
        }
        return super.onTouchEvent(motionEvent) || z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }
}
