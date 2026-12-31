// default package

import android.content.Context;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lwa extends View {
    public final TextPaint a;
    public final q96 b;
    public final Paint c;
    public final Paint d;
    public StaticLayout e;
    public boolean f;
    public int h;
    public int n;
    public BitmapShader r;
    public Matrix s;
    public Matrix w;
    public CharSequence x;

    public lwa(Context context) {
        super(context);
        this.h = pm.M(6.0f);
        this.n = pm.M(2.0f);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(pm.M(13.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setPathEffect(new CornerPathEffect(pm.M(9.66f)));
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setPathEffect(new CornerPathEffect(pm.M(9.66f)));
        this.b = new q96(true);
    }

    public final void a(int i, etc etcVar) {
        if (etcVar == null || etcVar.from_id == null || !(etcVar.gift instanceof nxc)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        long e = zhf.h(i).e();
        long n = nth.n(etcVar.from_id);
        long n2 = nth.n(etcVar.gift.owner_id);
        if (e == n) {
            set(pm.X2(rf6.a0(null, null, etcVar.gift.crafted ? 2131749297 : 2131749298, rf6.r(etcVar.date, false))));
        } else if (e == n2) {
            set(pm.X2(rf6.a0(null, null, 2131749264, nth.r(i, n), rf6.r(etcVar.date, false))));
        } else {
            set(pm.X2(rf6.a0(null, null, 2131749263, nth.r(i, n), nth.r(i, n2), rf6.r(etcVar.date, false))));
        }
    }

    public final void b(int i, CharSequence charSequence) {
        if (i <= 0) {
            this.x = charSequence;
            return;
        }
        this.e = new StaticLayout(charSequence, this.a, i - pm.M(18.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        q96 q96Var = this.b;
        q96Var.rewind();
        int i2 = this.h;
        int i3 = this.n;
        q96Var.e = i2;
        q96Var.f = i3;
        if (this.f) {
            q96Var.e(null, 0, 0.0f, 0.0f);
            float width = this.e.getWidth();
            float f = Float.MIN_VALUE;
            float f2 = 0.0f;
            for (int i4 = 0; i4 < this.e.getLineCount(); i4++) {
                width = Math.min(width, this.e.getLineLeft(i4));
                f = Math.min(f, this.e.getLineTop(i4));
                f2 = Math.max(f2, this.e.getLineRight(i4));
                this.e.getLineBottom(i4);
            }
            this.b.addRect(width, f, f2, this.e.getHeight(), Path.Direction.CW);
        } else {
            q96Var.e(this.e, 0, 0.0f, 0.0f);
            StaticLayout staticLayout = this.e;
            staticLayout.getSelectionPath(0, staticLayout.getText().length(), q96Var);
            q96Var.a();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Matrix matrix;
        super.onDraw(canvas);
        if (this.e != null) {
            canvas.save();
            canvas.translate((getWidth() - this.e.getWidth()) / 2.0f, pm.M(16.0f));
            Matrix matrix2 = this.s;
            if (matrix2 != null) {
                matrix2.reset();
                this.w.reset();
                View view = this;
                while (true) {
                    matrix = this.w;
                    if (view == null) {
                        break;
                    }
                    matrix.postConcat(view.getMatrix());
                    view = view.getParent() instanceof View ? (View) view.getParent() : null;
                }
                matrix.invert(this.s);
                this.s.preTranslate((-this.h) / 2, -pm.M(16.0f));
                this.s.preScale(12.0f, 12.0f);
                this.r.setLocalMatrix(this.s);
            }
            Paint paint = this.c;
            q96 q96Var = this.b;
            canvas.drawPath(q96Var, paint);
            int q1 = ave.q1(0.35f, -16777216);
            Paint paint2 = this.d;
            paint2.setColor(q1);
            canvas.drawPath(q96Var, paint2);
            this.e.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        CharSequence charSequence = this.x;
        if (charSequence != null) {
            b(size, charSequence);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        StaticLayout staticLayout = this.e;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(staticLayout == null ? 0 : staticLayout.getHeight() + pm.M(32.0f), TLObject.FLAG_30));
        setPivotX(getMeasuredWidth() / 2.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(z77 z77Var) {
        fac facVar;
        if (z77Var == null || (facVar = z77Var.k) == null || facVar.action == null) {
            setVisibility(8);
            return;
        }
        int i = z77Var.K1;
        long e = zhf.h(i).e();
        gac gacVar = z77Var.k.action;
        if (gacVar instanceof hdc) {
            setVisibility(8);
            return;
        }
        if (!(gacVar instanceof ldc)) {
            setVisibility(8);
            return;
        }
        ldc ldcVar = (ldc) gacVar;
        bnc bncVar = ldcVar.from_id;
        if (bncVar == null) {
            setVisibility(8);
            return;
        }
        long n = nth.n(bncVar);
        long n2 = nth.n(ldcVar.peer);
        if (e == n) {
            set(pm.X2(rf6.a0(null, null, (ldcVar.craft || ldcVar.gift.crafted) ? 2131749297 : 2131749298, rf6.r(z77Var.k.date, false))));
        } else if (e == n2) {
            set(pm.X2(rf6.a0(null, null, 2131749264, nth.r(i, n), rf6.r(z77Var.k.date, false))));
        } else {
            set(pm.X2(rf6.a0(null, null, 2131749263, nth.r(i, n), nth.r(i, n2), rf6.r(z77Var.k.date, false))));
        }
        setVisibility(0);
    }

    public void setFullRect(boolean z) {
        this.f = z;
    }

    public void setRoundRadius(float f) {
        this.c.setPathEffect(new CornerPathEffect(f));
        this.d.setPathEffect(new CornerPathEffect(f));
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }

    public void set(CharSequence charSequence) {
        b(getMeasuredWidth(), charSequence);
    }
}
