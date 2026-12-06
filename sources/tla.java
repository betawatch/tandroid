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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class tla extends FrameLayout implements ut7 {
    public final nvb E;
    public final zm F;
    public boolean G;
    public final zm H;
    public long I;
    public wr8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public hsb N;
    public final gf0 a;
    public final e89 b;
    public final tta c;
    public final ii2 d;
    public final rla e;
    public sla f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public tla(int i, nvb nvbVar, Context context) {
        super(context);
        this.y = uic.t0;
        n63 n63Var = n63.h;
        this.F = new zm(this, 0L, 350L, n63Var);
        this.H = new zm(this, 0L, 350L, n63Var);
        this.L = new Paint();
        this.E = nvbVar;
        this.e = new rla(this, nvbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(gf0Var, n0f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(gf0Var, n0f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        e89 e89Var = new e89(context, b);
        this.b = e89Var;
        yt7.i(e89Var);
        qwb.X(e89Var, this.G ? svb.C6 : svb.j5, nvbVar);
        e89Var.setTextSize(1, 12.0f);
        e89Var.setMaxLines(2);
        e89Var.setGravity(49);
        e89Var.setLines(2);
        e89Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(e89Var, n0f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        qwb.W(ttaVar, svb.j5, nvbVar);
        ttaVar.setTextSize(12);
        ttaVar.setMaxLines(2);
        ttaVar.setGravity(49);
        ttaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(ttaVar, n0f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.d = ii2Var;
        ii2Var.b(svb.B5, svb.h5, svb.C5);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(4);
        ii2Var.setProgressDelegate(new am9(this, (byte) 27));
        addView(ii2Var, n0f.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = svb.i6;
        Drawable Y = svb.Y(svb.w0(i2, nvbVar), ul.M(2.0f), ul.M(2.0f));
        mwb M = qwb.M(i2);
        setBackground(Y);
        qwb.j(this, Y, null, M, nvbVar);
    }

    public String a() {
        return fg6.M0(2131750442, null);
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
        rla rlaVar = this.e;
        rlaVar.p = 1.0f;
        e89 e89Var = this.b;
        gf0 gf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            e89Var.setText(a());
            sla slaVar = this.f;
            if (slaVar == null) {
                sla slaVar2 = new sla(getContext(), gf0Var, true, R.drawable.large_repost_story, this.E);
                this.f = slaVar2;
                slaVar = slaVar2;
            }
            gf0Var.n(null, null, slaVar, null);
        } else {
            boolean D = ai3.D(j);
            zm zmVar = this.H;
            zm zmVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = qh7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = qh7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = ai3.j(P2);
                int i2 = this.G ? svb.C6 : svb.j5;
                nvb nvbVar = this.E;
                qwb.X(e89Var, i2, nvbVar);
                zmVar2.a(this.G);
                zmVar.a(this.I > 0);
                invalidate();
                rlaVar.q(this.h);
                if (this.n != 2) {
                    if (ijc.B(this.h)) {
                        e89Var.setText(fg6.M0(2131745939, null));
                        rlaVar.f(12);
                        gf0Var.n(null, null, rlaVar, this.h);
                    } else if (ijc.D(this.h)) {
                        e89Var.setText(fg6.M0(2131745574, null));
                        rlaVar.f(1);
                        gf0Var.n(null, null, rlaVar, this.h);
                    }
                    gf0Var.setRoundRadius(ul.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? nx2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && qh7.s1(i).r2(j)) {
                    a1a a1aVar = new a1a(2);
                    a1aVar.b(svb.w0(svb.j9, nvbVar));
                    ro2 ro2Var = new ro2(2, a1aVar);
                    ro2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                e89Var.setText(str);
                gf0Var.g(this.h, rlaVar);
                gf0Var.setRoundRadius(ul.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                zmVar2.e(true, 0.0f);
                this.I = qh7.s1(i).M1(j);
                zmVar.getClass();
                zmVar.e(true, 0.0f);
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    e89Var.setText(str);
                } else if (M0 == null) {
                    e89Var.setText("");
                } else if (M0.monoforum) {
                    e89Var.setText(vr4.j(i, M0, false));
                } else {
                    e89Var.setText(M0.title);
                }
                if (se2.p0(M0)) {
                    vr4.o(i, M0, rlaVar, gf0Var);
                } else {
                    rlaVar.p(M0);
                    gf0Var.g(M0, rlaVar);
                }
                gf0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? ul.M(28.0f) : ul.M(16.0f));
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
        tta ttaVar = this.c;
        jxa jxaVar = (jxa) ttaVar.getTag(R.id.spring_tag);
        if (jxaVar != null) {
            jxaVar.d();
        }
        if (z4) {
            if (z) {
                ttaVar.l(qh7.s1(this.y).A1(ai3.n(tL_forumTopic.from_id), false), false);
            } else {
                ttaVar.l(vr4.k(tL_forumTopic, ttaVar.getTextPaint(), null), false);
            }
            ttaVar.requestLayout();
        }
        if (z2) {
            jxa jxaVar2 = new jxa(new ao4(z4 ? 0.0f : 1000.0f));
            kxa kxaVar = new kxa(z4 ? 1000.0f : 0.0f);
            kxaVar.b(1500.0f);
            kxaVar.a(1.0f);
            jxaVar2.m = kxaVar;
            jxaVar2.b(new l20(this, (byte) 16));
            jxaVar2.a(new lx0(this, (byte) 13));
            ttaVar.setTag(R.id.spring_tag, jxaVar2);
            jxaVar2.h();
        } else {
            e89 e89Var = this.b;
            if (z4) {
                ttaVar.setAlpha(1.0f);
                e89Var.setAlpha(0.0f);
                ttaVar.setTranslationX(0.0f);
                e89Var.setTranslationX(ul.M(10.0f));
            } else {
                ttaVar.setAlpha(0.0f);
                e89Var.setAlpha(1.0f);
                ttaVar.setTranslationX(-ul.M(10.0f));
                e89Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.l3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? qh7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? qh7.s1(i3).M1(this.w) : ai3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            qwb.X(this.b, z ? svb.C6 : svb.j5, this.E);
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
        nvb nvbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        wr8 wr8Var;
        float f4;
        hsb hsbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        gf0 gf0Var = this.a;
        if (view == gf0Var && this.n != 2 && (user = this.h) != null && !qh7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            nvb nvbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (gf0Var.getMeasuredWidth() / 2.0f) + gf0Var.getLeft() + ul.M(18.0f);
                float measuredHeight = ((gf0Var.getMeasuredHeight() / 2.0f) + gf0Var.getTop()) - ul.M(20.83f);
                hsb hsbVar2 = this.N;
                if (hsbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = hsbVar2.c + ul.M(10.0f);
                        float M2 = ul.M(14.33f);
                        RectF rectF = ul.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-ul.M(1.33f), ul.M(-1.33f));
                        int w0 = svb.w0(svb.h5, nvbVar2);
                        Paint paint = this.L;
                        paint.setColor(w0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(ul.M(1.33f), ul.M(1.33f));
                        paint.setColor(svb.w0(svb.B5, nvbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        hsbVar = this.N;
                        if (hsbVar == null) {
                            nvbVar = nvbVar2;
                            hsbVar.c(ul.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            nvbVar = nvbVar2;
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
                sb.append(ul.p0((int) j6, 0));
                f2 = 9.33f;
                hsbVar2 = new hsb(c7b.U0(sb.toString(), 0.65f, null), 9.33f, ul.o());
                this.N = hsbVar2;
                float M3 = hsbVar2.c + ul.M(10.0f);
                float M22 = ul.M(14.33f);
                RectF rectF2 = ul.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-ul.M(1.33f), ul.M(-1.33f));
                int w02 = svb.w0(svb.h5, nvbVar2);
                Paint paint2 = this.L;
                paint2.setColor(w02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(ul.M(1.33f), ul.M(1.33f));
                paint2.setColor(svb.w0(svb.B5, nvbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                hsbVar = this.N;
                if (hsbVar == null) {
                }
            } else {
                nvbVar = nvbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = gf0Var.getBottom() - ul.M(9.0f);
                int right = gf0Var.getRight() - ul.M(f2);
                canvas.save();
                svb.s0.setColor(svb.w0(svb.d6, nvbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, ul.M(12.0f) * d2, svb.s0);
                wr8 wr8Var2 = this.J;
                if (wr8Var2 == null) {
                    wr8Var = new wr8(svb.Ak, svb.Bk, -1, -1, this.E);
                    this.J = wr8Var;
                } else {
                    wr8Var = wr8Var2;
                }
                wr8Var.d(right - ul.M(10.0f), 0.0f, bottom - ul.M(10.0f), ul.M(10.0f) + right, 0.0f, ul.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, ul.M(10.0f) * d2, this.J.f);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || qh7.s1(i).c0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = gf0Var.getBottom() - ul.M(6.0f);
                            int right2 = gf0Var.getRight() - ul.M(10.0f);
                            svb.s0.setColor(svb.w0(svb.d6, nvbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, ul.M(7.0f) * this.r * f12 * f13, svb.s0);
                            svb.s0.setColor(svb.w0(svb.T8, nvbVar));
                            canvas.drawCircle(f10, f11, pvb.C(ul.M(f3), this.r, f12, f13), svb.s0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    gf0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                gf0Var.invalidate();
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
            int bottom22 = gf0Var.getBottom() - ul.M(6.0f);
            int right22 = gf0Var.getRight() - ul.M(10.0f);
            svb.s0.setColor(svb.w0(svb.d6, nvbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, ul.M(7.0f) * this.r * f122 * f132, svb.s0);
            svb.s0.setColor(svb.w0(svb.T8, nvbVar));
            canvas.drawCircle(f102, f112, pvb.C(ul.M(f3), this.r, f122, f132), svb.s0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public gf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.y).b(this, yt7.l3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.y).n(this, yt7.l3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        gf0 gf0Var = this.a;
        int measuredWidth = (gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft();
        int measuredHeight = (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop();
        svb.n0.setColor(svb.w0(svb.B5, this.E));
        svb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = ul.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = ul.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, gf0Var.getRoundRadius()[0], gf0Var.getRoundRadius()[0], svb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
