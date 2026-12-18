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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class huc extends View implements r18 {
    public static final /* synthetic */ int U = 0;
    public final v61 H;
    public final RectF I;
    public final w2a J;
    public final v61 K;
    public final ce0 L;
    public final Drawable M;
    public int N;
    public io7 O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public boolean T;
    public final int a;
    public final f6c b;
    public final xpa c;
    public long d;
    public y2c e;
    public y2c f;
    public y2c h;
    public final ArrayList n;
    public guc r;
    public float s;
    public float w;
    public float x;
    public final RectF y;

    public huc(int i, f6c f6cVar, Context context) {
        super(context);
        this.n = new ArrayList();
        this.y = new RectF();
        this.H = new v61(this);
        this.I = new RectF();
        this.K = new v61(this);
        ce0 ce0Var = new ce0(this, false);
        this.L = ce0Var;
        this.N = -1;
        this.a = i;
        this.b = f6cVar;
        this.c = new xpa(f6cVar);
        w2a V = j6c.V(822083583, 8, 8);
        this.J = V;
        V.setCallback(this);
        ce0Var.p = cm.M(50.0f);
        ce0Var.o = cm.M(13.0f);
        ce0Var.x = false;
        ce0Var.s = cm.M(13.0f);
        ce0Var.h(cm.M(18.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_mini_forumarrow).mutate();
        this.M = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final guc a(CharSequence charSequence, String str, boolean z) {
        ArrayList arrayList = this.n;
        if (!arrayList.isEmpty()) {
            this.P += cm.M(7.0f);
        }
        guc gucVar = new guc(charSequence, str, z);
        arrayList.add(gucVar);
        this.P += cm.M(14.0f);
        this.w = Math.max(this.w, gucVar.a.c);
        this.x = Math.max(this.x, gucVar.b.c + (z ? cm.M(38.0f) : 0));
        return gucVar;
    }

    public final void b(long j, TLRPC.PeerSettings peerSettings) {
        TLRPC.User X1;
        TLRPC.UserFull Y1;
        float f;
        TL_bots.BotVerification botVerification;
        this.d = j;
        this.Q = 0.0f;
        this.P = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.n.clear();
        int i = (int) (cm.q.x * 0.95f);
        this.P += cm.M(14.0f);
        y2c y2cVar = new y2c(gl3.k(ztc.w0, j), 14.0f, cm.o());
        this.e = y2cVar;
        this.P = y2cVar.h() + cm.M(3.0f) + this.P;
        int i2 = this.a;
        y2c y2cVar2 = new y2c(on6.M0(gz2.r(i2).x(j) ? 2131751760 : 2131751759, null), 14.0f, null);
        this.f = y2cVar2;
        this.P = y2cVar2.h() + cm.M(11.0f) + this.P;
        if (peerSettings != null && peerSettings.phone_country != null) {
            String M0 = on6.M0(2131751756, null);
            String str = peerSettings.phone_country;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String E0 = on6.E0(str);
            if (!TextUtils.isEmpty(E0)) {
                spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            }
            String i0 = on6.i0(2131751755, str);
            if (TextUtils.isEmpty(i0)) {
                spannableStringBuilder.append((CharSequence) str);
            } else {
                spannableStringBuilder.append((CharSequence) i0);
            }
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cm.M(12.0f));
            a(m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), true, null, 0), M0, false);
        }
        if (peerSettings != null && peerSettings.registration_month != null) {
            String M02 = on6.M0(2131751754, null);
            String str2 = peerSettings.registration_month;
            String[] split = str2.split("\\.");
            if (split.length == 2) {
                int parseInt = Integer.parseInt(split[0]);
                int parseInt2 = Integer.parseInt(split[1]);
                Calendar calendar = Calendar.getInstance();
                calendar.set(parseInt2, parseInt - 1, 1, 0, 0, 0);
                calendar.set(14, 0);
                str2 = on6.e0(calendar.getTimeInMillis() / 1000, true);
            }
            a(str2, M02, false);
        }
        if (j < 0) {
            X1 = null;
            Y1 = null;
        } else {
            X1 = ep7.s1(i2).X1(Long.valueOf(j));
            Y1 = ep7.s1(i2).Y1(j);
        }
        if (Y1 != null || j <= 0) {
            f = 14.0f;
        } else {
            f = 14.0f;
            ep7.s1(i2).o3(0, ep7.s1(i2).X1(Long.valueOf(j)), true);
        }
        if (Y1 != null) {
            io7 P0 = ep7.s1(i2).P0(j);
            this.O = P0;
            int max = Math.max(Y1.common_chats_count, P0.g);
            if (max > 0) {
                this.r = a(on6.G(max, "Groups", new Object[0]), on6.M0(2131751761, null), true);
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
        this.s = this.w + cm.M(7.66f) + this.x;
        if (X1 == null || X1.verified || muc.C(X1.id)) {
            this.h = null;
            this.P += cm.M(f);
        } else if (X1.bot_verification_icon == 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("i  ");
            mq2 mq2Var = new mq2(R.drawable.filled_info, 0);
            mq2Var.L = 0.55f;
            mq2Var.M = -0.55f;
            float M = cm.M(1.0f);
            float M2 = cm.M(-1.0f);
            mq2Var.r = M;
            mq2Var.s = M2;
            spannableStringBuilder2.setSpan(mq2Var, 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) on6.M0(2131751757, null));
            this.h = new y2c(spannableStringBuilder2, 12.0f, null);
            this.P = this.h.h() + cm.M(12.0f) + cm.M(15.33f) + this.P;
        } else if (Y1 == null || (botVerification = Y1.bot_verification) == null) {
            this.h = null;
            this.P += cm.M(f);
        } else {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("i  ");
            this.h = new y2c(spannableStringBuilder3, 12.0f, null);
            spannableStringBuilder3.setSpan(new cn(botVerification.icon, this.h.a.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder3.append(ug7.h0(botVerification.description, false));
            y2c y2cVar3 = new y2c(spannableStringBuilder3, 12.0f, null);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            y2cVar3.a();
            y2cVar3.l(5);
            Point point = cm.q;
            y2cVar3.o(Math.min(point.x, point.y) * 0.5f);
            y2cVar3.q(this);
            this.h = y2cVar3;
            this.P = this.h.h() + cm.M(12.0f) + cm.M(15.33f) + this.P;
        }
        float max2 = Math.max(this.Q, this.e.j());
        this.Q = max2;
        float max3 = Math.max(max2, this.f.j());
        this.Q = max3;
        float max4 = Math.max(max3, this.s);
        this.Q = max4;
        this.Q = Math.min(max4 + cm.M(32.0f), i);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.G0;
        int i4 = this.a;
        if (i == i3) {
            long longValue = ((Long) objArr[0]).longValue();
            long j = this.d;
            if (longValue == j) {
                b(j, ep7.s1(i4).B1(this.d));
                return;
            }
            return;
        }
        if (i == v18.S3 && ((Long) objArr[0]).longValue() == this.d) {
            io7 P0 = ep7.s1(i4).P0(this.d);
            this.O = P0;
            int i5 = P0.g;
            guc gucVar = this.r;
            if (gucVar == null || i5 <= 0) {
                b(this.d, ep7.s1(i4).B1(this.d));
                requestLayout();
            } else {
                gucVar.b = new y2c(on6.G(i5, "Groups", new Object[0]), 12.0f, cm.o());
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
        v18.f(i).b(this, v18.G0);
        v18.f(i).b(this, v18.S3);
        this.L.e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v18.f(i).n(this, v18.G0);
        v18.f(i).n(this, v18.S3);
        this.L.f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        f6c f6cVar = this.b;
        int u0 = j6c.g1(f6cVar) ? j6c.u0(j6c.za, f6cVar) : -1;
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
        xpa xpaVar = this.c;
        xpaVar.c(measuredWidth, i2, x, f3);
        float f4 = 16.0f;
        float f5 = 1.0f;
        canvas.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), xpaVar.b(1.0f, 1));
        float f6 = 0.0f;
        canvas.translate(0.0f, (getHeight() - this.P) / 2.0f);
        float x2 = fr1.x(getHeight(), this.P, 2.0f, 0.0f);
        float f7 = 14.0f;
        canvas.translate(0.0f, cm.M(14.0f));
        float M = x2 + cm.M(14.0f);
        y2c y2cVar = this.e;
        y2cVar.p = this.Q - cm.M(32.0f);
        y2cVar.c(width - (this.e.j() / 2.0f), this.e.h() / 2.0f, 1.0f, u0, canvas);
        canvas.translate(0.0f, this.e.h() + cm.M(3.0f));
        float h = this.e.h() + cm.M(3.0f) + M;
        y2c y2cVar2 = this.f;
        y2cVar2.p = this.Q - cm.M(32.0f);
        y2cVar2.c(width - (this.f.j() / 2.0f), this.f.h() / 2.0f, 0.7f, u0, canvas);
        canvas.translate(0.0f, this.f.h() + cm.M(11.0f));
        float h2 = this.f.h() + cm.M(11.0f) + h;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                canvas.translate(f6, cm.M(7.0f));
                h2 += cm.M(7.0f);
            }
            canvas.save();
            guc gucVar = (guc) arrayList.get(i3);
            float f8 = f2;
            float M2 = (width - (this.Q / f2)) + cm.M(f4) + this.w;
            float f9 = h2;
            y2c y2cVar3 = gucVar.a;
            float f10 = f7;
            boolean z = gucVar.c;
            float f11 = f4;
            RectF rectF2 = gucVar.d;
            float f12 = f5;
            float f13 = M2 - y2cVar3.c;
            float M3 = (width - (this.Q / f8)) + cm.M(f11) + this.w + cm.M(7.66f);
            y2cVar3.p = (M3 - f13) - cm.M(7.66f);
            int i4 = i3;
            y2cVar3.c(f13, y2cVar3.h() / f8, 0.7f, u0, canvas);
            float M4 = (width - (this.Q / f8)) + cm.M(f11) + this.w + cm.M(7.66f);
            float M5 = (width - (this.Q / f8)) + cm.M(f11) + this.w + cm.M(7.66f) + gucVar.b.c;
            ce0 ce0Var = this.L;
            rectF2.set(M4, f9, M5 + (z ? ce0Var.A + (drawable.getIntrinsicWidth() * 0.8f) + cm.M(5.0f) : 0.0f), gucVar.b.h() + f9);
            if (this.r == gucVar) {
                RectF rectF3 = this.I;
                rectF3.set(rectF2);
                rectF3.inset(-cm.M(4.0f), -cm.M(f8));
                float a2 = this.K.a(0.025f);
                f = 4.0f;
                canvas.scale(a2, a2, rectF3.centerX(), gucVar.b.h() / f8);
                w2a w2aVar = this.J;
                if (w2aVar != null) {
                    w2aVar.setBounds((int) rectF3.left, (int) (rectF3.top - f9), (int) rectF3.right, (int) (rectF3.bottom - f9));
                    w2aVar.draw(canvas);
                }
            } else {
                f = 4.0f;
            }
            y2c y2cVar4 = gucVar.b;
            y2cVar4.p = (((this.Q / f8) + width) - cm.M(8.0f)) - M3;
            y2cVar4.c(M3, gucVar.b.h() / f8, 1.0f, u0, canvas);
            if (z) {
                canvas.save();
                canvas.translate((width - (this.Q / f8)) + cm.M(f11) + this.w + cm.M(7.66f) + gucVar.b.c + cm.M(f), cm.M(f12));
                ce0Var.g(canvas);
                canvas.translate(ce0Var.A + cm.M(f12), cm.M(13.0f) / f8);
                drawable.setBounds(0, (int) (((-drawable.getIntrinsicHeight()) * 0.8f) / f8), (int) (drawable.getIntrinsicWidth() * 0.8f), (int) ((drawable.getIntrinsicHeight() * 0.8f) / f8));
                drawable.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            canvas.translate(0.0f, cm.M(f10));
            h2 = cm.M(f10) + f9;
            i3 = i4 + 1;
            f2 = f8;
            f7 = f10;
            f4 = f11;
            f5 = f12;
            f6 = 0.0f;
        }
        float f14 = f2;
        if (this.h != null) {
            canvas.translate(0.0f, cm.M(12.0f));
            y2c y2cVar5 = this.h;
            if (y2cVar5.f > 1) {
                y2cVar5.c(width - (y2cVar5.j() / f14), 0.0f, 0.7f, u0, canvas);
            } else {
                y2cVar5.p = this.Q - cm.M(32.0f);
                y2cVar5.c(width - (this.h.j() / f14), this.h.h() / f14, 0.7f, u0, canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ny6.c(16.0f, (int) this.P, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ss1 ss1Var;
        boolean z = this.r != null && this.I.contains(motionEvent.getX(), motionEvent.getY());
        boolean z2 = !z && this.y.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        w2a w2aVar = this.J;
        v61 v61Var = this.K;
        v61 v61Var2 = this.H;
        if (action == 0) {
            v61Var2.c(z2);
            v61Var.c(z);
            w2aVar.setState(z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0]);
        } else if (motionEvent.getAction() == 1) {
            if (v61Var2.i) {
                e S = LaunchActivity.S();
                if ((S instanceof zw1) && (ss1Var = ((zw1) S).s1) != null) {
                    ss1Var.e(true, false);
                }
            } else if (v61Var.i) {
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
            v61Var.c(false);
            v61Var2.c(false);
            w2aVar.setState(new int[0]);
        } else if (motionEvent.getAction() == 3) {
            v61Var.c(false);
            v61Var2.c(false);
            w2aVar.setState(new int[0]);
        }
        return v61Var.i || v61Var2.i;
    }

    public void setAnimating(boolean z) {
        this.T = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.J || super.verifyDrawable(drawable);
    }
}
