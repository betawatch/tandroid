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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kh6 extends FrameLayout {
    public static vn4 y;
    public final vn a;
    public final vn b;
    public final bf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final hvb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public kh6(Context context, hvb hvbVar) {
        super(context);
        this.w = 0.0f;
        this.f = hvbVar;
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        ShapeDrawable K = lvb.K(pl.M(42.0f), -1);
        this.d = K;
        bf0Var.setBackground(K);
        bf0Var.u(pl.M(30.0f), pl.M(30.0f));
        boolean z = ag6.a0;
        addView(bf0Var, j0f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        vn vnVar = new vn(context, true, true, true);
        this.a = vnVar;
        j63 j63Var = j63.h;
        vnVar.b(0.4f, 350L, j63Var);
        vnVar.setScaleProperty(0.6f);
        vnVar.setTextSize(pl.M(16.0f));
        vnVar.setEllipsizeByGradient(true);
        jwb.U(vnVar, lvb.G6, hvbVar);
        vnVar.setTypeface(pl.o());
        vnVar.setGravity(ag6.a0 ? 5 : 3);
        vnVar.getDrawable().N = pl.q.x;
        rt7.i(vnVar);
        boolean z2 = ag6.a0;
        addView(vnVar, j0f.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        vn vnVar2 = new vn(context, true, true, true);
        this.b = vnVar2;
        vnVar2.setScaleProperty(0.6f);
        vnVar2.b(0.4f, 350L, j63Var);
        vnVar2.setTextSize(pl.M(14.0f));
        vnVar2.setEllipsizeByGradient(true);
        jwb.U(vnVar2, lvb.A6, hvbVar);
        vnVar2.setGravity(ag6.a0 ? 5 : 3);
        boolean z3 = ag6.a0;
        addView(vnVar2, j0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        bf0Var.setAlpha(this.w);
        vnVar.setAlpha(this.w);
        vnVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        vn vnVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = ux3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), vnVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            vnVar.c(charSequence, this.h && !ag6.a0 && z2, true);
        }
        vn vnVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            vnVar2.c(tL_messageMediaVenue.address, this.h && !ag6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        bf0 bf0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                jwb.x(this, mutate, lvb.ej, this.f, PorterDuff.Mode.MULTIPLY);
                qo2 qo2Var = new qo2(lvb.K(pl.M(42.0f), 0), mutate);
                int M = pl.M(42.0f);
                int M2 = pl.M(42.0f);
                qo2Var.h = M;
                qo2Var.n = M2;
                int M3 = pl.M(24.0f);
                int M4 = pl.M(24.0f);
                qo2Var.e = M3;
                qo2Var.f = M4;
                bf0Var.setImageDrawable(qo2Var);
            } else {
                bf0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jh6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float T1 = pl.T1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                kh6 kh6Var = kh6.this;
                kh6Var.w = T1;
                kh6Var.c.setAlpha(T1);
                kh6Var.a.setAlpha(kh6Var.w);
                kh6Var.b.setAlpha(kh6Var.w);
                kh6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        bf0Var.setAlpha(f);
        vnVar.setAlpha(f);
        vnVar2.setAlpha(f);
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

    public bf0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vn4 vn4Var = y;
        hvb hvbVar = this.f;
        if (vn4Var == null) {
            vn4 vn4Var2 = new vn4(getContext(), hvbVar);
            y = vn4Var2;
            vn4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        vn4 vn4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = pl.M(56.0f);
        vn4Var3.P = measuredWidth;
        vn4Var3.Q = measuredHeight;
        vn4Var3.R = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(pl.M(2.0f), xq8.D(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint e = hvbVar == null ? null : hvbVar.e("paintDivider");
            if (e == null) {
                e = lvb.j0;
            }
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(72.0f), getHeight() - 1, ag6.a0 ? getWidth() - pl.M(72.0f) : getWidth(), getHeight() - 1, e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
