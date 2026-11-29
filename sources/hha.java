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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class hha extends FrameLayout implements kp7 {
    public final wqb E;
    public final mn F;
    public boolean G;
    public final mn H;
    public long I;
    public mn8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public qnb N;
    public final df0 a;
    public final r39 b;
    public final yoa c;
    public final vh2 d;
    public final fha e;
    public gha f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public hha(int i, wqb wqbVar, Context context) {
        super(context);
        this.y = aec.t0;
        r53 r53Var = r53.h;
        this.F = new mn(this, 0L, 350L, r53Var);
        this.H = new mn(this, 0L, 350L, r53Var);
        this.L = new Paint();
        this.E = wqbVar;
        byte b = 0;
        this.e = new fha(this, wqbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(28.0f));
        byte b2 = 2;
        if (i == 2) {
            addView(df0Var, dve.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(df0Var, dve.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        r39 r39Var = new r39(context, b2);
        this.b = r39Var;
        op7.i(r39Var);
        asb.X(r39Var, this.G ? brb.C6 : brb.j5, wqbVar);
        r39Var.setTextSize(1, 12.0f);
        r39Var.setMaxLines(2);
        r39Var.setGravity(49);
        r39Var.setLines(2);
        r39Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(r39Var, dve.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        asb.W(yoaVar, brb.j5, wqbVar);
        yoaVar.setTextSize(12);
        yoaVar.setMaxLines(2);
        yoaVar.setGravity(49);
        yoaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(yoaVar, dve.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.d = vh2Var;
        vh2Var.b(brb.B5, brb.h5, brb.C5);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(4);
        vh2Var.setProgressDelegate(new eha(this, b));
        addView(vh2Var, dve.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = brb.i6;
        Drawable Y = brb.Y(brb.v0(i2, wqbVar), hm.L(2.0f), hm.L(2.0f));
        wrb M = asb.M(i2);
        setBackground(Y);
        asb.j(this, Y, null, M, wqbVar);
    }

    public String a() {
        return nd6.M0(2131750417, null);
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
        fha fhaVar = this.e;
        fhaVar.p = 1.0f;
        r39 r39Var = this.b;
        df0 df0Var = this.a;
        if (j == Long.MAX_VALUE) {
            r39Var.setText(a());
            gha ghaVar = this.f;
            if (ghaVar == null) {
                gha ghaVar2 = new gha(getContext(), df0Var, true, R.drawable.large_repost_story, this.E);
                this.f = ghaVar2;
                ghaVar = ghaVar2;
            }
            df0Var.n(null, null, ghaVar, null);
        } else {
            boolean D = fh3.D(j);
            mn mnVar = this.H;
            mn mnVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = ye7.t1(i).Y1(Long.valueOf(j));
                TL_account.RequirementToContact Q2 = ye7.t1(i).Q2(j);
                this.G = Q2 instanceof TL_account.requirementToContactPremium;
                this.I = fh3.j(Q2);
                int i2 = this.G ? brb.C6 : brb.j5;
                wqb wqbVar = this.E;
                asb.X(r39Var, i2, wqbVar);
                mnVar2.a(this.G);
                mnVar.a(this.I > 0);
                invalidate();
                fhaVar.q(this.h);
                if (this.n != 2) {
                    if (nec.B(this.h)) {
                        r39Var.setText(nd6.M0(2131745961, null));
                        fhaVar.f(12);
                        df0Var.n(null, null, fhaVar, this.h);
                    } else if (nec.D(this.h)) {
                        r39Var.setText(nd6.M0(2131745597, null));
                        fhaVar.f(1);
                        df0Var.n(null, null, fhaVar, this.h);
                    }
                    df0Var.setRoundRadius(hm.L(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? rw2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && ye7.t1(i).s2(j)) {
                    rw9 rw9Var = new rw9(2);
                    rw9Var.b(brb.v0(brb.j9, wqbVar));
                    do2 do2Var = new do2(2, rw9Var);
                    do2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                r39Var.setText(str);
                df0Var.g(this.h, fhaVar);
                df0Var.setRoundRadius(hm.L(28.0f));
            } else {
                this.h = null;
                this.G = false;
                mnVar2.e(true, 0.0f);
                this.I = ye7.t1(i).N1(j);
                mnVar.getClass();
                mnVar.e(true, 0.0f);
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
                if (str != null) {
                    r39Var.setText(str);
                } else if (N0 == null) {
                    r39Var.setText("");
                } else if (N0.monoforum) {
                    r39Var.setText(up4.j(i, N0, false));
                } else {
                    r39Var.setText(N0.title);
                }
                if (de2.p0(N0)) {
                    up4.o(i, N0, fhaVar, df0Var);
                } else {
                    fhaVar.p(N0);
                    df0Var.g(N0, fhaVar);
                }
                df0Var.setRoundRadius((N0 == null || !(N0.forum || N0.monoforum)) ? hm.L(28.0f) : hm.L(16.0f));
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
        yoa yoaVar = this.c;
        qsa qsaVar = (qsa) yoaVar.getTag(R.id.spring_tag);
        if (qsaVar != null) {
            qsaVar.d();
        }
        if (z4) {
            if (z) {
                yoaVar.l(ye7.t1(this.y).B1(fh3.n(tL_forumTopic.from_id), false), false);
            } else {
                yoaVar.l(up4.k(tL_forumTopic, yoaVar.getTextPaint(), null), false);
            }
            yoaVar.requestLayout();
        }
        if (z2) {
            qsa qsaVar2 = new qsa(new bm4(z4 ? 0.0f : 1000.0f));
            rsa rsaVar = new rsa(z4 ? 1000.0f : 0.0f);
            rsaVar.b(1500.0f);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            qsaVar2.b(new h20(this, (byte) 17));
            qsaVar2.a(new hx0(this, (byte) 12));
            yoaVar.setTag(R.id.spring_tag, qsaVar2);
            qsaVar2.h();
        } else {
            r39 r39Var = this.b;
            if (z4) {
                yoaVar.setAlpha(1.0f);
                r39Var.setAlpha(0.0f);
                yoaVar.setTranslationX(0.0f);
                r39Var.setTranslationX(hm.L(10.0f));
            } else {
                yoaVar.setAlpha(0.0f);
                r39Var.setAlpha(1.0f);
                yoaVar.setTranslationX(-hm.L(10.0f));
                r39Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.j3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact Q2 = user != null ? ye7.t1(i3).Q2(this.h.id) : null;
            long N1 = this.w < 0 ? ye7.t1(i3).N1(this.w) : fh3.j(Q2);
            boolean z = Q2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == N1) {
                return;
            }
            this.G = z;
            this.I = N1;
            asb.X(this.b, z ? brb.C6 : brb.j5, this.E);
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
        wqb wqbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        mn8 mn8Var;
        float f4;
        qnb qnbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        df0 df0Var = this.a;
        if (view == df0Var && this.n != 2 && (user = this.h) != null && !ye7.L2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            wqb wqbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (df0Var.getMeasuredWidth() / 2.0f) + df0Var.getLeft() + hm.L(18.0f);
                float measuredHeight = ((df0Var.getMeasuredHeight() / 2.0f) + df0Var.getTop()) - hm.L(20.83f);
                qnb qnbVar2 = this.N;
                if (qnbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float L = qnbVar2.c + hm.L(10.0f);
                        float L2 = hm.L(14.33f);
                        RectF rectF = hm.P;
                        float f5 = L / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = L2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-hm.L(1.33f), hm.L(-1.33f));
                        int v0 = brb.v0(brb.h5, wqbVar2);
                        Paint paint = this.L;
                        paint.setColor(v0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(hm.L(1.33f), hm.L(1.33f));
                        paint.setColor(brb.v0(brb.B5, wqbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        qnbVar = this.N;
                        if (qnbVar == null) {
                            wqbVar = wqbVar2;
                            qnbVar.c(hm.L(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            wqbVar = wqbVar2;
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
                sb.append(hm.o0((int) j6, 0));
                f2 = 9.33f;
                qnbVar2 = new qnb(h2b.U0(sb.toString(), 0.65f, null), 9.33f, hm.o());
                this.N = qnbVar2;
                float L3 = qnbVar2.c + hm.L(10.0f);
                float L22 = hm.L(14.33f);
                RectF rectF2 = hm.P;
                float f52 = L3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = L22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-hm.L(1.33f), hm.L(-1.33f));
                int v02 = brb.v0(brb.h5, wqbVar2);
                Paint paint2 = this.L;
                paint2.setColor(v02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(hm.L(1.33f), hm.L(1.33f));
                paint2.setColor(brb.v0(brb.B5, wqbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                qnbVar = this.N;
                if (qnbVar == null) {
                }
            } else {
                wqbVar = wqbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = df0Var.getBottom() - hm.L(9.0f);
                int right = df0Var.getRight() - hm.L(f2);
                canvas.save();
                brb.s0.setColor(brb.v0(brb.d6, wqbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, hm.L(12.0f) * d2, brb.s0);
                mn8 mn8Var2 = this.J;
                if (mn8Var2 == null) {
                    mn8Var = new mn8(brb.Ck, brb.Dk, -1, -1, this.E);
                    this.J = mn8Var;
                } else {
                    mn8Var = mn8Var2;
                }
                mn8Var.d(right - hm.L(10.0f), 0.0f, bottom - hm.L(10.0f), hm.L(10.0f) + right, 0.0f, hm.L(10.0f) + bottom);
                canvas.drawCircle(f8, f9, hm.L(10.0f) * d2, this.J.f);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || ye7.t1(i).a0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = df0Var.getBottom() - hm.L(6.0f);
                            int right2 = df0Var.getRight() - hm.L(10.0f);
                            brb.s0.setColor(brb.v0(brb.d6, wqbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, hm.L(7.0f) * this.r * f12 * f13, brb.s0);
                            brb.s0.setColor(brb.v0(brb.T8, wqbVar));
                            canvas.drawCircle(f10, f11, yqb.C(hm.L(f3), this.r, f12, f13), brb.s0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    df0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                df0Var.invalidate();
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
            int bottom22 = df0Var.getBottom() - hm.L(6.0f);
            int right22 = df0Var.getRight() - hm.L(10.0f);
            brb.s0.setColor(brb.v0(brb.d6, wqbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, hm.L(7.0f) * this.r * f122 * f132, brb.s0);
            brb.s0.setColor(brb.v0(brb.T8, wqbVar));
            canvas.drawCircle(f102, f112, yqb.C(hm.L(f3), this.r, f122, f132), brb.s0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public df0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.y).b(this, op7.j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.y).n(this, op7.j3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        df0 df0Var = this.a;
        int measuredWidth = (df0Var.getMeasuredWidth() / 2) + df0Var.getLeft();
        int measuredHeight = (df0Var.getMeasuredHeight() / 2) + df0Var.getTop();
        brb.n0.setColor(brb.v0(brb.B5, this.E));
        brb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int L = hm.L(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = hm.P;
        rectF.set(measuredWidth - L, measuredHeight - L, measuredWidth + L, measuredHeight + L);
        canvas.drawRoundRect(rectF, df0Var.getRoundRadius()[0], df0Var.getRoundRadius()[0], brb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
