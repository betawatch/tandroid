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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class tf1 extends FrameLayout implements ptb {
    public final um E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final um J;
    public boolean a;
    public final stb b;
    public final ura c;
    public final ImageView d;
    public final tj2 e;
    public final vn f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public tf1(Context context, stb stbVar) {
        super(context);
        this.a = false;
        this.E = new um(300L, this, k63.f);
        this.J = new um(400L, this, k63.h);
        this.b = stbVar;
        uub.h(wtb.d6, stbVar, this);
        ura uraVar = new ura(getContext());
        this.c = uraVar;
        uraVar.setTextSize(16);
        uub.W(uraVar, wtb.G6, stbVar);
        uraVar.setEllipsizeByGradient(true);
        addView(uraVar, sye.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        tj2 tj2Var = new tj2(pl.M(7.0f), pl.M(1.35f), wtb.v0(wtb.n6, stbVar));
        this.e = tj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(tj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        tj2Var.setBounds(0, 0, pl.M(14.0f), pl.M(14.0f));
        addView(imageView, sye.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        vn vnVar = new vn(getContext(), false, true, true);
        this.f = vnVar;
        vnVar.setTextColor(wtb.v0(wtb.z6, stbVar));
        vnVar.b(0.4f, 120L, k63.g);
        vnVar.setTextSize(pl.M(13.0f));
        addView(vnVar, sye.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        xf1.I.setColor(wtb.v0(wtb.Fi, stbVar));
        xf1.J.setColor(wtb.v0(wtb.V8, stbVar));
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
        vn vnVar = this.f;
        if (z3) {
            vnVar.c(qf6.M0(z4 ? 2131743285 : this.H ? 2131743286 : 2131743284, null), z2, !this.H);
        } else {
            vnVar.c(qf6.M0(z4 ? 2131743289 : this.H ? 2131743290 : 2131743288, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new sf1(this, b));
            this.G.setDuration(120L);
            this.G.setInterpolator(k63.g);
            this.G.start();
            return;
        }
        this.F = z5 ? 1.0f : 0.0f;
        int i = wtb.z6;
        stb stbVar = this.b;
        int f = mo2.f(this.F, wtb.v0(i, stbVar), wtb.v0(wtb.n6, stbVar));
        this.e.b(f);
        vnVar.setTextColor(f);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ura uraVar = this.c;
        if (!isEmpty) {
            uraVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(qf6.M0(2131743287, null));
            spannableString.setSpan(new br4(wtb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            uraVar.l(spannableStringBuilder, false);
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
            canvas.drawCircle(pl.M(35.0f), pl.M(29.0f), pl.M(16.0f), xf1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(dq1.A(2, pl.M(35.0f), drawableArr[1]), dq1.y(2, pl.M(29.0f), drawableArr[1]), dq1.w(2, pl.M(35.0f), drawableArr[1]), dq1.j(2, pl.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (e > f2) {
            Paint paint = xf1.I;
            int i = (int) (e * f);
            paint.setAlpha(i);
            canvas.drawCircle(pl.M(35.0f), pl.M(29.0f), pl.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(dq1.A(2, pl.M(35.0f), drawableArr[0]), dq1.y(2, pl.M(29.0f), drawableArr[0]), dq1.w(2, pl.M(35.0f), drawableArr[0]), dq1.j(2, pl.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float e2 = this.E.e(false, this.x ? 1.0f : f2);
        if (e2 > f2) {
            int alpha = wtb.j0.getAlpha();
            wtb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(pl.M(70.0f), getHeight() - 1, getWidth(), getHeight(), wtb.j0);
            wtb.j0.setAlpha(alpha);
        }
        Paint paint2 = xf1.K;
        paint2.setColor(wtb.w0(null, wtb.Li, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = pl.P;
        rectF.set(getWidth() - pl.M(37.0f), pl.M(25.0f), getWidth() - pl.M(21.0f), pl.M(27.0f));
        canvas.drawRoundRect(rectF, pl.M(0.3f), pl.M(0.3f), paint2);
        rectF.set(getWidth() - pl.M(37.0f), pl.M(31.0f), getWidth() - pl.M(21.0f), pl.M(33.0f));
        canvas.drawRoundRect(rectF, pl.M(0.3f), pl.M(0.3f), paint2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(58.0f), TLObject.FLAG_30));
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
            ofFloat.addUpdateListener(new sf1(this, b));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(k63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // ptb
    public final void updateColors() {
        tj2 tj2Var;
        vn vnVar;
        stb stbVar = this.b;
        try {
            xf1.I.setColor(wtb.v0(wtb.Fi, stbVar));
            xf1.J.setColor(wtb.v0(wtb.V8, stbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (tj2Var = this.e) != null && (vnVar = this.f) != null) {
                int f = mo2.f(this.F, wtb.v0(wtb.z6, stbVar), wtb.v0(wtb.n6, stbVar));
                tj2Var.b(f);
                vnVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
