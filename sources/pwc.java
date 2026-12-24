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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pwc extends View implements f38 {
    public static final /* synthetic */ int U = 0;
    public final v71 H;
    public final RectF I;
    public final l4a J;
    public final v71 K;
    public final cf0 L;
    public final Drawable M;
    public int N;
    public tp7 O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public boolean T;
    public final int a;
    public final h8c b;
    public final ora c;
    public long d;
    public z4c e;
    public z4c f;
    public z4c h;
    public final ArrayList n;
    public owc r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public pwc(int i, h8c h8cVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.H = new v71(this);
        this.I = new RectF();
        this.K = new v71(this);
        cf0 cf0Var = new cf0(this, false);
        this.L = cf0Var;
        this.N = -1;
        this.a = i;
        this.b = h8cVar;
        this.c = new ora(h8cVar);
        l4a W = l8c.W(822083583, 8, 8);
        this.J = W;
        W.setCallback(this);
        cf0Var.p = cn.M(50.0f);
        cf0Var.o = cn.M(13.0f);
        cf0Var.x = false;
        cf0Var.s = cn.M(13.0f);
        cf0Var.h(cn.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.M = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final owc a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.P += cn.M(7.0f);
        }
        owc owcVar = new owc(charSequence, str, z);
        arrayList.add(owcVar);
        this.P += cn.M(14.0f);
        this.w = Math.max(this.w, owcVar.a.c);
        this.x = Math.max(this.x, owcVar.b.c + (z ? cn.M(38.0f) : 0));
        return owcVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        TLRPC.User a2;
        TLRPC.UserFull b2;
        float f;
        TL_bots.BotVerification botVerification;
        this.d = j;
        this.Q = 0.0f;
        this.P = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i = (int) (cn.q.x * 0.95f);
        this.P += cn.M(14.0f);
        z4c z4cVar = new z4c(km3.k(hwc.w0, j), 14.0f, cn.o());
        this.e = z4cVar;
        this.P = z4cVar.h() + cn.M(3.0f) + this.P;
        int i2 = this.a;
        z4c z4cVar2 = new z4c(xo6.M0(j03.r(i2).x(j) ? 2131751724 : 2131751723, null), 14.0f, null);
        this.f = z4cVar2;
        this.P = z4cVar2.h() + cn.M(11.0f) + this.P;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = xo6.M0(2131751720, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = xo6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = xo6.i0(2131751719, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cn.M(12.0f));
            a(u24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = xo6.M0(2131751718, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = xo6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            a2 = null;
            b2 = null;
        } else {
            a2 = pq7.v1(i2).a2(Long.valueOf(j));
            b2 = pq7.v1(i2).b2(j);
        }
        if (b2 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            pq7.v1(i2).s3(0, pq7.v1(i2).a2(Long.valueOf(j)), true);
        }
        if (b2 != null) {
            tp7 Q0 = pq7.v1(i2).Q0(j);
            this.O = Q0;
            int max = Math.max(b2.common_chats_count, Q0.g);
            if (max > 0) {
                this.r = a(xo6.G(max, "Groups", new Object[0]), xo6.M0(2131751725, null), true);
                int min = Math.min(3, this.O.e.size());
                cf0 cf0Var = this.L;
                cf0Var.i(min);
                for (int i3 = 0; i3 < Math.min(3, this.O.e.size()); i3++) {
                    cf0Var.j(i3, i2, (TLObject) this.O.e.get(i3));
                }
                cf0Var.a(true, true);
            } else {
                this.O = null;
                this.r = null;
            }
        } else {
            this.O = null;
            this.r = null;
        }
        this.s = this.w + cn.M(7.66f) + this.x;
        if (a2 == null || a2.verified || uwc.C(a2.id)) {
            this.h = null;
            this.P += cn.M(f);
        } else if (a2.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            pr2 pr2Var = new pr2(R.drawable.filled_info, 0);
            pr2Var.L = 0.55f;
            pr2Var.M = -0.55f;
            float M = cn.M(1.0f);
            float M2 = cn.M(-1.0f);
            pr2Var.r = M;
            pr2Var.s = M2;
            spannableStringBuilder2.setSpan(pr2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) xo6.M0(2131751721, null));
            this.h = new z4c(spannableStringBuilder2, 12.0f, null);
            this.P = this.h.h() + cn.M(12.0f) + cn.M(15.33f) + this.P;
        } else if (b2 == null || (botVerification = b2.bot_verification) == null) {
            this.h = null;
            this.P += cn.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.h = new z4c(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new co(botVerification.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(fi7.i0(botVerification.description, false));
            z4c z4cVar3 = new z4c(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            z4cVar3.a();
            z4cVar3.l(5);
            Point point = cn.q;
            z4cVar3.o(Math.min(point.x, point.y) * 0.5f);
            z4cVar3.q(this);
            this.h = z4cVar3;
            this.P = this.h.h() + cn.M(12.0f) + cn.M(15.33f) + this.P;
        }
        float max2 = Math.max(this.Q, this.e.j());
        this.Q = max2;
        float max3 = Math.max(max2, this.f.j());
        this.Q = max3;
        float max4 = Math.max(max3, this.s);
        this.Q = max4;
        this.Q = Math.min(max4 + cn.M(32.0f), i);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, pq7.v1(i4).E1(this.d));
                return;
            }
            return;
        }
        if (i == j38.V3 && ((Long) objArr[0]).longValue() == this.d) {
            tp7 Q0 = pq7.v1(i4).Q0(this.d);
            this.O = Q0;
            int i5 = Q0.g;
            owc owcVar = this.r;
            if (owcVar == null || i5 <= 0) {
                b(this.d, pq7.v1(i4).E1(this.d));
                requestLayout();
            } else {
                owcVar.b = new z4c(xo6.G(i5, "Groups", new Object[0]), 12.0f, cn.o());
                int min = Math.min(3, this.O.e.size());
                cf0 cf0Var = this.L;
                cf0Var.i(min);
                for (int i6 = 0; i6 < Math.min(3, this.O.e.size()); i6++) {
                    cf0Var.j(i6, i4, (TLObject) this.O.e.get(i6));
                }
                cf0Var.a(true, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        j38.f(i).b(this, j38.G0);
        j38.f(i).b(this, j38.V3);
        this.L.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        j38.f(i).n(this, j38.G0);
        j38.f(i).n(this, j38.V3);
        this.L.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        h8c h8cVar = this.b;
        int u0 = l8c.h1(h8cVar) ? l8c.u0(l8c.za, h8cVar) : -1;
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
        ora oraVar = this.c;
        oraVar.c(measuredWidth, i2, x, f3);
        float f4 = 16.0f;
        float f5 = 1.0f;
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), oraVar.b(1.0f, 1));
        float f6 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.P) / 2.0f);
        float x2 = ds1.x(getHeight(), this.P, 2.0f, 0.0f);
        float f7 = 14.0f;
        canvas.translate(0.0f, cn.M(14.0f));
        float M = x2 + cn.M(14.0f);
        z4c z4cVar = this.e;
        z4cVar.p = this.Q - cn.M(32.0f);
        z4cVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, u0, canvas);
        canvas.translate(0.0f, this.e.h() + cn.M(3.0f));
        float h = this.e.h() + cn.M(3.0f) + M;
        z4c z4cVar2 = this.f;
        z4cVar2.p = this.Q - cn.M(32.0f);
        z4cVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, u0, canvas);
        canvas.translate(0.0f, this.f.h() + cn.M(11.0f));
        float h2 = this.f.h() + cn.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f6, cn.M(7.0f));
                h2 += cn.M(7.0f);
            }
            canvas.save();
            owc owcVar = (owc) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.Q / f2)) + cn.M(f4) + this.w;
            float f9 = h2;
            z4c z4cVar3 = owcVar.a;
            float f10 = f7;
            boolean z = owcVar.c;
            float f11 = f4;
            RectF rectF2 = owcVar.d;
            float f12 = f5;
            float f13 = M2 - z4cVar3.c;
            float M3 = (width - (this.Q / f8)) + cn.M(f11) + this.w + cn.M(7.66f);
            z4cVar3.p = (M3 - f13) - cn.M(7.66f);
            int i4 = i3;
            z4cVar3.c(f13, z4cVar3.h() / f8, 0.7f, u0, canvas);
            float M4 = (width - (this.Q / f8)) + cn.M(f11) + this.w + cn.M(7.66f);
            float M5 = (width - (this.Q / f8)) + cn.M(f11) + this.w + cn.M(7.66f) + owcVar.b.c;
            cf0 cf0Var = this.L;
            rectF2.set(M4, f9, M5 + (z ? cf0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + cn.M(5.0f) : 0.0f), owcVar.b.h() + f9);
            if (this.r == owcVar) {
                RectF rectF3 = this.I;
                rectF3.set(rectF2);
                rectF3.inset(-cn.M(4.0f), -cn.M(f8));
                float a2 = this.K.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), owcVar.b.h() / f8);
                l4a l4aVar = this.J;
                if (l4aVar != null) {
                    l4aVar.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    l4aVar.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            z4c z4cVar4 = owcVar.b;
            z4cVar4.p = (((this.Q / f8) + width) - cn.M(8.0f)) - M3;
            z4cVar4.c(M3, owcVar.b.h() / f8, 1.0f, u0, canvas);
            if (z) {
                canvas.save();
                canvas.translate((width - (this.Q / f8)) + cn.M(f11) + this.w + cn.M(7.66f) + owcVar.b.c + cn.M(f), cn.M(f12));
                cf0Var.g(canvas);
                canvas.translate(cf0Var.A + cn.M(f12), cn.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, cn.M(f10));
            h2 = cn.M(f10) + f9;
            i3 = i4 + 1;
            f2 = f8;
            f7 = f10;
            f4 = f11;
            f5 = f12;
            f6 = 0.0f;
        }
        float f14 = f2;
        if (this.h != null) {
            canvas.translate(0.0f, cn.M(12.0f));
            z4c z4cVar5 = this.h;
            if (z4cVar5.f > 1) {
                z4cVar5.c(width - (z4cVar5.j() / f14), 0.0f, 0.7f, u0, canvas);
            } else {
                z4cVar5.p = this.Q - cn.M(32.0f);
                z4cVar5.c(width - (this.h.j() / f14), this.h.h() / f14, 0.7f, u0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), yz6.c(16.0f, (int) this.P, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qt1 qt1Var;
        boolean z = this.r != null && this.I.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.y.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        l4a l4aVar = this.J;
        v71 v71Var = this.K;
        v71 v71Var2 = this.H;
        if (action == 0) {
            v71Var2.c(z2);
            v71Var.c(z);
            l4aVar.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (v71Var2.i) {
                e T = LaunchActivity.T();
                if ((T instanceof yx1) && (qt1Var = ((yx1) T).t1) != null) {
                    qt1Var.e(true, false);
                }
            } else if (v71Var.i) {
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
            v71Var.c(false);
            v71Var2.c(false);
            l4aVar.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            v71Var.c(false);
            v71Var2.c(false);
            l4aVar.setState(new int[0]);
        }
        return v71Var.i || v71Var2.i;
    }

    public void setAnimating(boolean z) {
        this.T = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.J || super.verifyDrawable(drawable);
    }
}
