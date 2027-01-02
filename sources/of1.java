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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class of1 extends FrameLayout implements xue {
    public final un H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final un N;
    public boolean a;
    public final ave b;
    public final nka c;
    public final ImageView d;
    public final qh2 e;
    public final xo f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public wad w;
    public boolean x;
    public long y;

    public of1(Context context, ave aveVar) {
        super(context);
        this.a = false;
        this.H = new un(300L, this, q33.f);
        this.I = true;
        this.N = new un(400L, this, q33.h);
        this.b = aveVar;
        fwe.h(eve.X5, aveVar, this);
        nka nkaVar = new nka(getContext());
        this.c = nkaVar;
        nkaVar.setTextSize(16);
        fwe.W(nkaVar, eve.A6, aveVar);
        nkaVar.setEllipsizeByGradient(true);
        addView(nkaVar, f2i.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        qh2 qh2Var = new qh2(pm.M(7.0f), pm.M(1.35f), eve.u0(eve.h6, aveVar));
        this.e = qh2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(qh2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        qh2Var.setBounds(0, 0, pm.M(14.0f), pm.M(14.0f));
        addView(imageView, f2i.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        xo xoVar = new xo(getContext(), false, true, true);
        this.f = xoVar;
        xoVar.setTextColor(eve.u0(eve.t6, aveVar));
        xoVar.b(0.4f, 120L, q33.g);
        xoVar.setTextSize(pm.M(13.0f));
        addView(xoVar, f2i.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        sf1.L.setColor(eve.u0(eve.xi, aveVar));
        sf1.M.setColor(eve.u0(eve.P8, aveVar));
    }

    public final void a(wad wadVar, boolean z, boolean z2, long j) {
        this.w = wadVar;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.L = false;
            this.M = false;
            return;
        }
        this.L = wadVar.active;
        byte b = 1;
        this.M = j == 0 && wadVar.editable;
        b(wadVar.username);
        boolean z3 = this.a;
        boolean z4 = this.M;
        xo xoVar = this.f;
        if (z3) {
            xoVar.c(md6.M0(z4 ? 2131742997 : this.L ? 2131742998 : 2131742996, null), z2, !this.L);
        } else {
            xoVar.c(md6.M0(z4 ? 2131743001 : this.L ? 2131743002 : 2131743000, null), z2, !this.L);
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
            ofFloat.addUpdateListener(new nf1(this, b));
            this.K.setDuration(120L);
            this.K.setInterpolator(q33.g);
            this.K.start();
            return;
        }
        this.J = z5 ? 1.0f : 0.0f;
        int i = eve.t6;
        ave aveVar = this.b;
        int f = im2.f(this.J, eve.u0(i, aveVar), eve.u0(eve.h6, aveVar));
        this.e.b(f);
        xoVar.setTextColor(f);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.xi));
        hashSet.add(Integer.valueOf(eve.P8));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        nka nkaVar = this.c;
        if (!isEmpty) {
            nkaVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(md6.M0(2131742999, null));
            spannableString.setSpan(new to4(eve.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            nkaVar.l(spannableStringBuilder, false);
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
            canvas.drawCircle(pm.M(35.0f), pm.M(29.0f), pm.M(16.0f), sf1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f3) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(op1.z(2, pm.M(35.0f), drawableArr[1]), op1.y(2, pm.M(29.0f), drawableArr[1]), op1.w(2, pm.M(35.0f), drawableArr[1]), op1.j(2, pm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (f3 > f2) {
            Paint paint = sf1.L;
            int i = (int) (f3 * f);
            paint.setAlpha(i);
            canvas.drawCircle(pm.M(35.0f), pm.M(29.0f), pm.M(16.0f) * f3, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(op1.z(2, pm.M(35.0f), drawableArr[0]), op1.y(2, pm.M(29.0f), drawableArr[0]), op1.w(2, pm.M(35.0f), drawableArr[0]), op1.j(2, pm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float f4 = this.H.f(false, this.x ? 1.0f : f2);
        if (f4 > f2) {
            int alpha = eve.h0.getAlpha();
            eve.h0.setAlpha((int) (alpha * f4));
            canvas.drawRect(pm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), eve.h0);
            eve.h0.setAlpha(alpha);
        }
        if (this.I) {
            Paint paint2 = sf1.N;
            paint2.setColor(eve.v0(null, eve.Di, false));
            paint2.setAlpha((int) (paint2.getAlpha() * f3));
            RectF rectF = pm.P;
            rectF.set(getWidth() - pm.M(37.0f), pm.M(25.0f), getWidth() - pm.M(21.0f), pm.M(27.0f));
            canvas.drawRoundRect(rectF, pm.M(0.3f), pm.M(0.3f), paint2);
            rectF.set(getWidth() - pm.M(37.0f), pm.M(31.0f), getWidth() - pm.M(21.0f), pm.M(33.0f));
            canvas.drawRoundRect(rectF, pm.M(0.3f), pm.M(0.3f), paint2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), TLObject.FLAG_30));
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
            ofFloat.addUpdateListener(new nf1(this, b));
            this.s.addListener(new a8(this, z, (byte) 11));
            this.s.setInterpolator(q33.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // xue
    public final void updateColors() {
        qh2 qh2Var;
        xo xoVar;
        ave aveVar = this.b;
        try {
            sf1.L.setColor(eve.u0(eve.xi, aveVar));
            sf1.M.setColor(eve.u0(eve.P8, aveVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (qh2Var = this.e) != null && (xoVar = this.f) != null) {
                int f = im2.f(this.J, eve.u0(eve.t6, aveVar), eve.u0(eve.h6, aveVar));
                qh2Var.b(f);
                xoVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
