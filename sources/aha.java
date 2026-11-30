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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class aha extends FrameLayout implements ap7 {
    public final kqb E;
    public final lm F;
    public boolean G;
    public final lm H;
    public long I;
    public dn8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public enb N;
    public final de0 a;
    public final k39 b;
    public final qoa c;
    public final xg2 d;
    public final yga e;
    public zga f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public aha(int i, kqb kqbVar, Context context) {
        super(context);
        this.y = pdc.t0;
        t43 t43Var = t43.h;
        this.F = new lm(this, 0L, 350L, t43Var);
        this.H = new lm(this, 0L, 350L, t43Var);
        this.L = new Paint();
        this.E = kqbVar;
        this.e = new yga(this, kqbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(de0Var, que.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(de0Var, que.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        k39 k39Var = new k39(context, b);
        this.b = k39Var;
        ep7.i(k39Var);
        nrb.X(k39Var, this.G ? pqb.C6 : pqb.j5, kqbVar);
        k39Var.setTextSize(1, 12.0f);
        k39Var.setMaxLines(2);
        k39Var.setGravity(49);
        k39Var.setLines(2);
        k39Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(k39Var, que.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        nrb.W(qoaVar, pqb.j5, kqbVar);
        qoaVar.setTextSize(12);
        qoaVar.setMaxLines(2);
        qoaVar.setGravity(49);
        qoaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(qoaVar, que.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        xg2 xg2Var = new xg2(21, kqbVar, context);
        this.d = xg2Var;
        xg2Var.b(pqb.B5, pqb.h5, pqb.C5);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(4);
        xg2Var.setProgressDelegate(new ud9(this, (byte) 28));
        addView(xg2Var, que.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = pqb.i6;
        Drawable Y = pqb.Y(pqb.v0(i2, kqbVar), gl.M(2.0f), gl.M(2.0f));
        jrb M = nrb.M(i2);
        setBackground(Y);
        nrb.j(this, Y, null, M, kqbVar);
    }

    public String a() {
        return sc6.M0(2131750441, null);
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
        yga ygaVar = this.e;
        ygaVar.p = 1.0f;
        k39 k39Var = this.b;
        de0 de0Var = this.a;
        if (j == Long.MAX_VALUE) {
            k39Var.setText(a());
            zga zgaVar = this.f;
            if (zgaVar == null) {
                zga zgaVar2 = new zga(getContext(), de0Var, true, R.drawable.large_repost_story, this.E);
                this.f = zgaVar2;
                zgaVar = zgaVar2;
            }
            de0Var.n(null, null, zgaVar, null);
        } else {
            boolean D = fg3.D(j);
            lm lmVar = this.H;
            lm lmVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = ce7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = ce7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = fg3.j(P2);
                int i2 = this.G ? pqb.C6 : pqb.j5;
                kqb kqbVar = this.E;
                nrb.X(k39Var, i2, kqbVar);
                lmVar2.a(this.G);
                lmVar.a(this.I > 0);
                invalidate();
                ygaVar.q(this.h);
                if (this.n != 2) {
                    if (cec.B(this.h)) {
                        k39Var.setText(sc6.M0(2131745985, null));
                        ygaVar.f(12);
                        de0Var.n(null, null, ygaVar, this.h);
                    } else if (cec.D(this.h)) {
                        k39Var.setText(sc6.M0(2131745621, null));
                        ygaVar.f(1);
                        de0Var.n(null, null, ygaVar, this.h);
                    }
                    de0Var.setRoundRadius(gl.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? uv2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && ce7.s1(i).r2(j)) {
                    hw9 hw9Var = new hw9(2);
                    hw9Var.b(pqb.v0(pqb.j9, kqbVar));
                    fn2 fn2Var = new fn2(2, hw9Var);
                    fn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                k39Var.setText(str);
                de0Var.g(this.h, ygaVar);
                de0Var.setRoundRadius(gl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                lmVar2.e(true, 0.0f);
                this.I = ce7.s1(i).M1(j);
                lmVar.getClass();
                lmVar.e(true, 0.0f);
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    k39Var.setText(str);
                } else if (M0 == null) {
                    k39Var.setText("");
                } else if (M0.monoforum) {
                    k39Var.setText(pp4.j(i, M0, false));
                } else {
                    k39Var.setText(M0.title);
                }
                if (fd2.p0(M0)) {
                    pp4.o(i, M0, ygaVar, de0Var);
                } else {
                    ygaVar.p(M0);
                    de0Var.g(M0, ygaVar);
                }
                de0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? gl.M(28.0f) : gl.M(16.0f));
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
        qoa qoaVar = this.c;
        hsa hsaVar = (hsa) qoaVar.getTag(R.id.spring_tag);
        if (hsaVar != null) {
            hsaVar.d();
        }
        if (z4) {
            if (z) {
                qoaVar.l(ce7.s1(this.y).A1(fg3.n(tL_forumTopic.from_id), false), false);
            } else {
                qoaVar.l(pp4.k(tL_forumTopic, qoaVar.getTextPaint(), null), false);
            }
            qoaVar.requestLayout();
        }
        if (z2) {
            hsa hsaVar2 = new hsa(new tl4(z4 ? 0.0f : 1000.0f));
            isa isaVar = new isa(z4 ? 1000.0f : 0.0f);
            isaVar.b(1500.0f);
            isaVar.a(1.0f);
            hsaVar2.m = isaVar;
            hsaVar2.b(new h10(this, (byte) 17));
            hsaVar2.a(new iw0(this, (byte) 12));
            qoaVar.setTag(R.id.spring_tag, hsaVar2);
            hsaVar2.h();
        } else {
            k39 k39Var = this.b;
            if (z4) {
                qoaVar.setAlpha(1.0f);
                k39Var.setAlpha(0.0f);
                qoaVar.setTranslationX(0.0f);
                k39Var.setTranslationX(gl.M(10.0f));
            } else {
                qoaVar.setAlpha(0.0f);
                k39Var.setAlpha(1.0f);
                qoaVar.setTranslationX(-gl.M(10.0f));
                k39Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.k3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? ce7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? ce7.s1(i3).M1(this.w) : fg3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            nrb.X(this.b, z ? pqb.C6 : pqb.j5, this.E);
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
        kqb kqbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        dn8 dn8Var;
        float f4;
        enb enbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        de0 de0Var = this.a;
        if (view == de0Var && this.n != 2 && (user = this.h) != null && !ce7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            kqb kqbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (de0Var.getMeasuredWidth() / 2.0f) + de0Var.getLeft() + gl.M(18.0f);
                float measuredHeight = ((de0Var.getMeasuredHeight() / 2.0f) + de0Var.getTop()) - gl.M(20.83f);
                enb enbVar2 = this.N;
                if (enbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = enbVar2.c + gl.M(10.0f);
                        float M2 = gl.M(14.33f);
                        RectF rectF = gl.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-gl.M(1.33f), gl.M(-1.33f));
                        int v0 = pqb.v0(pqb.h5, kqbVar2);
                        Paint paint = this.L;
                        paint.setColor(v0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(gl.M(1.33f), gl.M(1.33f));
                        paint.setColor(pqb.v0(pqb.B5, kqbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        enbVar = this.N;
                        if (enbVar == null) {
                            kqbVar = kqbVar2;
                            enbVar.c(gl.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            kqbVar = kqbVar2;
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
                sb.append(gl.p0((int) j6, 0));
                f2 = 9.33f;
                enbVar2 = new enb(b2b.T0(sb.toString(), 0.65f, null), 9.33f, gl.o());
                this.N = enbVar2;
                float M3 = enbVar2.c + gl.M(10.0f);
                float M22 = gl.M(14.33f);
                RectF rectF2 = gl.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-gl.M(1.33f), gl.M(-1.33f));
                int v02 = pqb.v0(pqb.h5, kqbVar2);
                Paint paint2 = this.L;
                paint2.setColor(v02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(gl.M(1.33f), gl.M(1.33f));
                paint2.setColor(pqb.v0(pqb.B5, kqbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                enbVar = this.N;
                if (enbVar == null) {
                }
            } else {
                kqbVar = kqbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = de0Var.getBottom() - gl.M(9.0f);
                int right = de0Var.getRight() - gl.M(f2);
                canvas.save();
                pqb.s0.setColor(pqb.v0(pqb.d6, kqbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, gl.M(12.0f) * d2, pqb.s0);
                dn8 dn8Var2 = this.J;
                if (dn8Var2 == null) {
                    dn8Var = new dn8(pqb.Ck, pqb.Dk, -1, -1, this.E);
                    this.J = dn8Var;
                } else {
                    dn8Var = dn8Var2;
                }
                dn8Var.d(right - gl.M(10.0f), 0.0f, bottom - gl.M(10.0f), gl.M(10.0f) + right, 0.0f, gl.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, gl.M(10.0f) * d2, this.J.f);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ce7.s1(i).a0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = de0Var.getBottom() - gl.M(6.0f);
                            int right2 = de0Var.getRight() - gl.M(10.0f);
                            pqb.s0.setColor(pqb.v0(pqb.d6, kqbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, gl.M(7.0f) * this.r * f12 * f13, pqb.s0);
                            pqb.s0.setColor(pqb.v0(pqb.T8, kqbVar));
                            canvas.drawCircle(f10, f11, mqb.C(gl.M(f3), this.r, f12, f13), pqb.s0);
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
            int bottom22 = de0Var.getBottom() - gl.M(6.0f);
            int right22 = de0Var.getRight() - gl.M(10.0f);
            pqb.s0.setColor(pqb.v0(pqb.d6, kqbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, gl.M(7.0f) * this.r * f122 * f132, pqb.s0);
            pqb.s0.setColor(pqb.v0(pqb.T8, kqbVar));
            canvas.drawCircle(f102, f112, mqb.C(gl.M(f3), this.r, f122, f132), pqb.s0);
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
        ep7.f(this.y).b(this, ep7.k3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.y).n(this, ep7.k3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        de0 de0Var = this.a;
        int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
        int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
        pqb.n0.setColor(pqb.v0(pqb.B5, this.E));
        pqb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = gl.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = gl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, de0Var.getRoundRadius()[0], de0Var.getRoundRadius()[0], pqb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
