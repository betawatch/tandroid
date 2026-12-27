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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class exa extends FrameLayout implements a38 {
    public final krd H;
    public final go I;
    public boolean J;
    public final go K;
    public long L;
    public z19 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public eod Q;
    public final vg0 a;
    public final qi9 b;
    public final i5b c;
    public final wk2 d;
    public final cxa e;
    public dxa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public exa(int i, krd krdVar, Context context) {
        super(context);
        this.y = mfe.w0;
        d93 d93Var = d93.h;
        this.I = new go(this, 0L, 350L, d93Var);
        this.K = new go(this, 0L, 350L, d93Var);
        this.O = new Paint();
        this.H = krdVar;
        this.e = new cxa(this, krdVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(vg0Var, tzg.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(vg0Var, tzg.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        qi9 qi9Var = new qi9(context, b);
        this.b = qi9Var;
        e38.i(qi9Var);
        qsd.X(qi9Var, this.J ? ord.w6 : ord.d5, krdVar);
        qi9Var.setTextSize(1, 12.0f);
        qi9Var.setMaxLines(2);
        qi9Var.setGravity(49);
        qi9Var.setLines(2);
        qi9Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(qi9Var, tzg.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        qsd.W(i5bVar, ord.d5, krdVar);
        i5bVar.setTextSize(12);
        i5bVar.setMaxLines(2);
        i5bVar.setGravity(49);
        i5bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(i5bVar, tzg.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.d = wk2Var;
        wk2Var.b(ord.v5, ord.b5, ord.w5);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(4);
        wk2Var.setProgressDelegate(new qha(this, (byte) 4));
        addView(wk2Var, tzg.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = ord.c6;
        Drawable W = ord.W(ord.u0(i2, krdVar), an.M(2.0f), an.M(2.0f));
        msd M = qsd.M(i2);
        setBackground(W);
        qsd.j(this, W, null, M, krdVar);
    }

    public String a() {
        return qo6.M0(2131750368, null);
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
        cxa cxaVar = this.e;
        cxaVar.p = 1.0f;
        qi9 qi9Var = this.b;
        vg0 vg0Var = this.a;
        if (j == Long.MAX_VALUE) {
            qi9Var.setText(a());
            dxa dxaVar = this.f;
            if (dxaVar == null) {
                dxa dxaVar2 = new dxa(getContext(), vg0Var, true, R.drawable.large_repost_story, this.H);
                this.f = dxaVar2;
                dxaVar = dxaVar2;
            }
            vg0Var.m(null, null, dxaVar, null);
        } else {
            boolean D = dm3.D(j);
            go goVar = this.K;
            go goVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = kq7.w1(i).b2(Long.valueOf(j));
                TL_account.RequirementToContact T2 = kq7.w1(i).T2(j);
                this.J = T2 instanceof TL_account.requirementToContactPremium;
                this.L = dm3.j(T2);
                int i2 = this.J ? ord.w6 : ord.d5;
                krd krdVar = this.H;
                qsd.X(qi9Var, i2, krdVar);
                goVar2.a(this.J);
                goVar.a(this.L > 0);
                invalidate();
                cxaVar.q(this.h);
                if (this.n != 2) {
                    if (zfe.B(this.h)) {
                        qi9Var.setText(qo6.M0(2131745828, null));
                        cxaVar.f(12);
                        vg0Var.m(null, null, cxaVar, this.h);
                    } else if (zfe.D(this.h)) {
                        qi9Var.setText(qo6.M0(2131745463, null));
                        cxaVar.f(1);
                        vg0Var.m(null, null, cxaVar, this.h);
                    }
                    vg0Var.setRoundRadius(an.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? b03.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && kq7.w1(i).v2(j)) {
                    uba ubaVar = new uba(2);
                    ubaVar.b(ord.u0(ord.d9, krdVar));
                    hr2 hr2Var = new hr2(2, ubaVar);
                    hr2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                qi9Var.setText(str);
                vg0Var.g(this.h, cxaVar);
                vg0Var.setRoundRadius(an.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                goVar2.f(true, 0.0f);
                this.L = kq7.w1(i).Q1(j);
                goVar.getClass();
                goVar.f(true, 0.0f);
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
                if (str != null) {
                    qi9Var.setText(str);
                } else if (O0 == null) {
                    qi9Var.setText("");
                } else if (O0.monoforum) {
                    qi9Var.setText(jx4.i(i, O0, false));
                } else {
                    qi9Var.setText(O0.title);
                }
                if (yg2.p0(O0)) {
                    jx4.n(i, O0, cxaVar, vg0Var);
                } else {
                    cxaVar.p(O0);
                    vg0Var.g(O0, cxaVar);
                }
                vg0Var.setRoundRadius((O0 == null || !(O0.forum || O0.monoforum)) ? an.M(28.0f) : an.M(16.0f));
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
        i5b i5bVar = this.c;
        z8b z8bVar = (z8b) i5bVar.getTag(R.id.spring_tag);
        if (z8bVar != null) {
            z8bVar.d();
        }
        if (z4) {
            if (z) {
                i5bVar.l(kq7.w1(this.y).E1(dm3.n(tL_forumTopic.from_id), false), false);
            } else {
                i5bVar.l(jx4.j(tL_forumTopic, i5bVar.getTextPaint(), null), false);
            }
            i5bVar.requestLayout();
        }
        if (z2) {
            z8b z8bVar2 = new z8b(new mt4(z4 ? 0.0f : 1000.0f));
            a9b a9bVar = new a9b(z4 ? 1000.0f : 0.0f);
            a9bVar.b(1500.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            z8bVar2.b(new y30(this, (byte) 16));
            z8bVar2.a(new yy0(this, (byte) 13));
            i5bVar.setTag(R.id.spring_tag, z8bVar2);
            z8bVar2.h();
        } else {
            qi9 qi9Var = this.b;
            if (z4) {
                i5bVar.setAlpha(1.0f);
                qi9Var.setAlpha(0.0f);
                i5bVar.setTranslationX(0.0f);
                qi9Var.setTranslationX(an.M(10.0f));
            } else {
                i5bVar.setAlpha(0.0f);
                qi9Var.setAlpha(1.0f);
                i5bVar.setTranslationX(-an.M(10.0f));
                qi9Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.o3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact T2 = user != null ? kq7.w1(i3).T2(this.h.id) : null;
            long Q1 = this.w < 0 ? kq7.w1(i3).Q1(this.w) : dm3.j(T2);
            boolean z = T2 instanceof TL_account.requirementToContactPremium;
            if (this.J == z && this.L == Q1) {
                return;
            }
            this.J = z;
            this.L = Q1;
            qsd.X(this.b, z ? ord.w6 : ord.d5, this.H);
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
        krd krdVar;
        float f;
        float f2;
        float f3;
        boolean z;
        z19 z19Var;
        float f4;
        eod eodVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        vg0 vg0Var = this.a;
        if (view == vg0Var && this.n != 2 && (user = this.h) != null && !kq7.O2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.K.e(this.L > 0);
            krd krdVar2 = this.H;
            if (e > 0.0f) {
                float measuredWidth = (vg0Var.getMeasuredWidth() / 2.0f) + vg0Var.getLeft() + an.M(18.0f);
                float measuredHeight = ((vg0Var.getMeasuredHeight() / 2.0f) + vg0Var.getTop()) - an.M(20.83f);
                eod eodVar2 = this.Q;
                if (eodVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = eodVar2.c + an.M(10.0f);
                        float M2 = an.M(14.33f);
                        RectF rectF = an.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-an.M(1.33f), an.M(-1.33f));
                        int u0 = ord.u0(ord.b5, krdVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(an.M(1.33f), an.M(1.33f));
                        paint.setColor(ord.u0(ord.v5, krdVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        eodVar = this.Q;
                        if (eodVar == null) {
                            krdVar = krdVar2;
                            eodVar.c(an.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            krdVar = krdVar2;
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
                sb.append(an.p0((int) j6, 0));
                f2 = 9.33f;
                eodVar2 = new eod(wib.c1(sb.toString(), 0.65f, null), 9.33f, an.o());
                this.Q = eodVar2;
                float M3 = eodVar2.c + an.M(10.0f);
                float M22 = an.M(14.33f);
                RectF rectF2 = an.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-an.M(1.33f), an.M(-1.33f));
                int u02 = ord.u0(ord.b5, krdVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(an.M(1.33f), an.M(1.33f));
                paint2.setColor(ord.u0(ord.v5, krdVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                eodVar = this.Q;
                if (eodVar == null) {
                }
            } else {
                krdVar = krdVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.I.e(this.J);
            if (e2 > f) {
                int bottom = vg0Var.getBottom() - an.M(9.0f);
                int right = vg0Var.getRight() - an.M(f2);
                canvas.save();
                ord.q0.setColor(ord.u0(ord.X5, krdVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, an.M(12.0f) * e2, ord.q0);
                z19 z19Var2 = this.M;
                if (z19Var2 == null) {
                    z19Var = new z19(ord.uk, ord.vk, -1, -1, this.H);
                    this.M = z19Var;
                } else {
                    z19Var = z19Var2;
                }
                z19Var.d(right - an.M(10.0f), 0.0f, bottom - an.M(10.0f), an.M(10.0f) + right, 0.0f, an.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, an.M(10.0f) * e2, this.M.f);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || kq7.w1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = vg0Var.getBottom() - an.M(6.0f);
                            int right2 = vg0Var.getRight() - an.M(10.0f);
                            ord.q0.setColor(ord.u0(ord.X5, krdVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, an.M(7.0f) * this.r * f12 * f13, ord.q0);
                            ord.q0.setColor(ord.u0(ord.N8, krdVar));
                            canvas.drawCircle(f10, f11, ayb.C(an.M(f3), this.r, f12, f13), ord.q0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    vg0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                vg0Var.invalidate();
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
            int bottom22 = vg0Var.getBottom() - an.M(6.0f);
            int right22 = vg0Var.getRight() - an.M(10.0f);
            ord.q0.setColor(ord.u0(ord.X5, krdVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, an.M(7.0f) * this.r * f122 * f132, ord.q0);
            ord.q0.setColor(ord.u0(ord.N8, krdVar));
            canvas.drawCircle(f102, f112, ayb.C(an.M(f3), this.r, f122, f132), ord.q0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public vg0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.y).b(this, e38.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.y).n(this, e38.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vg0 vg0Var = this.a;
        int measuredWidth = (vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft();
        int measuredHeight = (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop();
        ord.l0.setColor(ord.u0(ord.v5, this.H));
        ord.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = an.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = an.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, vg0Var.getRoundRadius()[0], vg0Var.getRoundRadius()[0], ord.l0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
