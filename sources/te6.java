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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class te6 extends FrameLayout {
    public static fl4 y;
    public final xo a;
    public final xo b;
    public final vf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final ave f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public te6(Context context, ave aveVar) {
        super(context);
        this.w = 0.0f;
        this.f = aveVar;
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        ShapeDrawable I = eve.I(pm.M(42.0f), -1);
        this.d = I;
        vf0Var.setBackground(I);
        vf0Var.u(pm.M(30.0f), pm.M(30.0f));
        boolean z = md6.a0;
        addView(vf0Var, f2i.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        xo xoVar = new xo(context, true, true, true);
        this.a = xoVar;
        q33 q33Var = q33.h;
        xoVar.b(0.4f, 350L, q33Var);
        xoVar.setScaleProperty(0.6f);
        xoVar.setTextSize(pm.M(16.0f));
        xoVar.setEllipsizeByGradient(true);
        fwe.U(xoVar, eve.A6, aveVar);
        xoVar.setTypeface(pm.o());
        xoVar.setGravity(md6.a0 ? 5 : 3);
        xoVar.getDrawable().N = pm.q.x;
        jq7.i(xoVar);
        boolean z2 = md6.a0;
        addView(xoVar, f2i.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        xo xoVar2 = new xo(context, true, true, true);
        this.b = xoVar2;
        xoVar2.setScaleProperty(0.6f);
        xoVar2.b(0.4f, 350L, q33Var);
        xoVar2.setTextSize(pm.M(14.0f));
        xoVar2.setEllipsizeByGradient(true);
        fwe.U(xoVar2, eve.u6, aveVar);
        xoVar2.setGravity(md6.a0 ? 5 : 3);
        boolean z3 = md6.a0;
        addView(xoVar2, f2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        vf0Var.setAlpha(this.w);
        xoVar.setAlpha(this.w);
        xoVar2.setAlpha(this.w);
    }

    public final void a(gfc gfcVar, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        xo xoVar = this.a;
        if (gfcVar != null) {
            if (TextUtils.equals(this.r, gfcVar.emoji) && TextUtils.equals(this.s, gfcVar.title)) {
                charSequence = this.n;
            } else {
                charSequence = gfcVar.title;
                if (!TextUtils.isEmpty(gfcVar.emoji)) {
                    charSequence = lw3.m(gfcVar.emoji + " " + ((Object) charSequence), xoVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = gfcVar.emoji;
                this.s = gfcVar.title;
                this.n = charSequence;
            }
            xoVar.c(charSequence, this.h && !md6.a0 && z2, true);
        }
        xo xoVar2 = this.b;
        if (gfcVar != null) {
            xoVar2.c(gfcVar.address, this.h && !md6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        vf0 vf0Var = this.c;
        if (gfcVar != null && (str = gfcVar.icon) != null) {
            if ("pin".equals(str) || "city".equals(gfcVar.icon) || "country".equals(gfcVar.icon) || gfcVar.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(gfcVar.icon) ? R.drawable.location_city : "country".equals(gfcVar.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                fwe.x(this, mutate, eve.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                mm2 mm2Var = new mm2(eve.I(pm.M(42.0f), 0), mutate);
                int M = pm.M(42.0f);
                int M2 = pm.M(42.0f);
                mm2Var.h = M;
                mm2Var.n = M2;
                int M3 = pm.M(24.0f);
                int M4 = pm.M(24.0f);
                mm2Var.e = M3;
                mm2Var.f = M4;
                vf0Var.setImageDrawable(mm2Var);
            } else {
                vf0Var.p(gfcVar.icon, null, null);
            }
        }
        this.d.getPaint().setColor(i3);
        setWillNotDraw(false);
        setClickable(gfcVar == null);
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z3 = gfcVar == null;
        final float f = this.w;
        final float f2 = z3 ? 0.0f : 1.0f;
        final long abs = (long) (Math.abs(f - f2) * 150.0f);
        this.x = ValueAnimator.ofFloat(f, f2);
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: se6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float V1 = pm.V1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                te6 te6Var = te6.this;
                te6Var.w = V1;
                te6Var.c.setAlpha(V1);
                te6Var.a.setAlpha(te6Var.w);
                te6Var.b.setAlpha(te6Var.w);
                te6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        vf0Var.setAlpha(f);
        xoVar.setAlpha(f);
        xoVar2.setAlpha(f);
        try {
            try {
                if (gfcVar == null) {
                    setContentDescription(null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (gfcVar != null && !TextUtils.isEmpty(gfcVar.title)) {
                        sb.append(gfcVar.title);
                    }
                    String str2 = gfcVar != null ? gfcVar.address : null;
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

    public vf0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fl4 fl4Var = y;
        ave aveVar = this.f;
        if (fl4Var == null) {
            fl4 fl4Var2 = new fl4(getContext(), aveVar);
            y = fl4Var2;
            fl4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        fl4 fl4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = pm.M(56.0f);
        fl4Var3.S = measuredWidth;
        fl4Var3.T = measuredHeight;
        fl4Var3.U = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(pm.M(2.0f), qm8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint c = aveVar == null ? null : aveVar.c("paintDivider");
            if (c == null) {
                c = eve.h0;
            }
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(72.0f), getHeight() - 1, md6.a0 ? getWidth() - pm.M(72.0f) : getWidth(), getHeight() - 1, c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
