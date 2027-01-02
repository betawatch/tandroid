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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fif extends View implements fq7 {
    public static final /* synthetic */ int U = 0;
    public final u51 H;
    public final RectF I;
    public final km9 J;
    public final u51 K;
    public final be0 L;
    public final Drawable M;
    public int N;
    public vc7 O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public boolean T;
    public final int a;
    public final ave b;
    public final d8a c;
    public long d;
    public tre e;
    public tre f;
    public tre h;
    public final ArrayList n;
    public eif r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public fif(int i, ave aveVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.H = new u51(this);
        this.I = new RectF();
        this.K = new u51(this);
        be0 be0Var = new be0(this, false);
        this.L = be0Var;
        this.N = -1;
        this.a = i;
        this.b = aveVar;
        this.c = new d8a(aveVar);
        km9 W = eve.W(822083583, 8, 8);
        this.J = W;
        W.setCallback(this);
        be0Var.p = pm.M(50.0f);
        be0Var.o = pm.M(13.0f);
        be0Var.x = false;
        be0Var.s = pm.M(13.0f);
        be0Var.h(pm.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.M = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final eif a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.P += pm.M(7.0f);
        }
        eif eifVar = new eif(charSequence, str, z);
        arrayList.add(eifVar);
        this.P += pm.M(14.0f);
        this.w = Math.max(this.w, eifVar.a.c);
        this.x = Math.max(this.x, eifVar.b.c + (z ? pm.M(38.0f) : 0));
        return eifVar;
    }

    public final void b(long j, kmc kmcVar) {
        w8d b2;
        x8d c2;
        float f;
        phb phbVar;
        this.d = j;
        this.Q = 0.0f;
        this.P = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i = (int) (pm.q.x * 0.95f);
        this.P += pm.M(14.0f);
        tre treVar = new tre(pth.k(yhf.w0, j), 14.0f, pm.o());
        this.e = treVar;
        this.P = treVar.h() + pm.M(3.0f) + this.P;
        int i2 = this.a;
        tre treVar2 = new tre(md6.M0(wu2.r(i2).x(j) ? 2131751724 : 2131751723, null), 14.0f, null);
        this.f = treVar2;
        this.P = treVar2.h() + pm.M(11.0f) + this.P;
        if (kmcVar != null && kmcVar.phone_country != null) {
            String M0 = md6.M0(2131751720, null);
            String str = kmcVar.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = md6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = md6.i0(2131751719, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pm.M(12.0f));
            a(lw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (kmcVar != null && kmcVar.registration_month != null) {
            String M02 = md6.M0(2131751718, null);
            String str2 = kmcVar.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = md6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            b2 = null;
            c2 = null;
        } else {
            b2 = rd7.w1(i2).b2(Long.valueOf(j));
            c2 = rd7.w1(i2).c2(j);
        }
        if (c2 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            rd7.w1(i2).r3(0, rd7.w1(i2).b2(Long.valueOf(j)), true);
        }
        if (c2 != null) {
            vc7 R0 = rd7.w1(i2).R0(j);
            this.O = R0;
            int max = Math.max(c2.common_chats_count, R0.g);
            if (max > 0) {
                this.r = a(md6.G(max, "Groups", new Object[0]), md6.M0(2131751725, null), true);
                int min = Math.min(3, this.O.e.size());
                be0 be0Var = this.L;
                be0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.O.e.size()); i3++) {
                    be0Var.j(i3, i2, (TLObject) this.O.e.get(i3));
                }
                be0Var.a(true, true);
            } else {
                this.O = null;
                this.r = null;
            }
        } else {
            this.O = null;
            this.r = null;
        }
        this.s = this.w + pm.M(7.66f) + this.x;
        if (b2 == null || b2.verified || hif.C(b2.id)) {
            this.h = null;
            this.P += pm.M(f);
        } else if (b2.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            jm2 jm2Var = new jm2(R.drawable.filled_info, 0);
            jm2Var.L = 0.55f;
            jm2Var.M = -0.55f;
            float M = pm.M(1.0f);
            float M2 = pm.M(-1.0f);
            jm2Var.r = M;
            jm2Var.s = M2;
            spannableStringBuilder2.setSpan(jm2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) md6.M0(2131751721, null));
            this.h = new tre(spannableStringBuilder2, 12.0f, null);
            this.P = this.h.h() + pm.M(12.0f) + pm.M(15.33f) + this.P;
        } else if (c2 == null || (phbVar = c2.bot_verification) == null) {
            this.h = null;
            this.P += pm.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.h = new tre(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new pn(phbVar.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(n57.i0(phbVar.description, false));
            tre treVar3 = new tre(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            treVar3.a();
            treVar3.l(5);
            Point point = pm.q;
            treVar3.o(Math.min(point.x, point.y) * 0.5f);
            treVar3.q(this);
            this.h = treVar3;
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, rd7.w1(i4).F1(this.d));
                return;
            }
            return;
        }
        if (i == jq7.V3 && ((Long) objArr[0]).longValue() == this.d) {
            vc7 R0 = rd7.w1(i4).R0(this.d);
            this.O = R0;
            int i5 = R0.g;
            eif eifVar = this.r;
            if (eifVar == null || i5 <= 0) {
                b(this.d, rd7.w1(i4).F1(this.d));
                requestLayout();
            } else {
                eifVar.b = new tre(md6.G(i5, "Groups", new Object[0]), 12.0f, pm.o());
                int min = Math.min(3, this.O.e.size());
                be0 be0Var = this.L;
                be0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.O.e.size()); i6++) {
                    be0Var.j(i6, i4, (TLObject) this.O.e.get(i6));
                }
                be0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        jq7.f(i).b(this, jq7.G0);
        jq7.f(i).b(this, jq7.V3);
        this.L.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        jq7.f(i).n(this, jq7.G0);
        jq7.f(i).n(this, jq7.V3);
        this.L.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        ave aveVar = this.b;
        int u0 = eve.h1(aveVar) ? eve.u0(eve.za, aveVar) : -1;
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
        d8a d8aVar = this.c;
        d8aVar.c(measuredWidth, i2, x, f3);
        float f4 = 16.0f;
        float f5 = 1.0f;
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), d8aVar.b(1.0f, 1));
        float f6 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.P) / 2.0f);
        float x2 = op1.x(getHeight(), this.P, 2.0f, 0.0f);
        float f7 = 14.0f;
        canvas.translate(0.0f, pm.M(14.0f));
        float M = x2 + pm.M(14.0f);
        tre treVar = this.e;
        treVar.p = this.Q - pm.M(32.0f);
        treVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, u0, canvas);
        canvas.translate(0.0f, this.e.h() + pm.M(3.0f));
        float h = this.e.h() + pm.M(3.0f) + M;
        tre treVar2 = this.f;
        treVar2.p = this.Q - pm.M(32.0f);
        treVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, u0, canvas);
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
            eif eifVar = (eif) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.Q / f2)) + pm.M(f4) + this.w;
            float f9 = h2;
            tre treVar3 = eifVar.a;
            float f10 = f7;
            boolean z = eifVar.c;
            float f11 = f4;
            RectF rectF2 = eifVar.d;
            float f12 = f5;
            float f13 = M2 - treVar3.c;
            float M3 = (width - (this.Q / f8)) + pm.M(f11) + this.w + pm.M(7.66f);
            treVar3.p = (M3 - f13) - pm.M(7.66f);
            int i4 = i3;
            treVar3.c(f13, treVar3.h() / f8, 0.7f, u0, canvas);
            float M4 = (width - (this.Q / f8)) + pm.M(f11) + this.w + pm.M(7.66f);
            float M5 = (width - (this.Q / f8)) + pm.M(f11) + this.w + pm.M(7.66f) + eifVar.b.c;
            be0 be0Var = this.L;
            rectF2.set(M4, f9, M5 + (z ? be0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + pm.M(5.0f) : 0.0f), eifVar.b.h() + f9);
            if (this.r == eifVar) {
                RectF rectF3 = this.I;
                rectF3.set(rectF2);
                rectF3.inset(-pm.M(4.0f), -pm.M(f8));
                float a2 = this.K.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), eifVar.b.h() / f8);
                km9 km9Var = this.J;
                if (km9Var != null) {
                    km9Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    km9Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            tre treVar4 = eifVar.b;
            treVar4.p = (((this.Q / f8) + width) - pm.M(8.0f)) - M3;
            treVar4.c(M3, eifVar.b.h() / f8, 1.0f, u0, canvas);
            if (z) {
                canvas.save();
                canvas.translate((width - (this.Q / f8)) + pm.M(f11) + this.w + pm.M(7.66f) + eifVar.b.c + pm.M(f), pm.M(f12));
                be0Var.g(canvas);
                canvas.translate(be0Var.A + pm.M(f12), pm.M(13.0f) / f8);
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
            tre treVar5 = this.h;
            if (treVar5.f > 1) {
                treVar5.c(width - (treVar5.j() / f14), 0.0f, 0.7f, u0, canvas);
            } else {
                treVar5.p = this.Q - pm.M(32.0f);
                treVar5.c(width - (this.h.j() / f14), this.h.h() / f14, 0.7f, u0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), tm6.g(16.0f, (int) this.P, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yq1 yq1Var;
        boolean z = this.r != null && this.I.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.y.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        km9 km9Var = this.J;
        u51 u51Var = this.K;
        u51 u51Var2 = this.H;
        if (action == 0) {
            u51Var2.c(z2);
            u51Var.c(z);
            km9Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (u51Var2.i) {
                e T = LaunchActivity.T();
                if ((T instanceof ku1) && (yq1Var = ((ku1) T).t1) != null) {
                    yq1Var.e(true, false);
                }
            } else if (u51Var.i) {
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
            u51Var.c(false);
            u51Var2.c(false);
            km9Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            u51Var.c(false);
            u51Var2.c(false);
            km9Var.setState(new int[0]);
        }
        return u51Var.i || u51Var2.i;
    }

    public void setAnimating(boolean z) {
        this.T = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.J || super.verifyDrawable(drawable);
    }
}
