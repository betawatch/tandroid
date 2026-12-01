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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class eg6 extends FrameLayout {
    public static rm4 y;
    public final hn a;
    public final hn b;
    public final ne0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final atb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public eg6(Context context, atb atbVar) {
        super(context);
        this.w = 0.0f;
        this.f = atbVar;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ShapeDrawable K = etb.K(gl.M(42.0f), -1);
        this.d = K;
        ne0Var.setBackground(K);
        ne0Var.u(gl.M(30.0f), gl.M(30.0f));
        boolean z = ue6.a0;
        addView(ne0Var, vxe.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        hn hnVar = new hn(context, true, true, true);
        this.a = hnVar;
        q53 q53Var = q53.h;
        hnVar.b(0.4f, 350L, q53Var);
        hnVar.setScaleProperty(0.6f);
        hnVar.setTextSize(gl.M(16.0f));
        hnVar.setEllipsizeByGradient(true);
        cub.U(hnVar, etb.G6, atbVar);
        hnVar.setTypeface(gl.o());
        hnVar.setGravity(ue6.a0 ? 5 : 3);
        hnVar.getDrawable().N = gl.q.x;
        or7.i(hnVar);
        boolean z2 = ue6.a0;
        addView(hnVar, vxe.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        hn hnVar2 = new hn(context, true, true, true);
        this.b = hnVar2;
        hnVar2.setScaleProperty(0.6f);
        hnVar2.b(0.4f, 350L, q53Var);
        hnVar2.setTextSize(gl.M(14.0f));
        hnVar2.setEllipsizeByGradient(true);
        cub.U(hnVar2, etb.A6, atbVar);
        hnVar2.setGravity(ue6.a0 ? 5 : 3);
        boolean z3 = ue6.a0;
        addView(hnVar2, vxe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        ne0Var.setAlpha(this.w);
        hnVar.setAlpha(this.w);
        hnVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        hn hnVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = yw3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), hnVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            hnVar.c(charSequence, this.h && !ue6.a0 && z2, true);
        }
        hn hnVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            hnVar2.c(tL_messageMediaVenue.address, this.h && !ue6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        ne0 ne0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                cub.x(this, mutate, etb.ej, this.f, PorterDuff.Mode.MULTIPLY);
                co2 co2Var = new co2(etb.K(gl.M(42.0f), 0), mutate);
                int M = gl.M(42.0f);
                int M2 = gl.M(42.0f);
                co2Var.h = M;
                co2Var.n = M2;
                int M3 = gl.M(24.0f);
                int M4 = gl.M(24.0f);
                co2Var.e = M3;
                co2Var.f = M4;
                ne0Var.setImageDrawable(co2Var);
            } else {
                ne0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dg6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float S1 = gl.S1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                eg6 eg6Var = eg6.this;
                eg6Var.w = S1;
                eg6Var.c.setAlpha(S1);
                eg6Var.a.setAlpha(eg6Var.w);
                eg6Var.b.setAlpha(eg6Var.w);
                eg6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        ne0Var.setAlpha(f);
        hnVar.setAlpha(f);
        hnVar2.setAlpha(f);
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

    public ne0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        rm4 rm4Var = y;
        atb atbVar = this.f;
        if (rm4Var == null) {
            rm4 rm4Var2 = new rm4(getContext(), atbVar);
            y = rm4Var2;
            rm4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        rm4 rm4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = gl.M(56.0f);
        rm4Var3.P = measuredWidth;
        rm4Var3.Q = measuredHeight;
        rm4Var3.R = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(gl.M(2.0f), zo8.D(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint e = atbVar == null ? null : atbVar.e("paintDivider");
            if (e == null) {
                e = etb.j0;
            }
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(72.0f), getHeight() - 1, ue6.a0 ? getWidth() - gl.M(72.0f) : getWidth(), getHeight() - 1, e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
