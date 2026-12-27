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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pbb extends View {
    public final TextPaint a;
    public final dj6 b;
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

    public pbb(Context context) {
        super(context);
        this.h = an.M(6.0f);
        this.n = an.M(2.0f);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(an.M(13.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setPathEffect(new CornerPathEffect(an.M(9.66f)));
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setPathEffect(new CornerPathEffect(an.M(9.66f)));
        this.b = new dj6(true);
    }

    public final void a(int i, CharSequence charSequence) {
        if (i <= 0) {
            this.x = charSequence;
            return;
        }
        this.e = new StaticLayout(charSequence, this.a, i - an.M(18.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        dj6 dj6Var = this.b;
        dj6Var.rewind();
        int i2 = this.h;
        int i3 = this.n;
        dj6Var.e = i2;
        dj6Var.f = i3;
        if (this.f) {
            dj6Var.e(null, 0, 0.0f, 0.0f);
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
            dj6Var.e(this.e, 0, 0.0f, 0.0f);
            StaticLayout staticLayout = this.e;
            staticLayout.getSelectionPath(0, staticLayout.getText().length(), dj6Var);
            dj6Var.a();
        }
        invalidate();
    }

    public final void b(int i, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift == null || savedStarGift.from_id == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        long e = aee.h(i).e();
        long n = cm3.n(savedStarGift.from_id);
        long n2 = cm3.n(savedStarGift.gift.owner_id);
        if (e == n) {
            set(an.X2(oo6.a0(null, null, savedStarGift.gift.crafted ? 2131749297 : 2131749298, oo6.r(savedStarGift.date, false))));
        } else if (e == n2) {
            set(an.X2(oo6.a0(null, null, 2131749264, cm3.r(i, n), oo6.r(savedStarGift.date, false))));
        } else {
            set(an.X2(oo6.a0(null, null, 2131749263, cm3.r(i, n), cm3.r(i, n2), oo6.r(savedStarGift.date, false))));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Matrix matrix;
        super.onDraw(canvas);
        if (this.e != null) {
            canvas.save();
            canvas.translate((getWidth() - this.e.getWidth()) / 2.0f, an.M(16.0f));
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
                this.s.preTranslate((-this.h) / 2, -an.M(16.0f));
                this.s.preScale(12.0f, 12.0f);
                this.r.setLocalMatrix(this.s);
            }
            Paint paint = this.c;
            dj6 dj6Var = this.b;
            canvas.drawPath(dj6Var, paint);
            int q1 = fqd.q1(0.35f, -16777216);
            Paint paint2 = this.d;
            paint2.setColor(q1);
            canvas.drawPath(dj6Var, paint2);
            this.e.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        CharSequence charSequence = this.x;
        if (charSequence != null) {
            a(size, charSequence);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        StaticLayout staticLayout = this.e;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(staticLayout == null ? 0 : staticLayout.getHeight() + an.M(32.0f), TLObject.FLAG_30));
        setPivotX(getMeasuredWidth() / 2.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(hh7 hh7Var) {
        TLRPC.Message message;
        if (hh7Var == null || (message = hh7Var.k) == null || message.action == null) {
            setVisibility(8);
            return;
        }
        int i = hh7Var.K1;
        long e = aee.h(i).e();
        TLRPC.MessageAction messageAction = hh7Var.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            setVisibility(8);
            return;
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            setVisibility(8);
            return;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer == null) {
            setVisibility(8);
            return;
        }
        long n = cm3.n(peer);
        long n2 = cm3.n(tL_messageActionStarGiftUnique.peer);
        if (e == n) {
            set(an.X2(oo6.a0(null, null, (tL_messageActionStarGiftUnique.craft || tL_messageActionStarGiftUnique.gift.crafted) ? 2131749297 : 2131749298, oo6.r(hh7Var.k.date, false))));
        } else if (e == n2) {
            set(an.X2(oo6.a0(null, null, 2131749264, cm3.r(i, n), oo6.r(hh7Var.k.date, false))));
        } else {
            set(an.X2(oo6.a0(null, null, 2131749263, cm3.r(i, n), cm3.r(i, n2), oo6.r(hh7Var.k.date, false))));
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
        a(getMeasuredWidth(), charSequence);
    }
}
