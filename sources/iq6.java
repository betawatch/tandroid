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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iq6 extends FrameLayout {
    public static pt4 y;
    public final kp a;
    public final kp b;
    public final yg0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final h8c f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public iq6(Context context, h8c h8cVar) {
        super(context);
        this.w = 0.0f;
        this.f = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        ShapeDrawable I = l8c.I(cn.M(42.0f), -1);
        this.d = I;
        yg0Var.setBackground(I);
        yg0Var.u(cn.M(30.0f), cn.M(30.0f));
        boolean z = xo6.a0;
        addView(yg0Var, mgf.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        kp kpVar = new kp(context, true, true, true);
        this.a = kpVar;
        m93 m93Var = m93.h;
        kpVar.b(0.4f, 350L, m93Var);
        kpVar.setScaleProperty(0.6f);
        kpVar.setTextSize(cn.M(16.0f));
        kpVar.setEllipsizeByGradient(true);
        n9c.U(kpVar, l8c.A6, h8cVar);
        kpVar.setTypeface(cn.o());
        kpVar.setGravity(xo6.a0 ? 5 : 3);
        kpVar.getDrawable().N = cn.q.x;
        j38.i(kpVar);
        boolean z2 = xo6.a0;
        addView(kpVar, mgf.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        kp kpVar2 = new kp(context, true, true, true);
        this.b = kpVar2;
        kpVar2.setScaleProperty(0.6f);
        kpVar2.b(0.4f, 350L, m93Var);
        kpVar2.setTextSize(cn.M(14.0f));
        kpVar2.setEllipsizeByGradient(true);
        n9c.U(kpVar2, l8c.u6, h8cVar);
        kpVar2.setGravity(xo6.a0 ? 5 : 3);
        boolean z3 = xo6.a0;
        addView(kpVar2, mgf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        yg0Var.setAlpha(this.w);
        kpVar.setAlpha(this.w);
        kpVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        kp kpVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = u24.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), kpVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            kpVar.c(charSequence, this.h && !xo6.a0 && z2, true);
        }
        kp kpVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            kpVar2.c(tL_messageMediaVenue.address, this.h && !xo6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        yg0 yg0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                n9c.x(this, mutate, l8c.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                sr2 sr2Var = new sr2(l8c.I(cn.M(42.0f), 0), mutate);
                int M = cn.M(42.0f);
                int M2 = cn.M(42.0f);
                sr2Var.h = M;
                sr2Var.n = M2;
                int M3 = cn.M(24.0f);
                int M4 = cn.M(24.0f);
                sr2Var.e = M3;
                sr2Var.f = M4;
                yg0Var.setImageDrawable(sr2Var);
            } else {
                yg0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hq6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float V1 = cn.V1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                iq6 iq6Var = iq6.this;
                iq6Var.w = V1;
                iq6Var.c.setAlpha(V1);
                iq6Var.a.setAlpha(iq6Var.w);
                iq6Var.b.setAlpha(iq6Var.w);
                iq6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        yg0Var.setAlpha(f);
        kpVar.setAlpha(f);
        kpVar2.setAlpha(f);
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

    public yg0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pt4 pt4Var = y;
        h8c h8cVar = this.f;
        if (pt4Var == null) {
            pt4 pt4Var2 = new pt4(getContext(), h8cVar);
            y = pt4Var2;
            pt4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        pt4 pt4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = cn.M(56.0f);
        pt4Var3.S = measuredWidth;
        pt4Var3.T = measuredHeight;
        pt4Var3.U = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(cn.M(2.0f), j19.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint c = h8cVar == null ? null : h8cVar.c("paintDivider");
            if (c == null) {
                c = l8c.h0;
            }
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(72.0f), getHeight() - 1, xo6.a0 ? getWidth() - cn.M(72.0f) : getWidth(), getHeight() - 1, c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
