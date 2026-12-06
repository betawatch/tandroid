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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ph6 extends FrameLayout {
    public static wn4 y;
    public final ao a;
    public final ao b;
    public final gf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final nvb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public ph6(Context context, nvb nvbVar) {
        super(context);
        this.w = 0.0f;
        this.f = nvbVar;
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        ShapeDrawable K = svb.K(ul.M(42.0f), -1);
        this.d = K;
        gf0Var.setBackground(K);
        gf0Var.u(ul.M(30.0f), ul.M(30.0f));
        boolean z = fg6.a0;
        addView(gf0Var, n0f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        ao aoVar = new ao(context, true, true, true);
        this.a = aoVar;
        n63 n63Var = n63.h;
        aoVar.b(0.4f, 350L, n63Var);
        aoVar.setScaleProperty(0.6f);
        aoVar.setTextSize(ul.M(16.0f));
        aoVar.setEllipsizeByGradient(true);
        qwb.U(aoVar, svb.G6, nvbVar);
        aoVar.setTypeface(ul.o());
        aoVar.setGravity(fg6.a0 ? 5 : 3);
        aoVar.getDrawable().N = ul.q.x;
        yt7.i(aoVar);
        boolean z2 = fg6.a0;
        addView(aoVar, n0f.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        ao aoVar2 = new ao(context, true, true, true);
        this.b = aoVar2;
        aoVar2.setScaleProperty(0.6f);
        aoVar2.b(0.4f, 350L, n63Var);
        aoVar2.setTextSize(ul.M(14.0f));
        aoVar2.setEllipsizeByGradient(true);
        qwb.U(aoVar2, svb.A6, nvbVar);
        aoVar2.setGravity(fg6.a0 ? 5 : 3);
        boolean z3 = fg6.a0;
        addView(aoVar2, n0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        gf0Var.setAlpha(this.w);
        aoVar.setAlpha(this.w);
        aoVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        ao aoVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = yx3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), aoVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            aoVar.c(charSequence, this.h && !fg6.a0 && z2, true);
        }
        ao aoVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            aoVar2.c(tL_messageMediaVenue.address, this.h && !fg6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        gf0 gf0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                qwb.x(this, mutate, svb.cj, this.f, PorterDuff.Mode.MULTIPLY);
                uo2 uo2Var = new uo2(svb.K(ul.M(42.0f), 0), mutate);
                int M = ul.M(42.0f);
                int M2 = ul.M(42.0f);
                uo2Var.h = M;
                uo2Var.n = M2;
                int M3 = ul.M(24.0f);
                int M4 = ul.M(24.0f);
                uo2Var.e = M3;
                uo2Var.f = M4;
                gf0Var.setImageDrawable(uo2Var);
            } else {
                gf0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oh6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float T1 = ul.T1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                ph6 ph6Var = ph6.this;
                ph6Var.w = T1;
                ph6Var.c.setAlpha(T1);
                ph6Var.a.setAlpha(ph6Var.w);
                ph6Var.b.setAlpha(ph6Var.w);
                ph6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        gf0Var.setAlpha(f);
        aoVar.setAlpha(f);
        aoVar2.setAlpha(f);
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

    public gf0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wn4 wn4Var = y;
        nvb nvbVar = this.f;
        if (wn4Var == null) {
            wn4 wn4Var2 = new wn4(getContext(), nvbVar);
            y = wn4Var2;
            wn4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        wn4 wn4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = ul.M(56.0f);
        wn4Var3.P = measuredWidth;
        wn4Var3.Q = measuredHeight;
        wn4Var3.R = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(ul.M(2.0f), er8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint e = nvbVar == null ? null : nvbVar.e("paintDivider");
            if (e == null) {
                e = svb.j0;
            }
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(72.0f), getHeight() - 1, fg6.a0 ? getWidth() - ul.M(72.0f) : getWidth(), getHeight() - 1, e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
