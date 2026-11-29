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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class iec extends View implements kp7 {
    public static final /* synthetic */ int Q = 0;
    public final RectF E;
    public final hg0 F;
    public final v51 G;
    public final id0 H;
    public final Drawable I;
    public int J;
    public ce7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final wqb b;
    public long c;
    public qnb d;
    public qnb e;
    public qnb f;
    public final ArrayList h;
    public hec n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final v51 y;

    public iec(int i, wqb wqbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new v51(this);
        this.E = new RectF();
        this.G = new v51(this);
        id0 id0Var = new id0(this, false);
        this.H = id0Var;
        this.J = -1;
        this.a = i;
        this.b = wqbVar;
        hg0 Y = brb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        id0Var.p = hm.L(50.0f);
        id0Var.o = hm.L(13.0f);
        id0Var.x = false;
        id0Var.s = hm.L(13.0f);
        id0Var.h(hm.L(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final hec a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += hm.L(7.0f);
        }
        hec hecVar = new hec(charSequence, str, z);
        arrayList.add(hecVar);
        this.L += hm.L(14.0f);
        this.s = Math.max(this.s, hecVar.a.c);
        this.w = Math.max(this.w, hecVar.b.c + (z ? hm.L(38.0f) : 0));
        return hecVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        TLRPC.User Y1;
        TLRPC.UserFull Z1;
        float f;
        TL_bots.BotVerification botVerification;
        this.c = j;
        this.M = 0.0f;
        this.L = 0.0f;
        this.s = 0.0f;
        this.w = 0.0f;
        this.h.clear();
        int i = (int) (hm.q.x * 0.95f);
        this.L += hm.L(14.0f);
        qnb qnbVar = new qnb(fh3.k(aec.t0, j), 14.0f, hm.o());
        this.d = qnbVar;
        this.L = qnbVar.h() + hm.L(3.0f) + this.L;
        int i2 = this.a;
        qnb qnbVar2 = new qnb(nd6.M0(rw2.r(i2).x(j) ? 2131751734 : 2131751733, null), 14.0f, null);
        this.e = qnbVar2;
        this.L = qnbVar2.h() + hm.L(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = nd6.M0(2131751730, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = nd6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = nd6.i0(2131751729, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(hm.L(12.0f));
            a(uw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = nd6.M0(2131751728, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = nd6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            Y1 = null;
            Z1 = null;
        } else {
            Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
            Z1 = ye7.t1(i2).Z1(j);
        }
        if (Z1 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            ye7.t1(i2).p3(0, ye7.t1(i2).Y1(Long.valueOf(j)), true);
        }
        if (Z1 != null) {
            ce7 Q0 = ye7.t1(i2).Q0(j);
            this.K = Q0;
            int max = Math.max(Z1.common_chats_count, Q0.g);
            if (max > 0) {
                this.n = a(nd6.G(max, "Groups", new Object[0]), nd6.M0(2131751735, null), true);
                int min = Math.min(3, this.K.e.size());
                id0 id0Var = this.H;
                id0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.K.e.size()); i3++) {
                    id0Var.j(i3, i2, (TLObject) this.K.e.get(i3));
                }
                id0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + hm.L(7.66f) + this.w;
        if (Y1 == null || Y1.verified || nec.C(Y1.id)) {
            this.f = null;
            this.L += hm.L(f);
        } else if (Y1.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            do2 do2Var = new do2(R.drawable.filled_info, 0);
            do2Var.I = 0.55f;
            do2Var.J = -0.55f;
            float L = hm.L(1.0f);
            float L2 = hm.L(-1.0f);
            do2Var.r = L;
            do2Var.s = L2;
            spannableStringBuilder2.setSpan(do2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) nd6.M0(2131751731, null));
            this.f = new qnb(spannableStringBuilder2, 12.0f, null);
            this.L = this.f.h() + hm.L(12.0f) + hm.L(15.33f) + this.L;
        } else if (Z1 == null || (botVerification = Z1.bot_verification) == null) {
            this.f = null;
            this.L += hm.L(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.f = new qnb(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new hn(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(s67.h0(botVerification.description, false));
            qnb qnbVar3 = new qnb(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            qnbVar3.a();
            qnbVar3.l(5);
            Point point = hm.q;
            qnbVar3.o(Math.min(point.x, point.y) * 0.5f);
            qnbVar3.q(this);
            this.f = qnbVar3;
            this.L = this.f.h() + hm.L(12.0f) + hm.L(15.33f) + this.L;
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + hm.L(32.0f), i);
    }

    public final void c(float f, int i) {
        if (Math.abs(this.N - f) > 0.01f || i != this.O) {
            invalidate();
        }
        this.O = i;
        this.N = f;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.E0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, ye7.t1(i4).C1(this.c));
                return;
            }
            return;
        }
        if (i == op7.Q3 && ((Long) objArr[0]).longValue() == this.c) {
            ce7 Q0 = ye7.t1(i4).Q0(this.c);
            this.K = Q0;
            int i5 = Q0.g;
            hec hecVar = this.n;
            if (hecVar == null || i5 <= 0) {
                b(this.c, ye7.t1(i4).C1(this.c));
                requestLayout();
            } else {
                hecVar.b = new qnb(nd6.G(i5, "Groups", new Object[0]), 12.0f, hm.o());
                int min = Math.min(3, this.K.e.size());
                id0 id0Var = this.H;
                id0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    id0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                id0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        op7.f(i).b(this, op7.E0);
        op7.f(i).b(this, op7.Q3);
        this.H.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        op7.f(i).n(this, op7.E0);
        op7.f(i).n(this, op7.Q3);
        this.H.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        wqb wqbVar = this.b;
        int v0 = brb.g1(wqbVar) ? brb.v0(brb.Fa, wqbVar) : -1;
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
        if (wqbVar != null) {
            wqbVar.b(x, f3, measuredWidth, i2);
        } else {
            brb.q(x, f3, measuredWidth, i2);
        }
        float f4 = 16.0f;
        canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), brb.U0("paintChatActionBackground", wqbVar));
        if (wqbVar != null ? wqbVar.g() : brb.b1()) {
            canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), brb.U0("paintChatActionBackgroundDarken", wqbVar));
        }
        float f5 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float z = bq1.z(getHeight(), this.L, 2.0f, 0.0f);
        float f6 = 14.0f;
        canvas.translate(0.0f, hm.L(14.0f));
        float L = z + hm.L(14.0f);
        qnb qnbVar = this.d;
        float f7 = 32.0f;
        qnbVar.p = this.M - hm.L(32.0f);
        qnbVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, v0, canvas);
        canvas.translate(0.0f, this.d.h() + hm.L(3.0f));
        float h = L + this.d.h() + hm.L(3.0f);
        qnb qnbVar2 = this.e;
        qnbVar2.p = this.M - hm.L(32.0f);
        qnbVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, v0, canvas);
        canvas.translate(0.0f, this.e.h() + hm.L(11.0f));
        float h2 = this.e.h() + hm.L(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f5, hm.L(7.0f));
                h2 += hm.L(7.0f);
            }
            canvas.save();
            hec hecVar = (hec) arrayList.get(i3);
            float f8 = f2;
            float L2 = (width - (this.M / f2)) + hm.L(f4) + this.s;
            float f9 = h2;
            qnb qnbVar3 = hecVar.a;
            float f10 = f4;
            boolean z2 = hecVar.c;
            float f11 = f6;
            RectF rectF2 = hecVar.d;
            float f12 = f7;
            float f13 = L2 - qnbVar3.c;
            float L3 = (width - (this.M / f8)) + hm.L(f10) + this.s + hm.L(7.66f);
            qnbVar3.p = (L3 - f13) - hm.L(7.66f);
            int i4 = i3;
            qnbVar3.c(f13, qnbVar3.h() / f8, 0.7f, v0, canvas);
            float L4 = (width - (this.M / f8)) + hm.L(f10) + this.s + hm.L(7.66f);
            float L5 = (width - (this.M / f8)) + hm.L(f10) + this.s + hm.L(7.66f) + hecVar.b.c;
            id0 id0Var = this.H;
            rectF2.set(L4, f9, L5 + (z2 ? id0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + hm.L(5.0f) : 0.0f), hecVar.b.h() + f9);
            if (this.n == hecVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-hm.L(4.0f), -hm.L(f8));
                float a2 = this.G.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), hecVar.b.h() / f8);
                hg0 hg0Var = this.F;
                if (hg0Var != null) {
                    hg0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    hg0Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            qnb qnbVar4 = hecVar.b;
            qnbVar4.p = (((this.M / f8) + width) - hm.L(8.0f)) - L3;
            qnbVar4.c(L3, hecVar.b.h() / f8, 1.0f, v0, canvas);
            if (z2) {
                canvas.save();
                canvas.translate((width - (this.M / f8)) + hm.L(f10) + this.s + hm.L(7.66f) + hecVar.b.c + hm.L(f), hm.L(1.0f));
                id0Var.g(canvas);
                canvas.translate(id0Var.A + hm.L(1.0f), hm.L(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, hm.L(f11));
            h2 = hm.L(f11) + f9;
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
            canvas.translate(0.0f, hm.L(12.0f));
            qnb qnbVar5 = this.f;
            if (qnbVar5.f > 1) {
                qnbVar5.c(width - (qnbVar5.j() / f14), 0.0f, 0.7f, v0, canvas);
            } else {
                qnbVar5.p = this.M - hm.L(f15);
                qnbVar5.c(width - (this.f.j() / f14), this.f.h() / f14, 0.7f, v0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ow6.e(16.0f, (int) this.L, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qr1 qr1Var;
        boolean z = this.n != null && this.E.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.x.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        hg0 hg0Var = this.F;
        v51 v51Var = this.G;
        v51 v51Var2 = this.y;
        if (action == 0) {
            v51Var2.c(z2);
            v51Var.c(z);
            hg0Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (v51Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof zv1) && (qr1Var = ((zv1) S).p1) != null) {
                    qr1Var.e(true, false);
                }
            } else if (v51Var.i) {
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
            v51Var.c(false);
            v51Var2.c(false);
            hg0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            v51Var.c(false);
            v51Var2.c(false);
            hg0Var.setState(new int[0]);
        }
        return v51Var.i || v51Var2.i;
    }

    public void setAnimating(boolean z) {
        this.P = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.F || super.verifyDrawable(drawable);
    }
}
