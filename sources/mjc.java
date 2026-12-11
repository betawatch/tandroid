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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mjc extends View implements nu7 {
    public static final /* synthetic */ int Q = 0;
    public final RectF E;
    public final pg0 F;
    public final e61 G;
    public final qd0 H;
    public final Drawable I;
    public int J;
    public oh7 K;
    public float L;
    public float M;
    public float N;
    public int O;
    public boolean P;
    public final int a;
    public final ewb b;
    public long c;
    public ysb d;
    public ysb e;
    public ysb f;
    public final ArrayList h;
    public ljc n;
    public float r;
    public float s;
    public float w;
    public final RectF x;
    public final e61 y;

    public mjc(int i, ewb ewbVar, Context context) {
        super(context);
        this.h = new ArrayList();
        this.x = new RectF();
        this.y = new e61(this);
        this.E = new RectF();
        this.G = new e61(this);
        qd0 qd0Var = new qd0(this, false);
        this.H = qd0Var;
        this.J = -1;
        this.a = i;
        this.b = ewbVar;
        pg0 Y = jwb.Y(822083583, 8, 8);
        this.F = Y;
        Y.setCallback(this);
        qd0Var.p = am.M(50.0f);
        qd0Var.o = am.M(13.0f);
        qd0Var.x = false;
        qd0Var.s = am.M(13.0f);
        qd0Var.h(am.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final ljc a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            this.L += am.M(7.0f);
        }
        ljc ljcVar = new ljc(charSequence, str, z);
        arrayList.add(ljcVar);
        this.L += am.M(14.0f);
        this.s = Math.max(this.s, ljcVar.a.c);
        this.w = Math.max(this.w, ljcVar.b.c + (z ? am.M(38.0f) : 0));
        return ljcVar;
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
        int i = (int) (am.q.x * 0.95f);
        this.L += am.M(14.0f);
        ysb ysbVar = new ysb(fi3.k(djc.t0, j), 14.0f, am.o());
        this.d = ysbVar;
        this.L = ysbVar.h() + am.M(3.0f) + this.L;
        int i2 = this.a;
        ysb ysbVar2 = new ysb(jh6.M0(px2.r(i2).x(j) ? 2131751760 : 2131751759, null), 14.0f, null);
        this.e = ysbVar2;
        this.L = ysbVar2.h() + am.M(11.0f) + this.L;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = jh6.M0(2131751756, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = jh6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = jh6.i0(2131751755, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(am.M(12.0f));
            a(ay3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = jh6.M0(2131751754, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = jh6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = li7.s1(i2).X1(Long.valueOf(j));
            Y1 = li7.s1(i2).Y1(j);
        }
        if (Y1 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            li7.s1(i2).o3(0, li7.s1(i2).X1(Long.valueOf(j)), true);
        }
        if (Y1 != null) {
            oh7 P0 = li7.s1(i2).P0(j);
            this.K = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.n = a(jh6.G(max, "Groups", new Object[0]), jh6.M0(2131751761, null), true);
                int min = Math.min(3, this.K.e.size());
                qd0 qd0Var = this.H;
                qd0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.K.e.size()); i3++) {
                    qd0Var.j(i3, i2, (TLObject) this.K.e.get(i3));
                }
                qd0Var.a(true, true);
            } else {
                this.K = null;
                this.n = null;
            }
        } else {
            this.K = null;
            this.n = null;
        }
        this.r = this.s + am.M(7.66f) + this.w;
        if (X1 == null || X1.verified || rjc.C(X1.id)) {
            this.f = null;
            this.L += am.M(f);
        } else if (X1.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            wo2 wo2Var = new wo2(R.drawable.filled_info, 0);
            wo2Var.I = 0.55f;
            wo2Var.J = -0.55f;
            float M = am.M(1.0f);
            float M2 = am.M(-1.0f);
            wo2Var.r = M;
            wo2Var.s = M2;
            spannableStringBuilder2.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) jh6.M0(2131751757, null));
            this.f = new ysb(spannableStringBuilder2, 12.0f, null);
            this.L = this.f.h() + am.M(12.0f) + am.M(15.33f) + this.L;
        } else if (Y1 == null || (botVerification = Y1.bot_verification) == null) {
            this.f = null;
            this.L += am.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.f = new ysb(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new an(botVerification.icon, this.f.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(ca7.h0(botVerification.description, false));
            ysb ysbVar3 = new ysb(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            ysbVar3.a();
            ysbVar3.l(5);
            Point point = am.q;
            ysbVar3.o(Math.min(point.x, point.y) * 0.5f);
            ysbVar3.q(this);
            this.f = ysbVar3;
            this.L = this.f.h() + am.M(12.0f) + am.M(15.33f) + this.L;
        }
        float max2 = Math.max(this.M, this.d.j());
        this.M = max2;
        float max3 = Math.max(max2, this.e.j());
        this.M = max3;
        float max4 = Math.max(max3, this.r);
        this.M = max4;
        this.M = Math.min(max4 + am.M(32.0f), i);
    }

    public final void c(float f, int i) {
        if (Math.abs(this.N - f) > 0.01f || i != this.O) {
            invalidate();
        }
        this.O = i;
        this.N = f;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.c;
            if (longValue == j) {
                b(j, li7.s1(i4).B1(this.c));
                return;
            }
            return;
        }
        if (i == ru7.S3 && ((Long) objArr[0]).longValue() == this.c) {
            oh7 P0 = li7.s1(i4).P0(this.c);
            this.K = P0;
            int i5 = P0.g;
            ljc ljcVar = this.n;
            if (ljcVar == null || i5 <= 0) {
                b(this.c, li7.s1(i4).B1(this.c));
                requestLayout();
            } else {
                ljcVar.b = new ysb(jh6.G(i5, "Groups", new Object[0]), 12.0f, am.o());
                int min = Math.min(3, this.K.e.size());
                qd0 qd0Var = this.H;
                qd0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.K.e.size()); i6++) {
                    qd0Var.j(i6, i4, (TLObject) this.K.e.get(i6));
                }
                qd0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ru7.f(i).b(this, ru7.G0);
        ru7.f(i).b(this, ru7.S3);
        this.H.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ru7.f(i).n(this, ru7.G0);
        ru7.f(i).n(this, ru7.S3);
        this.H.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        ewb ewbVar = this.b;
        int w0 = jwb.i1(ewbVar) ? jwb.w0(jwb.Fa, ewbVar) : -1;
        int i = this.J;
        Drawable drawable = this.I;
        if (i != w0) {
            this.J = w0;
            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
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
        if (ewbVar != null) {
            ewbVar.c(x, f3, measuredWidth, i2);
        } else {
            jwb.q(x, f3, measuredWidth, i2);
        }
        float f4 = 16.0f;
        canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), jwb.V0("paintChatActionBackground", ewbVar));
        if (ewbVar != null ? ewbVar.h() : jwb.d1()) {
            canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), jwb.V0("paintChatActionBackgroundDarken", ewbVar));
        }
        float f5 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.L) / 2.0f);
        float y = kq1.y(getHeight(), this.L, 2.0f, 0.0f);
        float f6 = 14.0f;
        canvas.translate(0.0f, am.M(14.0f));
        float M = y + am.M(14.0f);
        ysb ysbVar = this.d;
        float f7 = 32.0f;
        ysbVar.p = this.M - am.M(32.0f);
        ysbVar.c(width - (this.d.j() / 2.0f), this.d.h() / 2.0f, 1.0f, w0, canvas);
        canvas.translate(0.0f, this.d.h() + am.M(3.0f));
        float h = M + this.d.h() + am.M(3.0f);
        ysb ysbVar2 = this.e;
        ysbVar2.p = this.M - am.M(32.0f);
        ysbVar2.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 0.7f, w0, canvas);
        canvas.translate(0.0f, this.e.h() + am.M(11.0f));
        float h2 = this.e.h() + am.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f5, am.M(7.0f));
                h2 += am.M(7.0f);
            }
            canvas.save();
            ljc ljcVar = (ljc) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.M / f2)) + am.M(f4) + this.s;
            float f9 = h2;
            ysb ysbVar3 = ljcVar.a;
            float f10 = f4;
            boolean z = ljcVar.c;
            float f11 = f6;
            RectF rectF2 = ljcVar.d;
            float f12 = f7;
            float f13 = M2 - ysbVar3.c;
            float M3 = (width - (this.M / f8)) + am.M(f10) + this.s + am.M(7.66f);
            ysbVar3.p = (M3 - f13) - am.M(7.66f);
            int i4 = i3;
            ysbVar3.c(f13, ysbVar3.h() / f8, 0.7f, w0, canvas);
            float M4 = (width - (this.M / f8)) + am.M(f10) + this.s + am.M(7.66f);
            float M5 = (width - (this.M / f8)) + am.M(f10) + this.s + am.M(7.66f) + ljcVar.b.c;
            qd0 qd0Var = this.H;
            rectF2.set(M4, f9, M5 + (z ? qd0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + am.M(5.0f) : 0.0f), ljcVar.b.h() + f9);
            if (this.n == ljcVar) {
                RectF rectF3 = this.E;
                rectF3.set(rectF2);
                rectF3.inset(-am.M(4.0f), -am.M(f8));
                float a2 = this.G.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), ljcVar.b.h() / f8);
                pg0 pg0Var = this.F;
                if (pg0Var != null) {
                    pg0Var.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    pg0Var.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            ysb ysbVar4 = ljcVar.b;
            ysbVar4.p = (((this.M / f8) + width) - am.M(8.0f)) - M3;
            ysbVar4.c(M3, ljcVar.b.h() / f8, 1.0f, w0, canvas);
            if (z) {
                canvas.save();
                canvas.translate((width - (this.M / f8)) + am.M(f10) + this.s + am.M(7.66f) + ljcVar.b.c + am.M(f), am.M(1.0f));
                qd0Var.g(canvas);
                canvas.translate(qd0Var.A + am.M(1.0f), am.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, am.M(f11));
            h2 = am.M(f11) + f9;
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
            canvas.translate(0.0f, am.M(12.0f));
            ysb ysbVar5 = this.f;
            if (ysbVar5.f > 1) {
                ysbVar5.c(width - (ysbVar5.j() / f14), 0.0f, 0.7f, w0, canvas);
            } else {
                ysbVar5.p = this.M - am.M(f15);
                ysbVar5.c(width - (this.f.j() / f14), this.f.h() / f14, 0.7f, w0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), xz6.e(16.0f, (int) this.L, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        as1 as1Var;
        boolean z = this.n != null && this.E.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.x.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        pg0 pg0Var = this.F;
        e61 e61Var = this.G;
        e61 e61Var2 = this.y;
        if (action == 0) {
            e61Var2.c(z2);
            e61Var.c(z);
            pg0Var.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (e61Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof hw1) && (as1Var = ((hw1) S).p1) != null) {
                    as1Var.e(true, false);
                }
            } else if (e61Var.i) {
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
            e61Var.c(false);
            e61Var2.c(false);
            pg0Var.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            e61Var.c(false);
            e61Var2.c(false);
            pg0Var.setState(new int[0]);
        }
        return e61Var.i || e61Var2.i;
    }

    public void setAnimating(boolean z) {
        this.P = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.F || super.verifyDrawable(drawable);
    }
}
