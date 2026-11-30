// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hf6 extends FrameLayout {
    public static ul4 y;
    public final in a;
    public final in b;
    public final de0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final trb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public hf6(Context context, trb trbVar) {
        super(context);
        this.w = 0.0f;
        this.f = trbVar;
        de0 de0Var = new de0(context);
        this.c = de0Var;
        ShapeDrawable K = xrb.K(hl.M(42.0f), -1);
        this.d = K;
        de0Var.setBackground(K);
        de0Var.u(hl.M(30.0f), hl.M(30.0f));
        boolean z = xd6.a0;
        addView(de0Var, rwe.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        in inVar = new in(context, true, true, true);
        this.a = inVar;
        v43 v43Var = v43.h;
        inVar.b(0.4f, 350L, v43Var);
        inVar.setScaleProperty(0.6f);
        inVar.setTextSize(hl.M(16.0f));
        inVar.setEllipsizeByGradient(true);
        vsb.U(inVar, xrb.G6, trbVar);
        inVar.setTypeface(hl.o());
        inVar.setGravity(xd6.a0 ? 5 : 3);
        inVar.getDrawable().N = hl.q.x;
        lq7.i(inVar);
        boolean z2 = xd6.a0;
        addView(inVar, rwe.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        in inVar2 = new in(context, true, true, true);
        this.b = inVar2;
        inVar2.setScaleProperty(0.6f);
        inVar2.b(0.4f, 350L, v43Var);
        inVar2.setTextSize(hl.M(14.0f));
        inVar2.setEllipsizeByGradient(true);
        vsb.U(inVar2, xrb.A6, trbVar);
        inVar2.setGravity(xd6.a0 ? 5 : 3);
        boolean z3 = xd6.a0;
        addView(inVar2, rwe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        de0Var.setAlpha(this.w);
        inVar.setAlpha(this.w);
        inVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        in inVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = bw3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), inVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            inVar.c(charSequence, this.h && !xd6.a0 && z2, true);
        }
        in inVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            inVar2.c(tL_messageMediaVenue.address, this.h && !xd6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        de0 de0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                vsb.x(this, mutate, xrb.ej, this.f, PorterDuff.Mode.MULTIPLY);
                jn2 jn2Var = new jn2(xrb.K(hl.M(42.0f), 0), mutate);
                int M = hl.M(42.0f);
                int M2 = hl.M(42.0f);
                jn2Var.h = M;
                jn2Var.n = M2;
                int M3 = hl.M(24.0f);
                int M4 = hl.M(24.0f);
                jn2Var.e = M3;
                jn2Var.f = M4;
                de0Var.setImageDrawable(jn2Var);
            } else {
                de0Var.p(tL_messageMediaVenue.icon, null, null);
            }
        }
        this.d.getPaint().setColor(i3);
        setWillNotDraw(false);
        setClickable(tL_messageMediaVenue == null);
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z3 = tL_messageMediaVenue == null;
        final float f = this.w;
        final float f2 = z3 ? 0.0f : 1.0f;
        final long abs = (long) (Math.abs(f - f2) * 150.0f);
        this.x = ValueAnimator.ofFloat(f, f2);
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gf6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float S1 = hl.S1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                hf6 hf6Var = hf6.this;
                hf6Var.w = S1;
                hf6Var.c.setAlpha(S1);
                hf6Var.a.setAlpha(hf6Var.w);
                hf6Var.b.setAlpha(hf6Var.w);
                hf6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        de0Var.setAlpha(f);
        inVar.setAlpha(f);
        inVar2.setAlpha(f);
        try {
            try {
                if (tL_messageMediaVenue == null) {
                    setContentDescription(null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (tL_messageMediaVenue != null && !TextUtils.isEmpty(tL_messageMediaVenue.title)) {
                        sb.append(tL_messageMediaVenue.title);
                    }
                    String str2 = tL_messageMediaVenue != null ? tL_messageMediaVenue.address : null;
                    if (!TextUtils.isEmpty(str2)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append((CharSequence) str2);
                    }
                    setContentDescription(sb.length() > 0 ? sb.toString() : null);
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            setContentDescription(null);
        }
        invalidate();
    }

    public de0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ul4 ul4Var = y;
        trb trbVar = this.f;
        if (ul4Var == null) {
            ul4 ul4Var2 = new ul4(getContext(), trbVar);
            y = ul4Var2;
            ul4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        ul4 ul4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = hl.M(56.0f);
        ul4Var3.P = measuredWidth;
        ul4Var3.Q = measuredHeight;
        ul4Var3.R = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(hl.M(2.0f), tn8.D(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint d = trbVar == null ? null : trbVar.d("paintDivider");
            if (d == null) {
                d = xrb.j0;
            }
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(72.0f), getHeight() - 1, xd6.a0 ? getWidth() - hl.M(72.0f) : getWidth(), getHeight() - 1, d);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
