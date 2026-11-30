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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class gia extends FrameLayout implements hq7 {
    public final trb E;
    public final mm F;
    public boolean G;
    public final mm H;
    public long I;
    public lo8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public mob N;
    public final de0 a;
    public final q49 b;
    public final xpa c;
    public final yg2 d;
    public final eia e;
    public fia f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public gia(int i, trb trbVar, Context context) {
        super(context);
        this.y = wec.t0;
        v43 v43Var = v43.h;
        this.F = new mm(this, 0L, 350L, v43Var);
        this.H = new mm(this, 0L, 350L, v43Var);
        this.L = new Paint();
        this.E = trbVar;
        this.e = new eia(this, trbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(de0Var, rwe.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(de0Var, rwe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        q49 q49Var = new q49(context, b);
        this.b = q49Var;
        lq7.i(q49Var);
        vsb.X(q49Var, this.G ? xrb.C6 : xrb.j5, trbVar);
        q49Var.setTextSize(1, 12.0f);
        q49Var.setMaxLines(2);
        q49Var.setGravity(49);
        q49Var.setLines(2);
        q49Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(q49Var, rwe.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        vsb.W(xpaVar, xrb.j5, trbVar);
        xpaVar.setTextSize(12);
        xpaVar.setMaxLines(2);
        xpaVar.setGravity(49);
        xpaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(xpaVar, rwe.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        yg2 yg2Var = new yg2(21, trbVar, context);
        this.d = yg2Var;
        yg2Var.b(xrb.B5, xrb.h5, xrb.C5);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(4);
        yg2Var.setProgressDelegate(new pi9(this, (byte) 27));
        addView(yg2Var, rwe.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = xrb.i6;
        Drawable Y = xrb.Y(xrb.v0(i2, trbVar), hl.M(2.0f), hl.M(2.0f));
        rsb M = vsb.M(i2);
        setBackground(Y);
        vsb.j(this, Y, null, M, trbVar);
    }

    public String a() {
        return xd6.M0(2131750441, null);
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
        eia eiaVar = this.e;
        eiaVar.p = 1.0f;
        q49 q49Var = this.b;
        de0 de0Var = this.a;
        if (j == Long.MAX_VALUE) {
            q49Var.setText(a());
            fia fiaVar = this.f;
            if (fiaVar == null) {
                fia fiaVar2 = new fia(getContext(), de0Var, true, R.drawable.large_repost_story, this.E);
                this.f = fiaVar2;
                fiaVar = fiaVar2;
            }
            de0Var.n(null, null, fiaVar, null);
        } else {
            boolean D = ig3.D(j);
            mm mmVar = this.H;
            mm mmVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = ef7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = ef7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = ig3.j(P2);
                int i2 = this.G ? xrb.C6 : xrb.j5;
                trb trbVar = this.E;
                vsb.X(q49Var, i2, trbVar);
                mmVar2.a(this.G);
                mmVar.a(this.I > 0);
                invalidate();
                eiaVar.q(this.h);
                if (this.n != 2) {
                    if (jfc.B(this.h)) {
                        q49Var.setText(xd6.M0(2131745985, null));
                        eiaVar.f(12);
                        de0Var.n(null, null, eiaVar, this.h);
                    } else if (jfc.D(this.h)) {
                        q49Var.setText(xd6.M0(2131745621, null));
                        eiaVar.f(1);
                        de0Var.n(null, null, eiaVar, this.h);
                    }
                    de0Var.setRoundRadius(hl.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? wv2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && ef7.s1(i).r2(j)) {
                    px9 px9Var = new px9(2);
                    px9Var.b(xrb.v0(xrb.j9, trbVar));
                    gn2 gn2Var = new gn2(2, px9Var);
                    gn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(gn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                q49Var.setText(str);
                de0Var.g(this.h, eiaVar);
                de0Var.setRoundRadius(hl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                mmVar2.e(true, 0.0f);
                this.I = ef7.s1(i).M1(j);
                mmVar.getClass();
                mmVar.e(true, 0.0f);
                TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    q49Var.setText(str);
                } else if (M0 == null) {
                    q49Var.setText("");
                } else if (M0.monoforum) {
                    q49Var.setText(up4.j(i, M0, false));
                } else {
                    q49Var.setText(M0.title);
                }
                if (gd2.p0(M0)) {
                    up4.o(i, M0, eiaVar, de0Var);
                } else {
                    eiaVar.p(M0);
                    de0Var.g(M0, eiaVar);
                }
                de0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? hl.M(28.0f) : hl.M(16.0f));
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
        xpa xpaVar = this.c;
        pta ptaVar = (pta) xpaVar.getTag(R.id.spring_tag);
        if (ptaVar != null) {
            ptaVar.d();
        }
        if (z4) {
            if (z) {
                xpaVar.l(ef7.s1(this.y).A1(ig3.n(tL_forumTopic.from_id), false), false);
            } else {
                xpaVar.l(up4.k(tL_forumTopic, xpaVar.getTextPaint(), null), false);
            }
            xpaVar.requestLayout();
        }
        if (z2) {
            pta ptaVar2 = new pta(new yl4(z4 ? 0.0f : 1000.0f));
            qta qtaVar = new qta(z4 ? 1000.0f : 0.0f);
            qtaVar.b(1500.0f);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            ptaVar2.b(new h10(this, (byte) 17));
            ptaVar2.a(new iw0(this, (byte) 12));
            xpaVar.setTag(R.id.spring_tag, ptaVar2);
            ptaVar2.h();
        } else {
            q49 q49Var = this.b;
            if (z4) {
                xpaVar.setAlpha(1.0f);
                q49Var.setAlpha(0.0f);
                xpaVar.setTranslationX(0.0f);
                q49Var.setTranslationX(hl.M(10.0f));
            } else {
                xpaVar.setAlpha(0.0f);
                q49Var.setAlpha(1.0f);
                xpaVar.setTranslationX(-hl.M(10.0f));
                q49Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.j3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? ef7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? ef7.s1(i3).M1(this.w) : ig3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            vsb.X(this.b, z ? xrb.C6 : xrb.j5, this.E);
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
        trb trbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        lo8 lo8Var;
        float f4;
        mob mobVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        de0 de0Var = this.a;
        if (view == de0Var && this.n != 2 && (user = this.h) != null && !ef7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            trb trbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (de0Var.getMeasuredWidth() / 2.0f) + de0Var.getLeft() + hl.M(18.0f);
                float measuredHeight = ((de0Var.getMeasuredHeight() / 2.0f) + de0Var.getTop()) - hl.M(20.83f);
                mob mobVar2 = this.N;
                if (mobVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = mobVar2.c + hl.M(10.0f);
                        float M2 = hl.M(14.33f);
                        RectF rectF = hl.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-hl.M(1.33f), hl.M(-1.33f));
                        int v0 = xrb.v0(xrb.h5, trbVar2);
                        Paint paint = this.L;
                        paint.setColor(v0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(hl.M(1.33f), hl.M(1.33f));
                        paint.setColor(xrb.v0(xrb.B5, trbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        mobVar = this.N;
                        if (mobVar == null) {
                            trbVar = trbVar2;
                            mobVar.c(hl.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            trbVar = trbVar2;
                        }
                    }
                } else {
                    f4 = measuredWidth;
                    f = 0.0f;
                    f3 = 5.0f;
                }
                StringBuilder sb = new StringBuilder("⭐️");
                long j6 = this.I;
                this.M = j6;
                sb.append(hl.p0((int) j6, 0));
                f2 = 9.33f;
                mobVar2 = new mob(h3b.T0(sb.toString(), 0.65f, null), 9.33f, hl.o());
                this.N = mobVar2;
                float M3 = mobVar2.c + hl.M(10.0f);
                float M22 = hl.M(14.33f);
                RectF rectF2 = hl.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-hl.M(1.33f), hl.M(-1.33f));
                int v02 = xrb.v0(xrb.h5, trbVar2);
                Paint paint2 = this.L;
                paint2.setColor(v02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(hl.M(1.33f), hl.M(1.33f));
                paint2.setColor(xrb.v0(xrb.B5, trbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                mobVar = this.N;
                if (mobVar == null) {
                }
            } else {
                trbVar = trbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = de0Var.getBottom() - hl.M(9.0f);
                int right = de0Var.getRight() - hl.M(f2);
                canvas.save();
                xrb.s0.setColor(xrb.v0(xrb.d6, trbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, hl.M(12.0f) * d2, xrb.s0);
                lo8 lo8Var2 = this.J;
                if (lo8Var2 == null) {
                    lo8Var = new lo8(xrb.Ck, xrb.Dk, -1, -1, this.E);
                    this.J = lo8Var;
                } else {
                    lo8Var = lo8Var2;
                }
                lo8Var.d(right - hl.M(10.0f), 0.0f, bottom - hl.M(10.0f), hl.M(10.0f) + right, 0.0f, hl.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, hl.M(10.0f) * d2, this.J.f);
                if (this.K == null) {
                    Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                    this.K = mutate;
                    mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.K.setBounds((int) (f8 - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * d2)), (int) (f9 - (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f) * d2)), (int) (((this.K.getIntrinsicWidth() / 2.0f) * 0.875f * d2) + f8), (int) (((this.K.getIntrinsicHeight() / 2.0f) * 0.875f * d2) + f9));
                this.K.setAlpha((int) (255.0f * d2));
                this.K.draw(canvas);
                canvas.restore();
            }
            if (!this.G) {
                TLRPC.User user2 = this.h;
                if (!user2.self && !user2.bot) {
                    TLRPC.UserStatus userStatus = user2.status;
                    int i = this.y;
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ef7.s1(i).a0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = de0Var.getBottom() - hl.M(6.0f);
                            int right2 = de0Var.getRight() - hl.M(10.0f);
                            xrb.s0.setColor(xrb.v0(xrb.d6, trbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, hl.M(7.0f) * this.r * f12 * f13, xrb.s0);
                            xrb.s0.setColor(xrb.v0(xrb.T8, trbVar));
                            canvas.drawCircle(f10, f11, irb.C(hl.M(f3), this.r, f12, f13), xrb.s0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    de0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                de0Var.invalidate();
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
            int bottom22 = de0Var.getBottom() - hl.M(6.0f);
            int right22 = de0Var.getRight() - hl.M(10.0f);
            xrb.s0.setColor(xrb.v0(xrb.d6, trbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, hl.M(7.0f) * this.r * f122 * f132, xrb.s0);
            xrb.s0.setColor(xrb.v0(xrb.T8, trbVar));
            canvas.drawCircle(f102, f112, irb.C(hl.M(f3), this.r, f122, f132), xrb.s0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public de0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.y).b(this, lq7.j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.y).n(this, lq7.j3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        de0 de0Var = this.a;
        int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
        int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
        xrb.n0.setColor(xrb.v0(xrb.B5, this.E));
        xrb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = hl.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = hl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, de0Var.getRoundRadius()[0], de0Var.getRoundRadius()[0], xrb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
