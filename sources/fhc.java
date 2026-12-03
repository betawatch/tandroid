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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fhc extends View implements zr7 {
    public static final /* synthetic */ int Q = 0;
    public final RectF E;
    public final eg0 F;
    public final t51 G;
    public final fd0 H;
    public final Drawable I;
    public int J;
    public cg7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final rtb b;
    public long c;
    public mqb d;
    public mqb e;
    public mqb f;
    public final ArrayList h;
    public ehc n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final t51 y;

    public fhc(int i, rtb rtbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new t51(this);
        this.E = new RectF();
        this.G = new t51(this);
        fd0 fd0Var = new fd0(this, false);
        this.H = fd0Var;
        this.J = -1;
        this.a = i;
        this.b = rtbVar;
        eg0 Y = wtb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        fd0Var.p = ol.M(50.0f);
        fd0Var.o = ol.M(13.0f);
        fd0Var.x = false;
        fd0Var.s = ol.M(13.0f);
        fd0Var.h(ol.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final ehc a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += ol.M(7.0f);
        }
        ehc ehcVar = new ehc(charSequence, str, z);
        arrayList.add(ehcVar);
        this.L += ol.M(14.0f);
        this.s = Math.max(this.s, ehcVar.a.c);
        this.w = Math.max(this.w, ehcVar.b.c + (z ? ol.M(38.0f) : 0));
        return ehcVar;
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
        int i = (int) (ol.q.x * 0.95f);
        this.L += ol.M(14.0f);
        mqb mqbVar = new mqb(uh3.k(xgc.t0, j), 14.0f, ol.o());
        this.d = mqbVar;
        this.L = mqbVar.h() + ol.M(3.0f) + this.L;
        int i2 = this.a;
        mqb mqbVar2 = new mqb(of6.M0(ix2.r(i2).x(j) ? 2131751758 : 2131751757, null), 14.0f, null);
        this.e = mqbVar2;
        this.L = mqbVar2.h() + ol.M(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = of6.M0(2131751754, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = of6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = of6.i0(2131751753, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ol.M(12.0f));
            a(sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = of6.M0(2131751752, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = of6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = yg7.s1(i2).X1(Long.valueOf(j));
            Y1 = yg7.s1(i2).Y1(j);
        }
        if (Y1 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            yg7.s1(i2).n3(0, yg7.s1(i2).X1(Long.valueOf(j)), true);
        }
        if (Y1 != null) {
            cg7 P0 = yg7.s1(i2).P0(j);
            this.K = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.n = a(of6.G(max, "Groups", new Object[0]), of6.M0(2131751759, null), true);
                int min = Math.min(3, this.K.e.size());
                fd0 fd0Var = this.H;
                fd0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.K.e.size()); i3++) {
                    fd0Var.j(i3, i2, (TLObject) this.K.e.get(i3));
                }
                fd0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + ol.M(7.66f) + this.w;
        if (X1 == null || X1.verified || lhc.C(X1.id)) {
            this.f = null;
            this.L += ol.M(f);
        } else if (X1.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            mo2 mo2Var = new mo2(R.drawable.filled_info, 0);
            mo2Var.I = 0.55f;
            mo2Var.J = -0.55f;
            float M = ol.M(1.0f);
            float M2 = ol.M(-1.0f);
            mo2Var.r = M;
            mo2Var.s = M2;
            spannableStringBuilder2.setSpan(mo2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) of6.M0(2131751755, null));
            this.f = new mqb(spannableStringBuilder2, 12.0f, null);
            this.L = this.f.h() + ol.M(12.0f) + ol.M(15.33f) + this.L;
        } else if (Y1 == null || (botVerification = Y1.bot_verification) == null) {
            this.f = null;
            this.L += ol.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.f = new mqb(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new om(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(s87.h0(botVerification.description, false));
            mqb mqbVar3 = new mqb(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            mqbVar3.a();
            mqbVar3.l(5);
            Point point = ol.q;
            mqbVar3.o(Math.min(point.x, point.y) * 0.5f);
            mqbVar3.q(this);
            this.f = mqbVar3;
            this.L = this.f.h() + ol.M(12.0f) + ol.M(15.33f) + this.L;
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + ol.M(32.0f), i);
    }

    public final void c(float f, int i) {
        if (Math.abs(this.N - f) > 0.01f || i != this.O) {
            invalidate();
        }
        this.O = i;
        this.N = f;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.E0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, yg7.s1(i4).B1(this.c));
                return;
            }
            return;
        }
        if (i == ds7.Q3 && ((Long) objArr[0]).longValue() == this.c) {
            cg7 P0 = yg7.s1(i4).P0(this.c);
            this.K = P0;
            int i5 = P0.g;
            ehc ehcVar = this.n;
            if (ehcVar == null || i5 <= 0) {
                b(this.c, yg7.s1(i4).B1(this.c));
                requestLayout();
            } else {
                ehcVar.b = new mqb(of6.G(i5, "Groups", new Object[0]), 12.0f, ol.o());
                int min = Math.min(3, this.K.e.size());
                fd0 fd0Var = this.H;
                fd0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    fd0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                fd0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ds7.f(i).b(this, ds7.E0);
        ds7.f(i).b(this, ds7.Q3);
        this.H.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ds7.f(i).n(this, ds7.E0);
        ds7.f(i).n(this, ds7.Q3);
        this.H.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        rtb rtbVar = this.b;
        int v0 = wtb.g1(rtbVar) ? wtb.v0(wtb.Fa, rtbVar) : -1;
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
        if (rtbVar != null) {
            rtbVar.c(x, f3, measuredWidth, i2);
        } else {
            wtb.q(x, f3, measuredWidth, i2);
        }
        float f4 = 16.0f;
        canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), wtb.U0("paintChatActionBackground", rtbVar));
        if (rtbVar != null ? rtbVar.h() : wtb.b1()) {
            canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), wtb.U0("paintChatActionBackgroundDarken", rtbVar));
        }
        float f5 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float z = cq1.z(getHeight(), this.L, 2.0f, 0.0f);
        float f6 = 14.0f;
        canvas.translate(0.0f, ol.M(14.0f));
        float M = z + ol.M(14.0f);
        mqb mqbVar = this.d;
        float f7 = 32.0f;
        mqbVar.p = this.M - ol.M(32.0f);
        mqbVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, v0, canvas);
        canvas.translate(0.0f, this.d.h() + ol.M(3.0f));
        float h = M + this.d.h() + ol.M(3.0f);
        mqb mqbVar2 = this.e;
        mqbVar2.p = this.M - ol.M(32.0f);
        mqbVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, v0, canvas);
        canvas.translate(0.0f, this.e.h() + ol.M(11.0f));
        float h2 = this.e.h() + ol.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f5, ol.M(7.0f));
                h2 += ol.M(7.0f);
            }
            canvas.save();
            ehc ehcVar = (ehc) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.M / f2)) + ol.M(f4) + this.s;
            float f9 = h2;
            mqb mqbVar3 = ehcVar.a;
            float f10 = f4;
            boolean z2 = ehcVar.c;
            float f11 = f6;
            RectF rectF2 = ehcVar.d;
            float f12 = f7;
            float f13 = M2 - mqbVar3.c;
            float M3 = (width - (this.M / f8)) + ol.M(f10) + this.s + ol.M(7.66f);
            mqbVar3.p = (M3 - f13) - ol.M(7.66f);
            int i4 = i3;
            mqbVar3.c(f13, mqbVar3.h() / f8, 0.7f, v0, canvas);
            float M4 = (width - (this.M / f8)) + ol.M(f10) + this.s + ol.M(7.66f);
            float M5 = (width - (this.M / f8)) + ol.M(f10) + this.s + ol.M(7.66f) + ehcVar.b.c;
            fd0 fd0Var = this.H;
            rectF2.set(M4, f9, M5 + (z2 ? fd0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + ol.M(5.0f) : 0.0f), ehcVar.b.h() + f9);
            if (this.n == ehcVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-ol.M(4.0f), -ol.M(f8));
                float a2 = this.G.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), ehcVar.b.h() / f8);
                eg0 eg0Var = this.F;
                if (eg0Var != null) {
                    eg0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    eg0Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            mqb mqbVar4 = ehcVar.b;
            mqbVar4.p = (((this.M / f8) + width) - ol.M(8.0f)) - M3;
            mqbVar4.c(M3, ehcVar.b.h() / f8, 1.0f, v0, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.M / f8)) + ol.M(f10) + this.s + ol.M(7.66f) + ehcVar.b.c + ol.M(f), ol.M(1.0f));
                fd0Var.g(canvas);
                canvas.translate(fd0Var.A + ol.M(1.0f), ol.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, ol.M(f11));
            h2 = ol.M(f11) + f9;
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
            canvas.translate(0.0f, ol.M(12.0f));
            mqb mqbVar5 = this.f;
            if (mqbVar5.f > 1) {
                mqbVar5.c(width - (mqbVar5.j() / f14), 0.0f, 0.7f, v0, canvas);
            } else {
                mqbVar5.p = this.M - ol.M(f15);
                mqbVar5.c(width - (this.f.j() / f14), this.f.h() / f14, 0.7f, v0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), my6.e(16.0f, (int) this.L, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rr1 rr1Var;
        boolean z = this.n != null && this.E.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.x.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        eg0 eg0Var = this.F;
        t51 t51Var = this.G;
        t51 t51Var2 = this.y;
        if (action == 0) {
            t51Var2.c(z2);
            t51Var.c(z);
            eg0Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (t51Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof bw1) && (rr1Var = ((bw1) S).p1) != null) {
                    rr1Var.e(true, false);
                }
            } else if (t51Var.i) {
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
            t51Var.c(false);
            t51Var2.c(false);
            eg0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            t51Var.c(false);
            t51Var2.c(false);
            eg0Var.setState(new int[0]);
        }
        return t51Var.i || t51Var2.i;
    }

    public void setAnimating(boolean z) {
        this.P = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.F || super.verifyDrawable(drawable);
    }
}
