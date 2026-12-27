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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bq6 extends FrameLayout {
    public static it4 y;
    public final ip a;
    public final ip b;
    public final vg0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final krd f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public bq6(Context context, krd krdVar) {
        super(context);
        this.w = 0.0f;
        this.f = krdVar;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        ShapeDrawable I = ord.I(an.M(42.0f), -1);
        this.d = I;
        vg0Var.setBackground(I);
        vg0Var.u(an.M(30.0f), an.M(30.0f));
        boolean z = qo6.a0;
        addView(vg0Var, tzg.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        ip ipVar = new ip(context, true, true, true);
        this.a = ipVar;
        d93 d93Var = d93.h;
        ipVar.b(0.4f, 350L, d93Var);
        ipVar.setScaleProperty(0.6f);
        ipVar.setTextSize(an.M(16.0f));
        ipVar.setEllipsizeByGradient(true);
        qsd.U(ipVar, ord.A6, krdVar);
        ipVar.setTypeface(an.o());
        ipVar.setGravity(qo6.a0 ? 5 : 3);
        ipVar.getDrawable().N = an.q.x;
        e38.i(ipVar);
        boolean z2 = qo6.a0;
        addView(ipVar, tzg.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        ip ipVar2 = new ip(context, true, true, true);
        this.b = ipVar2;
        ipVar2.setScaleProperty(0.6f);
        ipVar2.b(0.4f, 350L, d93Var);
        ipVar2.setTextSize(an.M(14.0f));
        ipVar2.setEllipsizeByGradient(true);
        qsd.U(ipVar2, ord.u6, krdVar);
        ipVar2.setGravity(qo6.a0 ? 5 : 3);
        boolean z3 = qo6.a0;
        addView(ipVar2, tzg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        vg0Var.setAlpha(this.w);
        ipVar.setAlpha(this.w);
        ipVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        ip ipVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = p24.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), ipVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            ipVar.c(charSequence, this.h && !qo6.a0 && z2, true);
        }
        ip ipVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            ipVar2.c(tL_messageMediaVenue.address, this.h && !qo6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        vg0 vg0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                qsd.x(this, mutate, ord.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                kr2 kr2Var = new kr2(ord.I(an.M(42.0f), 0), mutate);
                int M = an.M(42.0f);
                int M2 = an.M(42.0f);
                kr2Var.h = M;
                kr2Var.n = M2;
                int M3 = an.M(24.0f);
                int M4 = an.M(24.0f);
                kr2Var.e = M3;
                kr2Var.f = M4;
                vg0Var.setImageDrawable(kr2Var);
            } else {
                vg0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: aq6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float V1 = an.V1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                bq6 bq6Var = bq6.this;
                bq6Var.w = V1;
                bq6Var.c.setAlpha(V1);
                bq6Var.a.setAlpha(bq6Var.w);
                bq6Var.b.setAlpha(bq6Var.w);
                bq6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        vg0Var.setAlpha(f);
        ipVar.setAlpha(f);
        ipVar2.setAlpha(f);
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

    public vg0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        it4 it4Var = y;
        krd krdVar = this.f;
        if (it4Var == null) {
            it4 it4Var2 = new it4(getContext(), krdVar);
            y = it4Var2;
            it4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        it4 it4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = an.M(56.0f);
        it4Var3.S = measuredWidth;
        it4Var3.T = measuredHeight;
        it4Var3.U = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(an.M(2.0f), g19.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint c = krdVar == null ? null : krdVar.c("paintDivider");
            if (c == null) {
                c = ord.h0;
            }
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(72.0f), getHeight() - 1, qo6.a0 ? getWidth() - an.M(72.0f) : getWidth(), getHeight() - 1, c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
