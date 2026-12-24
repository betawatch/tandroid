// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class mxa extends FrameLayout implements f38 {
    public final h8c H;
    public final io I;
    public boolean J;
    public final io K;
    public long L;
    public c29 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public z4c Q;
    public final yg0 a;
    public final wi9 b;
    public final p5b c;
    public final fl2 d;
    public final kxa e;
    public lxa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public mxa(int i, h8c h8cVar, Context context) {
        super(context);
        this.y = hwc.w0;
        m93 m93Var = m93.h;
        this.I = new io(this, 0L, 350L, m93Var);
        this.K = new io(this, 0L, 350L, m93Var);
        this.O = new Paint();
        this.H = h8cVar;
        this.e = new kxa(this, h8cVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(yg0Var, mgf.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(yg0Var, mgf.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        wi9 wi9Var = new wi9(context, b);
        this.b = wi9Var;
        j38.i(wi9Var);
        n9c.X(wi9Var, this.J ? l8c.w6 : l8c.d5, h8cVar);
        wi9Var.setTextSize(1, 12.0f);
        wi9Var.setMaxLines(2);
        wi9Var.setGravity(49);
        wi9Var.setLines(2);
        wi9Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(wi9Var, mgf.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.c = p5bVar;
        n9c.W(p5bVar, l8c.d5, h8cVar);
        p5bVar.setTextSize(12);
        p5bVar.setMaxLines(2);
        p5bVar.setGravity(49);
        p5bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(p5bVar, mgf.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        fl2 fl2Var = new fl2(21, h8cVar, context);
        this.d = fl2Var;
        fl2Var.b(l8c.v5, l8c.b5, l8c.w5);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(4);
        fl2Var.setProgressDelegate(new wka(this, (byte) 3));
        addView(fl2Var, mgf.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = l8c.c6;
        Drawable W = l8c.W(l8c.u0(i2, h8cVar), cn.M(2.0f), cn.M(2.0f));
        j9c M = n9c.M(i2);
        setBackground(W);
        n9c.j(this, W, null, M, h8cVar);
    }

    public String a() {
        return xo6.M0(2131750369, null);
    }

    public final void b(boolean z, boolean z2) {
        this.d.a(z, z2);
        if (z) {
            return;
        }
        d(null, false, true);
    }

    public final void c(long j, boolean z, CharSequence charSequence) {
        String str = charSequence;
        kxa kxaVar = this.e;
        kxaVar.p = 1.0f;
        wi9 wi9Var = this.b;
        yg0 yg0Var = this.a;
        if (j == Long.MAX_VALUE) {
            wi9Var.setText(a());
            lxa lxaVar = this.f;
            if (lxaVar == null) {
                lxa lxaVar2 = new lxa(getContext(), yg0Var, true, R.drawable.large_repost_story, this.H);
                this.f = lxaVar2;
                lxaVar = lxaVar2;
            }
            yg0Var.m(null, null, lxaVar, null);
        } else {
            boolean D = km3.D(j);
            io ioVar = this.K;
            io ioVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = pq7.v1(i).a2(Long.valueOf(j));
                TL_account.RequirementToContact S2 = pq7.v1(i).S2(j);
                this.J = S2 instanceof TL_account.requirementToContactPremium;
                this.L = km3.j(S2);
                int i2 = this.J ? l8c.w6 : l8c.d5;
                h8c h8cVar = this.H;
                n9c.X(wi9Var, i2, h8cVar);
                ioVar2.a(this.J);
                ioVar.a(this.L > 0);
                invalidate();
                kxaVar.q(this.h);
                if (this.n != 2) {
                    if (uwc.B(this.h)) {
                        wi9Var.setText(xo6.M0(2131745825, null));
                        kxaVar.f(12);
                        yg0Var.m(null, null, kxaVar, this.h);
                    } else if (uwc.D(this.h)) {
                        wi9Var.setText(xo6.M0(2131745460, null));
                        kxaVar.f(1);
                        yg0Var.m(null, null, kxaVar, this.h);
                    }
                    yg0Var.setRoundRadius(cn.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? j03.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && pq7.v1(i).u2(j)) {
                    cca ccaVar = new cca(2);
                    ccaVar.b(l8c.u0(l8c.d9, h8cVar));
                    pr2 pr2Var = new pr2(2, ccaVar);
                    pr2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                wi9Var.setText(str);
                yg0Var.g(this.h, kxaVar);
                yg0Var.setRoundRadius(cn.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                ioVar2.f(true, 0.0f);
                this.L = pq7.v1(i).P1(j);
                ioVar.getClass();
                ioVar.f(true, 0.0f);
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
                if (str != null) {
                    wi9Var.setText(str);
                } else if (N0 == null) {
                    wi9Var.setText("");
                } else if (N0.monoforum) {
                    wi9Var.setText(px4.i(i, N0, false));
                } else {
                    wi9Var.setText(N0.title);
                }
                if (hh2.p0(N0)) {
                    px4.n(i, N0, kxaVar, yg0Var);
                } else {
                    kxaVar.p(N0);
                    yg0Var.g(N0, kxaVar);
                }
                yg0Var.setRoundRadius((N0 == null || !(N0.forum || N0.monoforum)) ? cn.M(28.0f) : cn.M(16.0f));
            }
        }
        this.w = j;
        this.d.a(z, false);
    }

    public final void d(TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2) {
        boolean z3 = this.x;
        boolean z4 = tL_forumTopic != null;
        if (z3 == z4 && z2) {
            return;
        }
        p5b p5bVar = this.c;
        g9b g9bVar = (g9b) p5bVar.getTag(R.id.spring_tag);
        if (g9bVar != null) {
            g9bVar.d();
        }
        if (z4) {
            if (z) {
                p5bVar.l(pq7.v1(this.y).D1(km3.n(tL_forumTopic.from_id), false), false);
            } else {
                p5bVar.l(px4.j(tL_forumTopic, p5bVar.getTextPaint(), null), false);
            }
            p5bVar.requestLayout();
        }
        if (z2) {
            g9b g9bVar2 = new g9b(new tt4(z4 ? 0.0f : 1000.0f));
            h9b h9bVar = new h9b(z4 ? 1000.0f : 0.0f);
            h9bVar.b(1500.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            g9bVar2.b(new a40(this, (byte) 16));
            g9bVar2.a(new dz0(this, (byte) 13));
            p5bVar.setTag(R.id.spring_tag, g9bVar2);
            g9bVar2.h();
        } else {
            wi9 wi9Var = this.b;
            if (z4) {
                p5bVar.setAlpha(1.0f);
                wi9Var.setAlpha(0.0f);
                p5bVar.setTranslationX(0.0f);
                wi9Var.setTranslationX(cn.M(10.0f));
            } else {
                p5bVar.setAlpha(0.0f);
                wi9Var.setAlpha(1.0f);
                p5bVar.setTranslationX(-cn.M(10.0f));
                wi9Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.o3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact S2 = user != null ? pq7.v1(i3).S2(this.h.id) : null;
            long P1 = this.w < 0 ? pq7.v1(i3).P1(this.w) : km3.j(S2);
            boolean z = S2 instanceof TL_account.requirementToContactPremium;
            if (this.J == z && this.L == P1) {
                return;
            }
            this.J = z;
            this.L = P1;
            n9c.X(this.b, z ? l8c.w6 : l8c.d5, this.H);
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        TLRPC.User user;
        h8c h8cVar;
        float f;
        float f2;
        float f3;
        boolean z;
        c29 c29Var;
        float f4;
        z4c z4cVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        yg0 yg0Var = this.a;
        if (view == yg0Var && this.n != 2 && (user = this.h) != null && !pq7.N2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.K.e(this.L > 0);
            h8c h8cVar2 = this.H;
            if (e > 0.0f) {
                float measuredWidth = (yg0Var.getMeasuredWidth() / 2.0f) + yg0Var.getLeft() + cn.M(18.0f);
                float measuredHeight = ((yg0Var.getMeasuredHeight() / 2.0f) + yg0Var.getTop()) - cn.M(20.83f);
                z4c z4cVar2 = this.Q;
                if (z4cVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = z4cVar2.c + cn.M(10.0f);
                        float M2 = cn.M(14.33f);
                        RectF rectF = cn.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-cn.M(1.33f), cn.M(-1.33f));
                        int u0 = l8c.u0(l8c.b5, h8cVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(cn.M(1.33f), cn.M(1.33f));
                        paint.setColor(l8c.u0(l8c.v5, h8cVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        z4cVar = this.Q;
                        if (z4cVar == null) {
                            h8cVar = h8cVar2;
                            z4cVar.c(cn.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            h8cVar = h8cVar2;
                        }
                    }
                } else {
                    f4 = measuredWidth;
                    f = 0.0f;
                    f3 = 5.0f;
                }
                StringBuilder sb = new StringBuilder("⭐️");
                long j6 = this.L;
                this.P = j6;
                sb.append(cn.p0((int) j6, 0));
                f2 = 9.33f;
                z4cVar2 = new z4c(djb.c1(sb.toString(), 0.65f, null), 9.33f, cn.o());
                this.Q = z4cVar2;
                float M3 = z4cVar2.c + cn.M(10.0f);
                float M22 = cn.M(14.33f);
                RectF rectF2 = cn.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-cn.M(1.33f), cn.M(-1.33f));
                int u02 = l8c.u0(l8c.b5, h8cVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(cn.M(1.33f), cn.M(1.33f));
                paint2.setColor(l8c.u0(l8c.v5, h8cVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                z4cVar = this.Q;
                if (z4cVar == null) {
                }
            } else {
                h8cVar = h8cVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.I.e(this.J);
            if (e2 > f) {
                int bottom = yg0Var.getBottom() - cn.M(9.0f);
                int right = yg0Var.getRight() - cn.M(f2);
                canvas.save();
                l8c.q0.setColor(l8c.u0(l8c.X5, h8cVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, cn.M(12.0f) * e2, l8c.q0);
                c29 c29Var2 = this.M;
                if (c29Var2 == null) {
                    c29Var = new c29(l8c.uk, l8c.vk, -1, -1, this.H);
                    this.M = c29Var;
                } else {
                    c29Var = c29Var2;
                }
                c29Var.d(right - cn.M(10.0f), 0.0f, bottom - cn.M(10.0f), cn.M(10.0f) + right, 0.0f, cn.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, cn.M(10.0f) * e2, this.M.f);
                if (this.N == null) {
                    Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                    this.N = mutate;
                    mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.N.setBounds((int) (f8 - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * e2)), (int) (f9 - (((this.N.getIntrinsicHeight() / 2.0f) * 0.875f) * e2)), (int) (((this.N.getIntrinsicWidth() / 2.0f) * 0.875f * e2) + f8), (int) (((this.N.getIntrinsicHeight() / 2.0f) * 0.875f * e2) + f9));
                this.N.setAlpha((int) (255.0f * e2));
                this.N.draw(canvas);
                canvas.restore();
            }
            if (!this.J) {
                TLRPC.User user2 = this.h;
                if (!user2.self && !user2.bot) {
                    TLRPC.UserStatus userStatus = user2.status;
                    int i = this.y;
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || pq7.v1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = yg0Var.getBottom() - cn.M(6.0f);
                            int right2 = yg0Var.getRight() - cn.M(10.0f);
                            l8c.q0.setColor(l8c.u0(l8c.X5, h8cVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, cn.M(7.0f) * this.r * f12 * f13, l8c.q0);
                            l8c.q0.setColor(l8c.u0(l8c.N8, h8cVar));
                            canvas.drawCircle(f10, f11, xyb.C(cn.M(f3), this.r, f12, f13), l8c.q0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    yg0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                yg0Var.invalidate();
                                invalidate();
                                return drawChild;
                            }
                        }
                    }
                }
            }
            z = false;
            if (!z) {
            }
            int bottom22 = yg0Var.getBottom() - cn.M(6.0f);
            int right22 = yg0Var.getRight() - cn.M(10.0f);
            l8c.q0.setColor(l8c.u0(l8c.X5, h8cVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, cn.M(7.0f) * this.r * f122 * f132, l8c.q0);
            l8c.q0.setColor(l8c.u0(l8c.N8, h8cVar));
            canvas.drawCircle(f102, f112, xyb.C(cn.M(f3), this.r, f122, f132), l8c.q0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public yg0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.y).b(this, j38.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.y).n(this, j38.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        yg0 yg0Var = this.a;
        int measuredWidth = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
        int measuredHeight = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
        l8c.l0.setColor(l8c.u0(l8c.v5, this.H));
        l8c.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = cn.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = cn.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, yg0Var.getRoundRadius()[0], yg0Var.getRoundRadius()[0], l8c.l0);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
