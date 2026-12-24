// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class bg1 extends FrameLayout implements h0c {
    public final gn E;
    public boolean F;
    public float G;
    public ValueAnimator H;
    public boolean I;
    public boolean J;
    public final gn K;
    public boolean a;
    public final k0c b;
    public final xxa c;
    public final ImageView d;
    public final nk2 e;
    public final jo f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public bg1(Context context, k0c k0cVar) {
        super(context);
        this.a = false;
        this.E = new gn(300L, this, a73.f);
        this.F = true;
        this.K = new gn(400L, this, a73.h);
        this.b = k0cVar;
        r1c.h(p0c.X5, k0cVar, this);
        xxa xxaVar = new xxa(getContext());
        this.c = xxaVar;
        xxaVar.setTextSize(16);
        r1c.W(xxaVar, p0c.A6, k0cVar);
        xxaVar.setEllipsizeByGradient(true);
        addView(xxaVar, o6f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        nk2 nk2Var = new nk2(bm.M(7.0f), bm.M(1.35f), p0c.u0(p0c.h6, k0cVar));
        this.e = nk2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(nk2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        nk2Var.setBounds(0, 0, bm.M(14.0f), bm.M(14.0f));
        addView(imageView, o6f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), false, true, true);
        this.f = joVar;
        joVar.setTextColor(p0c.u0(p0c.t6, k0cVar));
        joVar.b(0.4f, 120L, a73.g);
        joVar.setTextSize(bm.M(13.0f));
        addView(joVar, o6f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        fg1.I.setColor(p0c.u0(p0c.xi, k0cVar));
        fg1.J.setColor(p0c.u0(p0c.P8, k0cVar));
    }

    public final void a(TLRPC.TL_username tL_username, boolean z, boolean z2, long j) {
        this.w = tL_username;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.I = false;
            this.J = false;
            return;
        }
        this.I = tL_username.active;
        byte b = 1;
        this.J = j == 0 && tL_username.editable;
        b(tL_username.username);
        boolean z3 = this.a;
        boolean z4 = this.J;
        jo joVar = this.f;
        if (z3) {
            joVar.c(wi6.M0(z4 ? 2131743123 : this.I ? 2131743124 : 2131743122, null), z2, !this.I);
        } else {
            joVar.c(wi6.M0(z4 ? 2131743127 : this.I ? 2131743128 : 2131743126, null), z2, !this.I);
        }
        boolean z5 = this.I || this.J;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.H = null;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, z5 ? 1.0f : 0.0f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new ag1(this, b));
            this.H.setDuration(120L);
            this.H.setInterpolator(a73.g);
            this.H.start();
            return;
        }
        this.G = z5 ? 1.0f : 0.0f;
        int i = p0c.t6;
        k0c k0cVar = this.b;
        int f = fp2.f(this.G, p0c.u0(i, k0cVar), p0c.u0(p0c.h6, k0cVar));
        this.e.b(f);
        joVar.setTextColor(f);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.P8));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.h6));
    }

    public final void b(String str) {
        if (this.J) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        xxa xxaVar = this.c;
        if (!isEmpty) {
            xxaVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(wi6.M0(2131743125, null));
            spannableString.setSpan(new fs4(p0c.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            xxaVar.l(spannableStringBuilder, false);
        }
    }

    public String getUsernameEditable() {
        return null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        float f3 = this.K.f(false, this.I ? 1.0f : 0.0f);
        Drawable[] drawableArr = this.h;
        if (f3 < 1.0f) {
            f2 = 0.0f;
            canvas.drawCircle(bm.M(35.0f), bm.M(29.0f), bm.M(16.0f), fg1.J);
            drawableArr[1].setAlpha((int) ((1.0f - f3) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(xr1.A(2, bm.M(35.0f), drawableArr[1]), xr1.z(2, bm.M(29.0f), drawableArr[1]), xr1.x(2, bm.M(35.0f), drawableArr[1]), xr1.m(2, bm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (f3 > f2) {
            Paint paint = fg1.I;
            int i = (int) (f3 * f);
            paint.setAlpha(i);
            canvas.drawCircle(bm.M(35.0f), bm.M(29.0f), bm.M(16.0f) * f3, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(xr1.A(2, bm.M(35.0f), drawableArr[0]), xr1.z(2, bm.M(29.0f), drawableArr[0]), xr1.x(2, bm.M(35.0f), drawableArr[0]), xr1.m(2, bm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float f4 = this.E.f(false, this.x ? 1.0f : f2);
        if (f4 > f2) {
            int alpha = p0c.h0.getAlpha();
            p0c.h0.setAlpha((int) (alpha * f4));
            canvas.drawRect(bm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), p0c.h0);
            p0c.h0.setAlpha(alpha);
        }
        if (this.F) {
            Paint paint2 = fg1.K;
            paint2.setColor(p0c.v0(null, p0c.Di, false));
            paint2.setAlpha((int) (paint2.getAlpha() * f3));
            RectF rectF = bm.P;
            rectF.set(getWidth() - bm.M(37.0f), bm.M(25.0f), getWidth() - bm.M(21.0f), bm.M(27.0f));
            canvas.drawRoundRect(rectF, bm.M(0.3f), bm.M(0.3f), paint2);
            rectF.set(getWidth() - bm.M(37.0f), bm.M(31.0f), getWidth() - bm.M(21.0f), bm.M(33.0f));
            canvas.drawRoundRect(rectF, bm.M(0.3f), bm.M(0.3f), paint2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), TLObject.FLAG_30));
    }

    public void setLoading(boolean z) {
        if (this.r != z) {
            this.r = z;
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            byte b = 0;
            this.d.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, z ? 1.0f : 0.0f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new ag1(this, b));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(a73.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // h0c
    public final void updateColors() {
        nk2 nk2Var;
        jo joVar;
        k0c k0cVar = this.b;
        try {
            fg1.I.setColor(p0c.u0(p0c.xi, k0cVar));
            fg1.J.setColor(p0c.u0(p0c.P8, k0cVar));
            ValueAnimator valueAnimator = this.H;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (nk2Var = this.e) != null && (joVar = this.f) != null) {
                int f = fp2.f(this.G, p0c.u0(p0c.t6, k0cVar), p0c.u0(p0c.h6, k0cVar));
                nk2Var.b(f);
                joVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
