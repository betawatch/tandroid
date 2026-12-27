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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ph1 extends FrameLayout implements ypd {
    public final go H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final go N;
    public boolean a;
    public final bqd b;
    public final j4b c;
    public final ImageView d;
    public final km2 e;
    public final ip f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public uec w;
    public boolean x;
    public long y;

    public ph1(Context context, bqd bqdVar) {
        super(context);
        this.a = false;
        this.H = new go(300L, this, c93.f);
        this.I = true;
        this.N = new go(400L, this, c93.h);
        this.b = bqdVar;
        hrd.h(fqd.X5, bqdVar, this);
        j4b j4bVar = new j4b(getContext());
        this.c = j4bVar;
        j4bVar.setTextSize(16);
        hrd.W(j4bVar, fqd.A6, bqdVar);
        j4bVar.setEllipsizeByGradient(true);
        addView(j4bVar, hyg.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        km2 km2Var = new km2(an.M(7.0f), an.M(1.35f), fqd.u0(fqd.h6, bqdVar));
        this.e = km2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(km2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        km2Var.setBounds(0, 0, an.M(14.0f), an.M(14.0f));
        addView(imageView, hyg.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        ip ipVar = new ip(getContext(), false, true, true);
        this.f = ipVar;
        ipVar.setTextColor(fqd.u0(fqd.t6, bqdVar));
        ipVar.b(0.4f, 120L, c93.g);
        ipVar.setTextSize(an.M(13.0f));
        addView(ipVar, hyg.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        th1.L.setColor(fqd.u0(fqd.xi, bqdVar));
        th1.M.setColor(fqd.u0(fqd.P8, bqdVar));
    }

    public final void a(uec uecVar, boolean z, boolean z2, long j) {
        this.w = uecVar;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.L = false;
            this.M = false;
            return;
        }
        this.L = uecVar.active;
        byte b = 1;
        this.M = j == 0 && uecVar.editable;
        b(uecVar.username);
        boolean z3 = this.a;
        boolean z4 = this.M;
        ip ipVar = this.f;
        if (z3) {
            ipVar.c(oo6.M0(z4 ? 2131743095 : this.L ? 2131743096 : 2131743094, null), z2, !this.L);
        } else {
            ipVar.c(oo6.M0(z4 ? 2131743099 : this.L ? 2131743100 : 2131743098, null), z2, !this.L);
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
            ofFloat.addUpdateListener(new oh1(this, b));
            this.K.setDuration(120L);
            this.K.setInterpolator(c93.g);
            this.K.start();
            return;
        }
        this.J = z5 ? 1.0f : 0.0f;
        int i = fqd.t6;
        bqd bqdVar = this.b;
        int f = fr2.f(this.J, fqd.u0(i, bqdVar), fqd.u0(fqd.h6, bqdVar));
        this.e.b(f);
        ipVar.setTextColor(f);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.xi));
        hashSet.add(Integer.valueOf(fqd.P8));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        j4b j4bVar = this.c;
        if (!isEmpty) {
            j4bVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(oo6.M0(2131743097, null));
            spannableString.setSpan(new yw4(fqd.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            j4bVar.l(spannableStringBuilder, false);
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
            canvas.drawCircle(an.M(35.0f), an.M(29.0f), an.M(16.0f), th1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f3) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(wr1.z(2, an.M(35.0f), drawableArr[1]), wr1.y(2, an.M(29.0f), drawableArr[1]), wr1.w(2, an.M(35.0f), drawableArr[1]), wr1.j(2, an.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (f3 > f2) {
            Paint paint = th1.L;
            int i = (int) (f3 * f);
            paint.setAlpha(i);
            canvas.drawCircle(an.M(35.0f), an.M(29.0f), an.M(16.0f) * f3, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(wr1.z(2, an.M(35.0f), drawableArr[0]), wr1.y(2, an.M(29.0f), drawableArr[0]), wr1.w(2, an.M(35.0f), drawableArr[0]), wr1.j(2, an.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float f4 = this.H.f(false, this.x ? 1.0f : f2);
        if (f4 > f2) {
            int alpha = fqd.h0.getAlpha();
            fqd.h0.setAlpha((int) (alpha * f4));
            canvas.drawRect(an.M(70.0f), getHeight() - 1, getWidth(), getHeight(), fqd.h0);
            fqd.h0.setAlpha(alpha);
        }
        if (this.I) {
            Paint paint2 = th1.N;
            paint2.setColor(fqd.v0(null, fqd.Di, false));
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
            ofFloat.addUpdateListener(new oh1(this, b));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(c93.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // ypd
    public final void updateColors() {
        km2 km2Var;
        ip ipVar;
        bqd bqdVar = this.b;
        try {
            th1.L.setColor(fqd.u0(fqd.xi, bqdVar));
            th1.M.setColor(fqd.u0(fqd.P8, bqdVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (km2Var = this.e) != null && (ipVar = this.f) != null) {
                int f = fr2.f(this.J, fqd.u0(fqd.t6, bqdVar), fqd.u0(fqd.h6, bqdVar));
                km2Var.b(f);
                ipVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
