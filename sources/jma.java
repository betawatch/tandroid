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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class jma extends FrameLayout implements nu7 {
    public final ewb E;
    public final fn F;
    public boolean G;
    public final fn H;
    public long I;
    public rs8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public ysb N;
    public final lf0 a;
    public final a99 b;
    public final kua c;
    public final mi2 d;
    public final hma e;
    public ima f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public jma(int i, ewb ewbVar, Context context) {
        super(context);
        this.y = djc.t0;
        r63 r63Var = r63.h;
        this.F = new fn(this, 0L, 350L, r63Var);
        this.H = new fn(this, 0L, 350L, r63Var);
        this.L = new Paint();
        this.E = ewbVar;
        this.e = new hma(this, ewbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(lf0Var, b1f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(lf0Var, b1f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        a99 a99Var = new a99(context, b);
        this.b = a99Var;
        ru7.i(a99Var);
        hxb.X(a99Var, this.G ? jwb.C6 : jwb.j5, ewbVar);
        a99Var.setTextSize(1, 12.0f);
        a99Var.setMaxLines(2);
        a99Var.setGravity(49);
        a99Var.setLines(2);
        a99Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(a99Var, b1f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        hxb.W(kuaVar, jwb.j5, ewbVar);
        kuaVar.setTextSize(12);
        kuaVar.setMaxLines(2);
        kuaVar.setGravity(49);
        kuaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(kuaVar, b1f.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        mi2 mi2Var = new mi2(21, ewbVar, context);
        this.d = mi2Var;
        mi2Var.b(jwb.B5, jwb.h5, jwb.C5);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(4);
        mi2Var.setProgressDelegate(new hj9(this, (byte) 29));
        addView(mi2Var, b1f.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = jwb.i6;
        Drawable Y = jwb.Y(jwb.w0(i2, ewbVar), am.M(2.0f), am.M(2.0f));
        dxb M = hxb.M(i2);
        setBackground(Y);
        hxb.j(this, Y, null, M, ewbVar);
    }

    public String a() {
        return jh6.M0(2131750443, null);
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
        hma hmaVar = this.e;
        hmaVar.p = 1.0f;
        a99 a99Var = this.b;
        lf0 lf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            a99Var.setText(a());
            ima imaVar = this.f;
            if (imaVar == null) {
                ima imaVar2 = new ima(getContext(), lf0Var, true, R.drawable.large_repost_story, this.E);
                this.f = imaVar2;
                imaVar = imaVar2;
            }
            lf0Var.n(null, null, imaVar, null);
        } else {
            boolean D = fi3.D(j);
            fn fnVar = this.H;
            fn fnVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = li7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = li7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = fi3.j(P2);
                int i2 = this.G ? jwb.C6 : jwb.j5;
                ewb ewbVar = this.E;
                hxb.X(a99Var, i2, ewbVar);
                fnVar2.a(this.G);
                fnVar.a(this.I > 0);
                invalidate();
                hmaVar.q(this.h);
                if (this.n != 2) {
                    if (rjc.B(this.h)) {
                        a99Var.setText(jh6.M0(2131745922, null));
                        hmaVar.f(12);
                        lf0Var.n(null, null, hmaVar, this.h);
                    } else if (rjc.D(this.h)) {
                        a99Var.setText(jh6.M0(2131745557, null));
                        hmaVar.f(1);
                        lf0Var.n(null, null, hmaVar, this.h);
                    }
                    lf0Var.setRoundRadius(am.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? px2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && li7.s1(i).r2(j)) {
                    m1a m1aVar = new m1a(2);
                    m1aVar.b(jwb.w0(jwb.j9, ewbVar));
                    wo2 wo2Var = new wo2(2, m1aVar);
                    wo2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                a99Var.setText(str);
                lf0Var.g(this.h, hmaVar);
                lf0Var.setRoundRadius(am.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                fnVar2.e(true, 0.0f);
                this.I = li7.s1(i).M1(j);
                fnVar.getClass();
                fnVar.e(true, 0.0f);
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    a99Var.setText(str);
                } else if (M0 == null) {
                    a99Var.setText("");
                } else if (M0.monoforum) {
                    a99Var.setText(zr4.j(i, M0, false));
                } else {
                    a99Var.setText(M0.title);
                }
                if (ve2.p0(M0)) {
                    zr4.o(i, M0, hmaVar, lf0Var);
                } else {
                    hmaVar.p(M0);
                    lf0Var.g(M0, hmaVar);
                }
                lf0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? am.M(28.0f) : am.M(16.0f));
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
        kua kuaVar = this.c;
        zxa zxaVar = (zxa) kuaVar.getTag(R.id.spring_tag);
        if (zxaVar != null) {
            zxaVar.d();
        }
        if (z4) {
            if (z) {
                kuaVar.l(li7.s1(this.y).A1(fi3.n(tL_forumTopic.from_id), false), false);
            } else {
                kuaVar.l(zr4.k(tL_forumTopic, kuaVar.getTextPaint(), null), false);
            }
            kuaVar.requestLayout();
        }
        if (z2) {
            zxa zxaVar2 = new zxa(new eo4(z4 ? 0.0f : 1000.0f));
            aya ayaVar = new aya(z4 ? 1000.0f : 0.0f);
            ayaVar.b(1500.0f);
            ayaVar.a(1.0f);
            zxaVar2.m = ayaVar;
            zxaVar2.b(new p20(this, (byte) 16));
            zxaVar2.a(new qx0(this, (byte) 13));
            kuaVar.setTag(R.id.spring_tag, zxaVar2);
            zxaVar2.h();
        } else {
            a99 a99Var = this.b;
            if (z4) {
                kuaVar.setAlpha(1.0f);
                a99Var.setAlpha(0.0f);
                kuaVar.setTranslationX(0.0f);
                a99Var.setTranslationX(am.M(10.0f));
            } else {
                kuaVar.setAlpha(0.0f);
                a99Var.setAlpha(1.0f);
                kuaVar.setTranslationX(-am.M(10.0f));
                a99Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.l3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? li7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? li7.s1(i3).M1(this.w) : fi3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            hxb.X(this.b, z ? jwb.C6 : jwb.j5, this.E);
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
        ewb ewbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        rs8 rs8Var;
        float f4;
        ysb ysbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        lf0 lf0Var = this.a;
        if (view == lf0Var && this.n != 2 && (user = this.h) != null && !li7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            ewb ewbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (lf0Var.getMeasuredWidth() / 2.0f) + lf0Var.getLeft() + am.M(18.0f);
                float measuredHeight = ((lf0Var.getMeasuredHeight() / 2.0f) + lf0Var.getTop()) - am.M(20.83f);
                ysb ysbVar2 = this.N;
                if (ysbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = ysbVar2.c + am.M(10.0f);
                        float M2 = am.M(14.33f);
                        RectF rectF = am.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-am.M(1.33f), am.M(-1.33f));
                        int w0 = jwb.w0(jwb.h5, ewbVar2);
                        Paint paint = this.L;
                        paint.setColor(w0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(am.M(1.33f), am.M(1.33f));
                        paint.setColor(jwb.w0(jwb.B5, ewbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        ysbVar = this.N;
                        if (ysbVar == null) {
                            ewbVar = ewbVar2;
                            ysbVar.c(am.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            ewbVar = ewbVar2;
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
                sb.append(am.p0((int) j6, 0));
                f2 = 9.33f;
                ysbVar2 = new ysb(t7b.V0(sb.toString(), 0.65f, null), 9.33f, am.o());
                this.N = ysbVar2;
                float M3 = ysbVar2.c + am.M(10.0f);
                float M22 = am.M(14.33f);
                RectF rectF2 = am.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-am.M(1.33f), am.M(-1.33f));
                int w02 = jwb.w0(jwb.h5, ewbVar2);
                Paint paint2 = this.L;
                paint2.setColor(w02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(am.M(1.33f), am.M(1.33f));
                paint2.setColor(jwb.w0(jwb.B5, ewbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                ysbVar = this.N;
                if (ysbVar == null) {
                }
            } else {
                ewbVar = ewbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = lf0Var.getBottom() - am.M(9.0f);
                int right = lf0Var.getRight() - am.M(f2);
                canvas.save();
                jwb.s0.setColor(jwb.w0(jwb.d6, ewbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, am.M(12.0f) * d2, jwb.s0);
                rs8 rs8Var2 = this.J;
                if (rs8Var2 == null) {
                    rs8Var = new rs8(jwb.Ak, jwb.Bk, -1, -1, this.E);
                    this.J = rs8Var;
                } else {
                    rs8Var = rs8Var2;
                }
                rs8Var.d(right - am.M(10.0f), 0.0f, bottom - am.M(10.0f), am.M(10.0f) + right, 0.0f, am.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, am.M(10.0f) * d2, this.J.f);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || li7.s1(i).c0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = lf0Var.getBottom() - am.M(6.0f);
                            int right2 = lf0Var.getRight() - am.M(10.0f);
                            jwb.s0.setColor(jwb.w0(jwb.d6, ewbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, am.M(7.0f) * this.r * f12 * f13, jwb.s0);
                            jwb.s0.setColor(jwb.w0(jwb.T8, ewbVar));
                            canvas.drawCircle(f10, f11, gwb.C(am.M(f3), this.r, f12, f13), jwb.s0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    lf0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                lf0Var.invalidate();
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
            int bottom22 = lf0Var.getBottom() - am.M(6.0f);
            int right22 = lf0Var.getRight() - am.M(10.0f);
            jwb.s0.setColor(jwb.w0(jwb.d6, ewbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, am.M(7.0f) * this.r * f122 * f132, jwb.s0);
            jwb.s0.setColor(jwb.w0(jwb.T8, ewbVar));
            canvas.drawCircle(f102, f112, gwb.C(am.M(f3), this.r, f122, f132), jwb.s0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public lf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.y).b(this, ru7.l3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.y).n(this, ru7.l3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        lf0 lf0Var = this.a;
        int measuredWidth = (lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft();
        int measuredHeight = (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop();
        jwb.n0.setColor(jwb.w0(jwb.B5, this.E));
        jwb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = am.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = am.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, lf0Var.getRoundRadius()[0], lf0Var.getRoundRadius()[0], jwb.n0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
