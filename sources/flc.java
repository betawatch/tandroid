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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class flc extends View implements kv7 {
    public static final /* synthetic */ int R = 0;
    public final e61 E;
    public final RectF F;
    public final tv9 G;
    public final e61 H;
    public final rd0 I;
    public final Drawable J;
    public int K;
    public li7 L;
    public float M;
    public float N;
    public float O;
    public int P;
    public boolean Q;
    public final int a;
    public final rxb b;
    public final uha c;
    public long d;
    public mub e;
    public mub f;
    public mub h;
    public final ArrayList n;
    public elc r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public flc(int i, rxb rxbVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.E = new e61(this);
        this.F = new RectF();
        this.H = new e61(this);
        rd0 rd0Var = new rd0(this, false);
        this.I = rd0Var;
        this.K = -1;
        this.a = i;
        this.b = rxbVar;
        this.c = new uha(rxbVar);
        tv9 V = vxb.V(822083583, 8, 8);
        this.G = V;
        V.setCallback(this);
        rd0Var.p = bm.M(50.0f);
        rd0Var.o = bm.M(13.0f);
        rd0Var.x = false;
        rd0Var.s = bm.M(13.0f);
        rd0Var.h(bm.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.J = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final elc a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.M += bm.M(7.0f);
        }
        elc elcVar = new elc(charSequence, str, z);
        arrayList.add(elcVar);
        this.M += bm.M(14.0f);
        this.w = Math.max(this.w, elcVar.a.c);
        this.x = Math.max(this.x, elcVar.b.c + (z ? bm.M(38.0f) : 0));
        return elcVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        TLRPC.User X1;
        TLRPC.UserFull Y1;
        float f;
        TL_bots.BotVerification botVerification;
        this.d = j;
        this.N = 0.0f;
        this.M = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i = (int) (bm.q.x * 0.95f);
        this.M += bm.M(14.0f);
        mub mubVar = new mub(ri3.k(wkc.t0, j), 14.0f, bm.o());
        this.e = mubVar;
        this.M = mubVar.h() + bm.M(3.0f) + this.M;
        int i2 = this.a;
        mub mubVar2 = new mub(fi6.M0(by2.r(i2).x(j) ? 2131751760 : 2131751759, null), 14.0f, null);
        this.f = mubVar2;
        this.M = mubVar2.h() + bm.M(11.0f) + this.M;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = fi6.M0(2131751756, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = fi6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = fi6.i0(2131751755, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(12.0f));
            a(oy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = fi6.M0(2131751754, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = fi6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = ij7.s1(i2).X1(Long.valueOf(j));
            Y1 = ij7.s1(i2).Y1(j);
        }
        if (Y1 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            ij7.s1(i2).o3(0, ij7.s1(i2).X1(Long.valueOf(j)), true);
        }
        if (Y1 != null) {
            li7 P0 = ij7.s1(i2).P0(j);
            this.L = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.r = a(fi6.G(max, "Groups", new Object[0]), fi6.M0(2131751761, null), true);
                int min = Math.min(3, this.L.e.size());
                rd0 rd0Var = this.I;
                rd0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.L.e.size()); i3++) {
                    rd0Var.j(i3, i2, (TLObject) this.L.e.get(i3));
                }
                rd0Var.a(true, true);
            } else {
                this.L = null;
                this.r = null;
            }
        } else {
            this.L = null;
            this.r = null;
        }
        this.s = this.w + bm.M(7.66f) + this.x;
        if (X1 == null || X1.verified || klc.C(X1.id)) {
            this.h = null;
            this.M += bm.M(f);
        } else if (X1.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            ip2 ip2Var = new ip2(R.drawable.filled_info, 0);
            ip2Var.I = 0.55f;
            ip2Var.J = -0.55f;
            float M = bm.M(1.0f);
            float M2 = bm.M(-1.0f);
            ip2Var.r = M;
            ip2Var.s = M2;
            spannableStringBuilder2.setSpan(ip2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) fi6.M0(2131751757, null));
            this.h = new mub(spannableStringBuilder2, 12.0f, null);
            this.M = this.h.h() + bm.M(12.0f) + bm.M(15.33f) + this.M;
        } else if (Y1 == null || (botVerification = Y1.bot_verification) == null) {
            this.h = null;
            this.M += bm.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.h = new mub(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new bn(botVerification.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(xa7.h0(botVerification.description, false));
            mub mubVar3 = new mub(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            mubVar3.a();
            mubVar3.l(5);
            Point point = bm.q;
            mubVar3.o(Math.min(point.x, point.y) * 0.5f);
            mubVar3.q(this);
            this.h = mubVar3;
            this.M = this.h.h() + bm.M(12.0f) + bm.M(15.33f) + this.M;
        }
        float max2 = Math.max(this.N, this.e.j());
        this.N = max2;
        float max3 = Math.max(max2, this.f.j());
        this.N = max3;
        float max4 = Math.max(max3, this.s);
        this.N = max4;
        this.N = Math.min(max4 + bm.M(32.0f), i);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, ij7.s1(i4).B1(this.d));
                return;
            }
            return;
        }
        if (i == ov7.S3 && ((Long) objArr[0]).longValue() == this.d) {
            li7 P0 = ij7.s1(i4).P0(this.d);
            this.L = P0;
            int i5 = P0.g;
            elc elcVar = this.r;
            if (elcVar == null || i5 <= 0) {
                b(this.d, ij7.s1(i4).B1(this.d));
                requestLayout();
            } else {
                elcVar.b = new mub(fi6.G(i5, "Groups", new Object[0]), 12.0f, bm.o());
                int min = Math.min(3, this.L.e.size());
                rd0 rd0Var = this.I;
                rd0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.L.e.size()); i6++) {
                    rd0Var.j(i6, i4, (TLObject) this.L.e.get(i6));
                }
                rd0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ov7.f(i).b(this, ov7.G0);
        ov7.f(i).b(this, ov7.S3);
        this.I.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ov7.f(i).n(this, ov7.G0);
        ov7.f(i).n(this, ov7.S3);
        this.I.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        rxb rxbVar = this.b;
        int u0 = vxb.g1(rxbVar) ? vxb.u0(vxb.za, rxbVar) : -1;
        int i = this.K;
        Drawable drawable = this.J;
        if (i != u0) {
            this.K = u0;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        canvas.save();
        float f2 = 2.0f;
        float width = getWidth() / 2.0f;
        float width2 = (getWidth() - this.N) / 2.0f;
        float height = (getHeight() - this.M) / 2.0f;
        float width3 = (getWidth() + this.N) / 2.0f;
        float height2 = (getHeight() + this.M) / 2.0f;
        RectF rectF = this.y;
        rectF.set(width2, height, width3, height2);
        float a = this.E.a(0.025f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int measuredWidth = getMeasuredWidth();
        int i2 = this.P;
        float x = getX();
        float f3 = this.O;
        uha uhaVar = this.c;
        uhaVar.c(measuredWidth, i2, x, f3);
        float f4 = 16.0f;
        float f5 = 1.0f;
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), uhaVar.b(1.0f, 1));
        float f6 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.M) / 2.0f);
        float y = ds1.y(getHeight(), this.M, 2.0f, 0.0f);
        float f7 = 14.0f;
        canvas.translate(0.0f, bm.M(14.0f));
        float M = y + bm.M(14.0f);
        mub mubVar = this.e;
        mubVar.p = this.N - bm.M(32.0f);
        mubVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, u0, canvas);
        canvas.translate(0.0f, this.e.h() + bm.M(3.0f));
        float h = this.e.h() + bm.M(3.0f) + M;
        mub mubVar2 = this.f;
        mubVar2.p = this.N - bm.M(32.0f);
        mubVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, u0, canvas);
        canvas.translate(0.0f, this.f.h() + bm.M(11.0f));
        float h2 = this.f.h() + bm.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f6, bm.M(7.0f));
                h2 += bm.M(7.0f);
            }
            canvas.save();
            elc elcVar = (elc) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.N / f2)) + bm.M(f4) + this.w;
            float f9 = h2;
            mub mubVar3 = elcVar.a;
            float f10 = f7;
            boolean z = elcVar.c;
            float f11 = f4;
            RectF rectF2 = elcVar.d;
            float f12 = f5;
            float f13 = M2 - mubVar3.c;
            float M3 = (width - (this.N / f8)) + bm.M(f11) + this.w + bm.M(7.66f);
            mubVar3.p = (M3 - f13) - bm.M(7.66f);
            int i4 = i3;
            mubVar3.c(f13, mubVar3.h() / f8, 0.7f, u0, canvas);
            float M4 = (width - (this.N / f8)) + bm.M(f11) + this.w + bm.M(7.66f);
            float M5 = (width - (this.N / f8)) + bm.M(f11) + this.w + bm.M(7.66f) + elcVar.b.c;
            rd0 rd0Var = this.I;
            rectF2.set(M4, f9, M5 + (z ? rd0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + bm.M(5.0f) : 0.0f), elcVar.b.h() + f9);
            if (this.r == elcVar) {
                RectF rectF3 = this.F;
                rectF3.set(rectF2);
                rectF3.inset(-bm.M(4.0f), -bm.M(f8));
                float a2 = this.H.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), elcVar.b.h() / f8);
                tv9 tv9Var = this.G;
                if (tv9Var != null) {
                    tv9Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    tv9Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            mub mubVar4 = elcVar.b;
            mubVar4.p = (((this.N / f8) + width) - bm.M(8.0f)) - M3;
            mubVar4.c(M3, elcVar.b.h() / f8, 1.0f, u0, canvas);
            if (z) {
                canvas.save();
                canvas.translate((width - (this.N / f8)) + bm.M(f11) + this.w + bm.M(7.66f) + elcVar.b.c + bm.M(f), bm.M(f12));
                rd0Var.g(canvas);
                canvas.translate(rd0Var.A + bm.M(f12), bm.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, bm.M(f10));
            h2 = bm.M(f10) + f9;
            i3 = i4 + 1;
            f2 = f8;
            f7 = f10;
            f4 = f11;
            f5 = f12;
            f6 = 0.0f;
        }
        float f14 = f2;
        if (this.h != null) {
            canvas.translate(0.0f, bm.M(12.0f));
            mub mubVar5 = this.h;
            if (mubVar5.f > 1) {
                mubVar5.c(width - (mubVar5.j() / f14), 0.0f, 0.7f, u0, canvas);
            } else {
                mubVar5.p = this.N - bm.M(32.0f);
                mubVar5.c(width - (this.h.j() / f14), this.h.h() / f14, 0.7f, u0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), a37.e(16.0f, (int) this.M, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yr1 yr1Var;
        boolean z = this.r != null && this.F.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.y.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        tv9 tv9Var = this.G;
        e61 e61Var = this.H;
        e61 e61Var2 = this.E;
        if (action == 0) {
            e61Var2.c(z2);
            e61Var.c(z);
            tv9Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (e61Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof gw1) && (yr1Var = ((gw1) S).p1) != null) {
                    yr1Var.e(true, false);
                }
            } else if (e61Var.i) {
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Bundle bundle = new Bundle();
                    long j = this.d;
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
            e61Var.c(false);
            e61Var2.c(false);
            tv9Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            e61Var.c(false);
            e61Var2.c(false);
            tv9Var.setState(new int[0]);
        }
        return e61Var.i || e61Var2.i;
    }

    public void setAnimating(boolean z) {
        this.Q = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.G || super.verifyDrawable(drawable);
    }
}
