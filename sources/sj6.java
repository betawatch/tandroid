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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sj6 extends FrameLayout {
    public static ro4 y;
    public final jo a;
    public final jo b;
    public final mf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final ayb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public sj6(Context context, ayb aybVar) {
        super(context);
        this.w = 0.0f;
        this.f = aybVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        ShapeDrawable H = eyb.H(bm.M(42.0f), -1);
        this.d = H;
        mf0Var.setBackground(H);
        mf0Var.u(bm.M(30.0f), bm.M(30.0f));
        boolean z = ii6.a0;
        addView(mf0Var, j3f.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        jo joVar = new jo(context, true, true, true);
        this.a = joVar;
        f73 f73Var = f73.h;
        joVar.b(0.4f, 350L, f73Var);
        joVar.setScaleProperty(0.6f);
        joVar.setTextSize(bm.M(16.0f));
        joVar.setEllipsizeByGradient(true);
        gzb.U(joVar, eyb.A6, aybVar);
        joVar.setTypeface(bm.o());
        joVar.setGravity(ii6.a0 ? 5 : 3);
        joVar.getDrawable().N = bm.q.x;
        sv7.i(joVar);
        boolean z2 = ii6.a0;
        addView(joVar, j3f.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        jo joVar2 = new jo(context, true, true, true);
        this.b = joVar2;
        joVar2.setScaleProperty(0.6f);
        joVar2.b(0.4f, 350L, f73Var);
        joVar2.setTextSize(bm.M(14.0f));
        joVar2.setEllipsizeByGradient(true);
        gzb.U(joVar2, eyb.u6, aybVar);
        joVar2.setGravity(ii6.a0 ? 5 : 3);
        boolean z3 = ii6.a0;
        addView(joVar2, j3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        mf0Var.setAlpha(this.w);
        joVar.setAlpha(this.w);
        joVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        jo joVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = ry3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), joVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            joVar.c(charSequence, this.h && !ii6.a0 && z2, true);
        }
        jo joVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            joVar2.c(tL_messageMediaVenue.address, this.h && !ii6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        mf0 mf0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                gzb.x(this, mutate, eyb.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                lp2 lp2Var = new lp2(eyb.H(bm.M(42.0f), 0), mutate);
                int M = bm.M(42.0f);
                int M2 = bm.M(42.0f);
                lp2Var.h = M;
                lp2Var.n = M2;
                int M3 = bm.M(24.0f);
                int M4 = bm.M(24.0f);
                lp2Var.e = M3;
                lp2Var.f = M4;
                mf0Var.setImageDrawable(lp2Var);
            } else {
                mf0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rj6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float U1 = bm.U1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                sj6 sj6Var = sj6.this;
                sj6Var.w = U1;
                sj6Var.c.setAlpha(U1);
                sj6Var.a.setAlpha(sj6Var.w);
                sj6Var.b.setAlpha(sj6Var.w);
                sj6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        mf0Var.setAlpha(f);
        joVar.setAlpha(f);
        joVar2.setAlpha(f);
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

    public mf0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ro4 ro4Var = y;
        ayb aybVar = this.f;
        if (ro4Var == null) {
            ro4 ro4Var2 = new ro4(getContext(), aybVar);
            y = ro4Var2;
            ro4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        ro4 ro4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = bm.M(56.0f);
        ro4Var3.P = measuredWidth;
        ro4Var3.Q = measuredHeight;
        ro4Var3.R = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(bm.M(2.0f), dt8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint c = aybVar == null ? null : aybVar.c("paintDivider");
            if (c == null) {
                c = eyb.h0;
            }
            canvas.drawLine(ii6.a0 ? 0.0f : bm.M(72.0f), getHeight() - 1, ii6.a0 ? getWidth() - bm.M(72.0f) : getWidth(), getHeight() - 1, c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
