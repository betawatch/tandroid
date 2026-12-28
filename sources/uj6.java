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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uj6 extends FrameLayout {
    public static kp4 y;
    public final vo a;
    public final vo b;
    public final cg0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final wie f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public uj6(Context context, wie wieVar) {
        super(context);
        this.w = 0.0f;
        this.f = wieVar;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        ShapeDrawable I = aje.I(nm.M(42.0f), -1);
        this.d = I;
        cg0Var.setBackground(I);
        cg0Var.u(nm.M(30.0f), nm.M(30.0f));
        boolean z = ki6.a0;
        addView(cg0Var, nqh.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        vo voVar = new vo(context, true, true, true);
        this.a = voVar;
        h63 h63Var = h63.h;
        voVar.b(0.4f, 350L, h63Var);
        voVar.setScaleProperty(0.6f);
        voVar.setTextSize(nm.M(16.0f));
        voVar.setEllipsizeByGradient(true);
        cke.U(voVar, aje.A6, wieVar);
        voVar.setTypeface(nm.o());
        voVar.setGravity(ki6.a0 ? 5 : 3);
        voVar.getDrawable().N = nm.q.x;
        yv7.i(voVar);
        boolean z2 = ki6.a0;
        addView(voVar, nqh.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        vo voVar2 = new vo(context, true, true, true);
        this.b = voVar2;
        voVar2.setScaleProperty(0.6f);
        voVar2.b(0.4f, 350L, h63Var);
        voVar2.setTextSize(nm.M(14.0f));
        voVar2.setEllipsizeByGradient(true);
        cke.U(voVar2, aje.u6, wieVar);
        voVar2.setGravity(ki6.a0 ? 5 : 3);
        boolean z3 = ki6.a0;
        addView(voVar2, nqh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        cg0Var.setAlpha(this.w);
        voVar.setAlpha(this.w);
        voVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        vo voVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = nz3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), voVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            voVar.c(charSequence, this.h && !ki6.a0 && z2, true);
        }
        vo voVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            voVar2.c(tL_messageMediaVenue.address, this.h && !ki6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        cg0 cg0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                cke.x(this, mutate, aje.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                vo2 vo2Var = new vo2(aje.I(nm.M(42.0f), 0), mutate);
                int M = nm.M(42.0f);
                int M2 = nm.M(42.0f);
                vo2Var.h = M;
                vo2Var.n = M2;
                int M3 = nm.M(24.0f);
                int M4 = nm.M(24.0f);
                vo2Var.e = M3;
                vo2Var.f = M4;
                cg0Var.setImageDrawable(vo2Var);
            } else {
                cg0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tj6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float V1 = nm.V1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                uj6 uj6Var = uj6.this;
                uj6Var.w = V1;
                uj6Var.c.setAlpha(V1);
                uj6Var.a.setAlpha(uj6Var.w);
                uj6Var.b.setAlpha(uj6Var.w);
                uj6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        cg0Var.setAlpha(f);
        voVar.setAlpha(f);
        voVar2.setAlpha(f);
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

    public cg0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kp4 kp4Var = y;
        wie wieVar = this.f;
        if (kp4Var == null) {
            kp4 kp4Var2 = new kp4(getContext(), wieVar);
            y = kp4Var2;
            kp4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        kp4 kp4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = nm.M(56.0f);
        kp4Var3.S = measuredWidth;
        kp4Var3.T = measuredHeight;
        kp4Var3.U = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(nm.M(2.0f), vs8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint c = wieVar == null ? null : wieVar.c("paintDivider");
            if (c == null) {
                c = aje.h0;
            }
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(72.0f), getHeight() - 1, ki6.a0 ? getWidth() - nm.M(72.0f) : getWidth(), getHeight() - 1, c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
