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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class qh1 extends FrameLayout implements hrd {
    public final go H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final go N;
    public boolean a;
    public final krd b;
    public final i5b c;
    public final ImageView d;
    public final lm2 e;
    public final ip f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public cgc w;
    public boolean x;
    public long y;

    public qh1(Context context, krd krdVar) {
        super(context);
        this.a = false;
        this.H = new go(300L, this, d93.f);
        this.I = true;
        this.N = new go(400L, this, d93.h);
        this.b = krdVar;
        qsd.h(ord.X5, krdVar, this);
        i5b i5bVar = new i5b(getContext());
        this.c = i5bVar;
        i5bVar.setTextSize(16);
        qsd.W(i5bVar, ord.A6, krdVar);
        i5bVar.setEllipsizeByGradient(true);
        addView(i5bVar, tzg.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        lm2 lm2Var = new lm2(an.M(7.0f), an.M(1.35f), ord.u0(ord.h6, krdVar));
        this.e = lm2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(lm2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        lm2Var.setBounds(0, 0, an.M(14.0f), an.M(14.0f));
        addView(imageView, tzg.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        ip ipVar = new ip(getContext(), false, true, true);
        this.f = ipVar;
        ipVar.setTextColor(ord.u0(ord.t6, krdVar));
        ipVar.b(0.4f, 120L, d93.g);
        ipVar.setTextSize(an.M(13.0f));
        addView(ipVar, tzg.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        uh1.L.setColor(ord.u0(ord.xi, krdVar));
        uh1.M.setColor(ord.u0(ord.P8, krdVar));
    }

    public final void a(cgc cgcVar, boolean z, boolean z2, long j) {
        this.w = cgcVar;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.L = false;
            this.M = false;
            return;
        }
        this.L = cgcVar.active;
        byte b = 1;
        this.M = j == 0 && cgcVar.editable;
        b(cgcVar.username);
        boolean z3 = this.a;
        boolean z4 = this.M;
        ip ipVar = this.f;
        if (z3) {
            ipVar.c(qo6.M0(z4 ? 2131743095 : this.L ? 2131743096 : 2131743094, null), z2, !this.L);
        } else {
            ipVar.c(qo6.M0(z4 ? 2131743099 : this.L ? 2131743100 : 2131743098, null), z2, !this.L);
        }
        boolean z5 = this.L || this.M;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z5 ? 1.0f : 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new ph1(this, b));
            this.K.setDuration(120L);
            this.K.setInterpolator(d93.g);
            this.K.start();
            return;
        }
        this.J = z5 ? 1.0f : 0.0f;
        int i = ord.t6;
        krd krdVar = this.b;
        int f = gr2.f(this.J, ord.u0(i, krdVar), ord.u0(ord.h6, krdVar));
        this.e.b(f);
        ipVar.setTextColor(f);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.P8));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        i5b i5bVar = this.c;
        if (!isEmpty) {
            i5bVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(qo6.M0(2131743097, null));
            spannableString.setSpan(new zw4(ord.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            i5bVar.l(spannableStringBuilder, false);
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
        float f3 = this.N.f(false, this.L ? 1.0f : 0.0f);
        Drawable[] drawableArr = this.h;
        if (f3 < 1.0f) {
            f2 = 0.0f;
            canvas.drawCircle(an.M(35.0f), an.M(29.0f), an.M(16.0f), uh1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f3) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(xr1.z(2, an.M(35.0f), drawableArr[1]), xr1.y(2, an.M(29.0f), drawableArr[1]), xr1.w(2, an.M(35.0f), drawableArr[1]), xr1.j(2, an.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (f3 > f2) {
            Paint paint = uh1.L;
            int i = (int) (f3 * f);
            paint.setAlpha(i);
            canvas.drawCircle(an.M(35.0f), an.M(29.0f), an.M(16.0f) * f3, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(xr1.z(2, an.M(35.0f), drawableArr[0]), xr1.y(2, an.M(29.0f), drawableArr[0]), xr1.w(2, an.M(35.0f), drawableArr[0]), xr1.j(2, an.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float f4 = this.H.f(false, this.x ? 1.0f : f2);
        if (f4 > f2) {
            int alpha = ord.h0.getAlpha();
            ord.h0.setAlpha((int) (alpha * f4));
            canvas.drawRect(an.M(70.0f), getHeight() - 1, getWidth(), getHeight(), ord.h0);
            ord.h0.setAlpha(alpha);
        }
        if (this.I) {
            Paint paint2 = uh1.N;
            paint2.setColor(ord.v0(null, ord.Di, false));
            paint2.setAlpha((int) (paint2.getAlpha() * f3));
            RectF rectF = an.P;
            rectF.set(getWidth() - an.M(37.0f), an.M(25.0f), getWidth() - an.M(21.0f), an.M(27.0f));
            canvas.drawRoundRect(rectF, an.M(0.3f), an.M(0.3f), paint2);
            rectF.set(getWidth() - an.M(37.0f), an.M(31.0f), getWidth() - an.M(21.0f), an.M(33.0f));
            canvas.drawRoundRect(rectF, an.M(0.3f), an.M(0.3f), paint2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), TLObject.FLAG_30));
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
            ofFloat.addUpdateListener(new ph1(this, b));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(d93.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // hrd
    public final void updateColors() {
        lm2 lm2Var;
        ip ipVar;
        krd krdVar = this.b;
        try {
            uh1.L.setColor(ord.u0(ord.xi, krdVar));
            uh1.M.setColor(ord.u0(ord.P8, krdVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (lm2Var = this.e) != null && (ipVar = this.f) != null) {
                int f = gr2.f(this.J, ord.u0(ord.t6, krdVar), ord.u0(ord.h6, krdVar));
                lm2Var.b(f);
                ipVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
