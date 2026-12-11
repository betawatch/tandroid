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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class ag1 extends FrameLayout implements bwb {
    public final fn E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final fn J;
    public boolean a;
    public final ewb b;
    public final kua c;
    public final ImageView d;
    public final bk2 e;
    public final io f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public ag1(Context context, ewb ewbVar) {
        super(context);
        this.a = false;
        this.E = new fn(300L, this, r63.f);
        this.J = new fn(400L, this, r63.h);
        this.b = ewbVar;
        hxb.h(jwb.d6, ewbVar, this);
        kua kuaVar = new kua(getContext());
        this.c = kuaVar;
        kuaVar.setTextSize(16);
        hxb.W(kuaVar, jwb.G6, ewbVar);
        kuaVar.setEllipsizeByGradient(true);
        addView(kuaVar, b1f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        bk2 bk2Var = new bk2(am.M(7.0f), am.M(1.35f), jwb.w0(jwb.n6, ewbVar));
        this.e = bk2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(bk2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        bk2Var.setBounds(0, 0, am.M(14.0f), am.M(14.0f));
        addView(imageView, b1f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        io ioVar = new io(getContext(), false, true, true);
        this.f = ioVar;
        ioVar.setTextColor(jwb.w0(jwb.z6, ewbVar));
        ioVar.b(0.4f, 120L, r63.g);
        ioVar.setTextSize(am.M(13.0f));
        addView(ioVar, b1f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        eg1.I.setColor(jwb.w0(jwb.Di, ewbVar));
        eg1.J.setColor(jwb.w0(jwb.V8, ewbVar));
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
        io ioVar = this.f;
        if (z3) {
            ioVar.c(jh6.M0(z4 ? 2131743220 : this.H ? 2131743221 : 2131743219, null), z2, !this.H);
        } else {
            ioVar.c(jh6.M0(z4 ? 2131743224 : this.H ? 2131743225 : 2131743223, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new zf1(this, b));
            this.G.setDuration(120L);
            this.G.setInterpolator(r63.g);
            this.G.start();
            return;
        }
        this.F = z5 ? 1.0f : 0.0f;
        int i = jwb.z6;
        ewb ewbVar = this.b;
        int f = vo2.f(this.F, jwb.w0(i, ewbVar), jwb.w0(jwb.n6, ewbVar));
        this.e.b(f);
        ioVar.setTextColor(f);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.V8));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        kua kuaVar = this.c;
        if (!isEmpty) {
            kuaVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(jh6.M0(2131743222, null));
            spannableString.setSpan(new pr4(jwb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            kuaVar.l(spannableStringBuilder, false);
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
            canvas.drawCircle(am.M(35.0f), am.M(29.0f), am.M(16.0f), eg1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(kq1.A(2, am.M(35.0f), drawableArr[1]), kq1.z(2, am.M(29.0f), drawableArr[1]), kq1.x(2, am.M(35.0f), drawableArr[1]), kq1.k(2, am.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (e > f2) {
            Paint paint = eg1.I;
            int i = (int) (e * f);
            paint.setAlpha(i);
            canvas.drawCircle(am.M(35.0f), am.M(29.0f), am.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(kq1.A(2, am.M(35.0f), drawableArr[0]), kq1.z(2, am.M(29.0f), drawableArr[0]), kq1.x(2, am.M(35.0f), drawableArr[0]), kq1.k(2, am.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float e2 = this.E.e(false, this.x ? 1.0f : f2);
        if (e2 > f2) {
            int alpha = jwb.j0.getAlpha();
            jwb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(am.M(70.0f), getHeight() - 1, getWidth(), getHeight(), jwb.j0);
            jwb.j0.setAlpha(alpha);
        }
        Paint paint2 = eg1.K;
        paint2.setColor(jwb.x0(null, jwb.Ji, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = am.P;
        rectF.set(getWidth() - am.M(37.0f), am.M(25.0f), getWidth() - am.M(21.0f), am.M(27.0f));
        canvas.drawRoundRect(rectF, am.M(0.3f), am.M(0.3f), paint2);
        rectF.set(getWidth() - am.M(37.0f), am.M(31.0f), getWidth() - am.M(21.0f), am.M(33.0f));
        canvas.drawRoundRect(rectF, am.M(0.3f), am.M(0.3f), paint2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(58.0f), TLObject.FLAG_30));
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
            ofFloat.addUpdateListener(new zf1(this, b));
            this.s.addListener(new a8((byte) 12, this, z));
            this.s.setInterpolator(r63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // bwb
    public final void updateColors() {
        bk2 bk2Var;
        io ioVar;
        ewb ewbVar = this.b;
        try {
            eg1.I.setColor(jwb.w0(jwb.Di, ewbVar));
            eg1.J.setColor(jwb.w0(jwb.V8, ewbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (bk2Var = this.e) != null && (ioVar = this.f) != null) {
                int f = vo2.f(this.F, jwb.w0(jwb.z6, ewbVar), jwb.w0(jwb.n6, ewbVar));
                bk2Var.b(f);
                ioVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
