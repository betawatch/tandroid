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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class ff1 extends FrameLayout implements vsb {
    public final lm E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final lm J;
    public boolean a;
    public final ysb b;
    public final dra c;
    public final ImageView d;
    public final fj2 e;
    public final hn f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public ff1(Context context, ysb ysbVar) {
        super(context);
        this.a = false;
        this.E = new lm(300L, this, q53.f);
        this.J = new lm(400L, this, q53.h);
        this.b = ysbVar;
        aub.h(ctb.d6, ysbVar, this);
        dra draVar = new dra(getContext());
        this.c = draVar;
        draVar.setTextSize(16);
        aub.W(draVar, ctb.G6, ysbVar);
        draVar.setEllipsizeByGradient(true);
        addView(draVar, uxe.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        fj2 fj2Var = new fj2(gl.M(7.0f), gl.M(1.35f), ctb.v0(ctb.n6, ysbVar));
        this.e = fj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(fj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        fj2Var.setBounds(0, 0, gl.M(14.0f), gl.M(14.0f));
        addView(imageView, uxe.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        hn hnVar = new hn(getContext(), false, true, true);
        this.f = hnVar;
        hnVar.setTextColor(ctb.v0(ctb.z6, ysbVar));
        hnVar.b(0.4f, 120L, q53.g);
        hnVar.setTextSize(gl.M(13.0f));
        addView(hnVar, uxe.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        jf1.I.setColor(ctb.v0(ctb.Fi, ysbVar));
        jf1.J.setColor(ctb.v0(ctb.V8, ysbVar));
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
        hn hnVar = this.f;
        if (z3) {
            hnVar.c(ve6.M0(z4 ? 2131743293 : this.H ? 2131743294 : 2131743292, null), z2, !this.H);
        } else {
            hnVar.c(ve6.M0(z4 ? 2131743297 : this.H ? 2131743298 : 2131743296, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new ef1(this, b));
            this.G.setDuration(120L);
            this.G.setInterpolator(q53.g);
            this.G.start();
            return;
        }
        this.F = z5 ? 1.0f : 0.0f;
        int i = ctb.z6;
        ysb ysbVar = this.b;
        int f = yn2.f(this.F, ctb.v0(i, ysbVar), ctb.v0(ctb.n6, ysbVar));
        this.e.b(f);
        hnVar.setTextColor(f);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Fi));
        hashSet.add(Integer.valueOf(ctb.V8));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        dra draVar = this.c;
        if (!isEmpty) {
            draVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(ve6.M0(2131743295, null));
            spannableString.setSpan(new hq4(ctb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            draVar.l(spannableStringBuilder, false);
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
            canvas.drawCircle(gl.M(35.0f), gl.M(29.0f), gl.M(16.0f), jf1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(pp1.A(2, gl.M(35.0f), drawableArr[1]), pp1.y(2, gl.M(29.0f), drawableArr[1]), pp1.w(2, gl.M(35.0f), drawableArr[1]), pp1.i(2, gl.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (e > f2) {
            Paint paint = jf1.I;
            int i = (int) (e * f);
            paint.setAlpha(i);
            canvas.drawCircle(gl.M(35.0f), gl.M(29.0f), gl.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(pp1.A(2, gl.M(35.0f), drawableArr[0]), pp1.y(2, gl.M(29.0f), drawableArr[0]), pp1.w(2, gl.M(35.0f), drawableArr[0]), pp1.i(2, gl.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float e2 = this.E.e(false, this.x ? 1.0f : f2);
        if (e2 > f2) {
            int alpha = ctb.j0.getAlpha();
            ctb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(gl.M(70.0f), getHeight() - 1, getWidth(), getHeight(), ctb.j0);
            ctb.j0.setAlpha(alpha);
        }
        Paint paint2 = jf1.K;
        paint2.setColor(ctb.w0(null, ctb.Li, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = gl.P;
        rectF.set(getWidth() - gl.M(37.0f), gl.M(25.0f), getWidth() - gl.M(21.0f), gl.M(27.0f));
        canvas.drawRoundRect(rectF, gl.M(0.3f), gl.M(0.3f), paint2);
        rectF.set(getWidth() - gl.M(37.0f), gl.M(31.0f), getWidth() - gl.M(21.0f), gl.M(33.0f));
        canvas.drawRoundRect(rectF, gl.M(0.3f), gl.M(0.3f), paint2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), TLObject.FLAG_30));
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
            ofFloat.addUpdateListener(new ef1(this, b));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(q53.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // vsb
    public final void updateColors() {
        fj2 fj2Var;
        hn hnVar;
        ysb ysbVar = this.b;
        try {
            jf1.I.setColor(ctb.v0(ctb.Fi, ysbVar));
            jf1.J.setColor(ctb.v0(ctb.V8, ysbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (fj2Var = this.e) != null && (hnVar = this.f) != null) {
                int f = yn2.f(this.F, ctb.v0(ctb.z6, ysbVar), ctb.v0(ctb.n6, ysbVar));
                fj2Var.b(f);
                hnVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
