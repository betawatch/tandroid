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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class mwa extends FrameLayout implements r28 {
    public final z6c H;
    public final io I;
    public boolean J;
    public final io K;
    public long L;
    public d19 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public t3c Q;
    public final yg0 a;
    public final wh9 b;
    public final q4b c;
    public final dl2 d;
    public final kwa e;
    public lwa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public mwa(int i, z6c z6cVar, Context context) {
        super(context);
        this.y = yuc.w0;
        k93 k93Var = k93.h;
        this.I = new io(this, 0L, 350L, k93Var);
        this.K = new io(this, 0L, 350L, k93Var);
        this.O = new Paint();
        this.H = z6cVar;
        this.e = new kwa(this, z6cVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(yg0Var, eff.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(yg0Var, eff.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        wh9 wh9Var = new wh9(context, b);
        this.b = wh9Var;
        v28.i(wh9Var);
        f8c.X(wh9Var, this.J ? d7c.w6 : d7c.d5, z6cVar);
        wh9Var.setTextSize(1, 12.0f);
        wh9Var.setMaxLines(2);
        wh9Var.setGravity(49);
        wh9Var.setLines(2);
        wh9Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(wh9Var, eff.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        f8c.W(q4bVar, d7c.d5, z6cVar);
        q4bVar.setTextSize(12);
        q4bVar.setMaxLines(2);
        q4bVar.setGravity(49);
        q4bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(q4bVar, eff.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.d = dl2Var;
        dl2Var.b(d7c.v5, d7c.b5, d7c.w5);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(4);
        dl2Var.setProgressDelegate(new cka(this, b));
        addView(dl2Var, eff.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = d7c.c6;
        Drawable W = d7c.W(d7c.u0(i2, z6cVar), cn.M(2.0f), cn.M(2.0f));
        b8c M = f8c.M(i2);
        setBackground(W);
        f8c.j(this, W, null, M, z6cVar);
    }

    public String a() {
        return uo6.M0(2131750368, null);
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
        kwa kwaVar = this.e;
        kwaVar.p = 1.0f;
        wh9 wh9Var = this.b;
        yg0 yg0Var = this.a;
        if (j == Long.MAX_VALUE) {
            wh9Var.setText(a());
            lwa lwaVar = this.f;
            if (lwaVar == null) {
                lwa lwaVar2 = new lwa(getContext(), yg0Var, true, R.drawable.large_repost_story, this.H);
                this.f = lwaVar2;
                lwaVar = lwaVar2;
            }
            yg0Var.m(null, null, lwaVar, null);
        } else {
            boolean D = im3.D(j);
            io ioVar = this.K;
            io ioVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = cq7.w1(i).b2(Long.valueOf(j));
                TL_account.RequirementToContact T2 = cq7.w1(i).T2(j);
                this.J = T2 instanceof TL_account.requirementToContactPremium;
                this.L = im3.j(T2);
                int i2 = this.J ? d7c.w6 : d7c.d5;
                z6c z6cVar = this.H;
                f8c.X(wh9Var, i2, z6cVar);
                ioVar2.a(this.J);
                ioVar.a(this.L > 0);
                invalidate();
                kwaVar.q(this.h);
                if (this.n != 2) {
                    if (lvc.B(this.h)) {
                        wh9Var.setText(uo6.M0(2131745828, null));
                        kwaVar.f(12);
                        yg0Var.m(null, null, kwaVar, this.h);
                    } else if (lvc.D(this.h)) {
                        wh9Var.setText(uo6.M0(2131745463, null));
                        kwaVar.f(1);
                        yg0Var.m(null, null, kwaVar, this.h);
                    }
                    yg0Var.setRoundRadius(cn.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? h03.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && cq7.w1(i).v2(j)) {
                    cba cbaVar = new cba(2);
                    cbaVar.b(d7c.u0(d7c.d9, z6cVar));
                    nr2 nr2Var = new nr2(2, cbaVar);
                    nr2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                wh9Var.setText(str);
                yg0Var.g(this.h, kwaVar);
                yg0Var.setRoundRadius(cn.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                ioVar2.f(true, 0.0f);
                this.L = cq7.w1(i).Q1(j);
                ioVar.getClass();
                ioVar.f(true, 0.0f);
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
                if (str != null) {
                    wh9Var.setText(str);
                } else if (O0 == null) {
                    wh9Var.setText("");
                } else if (O0.monoforum) {
                    wh9Var.setText(nx4.i(i, O0, false));
                } else {
                    wh9Var.setText(O0.title);
                }
                if (fh2.p0(O0)) {
                    nx4.n(i, O0, kwaVar, yg0Var);
                } else {
                    kwaVar.p(O0);
                    yg0Var.g(O0, kwaVar);
                }
                yg0Var.setRoundRadius((O0 == null || !(O0.forum || O0.monoforum)) ? cn.M(28.0f) : cn.M(16.0f));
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
        q4b q4bVar = this.c;
        h8b h8bVar = (h8b) q4bVar.getTag(R.id.spring_tag);
        if (h8bVar != null) {
            h8bVar.d();
        }
        if (z4) {
            if (z) {
                q4bVar.l(cq7.w1(this.y).E1(im3.n(tL_forumTopic.from_id), false), false);
            } else {
                q4bVar.l(nx4.j(tL_forumTopic, q4bVar.getTextPaint(), null), false);
            }
            q4bVar.requestLayout();
        }
        if (z2) {
            h8b h8bVar2 = new h8b(new rt4(z4 ? 0.0f : 1000.0f));
            i8b i8bVar = new i8b(z4 ? 1000.0f : 0.0f);
            i8bVar.b(1500.0f);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            h8bVar2.b(new a40(this, (byte) 16));
            h8bVar2.a(new cz0(this, (byte) 13));
            q4bVar.setTag(R.id.spring_tag, h8bVar2);
            h8bVar2.h();
        } else {
            wh9 wh9Var = this.b;
            if (z4) {
                q4bVar.setAlpha(1.0f);
                wh9Var.setAlpha(0.0f);
                q4bVar.setTranslationX(0.0f);
                wh9Var.setTranslationX(cn.M(10.0f));
            } else {
                q4bVar.setAlpha(0.0f);
                wh9Var.setAlpha(1.0f);
                q4bVar.setTranslationX(-cn.M(10.0f));
                wh9Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.o3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact T2 = user != null ? cq7.w1(i3).T2(this.h.id) : null;
            long Q1 = this.w < 0 ? cq7.w1(i3).Q1(this.w) : im3.j(T2);
            boolean z = T2 instanceof TL_account.requirementToContactPremium;
            if (this.J == z && this.L == Q1) {
                return;
            }
            this.J = z;
            this.L = Q1;
            f8c.X(this.b, z ? d7c.w6 : d7c.d5, this.H);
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
        z6c z6cVar;
        float f;
        float f2;
        float f3;
        boolean z;
        d19 d19Var;
        float f4;
        t3c t3cVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        yg0 yg0Var = this.a;
        if (view == yg0Var && this.n != 2 && (user = this.h) != null && !cq7.O2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.K.e(this.L > 0);
            z6c z6cVar2 = this.H;
            if (e > 0.0f) {
                float measuredWidth = (yg0Var.getMeasuredWidth() / 2.0f) + yg0Var.getLeft() + cn.M(18.0f);
                float measuredHeight = ((yg0Var.getMeasuredHeight() / 2.0f) + yg0Var.getTop()) - cn.M(20.83f);
                t3c t3cVar2 = this.Q;
                if (t3cVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = t3cVar2.c + cn.M(10.0f);
                        float M2 = cn.M(14.33f);
                        RectF rectF = cn.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-cn.M(1.33f), cn.M(-1.33f));
                        int u0 = d7c.u0(d7c.b5, z6cVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(cn.M(1.33f), cn.M(1.33f));
                        paint.setColor(d7c.u0(d7c.v5, z6cVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        t3cVar = this.Q;
                        if (t3cVar == null) {
                            z6cVar = z6cVar2;
                            t3cVar.c(cn.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            z6cVar = z6cVar2;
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
                t3cVar2 = new t3c(eib.c1(sb.toString(), 0.65f, null), 9.33f, cn.o());
                this.Q = t3cVar2;
                float M3 = t3cVar2.c + cn.M(10.0f);
                float M22 = cn.M(14.33f);
                RectF rectF2 = cn.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-cn.M(1.33f), cn.M(-1.33f));
                int u02 = d7c.u0(d7c.b5, z6cVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(cn.M(1.33f), cn.M(1.33f));
                paint2.setColor(d7c.u0(d7c.v5, z6cVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                t3cVar = this.Q;
                if (t3cVar == null) {
                }
            } else {
                z6cVar = z6cVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.I.e(this.J);
            if (e2 > f) {
                int bottom = yg0Var.getBottom() - cn.M(9.0f);
                int right = yg0Var.getRight() - cn.M(f2);
                canvas.save();
                d7c.q0.setColor(d7c.u0(d7c.X5, z6cVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, cn.M(12.0f) * e2, d7c.q0);
                d19 d19Var2 = this.M;
                if (d19Var2 == null) {
                    d19Var = new d19(d7c.uk, d7c.vk, -1, -1, this.H);
                    this.M = d19Var;
                } else {
                    d19Var = d19Var2;
                }
                d19Var.d(right - cn.M(10.0f), 0.0f, bottom - cn.M(10.0f), cn.M(10.0f) + right, 0.0f, cn.M(10.0f) + bottom);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || cq7.w1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = yg0Var.getBottom() - cn.M(6.0f);
                            int right2 = yg0Var.getRight() - cn.M(10.0f);
                            d7c.q0.setColor(d7c.u0(d7c.X5, z6cVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, cn.M(7.0f) * this.r * f12 * f13, d7c.q0);
                            d7c.q0.setColor(d7c.u0(d7c.N8, z6cVar));
                            canvas.drawCircle(f10, f11, bxb.C(cn.M(f3), this.r, f12, f13), d7c.q0);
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
            d7c.q0.setColor(d7c.u0(d7c.X5, z6cVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, cn.M(7.0f) * this.r * f122 * f132, d7c.q0);
            d7c.q0.setColor(d7c.u0(d7c.N8, z6cVar));
            canvas.drawCircle(f102, f112, bxb.C(cn.M(f3), this.r, f122, f132), d7c.q0);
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
        v28.f(this.y).b(this, v28.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.y).n(this, v28.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        yg0 yg0Var = this.a;
        int measuredWidth = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
        int measuredHeight = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
        d7c.l0.setColor(d7c.u0(d7c.v5, this.H));
        d7c.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = cn.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = cn.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, yg0Var.getRoundRadius()[0], yg0Var.getRoundRadius()[0], d7c.l0);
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
