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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ti6 extends FrameLayout {
    public static ao4 y;
    public final io a;
    public final io b;
    public final lf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final ewb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public ti6(Context context, ewb ewbVar) {
        super(context);
        this.w = 0.0f;
        this.f = ewbVar;
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        ShapeDrawable K = jwb.K(am.M(42.0f), -1);
        this.d = K;
        lf0Var.setBackground(K);
        lf0Var.u(am.M(30.0f), am.M(30.0f));
        boolean z = jh6.a0;
        addView(lf0Var, b1f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        io ioVar = new io(context, true, true, true);
        this.a = ioVar;
        r63 r63Var = r63.h;
        ioVar.b(0.4f, 350L, r63Var);
        ioVar.setScaleProperty(0.6f);
        ioVar.setTextSize(am.M(16.0f));
        ioVar.setEllipsizeByGradient(true);
        hxb.U(ioVar, jwb.G6, ewbVar);
        ioVar.setTypeface(am.o());
        ioVar.setGravity(jh6.a0 ? 5 : 3);
        ioVar.getDrawable().N = am.q.x;
        ru7.i(ioVar);
        boolean z2 = jh6.a0;
        addView(ioVar, b1f.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        io ioVar2 = new io(context, true, true, true);
        this.b = ioVar2;
        ioVar2.setScaleProperty(0.6f);
        ioVar2.b(0.4f, 350L, r63Var);
        ioVar2.setTextSize(am.M(14.0f));
        ioVar2.setEllipsizeByGradient(true);
        hxb.U(ioVar2, jwb.A6, ewbVar);
        ioVar2.setGravity(jh6.a0 ? 5 : 3);
        boolean z3 = jh6.a0;
        addView(ioVar2, b1f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        lf0Var.setAlpha(this.w);
        ioVar.setAlpha(this.w);
        ioVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        io ioVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = ay3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), ioVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            ioVar.c(charSequence, this.h && !jh6.a0 && z2, true);
        }
        io ioVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            ioVar2.c(tL_messageMediaVenue.address, this.h && !jh6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        lf0 lf0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                hxb.x(this, mutate, jwb.cj, this.f, PorterDuff.Mode.MULTIPLY);
                zo2 zo2Var = new zo2(jwb.K(am.M(42.0f), 0), mutate);
                int M = am.M(42.0f);
                int M2 = am.M(42.0f);
                zo2Var.h = M;
                zo2Var.n = M2;
                int M3 = am.M(24.0f);
                int M4 = am.M(24.0f);
                zo2Var.e = M3;
                zo2Var.f = M4;
                lf0Var.setImageDrawable(zo2Var);
            } else {
                lf0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: si6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float U1 = am.U1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                ti6 ti6Var = ti6.this;
                ti6Var.w = U1;
                ti6Var.c.setAlpha(U1);
                ti6Var.a.setAlpha(ti6Var.w);
                ti6Var.b.setAlpha(ti6Var.w);
                ti6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        lf0Var.setAlpha(f);
        ioVar.setAlpha(f);
        ioVar2.setAlpha(f);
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

    public lf0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ao4 ao4Var = y;
        ewb ewbVar = this.f;
        if (ao4Var == null) {
            ao4 ao4Var2 = new ao4(getContext(), ewbVar);
            y = ao4Var2;
            ao4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        ao4 ao4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = am.M(56.0f);
        ao4Var3.P = measuredWidth;
        ao4Var3.Q = measuredHeight;
        ao4Var3.R = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(am.M(2.0f), zr8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint e = ewbVar == null ? null : ewbVar.e("paintDivider");
            if (e == null) {
                e = jwb.j0;
            }
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(72.0f), getHeight() - 1, jh6.a0 ? getWidth() - am.M(72.0f) : getWidth(), getHeight() - 1, e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
