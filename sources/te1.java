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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class te1 extends FrameLayout implements qrb {
    public final mm E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final mm J;
    public boolean a;
    public final trb b;
    public final xpa c;
    public final ImageView d;
    public final mi2 e;
    public final in f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public te1(Context context, trb trbVar) {
        super(context);
        this.a = false;
        this.E = new mm(300L, this, v43.f);
        this.J = new mm(400L, this, v43.h);
        this.b = trbVar;
        vsb.h(xrb.d6, trbVar, this);
        xpa xpaVar = new xpa(getContext());
        this.c = xpaVar;
        xpaVar.setTextSize(16);
        vsb.W(xpaVar, xrb.G6, trbVar);
        xpaVar.setEllipsizeByGradient(true);
        addView(xpaVar, rwe.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        mi2 mi2Var = new mi2(hl.M(7.0f), hl.M(1.35f), xrb.v0(xrb.n6, trbVar));
        this.e = mi2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(mi2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        mi2Var.setBounds(0, 0, hl.M(14.0f), hl.M(14.0f));
        addView(imageView, rwe.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        in inVar = new in(getContext(), false, true, true);
        this.f = inVar;
        inVar.setTextColor(xrb.v0(xrb.z6, trbVar));
        inVar.b(0.4f, 120L, v43.g);
        inVar.setTextSize(hl.M(13.0f));
        addView(inVar, rwe.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        xe1.I.setColor(xrb.v0(xrb.Fi, trbVar));
        xe1.J.setColor(xrb.v0(xrb.V8, trbVar));
    }

    public final void a(TLRPC.TL_username tL_username, boolean z, boolean z2, long j) {
        this.w = tL_username;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.H = false;
            this.I = false;
            return;
        }
        this.H = tL_username.active;
        byte b = 1;
        this.I = j == 0 && tL_username.editable;
        b(tL_username.username);
        boolean z3 = this.a;
        boolean z4 = this.I;
        in inVar = this.f;
        if (z3) {
            inVar.c(xd6.M0(z4 ? 2131743293 : this.H ? 2131743294 : 2131743292, null), z2, !this.H);
        } else {
            inVar.c(xd6.M0(z4 ? 2131743297 : this.H ? 2131743298 : 2131743296, null), z2, !this.H);
        }
        boolean z5 = this.H || this.I;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z5 ? 1.0f : 0.0f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new se1(this, b));
            this.G.setDuration(120L);
            this.G.setInterpolator(v43.g);
            this.G.start();
            return;
        }
        this.F = z5 ? 1.0f : 0.0f;
        int i = xrb.z6;
        trb trbVar = this.b;
        int f = fn2.f(this.F, xrb.v0(i, trbVar), xrb.v0(xrb.n6, trbVar));
        this.e.b(f);
        inVar.setTextColor(f);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Fi));
        hashSet.add(Integer.valueOf(xrb.V8));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        xpa xpaVar = this.c;
        if (!isEmpty) {
            xpaVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(xd6.M0(2131743295, null));
            spannableString.setSpan(new kp4(xrb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            xpaVar.l(spannableStringBuilder, false);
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
        float e = this.J.e(false, this.H ? 1.0f : 0.0f);
        Drawable[] drawableArr = this.h;
        if (e < 1.0f) {
            f2 = 0.0f;
            canvas.drawCircle(hl.M(35.0f), hl.M(29.0f), hl.M(16.0f), xe1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(dp1.A(2, hl.M(35.0f), drawableArr[1]), dp1.y(2, hl.M(29.0f), drawableArr[1]), dp1.w(2, hl.M(35.0f), drawableArr[1]), dp1.i(2, hl.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (e > f2) {
            Paint paint = xe1.I;
            int i = (int) (e * f);
            paint.setAlpha(i);
            canvas.drawCircle(hl.M(35.0f), hl.M(29.0f), hl.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(dp1.A(2, hl.M(35.0f), drawableArr[0]), dp1.y(2, hl.M(29.0f), drawableArr[0]), dp1.w(2, hl.M(35.0f), drawableArr[0]), dp1.i(2, hl.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float e2 = this.E.e(false, this.x ? 1.0f : f2);
        if (e2 > f2) {
            int alpha = xrb.j0.getAlpha();
            xrb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(hl.M(70.0f), getHeight() - 1, getWidth(), getHeight(), xrb.j0);
            xrb.j0.setAlpha(alpha);
        }
        Paint paint2 = xe1.K;
        paint2.setColor(xrb.w0(null, xrb.Li, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = hl.P;
        rectF.set(getWidth() - hl.M(37.0f), hl.M(25.0f), getWidth() - hl.M(21.0f), hl.M(27.0f));
        canvas.drawRoundRect(rectF, hl.M(0.3f), hl.M(0.3f), paint2);
        rectF.set(getWidth() - hl.M(37.0f), hl.M(31.0f), getWidth() - hl.M(21.0f), hl.M(33.0f));
        canvas.drawRoundRect(rectF, hl.M(0.3f), hl.M(0.3f), paint2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(58.0f), TLObject.FLAG_30));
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
            ofFloat.addUpdateListener(new se1(this, b));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(v43.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // qrb
    public final void updateColors() {
        mi2 mi2Var;
        in inVar;
        trb trbVar = this.b;
        try {
            xe1.I.setColor(xrb.v0(xrb.Fi, trbVar));
            xe1.J.setColor(xrb.v0(xrb.V8, trbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (mi2Var = this.e) != null && (inVar = this.f) != null) {
                int f = fn2.f(this.F, xrb.v0(xrb.z6, trbVar), xrb.v0(xrb.n6, trbVar));
                mi2Var.b(f);
                inVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
