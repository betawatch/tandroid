// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gif extends View implements ss7 {
    public static final /* synthetic */ int U = 0;
    public final a61 H;
    public final RectF I;
    public final rq9 J;
    public final a61 K;
    public final ce0 L;
    public final Drawable M;
    public int N;
    public kf7 O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public boolean T;
    public final int a;
    public final wue b;
    public final qca c;
    public long d;
    public ore e;
    public ore f;
    public ore h;
    public final ArrayList n;
    public fif r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public gif(int i, wue wueVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.H = new a61(this);
        this.I = new RectF();
        this.K = new a61(this);
        ce0 ce0Var = new ce0(this, false);
        this.L = ce0Var;
        this.N = -1;
        this.a = i;
        this.b = wueVar;
        this.c = new qca(wueVar);
        rq9 W = ave.W(822083583, 8, 8);
        this.J = W;
        W.setCallback(this);
        ce0Var.p = pm.M(50.0f);
        ce0Var.o = pm.M(13.0f);
        ce0Var.x = false;
        ce0Var.s = pm.M(13.0f);
        ce0Var.h(pm.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.M = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final fif a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.P += pm.M(7.0f);
        }
        fif fifVar = new fif(charSequence, str, z);
        arrayList.add(fifVar);
        this.P += pm.M(14.0f);
        this.w = Math.max(this.w, fifVar.a.c);
        this.x = Math.max(this.x, fifVar.b.c + (z ? pm.M(38.0f) : 0));
        return fifVar;
    }

    public final void b(long j, nnc nncVar) {
        s8d b2;
        t8d c2;
        float f;
        ymb ymbVar;
        this.d = j;
        this.Q = 0.0f;
        this.P = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i = (int) (pm.q.x * 0.95f);
        this.P += pm.M(14.0f);
        ore oreVar = new ore(nth.k(zhf.w0, j), 14.0f, pm.o());
        this.e = oreVar;
        this.P = oreVar.h() + pm.M(3.0f) + this.P;
        int i2 = this.a;
        ore oreVar2 = new ore(rf6.M0(uv2.r(i2).x(j) ? 2131751724 : 2131751723, null), 14.0f, null);
        this.f = oreVar2;
        this.P = oreVar2.h() + pm.M(11.0f) + this.P;
        if (nncVar != null && nncVar.phone_country != null) {
            String M0 = rf6.M0(2131751720, null);
            String str = nncVar.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = rf6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = rf6.i0(2131751719, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pm.M(12.0f));
            a(wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (nncVar != null && nncVar.registration_month != null) {
            String M02 = rf6.M0(2131751718, null);
            String str2 = nncVar.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = rf6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            b2 = null;
            c2 = null;
        } else {
            b2 = gg7.w1(i2).b2(Long.valueOf(j));
            c2 = gg7.w1(i2).c2(j);
        }
        if (c2 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            gg7.w1(i2).r3(0, gg7.w1(i2).b2(Long.valueOf(j)), true);
        }
        if (c2 != null) {
            kf7 R0 = gg7.w1(i2).R0(j);
            this.O = R0;
            int max = Math.max(c2.common_chats_count, R0.g);
            if (max > 0) {
                this.r = a(rf6.G(max, "Groups", new Object[0]), rf6.M0(2131751725, null), true);
                int min = Math.min(3, this.O.e.size());
                ce0 ce0Var = this.L;
                ce0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.O.e.size()); i3++) {
                    ce0Var.j(i3, i2, (TLObject) this.O.e.get(i3));
                }
                ce0Var.a(true, true);
            } else {
                this.O = null;
                this.r = null;
            }
        } else {
            this.O = null;
            this.r = null;
        }
        this.s = this.w + pm.M(7.66f) + this.x;
        if (b2 == null || b2.verified || iif.C(b2.id)) {
            this.h = null;
            this.P += pm.M(f);
        } else if (b2.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            fn2 fn2Var = new fn2(R.drawable.filled_info, 0);
            fn2Var.L = 0.55f;
            fn2Var.M = -0.55f;
            float M = pm.M(1.0f);
            float M2 = pm.M(-1.0f);
            fn2Var.r = M;
            fn2Var.s = M2;
            spannableStringBuilder2.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131751721, null));
            this.h = new ore(spannableStringBuilder2, 12.0f, null);
            this.P = this.h.h() + pm.M(12.0f) + pm.M(15.33f) + this.P;
        } else if (c2 == null || (ymbVar = c2.bot_verification) == null) {
            this.h = null;
            this.P += pm.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.h = new ore(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new pn(ymbVar.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(z77.i0(ymbVar.description, false));
            ore oreVar3 = new ore(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            oreVar3.a();
            oreVar3.l(5);
            Point point = pm.q;
            oreVar3.o(Math.min(point.x, point.y) * 0.5f);
            oreVar3.q(this);
            this.h = oreVar3;
            this.P = this.h.h() + pm.M(12.0f) + pm.M(15.33f) + this.P;
        }
        float max2 = Math.max(this.Q, this.e.j());
        this.Q = max2;
        float max3 = Math.max(max2, this.f.j());
        this.Q = max3;
        float max4 = Math.max(max3, this.s);
        this.Q = max4;
        this.Q = Math.min(max4 + pm.M(32.0f), i);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, gg7.w1(i4).F1(this.d));
                return;
            }
            return;
        }
        if (i == ws7.V3 && ((Long) objArr[0]).longValue() == this.d) {
            kf7 R0 = gg7.w1(i4).R0(this.d);
            this.O = R0;
            int i5 = R0.g;
            fif fifVar = this.r;
            if (fifVar == null || i5 <= 0) {
                b(this.d, gg7.w1(i4).F1(this.d));
                requestLayout();
            } else {
                fifVar.b = new ore(rf6.G(i5, "Groups", new Object[0]), 12.0f, pm.o());
                int min = Math.min(3, this.O.e.size());
                ce0 ce0Var = this.L;
                ce0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.O.e.size()); i6++) {
                    ce0Var.j(i6, i4, (TLObject) this.O.e.get(i6));
                }
                ce0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ws7.f(i).b(this, ws7.G0);
        ws7.f(i).b(this, ws7.V3);
        this.L.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ws7.f(i).n(this, ws7.G0);
        ws7.f(i).n(this, ws7.V3);
        this.L.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        wue wueVar = this.b;
        int u0 = ave.h1(wueVar) ? ave.u0(ave.za, wueVar) : -1;
        int i = this.N;
        Drawable drawable = this.M;
        if (i != u0) {
            this.N = u0;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        canvas.save();
        float f2 = 2.0f;
        float width = getWidth() / 2.0f;
        float width2 = (getWidth() - this.Q) / 2.0f;
        float height = (getHeight() - this.P) / 2.0f;
        float width3 = (getWidth() + this.Q) / 2.0f;
        float height2 = (getHeight() + this.P) / 2.0f;
        RectF rectF = this.y;
        rectF.set(width2, height, width3, height2);
        float a = this.H.a(0.025f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int measuredWidth = getMeasuredWidth();
        int i2 = this.S;
        float x = getX();
        float f3 = this.R;
        qca qcaVar = this.c;
        qcaVar.c(measuredWidth, i2, x, f3);
        float f4 = 16.0f;
        float f5 = 1.0f;
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), qcaVar.b(1.0f, 1));
        float f6 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.P) / 2.0f);
        float x2 = vp1.x(getHeight(), this.P, 2.0f, 0.0f);
        float f7 = 14.0f;
        canvas.translate(0.0f, pm.M(14.0f));
        float M = x2 + pm.M(14.0f);
        ore oreVar = this.e;
        oreVar.p = this.Q - pm.M(32.0f);
        oreVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, u0, canvas);
        canvas.translate(0.0f, this.e.h() + pm.M(3.0f));
        float h = this.e.h() + pm.M(3.0f) + M;
        ore oreVar2 = this.f;
        oreVar2.p = this.Q - pm.M(32.0f);
        oreVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, u0, canvas);
        canvas.translate(0.0f, this.f.h() + pm.M(11.0f));
        float h2 = this.f.h() + pm.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f6, pm.M(7.0f));
                h2 += pm.M(7.0f);
            }
            canvas.save();
            fif fifVar = (fif) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.Q / f2)) + pm.M(f4) + this.w;
            float f9 = h2;
            ore oreVar3 = fifVar.a;
            float f10 = f7;
            boolean z = fifVar.c;
            float f11 = f4;
            RectF rectF2 = fifVar.d;
            float f12 = f5;
            float f13 = M2 - oreVar3.c;
            float M3 = (width - (this.Q / f8)) + pm.M(f11) + this.w + pm.M(7.66f);
            oreVar3.p = (M3 - f13) - pm.M(7.66f);
            int i4 = i3;
            oreVar3.c(f13, oreVar3.h() / f8, 0.7f, u0, canvas);
            float M4 = (width - (this.Q / f8)) + pm.M(f11) + this.w + pm.M(7.66f);
            float M5 = (width - (this.Q / f8)) + pm.M(f11) + this.w + pm.M(7.66f) + fifVar.b.c;
            ce0 ce0Var = this.L;
            rectF2.set(M4, f9, M5 + (z ? ce0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + pm.M(5.0f) : 0.0f), fifVar.b.h() + f9);
            if (this.r == fifVar) {
                RectF rectF3 = this.I;
                rectF3.set(rectF2);
                rectF3.inset(-pm.M(4.0f), -pm.M(f8));
                float a2 = this.K.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), fifVar.b.h() / f8);
                rq9 rq9Var = this.J;
                if (rq9Var != null) {
                    rq9Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    rq9Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            ore oreVar4 = fifVar.b;
            oreVar4.p = (((this.Q / f8) + width) - pm.M(8.0f)) - M3;
            oreVar4.c(M3, fifVar.b.h() / f8, 1.0f, u0, canvas);
            if (z) {
                canvas.save();
                canvas.translate((width - (this.Q / f8)) + pm.M(f11) + this.w + pm.M(7.66f) + fifVar.b.c + pm.M(f), pm.M(f12));
                ce0Var.g(canvas);
                canvas.translate(ce0Var.A + pm.M(f12), pm.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, pm.M(f10));
            h2 = pm.M(f10) + f9;
            i3 = i4 + 1;
            f2 = f8;
            f7 = f10;
            f4 = f11;
            f5 = f12;
            f6 = 0.0f;
        }
        float f14 = f2;
        if (this.h != null) {
            canvas.translate(0.0f, pm.M(12.0f));
            ore oreVar5 = this.h;
            if (oreVar5.f > 1) {
                oreVar5.c(width - (oreVar5.j() / f14), 0.0f, 0.7f, u0, canvas);
            } else {
                oreVar5.p = this.Q - pm.M(32.0f);
                oreVar5.c(width - (this.h.j() / f14), this.h.h() / f14, 0.7f, u0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), zo6.f(16.0f, (int) this.P, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fr1 fr1Var;
        boolean z = this.r != null && this.I.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.y.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        rq9 rq9Var = this.J;
        a61 a61Var = this.K;
        a61 a61Var2 = this.H;
        if (action == 0) {
            a61Var2.c(z2);
            a61Var.c(z);
            rq9Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (a61Var2.i) {
                e T = LaunchActivity.T();
                if ((T instanceof wu1) && (fr1Var = ((wu1) T).t1) != null) {
                    fr1Var.e(true, false);
                }
            } else if (a61Var.i) {
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    Bundle bundle = new Bundle();
                    long j = this.d;
                    if (j >= 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putBoolean("open_common", true);
                    T2.presentFragment(new ProfileActivity(bundle, null));
                }
                invalidate();
            }
            a61Var.c(false);
            a61Var2.c(false);
            rq9Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            a61Var.c(false);
            a61Var2.c(false);
            rq9Var.setState(new int[0]);
        }
        return a61Var.i || a61Var2.i;
    }

    public void setAnimating(boolean z) {
        this.T = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.J || super.verifyDrawable(drawable);
    }
}
