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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jxe extends View {
    public tre a;
    public tre b;
    public boolean c;
    public final un d;
    public final km9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final d8a r;
    public final /* synthetic */ oxe s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxe(oxe oxeVar, Context context) {
        super(context);
        this.s = oxeVar;
        this.d = new un(this, 0L, 350L, q33.h);
        km9 W = eve.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new d8a(oxeVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        pm.i(colorMatrix, 0.35f);
        pm.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        tre treVar = this.a;
        if (treVar != null) {
            return treVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new tre(spannableStringBuilder, 12.0f, null);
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
        this.a = new tre(charSequence, 14.0f, pm.o());
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        oxe oxeVar = this.s;
        ixe ixeVar = oxeVar.C0;
        d8a d8aVar = this.r;
        eve.H1(this, ixeVar, d8aVar);
        Paint paint = this.f;
        d8aVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (oxeVar.R1) {
            float f = oxeVar.s1;
            if (f > 0.0f) {
                int p = im2.p(-16777216, (int) (f * 255.0f * oxeVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        tre treVar = this.a;
        if (treVar != null) {
            treVar.p = getWidth() - pm.M(14.0f);
            treVar.c((getWidth() - this.a.j()) / 2.0f, ((pm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (pm.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + pm.M(11.0f));
            tre treVar2 = this.b;
            treVar2.p = getWidth() - pm.M(14.0f);
            treVar2.c((getWidth() - this.b.j()) / 2.0f, pm.M(11.0f) + (0.0f * pm.M(24.0f)) + (getHeight() / 2.0f), 1.0f, eve.q1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        km9 km9Var = this.e;
        km9Var.setBounds(0, 0, width, height2);
        km9Var.draw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        km9 km9Var = this.e;
        if (action == 0) {
            km9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            km9Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                km9Var.setState(StateSet.NOTHING);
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
