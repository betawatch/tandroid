// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ewb extends View {
    public nqb a;
    public nqb b;
    public boolean c;
    public final tm d;
    public final eg0 e;
    public final ColorMatrixColorFilter f;
    public final Paint h;
    public final Paint n;
    public final /* synthetic */ nwb r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ewb(nwb nwbVar, Context context) {
        super(context);
        this.r = nwbVar;
        this.d = new tm(this, 0L, 350L, j63.h);
        eg0 Y = xtb.Y(285212671, 8, 8);
        this.e = Y;
        this.h = new Paint(1);
        this.n = new Paint(1);
        Y.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        ol.i(colorMatrix, 0.35f);
        ol.m2(colorMatrix, 0.9f);
        this.f = new ColorMatrixColorFilter(colorMatrix);
    }

    public final CharSequence a() {
        nqb nqbVar = this.a;
        if (nqbVar != null) {
            return nqbVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new nqb(spannableStringBuilder, 12.0f, null);
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (!z) {
            this.d.f(z2, true);
        }
        invalidate();
    }

    public final void c(CharSequence charSequence) {
        this.a = new nqb(charSequence, 14.0f, ol.o());
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        nwb nwbVar = this.r;
        dwb dwbVar = nwbVar.z0;
        ovb ovbVar = nwbVar.a;
        xtb.s(this, dwbVar, ovbVar);
        Paint e = ovbVar.e("paintChatActionBackground");
        ColorFilter colorFilter = e.getColorFilter();
        e.setColorFilter(this.f);
        canvas.drawRoundRect(rectF, height, height, e);
        e.setColorFilter(colorFilter);
        if (nwbVar.O1) {
            float f = nwbVar.p1;
            if (f > 0.0f) {
                int o = lo2.o(-16777216, (int) (f * 255.0f * nwbVar.q1));
                Paint paint = this.n;
                paint.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint);
            }
        }
        Paint paint2 = this.h;
        paint2.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint2);
        float d = this.d.d(this.c);
        nqb nqbVar = this.a;
        if (nqbVar != null) {
            nqbVar.p = getWidth() - ol.M(14.0f);
            nqbVar.c((getWidth() - this.a.j()) / 2.0f, ((ol.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (ol.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + ol.M(11.0f));
            nqb nqbVar2 = this.b;
            nqbVar2.p = getWidth() - ol.M(14.0f);
            nqbVar2.c((getWidth() - this.b.j()) / 2.0f, ol.M(11.0f) + (0.0f * ol.M(24.0f)) + (getHeight() / 2.0f), 1.0f, xtb.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        eg0 eg0Var = this.e;
        eg0Var.setBounds(0, 0, width, height2);
        eg0Var.draw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        eg0 eg0Var = this.e;
        if (action == 0) {
            eg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            eg0Var.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                eg0Var.setState(StateSet.NOTHING);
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
