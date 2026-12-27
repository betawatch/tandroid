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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ewa extends FrameLayout implements m28 {
    public final bqd H;
    public final go I;
    public boolean J;
    public final go K;
    public long L;
    public z09 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public vmd Q;
    public final vg0 a;
    public final rh9 b;
    public final j4b c;
    public final vk2 d;
    public final cwa e;
    public dwa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ewa(int i, bqd bqdVar, Context context) {
        super(context);
        this.y = aee.w0;
        c93 c93Var = c93.h;
        this.I = new go(this, 0L, 350L, c93Var);
        this.K = new go(this, 0L, 350L, c93Var);
        this.O = new Paint();
        this.H = bqdVar;
        this.e = new cwa(this, bqdVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(vg0Var, hyg.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(vg0Var, hyg.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        rh9 rh9Var = new rh9(context, b);
        this.b = rh9Var;
        q28.i(rh9Var);
        hrd.X(rh9Var, this.J ? fqd.w6 : fqd.d5, bqdVar);
        rh9Var.setTextSize(1, 12.0f);
        rh9Var.setMaxLines(2);
        rh9Var.setGravity(49);
        rh9Var.setLines(2);
        rh9Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(rh9Var, hyg.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.c = j4bVar;
        hrd.W(j4bVar, fqd.d5, bqdVar);
        j4bVar.setTextSize(12);
        j4bVar.setMaxLines(2);
        j4bVar.setGravity(49);
        j4bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(j4bVar, hyg.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        vk2 vk2Var = new vk2(21, bqdVar, context);
        this.d = vk2Var;
        vk2Var.b(fqd.v5, fqd.b5, fqd.w5);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(4);
        vk2Var.setProgressDelegate(new vja(this, b));
        addView(vk2Var, hyg.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = fqd.c6;
        Drawable W = fqd.W(fqd.u0(i2, bqdVar), an.M(2.0f), an.M(2.0f));
        drd M = hrd.M(i2);
        setBackground(W);
        hrd.j(this, W, null, M, bqdVar);
    }

    public String a() {
        return oo6.M0(2131750368, null);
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
        cwa cwaVar = this.e;
        cwaVar.p = 1.0f;
        rh9 rh9Var = this.b;
        vg0 vg0Var = this.a;
        if (j == Long.MAX_VALUE) {
            rh9Var.setText(a());
            dwa dwaVar = this.f;
            if (dwaVar == null) {
                dwa dwaVar2 = new dwa(getContext(), vg0Var, true, R.drawable.large_repost_story, this.H);
                this.f = dwaVar2;
                dwaVar = dwaVar2;
            }
            vg0Var.m(null, null, dwaVar, null);
        } else {
            boolean D = cm3.D(j);
            go goVar = this.K;
            go goVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = wp7.w1(i).b2(Long.valueOf(j));
                TL_account.RequirementToContact T2 = wp7.w1(i).T2(j);
                this.J = T2 instanceof TL_account.requirementToContactPremium;
                this.L = cm3.j(T2);
                int i2 = this.J ? fqd.w6 : fqd.d5;
                bqd bqdVar = this.H;
                hrd.X(rh9Var, i2, bqdVar);
                goVar2.a(this.J);
                goVar.a(this.L > 0);
                invalidate();
                cwaVar.q(this.h);
                if (this.n != 2) {
                    if (nee.B(this.h)) {
                        rh9Var.setText(oo6.M0(2131745828, null));
                        cwaVar.f(12);
                        vg0Var.m(null, null, cwaVar, this.h);
                    } else if (nee.D(this.h)) {
                        rh9Var.setText(oo6.M0(2131745463, null));
                        cwaVar.f(1);
                        vg0Var.m(null, null, cwaVar, this.h);
                    }
                    vg0Var.setRoundRadius(an.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? a03.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && wp7.w1(i).v2(j)) {
                    vaa vaaVar = new vaa(2);
                    vaaVar.b(fqd.u0(fqd.d9, bqdVar));
                    gr2 gr2Var = new gr2(2, vaaVar);
                    gr2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                rh9Var.setText(str);
                vg0Var.g(this.h, cwaVar);
                vg0Var.setRoundRadius(an.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                goVar2.f(true, 0.0f);
                this.L = wp7.w1(i).Q1(j);
                goVar.getClass();
                goVar.f(true, 0.0f);
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
                if (str != null) {
                    rh9Var.setText(str);
                } else if (O0 == null) {
                    rh9Var.setText("");
                } else if (O0.monoforum) {
                    rh9Var.setText(ix4.i(i, O0, false));
                } else {
                    rh9Var.setText(O0.title);
                }
                if (xg2.p0(O0)) {
                    ix4.n(i, O0, cwaVar, vg0Var);
                } else {
                    cwaVar.p(O0);
                    vg0Var.g(O0, cwaVar);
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
        j4b j4bVar = this.c;
        a8b a8bVar = (a8b) j4bVar.getTag(R.id.spring_tag);
        if (a8bVar != null) {
            a8bVar.d();
        }
        if (z4) {
            if (z) {
                j4bVar.l(wp7.w1(this.y).E1(cm3.n(tL_forumTopic.from_id), false), false);
            } else {
                j4bVar.l(ix4.j(tL_forumTopic, j4bVar.getTextPaint(), null), false);
            }
            j4bVar.requestLayout();
        }
        if (z2) {
            a8b a8bVar2 = new a8b(new lt4(z4 ? 0.0f : 1000.0f));
            b8b b8bVar = new b8b(z4 ? 1000.0f : 0.0f);
            b8bVar.b(1500.0f);
            b8bVar.a(1.0f);
            a8bVar2.m = b8bVar;
            a8bVar2.b(new y30(this, (byte) 16));
            a8bVar2.a(new yy0(this, (byte) 13));
            j4bVar.setTag(R.id.spring_tag, a8bVar2);
            a8bVar2.h();
        } else {
            rh9 rh9Var = this.b;
            if (z4) {
                j4bVar.setAlpha(1.0f);
                rh9Var.setAlpha(0.0f);
                j4bVar.setTranslationX(0.0f);
                rh9Var.setTranslationX(an.M(10.0f));
            } else {
                j4bVar.setAlpha(0.0f);
                rh9Var.setAlpha(1.0f);
                j4bVar.setTranslationX(-an.M(10.0f));
                rh9Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.o3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact T2 = user != null ? wp7.w1(i3).T2(this.h.id) : null;
            long Q1 = this.w < 0 ? wp7.w1(i3).Q1(this.w) : cm3.j(T2);
            boolean z = T2 instanceof TL_account.requirementToContactPremium;
            if (this.J == z && this.L == Q1) {
                return;
            }
            this.J = z;
            this.L = Q1;
            hrd.X(this.b, z ? fqd.w6 : fqd.d5, this.H);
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
        bqd bqdVar;
        float f;
        float f2;
        float f3;
        boolean z;
        z09 z09Var;
        float f4;
        vmd vmdVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        vg0 vg0Var = this.a;
        if (view == vg0Var && this.n != 2 && (user = this.h) != null && !wp7.O2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.K.e(this.L > 0);
            bqd bqdVar2 = this.H;
            if (e > 0.0f) {
                float measuredWidth = (vg0Var.getMeasuredWidth() / 2.0f) + vg0Var.getLeft() + an.M(18.0f);
                float measuredHeight = ((vg0Var.getMeasuredHeight() / 2.0f) + vg0Var.getTop()) - an.M(20.83f);
                vmd vmdVar2 = this.Q;
                if (vmdVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = vmdVar2.c + an.M(10.0f);
                        float M2 = an.M(14.33f);
                        RectF rectF = an.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-an.M(1.33f), an.M(-1.33f));
                        int u0 = fqd.u0(fqd.b5, bqdVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(an.M(1.33f), an.M(1.33f));
                        paint.setColor(fqd.u0(fqd.v5, bqdVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        vmdVar = this.Q;
                        if (vmdVar == null) {
                            bqdVar = bqdVar2;
                            vmdVar.c(an.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            bqdVar = bqdVar2;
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
                vmdVar2 = new vmd(xhb.c1(sb.toString(), 0.65f, null), 9.33f, an.o());
                this.Q = vmdVar2;
                float M3 = vmdVar2.c + an.M(10.0f);
                float M22 = an.M(14.33f);
                RectF rectF2 = an.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-an.M(1.33f), an.M(-1.33f));
                int u02 = fqd.u0(fqd.b5, bqdVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(an.M(1.33f), an.M(1.33f));
                paint2.setColor(fqd.u0(fqd.v5, bqdVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                vmdVar = this.Q;
                if (vmdVar == null) {
                }
            } else {
                bqdVar = bqdVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.I.e(this.J);
            if (e2 > f) {
                int bottom = vg0Var.getBottom() - an.M(9.0f);
                int right = vg0Var.getRight() - an.M(f2);
                canvas.save();
                fqd.q0.setColor(fqd.u0(fqd.X5, bqdVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, an.M(12.0f) * e2, fqd.q0);
                z09 z09Var2 = this.M;
                if (z09Var2 == null) {
                    z09Var = new z09(fqd.uk, fqd.vk, -1, -1, this.H);
                    this.M = z09Var;
                } else {
                    z09Var = z09Var2;
                }
                z09Var.d(right - an.M(10.0f), 0.0f, bottom - an.M(10.0f), an.M(10.0f) + right, 0.0f, an.M(10.0f) + bottom);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || wp7.w1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = vg0Var.getBottom() - an.M(6.0f);
                            int right2 = vg0Var.getRight() - an.M(10.0f);
                            fqd.q0.setColor(fqd.u0(fqd.X5, bqdVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, an.M(7.0f) * this.r * f12 * f13, fqd.q0);
                            fqd.q0.setColor(fqd.u0(fqd.N8, bqdVar));
                            canvas.drawCircle(f10, f11, uwb.C(an.M(f3), this.r, f12, f13), fqd.q0);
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
            fqd.q0.setColor(fqd.u0(fqd.X5, bqdVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, an.M(7.0f) * this.r * f122 * f132, fqd.q0);
            fqd.q0.setColor(fqd.u0(fqd.N8, bqdVar));
            canvas.drawCircle(f102, f112, uwb.C(an.M(f3), this.r, f122, f132), fqd.q0);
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
        q28.f(this.y).b(this, q28.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.y).n(this, q28.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vg0 vg0Var = this.a;
        int measuredWidth = (vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft();
        int measuredHeight = (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop();
        fqd.l0.setColor(fqd.u0(fqd.v5, this.H));
        fqd.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = an.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = an.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, vg0Var.getRoundRadius()[0], vg0Var.getRoundRadius()[0], fqd.l0);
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
