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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jgc extends View implements jr7 {
    public static final /* synthetic */ int Q = 0;
    public final RectF E;
    public final rf0 F;
    public final h51 G;
    public final sc0 H;
    public final Drawable I;
    public int J;
    public jf7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final ysb b;
    public long c;
    public spb d;
    public spb e;
    public spb f;
    public final ArrayList h;
    public igc n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final h51 y;

    public jgc(int i, ysb ysbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new h51(this);
        this.E = new RectF();
        this.G = new h51(this);
        sc0 sc0Var = new sc0(this, false);
        this.H = sc0Var;
        this.J = -1;
        this.a = i;
        this.b = ysbVar;
        rf0 Y = ctb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        sc0Var.p = gl.M(50.0f);
        sc0Var.o = gl.M(13.0f);
        sc0Var.x = false;
        sc0Var.s = gl.M(13.0f);
        sc0Var.h(gl.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final igc a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += gl.M(7.0f);
        }
        igc igcVar = new igc(charSequence, str, z);
        arrayList.add(igcVar);
        this.L += gl.M(14.0f);
        this.s = Math.max(this.s, igcVar.a.c);
        this.w = Math.max(this.w, igcVar.b.c + (z ? gl.M(38.0f) : 0));
        return igcVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        TLRPC.User X1;
        TLRPC.UserFull Y1;
        float f;
        TL_bots.BotVerification botVerification;
        this.c = j;
        this.M = 0.0f;
        this.L = 0.0f;
        this.s = 0.0f;
        this.w = 0.0f;
        this.h.clear();
        int i = (int) (gl.q.x * 0.95f);
        this.L += gl.M(14.0f);
        spb spbVar = new spb(bh3.k(bgc.t0, j), 14.0f, gl.o());
        this.d = spbVar;
        this.L = spbVar.h() + gl.M(3.0f) + this.L;
        int i2 = this.a;
        spb spbVar2 = new spb(ve6.M0(pw2.r(i2).x(j) ? 2131751758 : 2131751757, null), 14.0f, null);
        this.e = spbVar2;
        this.L = spbVar2.h() + gl.M(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = ve6.M0(2131751754, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = ve6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = ve6.i0(2131751753, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(gl.M(12.0f));
            a(zw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = ve6.M0(2131751752, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = ve6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = fg7.s1(i2).X1(Long.valueOf(j));
            Y1 = fg7.s1(i2).Y1(j);
        }
        if (Y1 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            fg7.s1(i2).o3(0, fg7.s1(i2).X1(Long.valueOf(j)), true);
        }
        if (Y1 != null) {
            jf7 P0 = fg7.s1(i2).P0(j);
            this.K = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.n = a(ve6.G(max, "Groups", new Object[0]), ve6.M0(2131751759, null), true);
                int min = Math.min(3, this.K.e.size());
                sc0 sc0Var = this.H;
                sc0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.K.e.size()); i3++) {
                    sc0Var.j(i3, i2, (TLObject) this.K.e.get(i3));
                }
                sc0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + gl.M(7.66f) + this.w;
        if (X1 == null || X1.verified || ogc.C(X1.id)) {
            this.f = null;
            this.L += gl.M(f);
        } else if (X1.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            zn2 zn2Var = new zn2(R.drawable.filled_info, 0);
            zn2Var.I = 0.55f;
            zn2Var.J = -0.55f;
            float M = gl.M(1.0f);
            float M2 = gl.M(-1.0f);
            zn2Var.r = M;
            zn2Var.s = M2;
            spannableStringBuilder2.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ve6.M0(2131751755, null));
            this.f = new spb(spannableStringBuilder2, 12.0f, null);
            this.L = this.f.h() + gl.M(12.0f) + gl.M(15.33f) + this.L;
        } else if (Y1 == null || (botVerification = Y1.bot_verification) == null) {
            this.f = null;
            this.L += gl.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.f = new spb(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new gm(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(a87.h0(botVerification.description, false));
            spb spbVar3 = new spb(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            spbVar3.a();
            spbVar3.l(5);
            Point point = gl.q;
            spbVar3.o(Math.min(point.x, point.y) * 0.5f);
            spbVar3.q(this);
            this.f = spbVar3;
            this.L = this.f.h() + gl.M(12.0f) + gl.M(15.33f) + this.L;
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + gl.M(32.0f), i);
    }

    public final void c(float f, int i) {
        if (Math.abs(this.N - f) > 0.01f || i != this.O) {
            invalidate();
        }
        this.O = i;
        this.N = f;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.E0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, fg7.s1(i4).B1(this.c));
                return;
            }
            return;
        }
        if (i == nr7.Q3 && ((Long) objArr[0]).longValue() == this.c) {
            jf7 P0 = fg7.s1(i4).P0(this.c);
            this.K = P0;
            int i5 = P0.g;
            igc igcVar = this.n;
            if (igcVar == null || i5 <= 0) {
                b(this.c, fg7.s1(i4).B1(this.c));
                requestLayout();
            } else {
                igcVar.b = new spb(ve6.G(i5, "Groups", new Object[0]), 12.0f, gl.o());
                int min = Math.min(3, this.K.e.size());
                sc0 sc0Var = this.H;
                sc0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    sc0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                sc0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        nr7.f(i).b(this, nr7.E0);
        nr7.f(i).b(this, nr7.Q3);
        this.H.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        nr7.f(i).n(this, nr7.E0);
        nr7.f(i).n(this, nr7.Q3);
        this.H.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        ysb ysbVar = this.b;
        int v0 = ctb.g1(ysbVar) ? ctb.v0(ctb.Fa, ysbVar) : -1;
        int i = this.J;
        Drawable drawable = this.I;
        if (i != v0) {
            this.J = v0;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        canvas.save();
        float f2 = 2.0f;
        float width = getWidth() / 2.0f;
        float width2 = (getWidth() - this.M) / 2.0f;
        float height = (getHeight() - this.L) / 2.0f;
        float width3 = (getWidth() + this.M) / 2.0f;
        float height2 = (getHeight() + this.L) / 2.0f;
        RectF rectF = this.x;
        rectF.set(width2, height, width3, height2);
        float a = this.y.a(0.025f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int measuredWidth = getMeasuredWidth();
        int i2 = this.O;
        float x = getX();
        float f3 = this.N;
        if (ysbVar != null) {
            ysbVar.c(x, f3, measuredWidth, i2);
        } else {
            ctb.q(x, f3, measuredWidth, i2);
        }
        float f4 = 16.0f;
        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), ctb.U0("paintChatActionBackground", ysbVar));
        if (ysbVar != null ? ysbVar.h() : ctb.b1()) {
            canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), ctb.U0("paintChatActionBackgroundDarken", ysbVar));
        }
        float f5 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float z = pp1.z(getHeight(), this.L, 2.0f, 0.0f);
        float f6 = 14.0f;
        canvas.translate(0.0f, gl.M(14.0f));
        float M = z + gl.M(14.0f);
        spb spbVar = this.d;
        float f7 = 32.0f;
        spbVar.p = this.M - gl.M(32.0f);
        spbVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, v0, canvas);
        canvas.translate(0.0f, this.d.h() + gl.M(3.0f));
        float h = M + this.d.h() + gl.M(3.0f);
        spb spbVar2 = this.e;
        spbVar2.p = this.M - gl.M(32.0f);
        spbVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, v0, canvas);
        canvas.translate(0.0f, this.e.h() + gl.M(11.0f));
        float h2 = this.e.h() + gl.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f5, gl.M(7.0f));
                h2 += gl.M(7.0f);
            }
            canvas.save();
            igc igcVar = (igc) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.M / f2)) + gl.M(f4) + this.s;
            float f9 = h2;
            spb spbVar3 = igcVar.a;
            float f10 = f4;
            boolean z2 = igcVar.c;
            float f11 = f6;
            RectF rectF2 = igcVar.d;
            float f12 = f7;
            float f13 = M2 - spbVar3.c;
            float M3 = (width - (this.M / f8)) + gl.M(f10) + this.s + gl.M(7.66f);
            spbVar3.p = (M3 - f13) - gl.M(7.66f);
            int i4 = i3;
            spbVar3.c(f13, spbVar3.h() / f8, 0.7f, v0, canvas);
            float M4 = (width - (this.M / f8)) + gl.M(f10) + this.s + gl.M(7.66f);
            float M5 = (width - (this.M / f8)) + gl.M(f10) + this.s + gl.M(7.66f) + igcVar.b.c;
            sc0 sc0Var = this.H;
            rectF2.set(M4, f9, M5 + (z2 ? sc0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + gl.M(5.0f) : 0.0f), igcVar.b.h() + f9);
            if (this.n == igcVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-gl.M(4.0f), -gl.M(f8));
                float a2 = this.G.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), igcVar.b.h() / f8);
                rf0 rf0Var = this.F;
                if (rf0Var != null) {
                    rf0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    rf0Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            spb spbVar4 = igcVar.b;
            spbVar4.p = (((this.M / f8) + width) - gl.M(8.0f)) - M3;
            spbVar4.c(M3, igcVar.b.h() / f8, 1.0f, v0, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.M / f8)) + gl.M(f10) + this.s + gl.M(7.66f) + igcVar.b.c + gl.M(f), gl.M(1.0f));
                sc0Var.g(canvas);
                canvas.translate(sc0Var.A + gl.M(1.0f), gl.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, gl.M(f11));
            h2 = gl.M(f11) + f9;
            i3 = i4 + 1;
            f2 = f8;
            f4 = f10;
            f6 = f11;
            f7 = f12;
            f5 = 0.0f;
        }
        float f14 = f2;
        float f15 = f7;
        if (this.f != null) {
            canvas.translate(0.0f, gl.M(12.0f));
            spb spbVar5 = this.f;
            if (spbVar5.f > 1) {
                spbVar5.c(width - (spbVar5.j() / f14), 0.0f, 0.7f, v0, canvas);
            } else {
                spbVar5.p = this.M - gl.M(f15);
                spbVar5.c(width - (this.f.j() / f14), this.f.h() / f14, 0.7f, v0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), sw6.e(16.0f, (int) this.L, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        er1 er1Var;
        boolean z = this.n != null && this.E.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.x.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        rf0 rf0Var = this.F;
        h51 h51Var = this.G;
        h51 h51Var2 = this.y;
        if (action == 0) {
            h51Var2.c(z2);
            h51Var.c(z);
            rf0Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (h51Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof ov1) && (er1Var = ((ov1) S).p1) != null) {
                    er1Var.e(true, false);
                }
            } else if (h51Var.i) {
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Bundle bundle = new Bundle();
                    long j = this.c;
                    if (j >= 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putBoolean("open_common", true);
                    S2.presentFragment(new ProfileActivity(bundle, null));
                }
                invalidate();
            }
            h51Var.c(false);
            h51Var2.c(false);
            rf0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            h51Var.c(false);
            h51Var2.c(false);
            rf0Var.setState(new int[0]);
        }
        return h51Var.i || h51Var2.i;
    }

    public void setAnimating(boolean z) {
        this.P = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.F || super.verifyDrawable(drawable);
    }
}
