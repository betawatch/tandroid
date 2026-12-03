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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class sf1 extends FrameLayout implements otb {
    public final tm E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final tm J;
    public boolean a;
    public final rtb b;
    public final tra c;
    public final ImageView d;
    public final sj2 e;
    public final un f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public sf1(Context context, rtb rtbVar) {
        super(context);
        this.a = false;
        this.E = new tm(300L, this, j63.f);
        this.J = new tm(400L, this, j63.h);
        this.b = rtbVar;
        uub.h(wtb.d6, rtbVar, this);
        tra traVar = new tra(getContext());
        this.c = traVar;
        traVar.setTextSize(16);
        uub.W(traVar, wtb.G6, rtbVar);
        traVar.setEllipsizeByGradient(true);
        addView(traVar, sye.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        sj2 sj2Var = new sj2(ol.M(7.0f), ol.M(1.35f), wtb.v0(wtb.n6, rtbVar));
        this.e = sj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(sj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        sj2Var.setBounds(0, 0, ol.M(14.0f), ol.M(14.0f));
        addView(imageView, sye.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        un unVar = new un(getContext(), false, true, true);
        this.f = unVar;
        unVar.setTextColor(wtb.v0(wtb.z6, rtbVar));
        unVar.b(0.4f, 120L, j63.g);
        unVar.setTextSize(ol.M(13.0f));
        addView(unVar, sye.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        wf1.I.setColor(wtb.v0(wtb.Fi, rtbVar));
        wf1.J.setColor(wtb.v0(wtb.V8, rtbVar));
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
        un unVar = this.f;
        if (z3) {
            unVar.c(of6.M0(z4 ? 2131743287 : this.H ? 2131743288 : 2131743286, null), z2, !this.H);
        } else {
            unVar.c(of6.M0(z4 ? 2131743291 : this.H ? 2131743292 : 2131743290, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new rf1(this, b));
            this.G.setDuration(120L);
            this.G.setInterpolator(j63.g);
            this.G.start();
            return;
        }
        this.F = z5 ? 1.0f : 0.0f;
        int i = wtb.z6;
        rtb rtbVar = this.b;
        int f = lo2.f(this.F, wtb.v0(i, rtbVar), wtb.v0(wtb.n6, rtbVar));
        this.e.b(f);
        unVar.setTextColor(f);
    }

    @Override // otb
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
        tra traVar = this.c;
        if (!isEmpty) {
            traVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(of6.M0(2131743289, null));
            spannableString.setSpan(new zq4(wtb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            traVar.l(spannableStringBuilder, false);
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
            canvas.drawCircle(ol.M(35.0f), ol.M(29.0f), ol.M(16.0f), wf1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(cq1.A(2, ol.M(35.0f), drawableArr[1]), cq1.y(2, ol.M(29.0f), drawableArr[1]), cq1.w(2, ol.M(35.0f), drawableArr[1]), cq1.i(2, ol.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (e > f2) {
            Paint paint = wf1.I;
            int i = (int) (e * f);
            paint.setAlpha(i);
            canvas.drawCircle(ol.M(35.0f), ol.M(29.0f), ol.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(cq1.A(2, ol.M(35.0f), drawableArr[0]), cq1.y(2, ol.M(29.0f), drawableArr[0]), cq1.w(2, ol.M(35.0f), drawableArr[0]), cq1.i(2, ol.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float e2 = this.E.e(false, this.x ? 1.0f : f2);
        if (e2 > f2) {
            int alpha = wtb.j0.getAlpha();
            wtb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(ol.M(70.0f), getHeight() - 1, getWidth(), getHeight(), wtb.j0);
            wtb.j0.setAlpha(alpha);
        }
        Paint paint2 = wf1.K;
        paint2.setColor(wtb.w0(null, wtb.Li, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = ol.P;
        rectF.set(getWidth() - ol.M(37.0f), ol.M(25.0f), getWidth() - ol.M(21.0f), ol.M(27.0f));
        canvas.drawRoundRect(rectF, ol.M(0.3f), ol.M(0.3f), paint2);
        rectF.set(getWidth() - ol.M(37.0f), ol.M(31.0f), getWidth() - ol.M(21.0f), ol.M(33.0f));
        canvas.drawRoundRect(rectF, ol.M(0.3f), ol.M(0.3f), paint2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(58.0f), TLObject.FLAG_30));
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
            ofFloat.addUpdateListener(new rf1(this, b));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(j63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // otb
    public final void updateColors() {
        sj2 sj2Var;
        un unVar;
        rtb rtbVar = this.b;
        try {
            wf1.I.setColor(wtb.v0(wtb.Fi, rtbVar));
            wf1.J.setColor(wtb.v0(wtb.V8, rtbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (sj2Var = this.e) != null && (unVar = this.f) != null) {
                int f = lo2.f(this.F, wtb.v0(wtb.z6, rtbVar), wtb.v0(wtb.n6, rtbVar));
                sj2Var.b(f);
                unVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
