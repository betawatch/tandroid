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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class lja extends FrameLayout implements jr7 {
    public final ysb E;
    public final lm F;
    public boolean G;
    public final lm H;
    public long I;
    public qp8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public spb N;
    public final ne0 a;
    public final s59 b;
    public final dra c;
    public final qh2 d;
    public final jja e;
    public kja f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public lja(int i, ysb ysbVar, Context context) {
        super(context);
        this.y = bgc.t0;
        q53 q53Var = q53.h;
        this.F = new lm(this, 0L, 350L, q53Var);
        this.H = new lm(this, 0L, 350L, q53Var);
        this.L = new Paint();
        this.E = ysbVar;
        this.e = new jja(this, ysbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(ne0Var, uxe.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(ne0Var, uxe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        s59 s59Var = new s59(context, b);
        this.b = s59Var;
        nr7.i(s59Var);
        aub.X(s59Var, this.G ? ctb.C6 : ctb.j5, ysbVar);
        s59Var.setTextSize(1, 12.0f);
        s59Var.setMaxLines(2);
        s59Var.setGravity(49);
        s59Var.setLines(2);
        s59Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(s59Var, uxe.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        dra draVar = new dra(context);
        this.c = draVar;
        aub.W(draVar, ctb.j5, ysbVar);
        draVar.setTextSize(12);
        draVar.setMaxLines(2);
        draVar.setGravity(49);
        draVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(draVar, uxe.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        qh2 qh2Var = new qh2(21, ysbVar, context);
        this.d = qh2Var;
        qh2Var.b(ctb.B5, ctb.h5, ctb.C5);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(4);
        qh2Var.setProgressDelegate(new fg9(this, (byte) 28));
        addView(qh2Var, uxe.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = ctb.i6;
        Drawable Y = ctb.Y(ctb.v0(i2, ysbVar), gl.M(2.0f), gl.M(2.0f));
        wtb M = aub.M(i2);
        setBackground(Y);
        aub.j(this, Y, null, M, ysbVar);
    }

    public String a() {
        return ve6.M0(2131750441, null);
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
        jja jjaVar = this.e;
        jjaVar.p = 1.0f;
        s59 s59Var = this.b;
        ne0 ne0Var = this.a;
        if (j == Long.MAX_VALUE) {
            s59Var.setText(a());
            kja kjaVar = this.f;
            if (kjaVar == null) {
                kja kjaVar2 = new kja(getContext(), ne0Var, true, R.drawable.large_repost_story, this.E);
                this.f = kjaVar2;
                kjaVar = kjaVar2;
            }
            ne0Var.n(null, null, kjaVar, null);
        } else {
            boolean D = bh3.D(j);
            lm lmVar = this.H;
            lm lmVar2 = this.F;
            int i = this.y;
            if (D) {
                this.h = fg7.s1(i).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = fg7.s1(i).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = bh3.j(P2);
                int i2 = this.G ? ctb.C6 : ctb.j5;
                ysb ysbVar = this.E;
                aub.X(s59Var, i2, ysbVar);
                lmVar2.a(this.G);
                lmVar.a(this.I > 0);
                invalidate();
                jjaVar.q(this.h);
                if (this.n != 2) {
                    if (ogc.B(this.h)) {
                        s59Var.setText(ve6.M0(2131745985, null));
                        jjaVar.f(12);
                        ne0Var.n(null, null, jjaVar, this.h);
                    } else if (ogc.D(this.h)) {
                        s59Var.setText(ve6.M0(2131745621, null));
                        jjaVar.f(1);
                        ne0Var.n(null, null, jjaVar, this.h);
                    }
                    ne0Var.setRoundRadius(gl.M(28.0f));
                }
                if (str == null) {
                    TLRPC.User user = this.h;
                    str = user != null ? pw2.m(0, user.first_name, user.last_name) : "";
                }
                if (this.h != null && fg7.s1(i).r2(j)) {
                    ry9 ry9Var = new ry9(2);
                    ry9Var.b(ctb.v0(ctb.j9, ysbVar));
                    zn2 zn2Var = new zn2(2, ry9Var);
                    zn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                s59Var.setText(str);
                ne0Var.g(this.h, jjaVar);
                ne0Var.setRoundRadius(gl.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                lmVar2.e(true, 0.0f);
                this.I = fg7.s1(i).M1(j);
                lmVar.getClass();
                lmVar.e(true, 0.0f);
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                if (str != null) {
                    s59Var.setText(str);
                } else if (M0 == null) {
                    s59Var.setText("");
                } else if (M0.monoforum) {
                    s59Var.setText(rq4.j(i, M0, false));
                } else {
                    s59Var.setText(M0.title);
                }
                if (ae2.p0(M0)) {
                    rq4.o(i, M0, jjaVar, ne0Var);
                } else {
                    jjaVar.p(M0);
                    ne0Var.g(M0, jjaVar);
                }
                ne0Var.setRoundRadius((M0 == null || !(M0.forum || M0.monoforum)) ? gl.M(28.0f) : gl.M(16.0f));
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
        dra draVar = this.c;
        tua tuaVar = (tua) draVar.getTag(R.id.spring_tag);
        if (tuaVar != null) {
            tuaVar.d();
        }
        if (z4) {
            if (z) {
                draVar.l(fg7.s1(this.y).A1(bh3.n(tL_forumTopic.from_id), false), false);
            } else {
                draVar.l(rq4.k(tL_forumTopic, draVar.getTextPaint(), null), false);
            }
            draVar.requestLayout();
        }
        if (z2) {
            tua tuaVar2 = new tua(new wm4(z4 ? 0.0f : 1000.0f));
            uua uuaVar = new uua(z4 ? 1000.0f : 0.0f);
            uuaVar.b(1500.0f);
            uuaVar.a(1.0f);
            tuaVar2.m = uuaVar;
            tuaVar2.b(new s10(this, (byte) 16));
            tuaVar2.a(new tw0(this, (byte) 13));
            draVar.setTag(R.id.spring_tag, tuaVar2);
            tuaVar2.h();
        } else {
            s59 s59Var = this.b;
            if (z4) {
                draVar.setAlpha(1.0f);
                s59Var.setAlpha(0.0f);
                draVar.setTranslationX(0.0f);
                s59Var.setTranslationX(gl.M(10.0f));
            } else {
                draVar.setAlpha(0.0f);
                s59Var.setAlpha(1.0f);
                draVar.setTranslationX(-gl.M(10.0f));
                s59Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.j3) {
            TLRPC.User user = this.h;
            int i3 = this.y;
            TL_account.RequirementToContact P2 = user != null ? fg7.s1(i3).P2(this.h.id) : null;
            long M1 = this.w < 0 ? fg7.s1(i3).M1(this.w) : bh3.j(P2);
            boolean z = P2 instanceof TL_account.requirementToContactPremium;
            if (this.G == z && this.I == M1) {
                return;
            }
            this.G = z;
            this.I = M1;
            aub.X(this.b, z ? ctb.C6 : ctb.j5, this.E);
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
        ysb ysbVar;
        float f;
        float f2;
        float f3;
        boolean z;
        qp8 qp8Var;
        float f4;
        spb spbVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        ne0 ne0Var = this.a;
        if (view == ne0Var && this.n != 2 && (user = this.h) != null && !fg7.K2(user)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float d = this.H.d(this.I > 0);
            ysb ysbVar2 = this.E;
            if (d > 0.0f) {
                float measuredWidth = (ne0Var.getMeasuredWidth() / 2.0f) + ne0Var.getLeft() + gl.M(18.0f);
                float measuredHeight = ((ne0Var.getMeasuredHeight() / 2.0f) + ne0Var.getTop()) - gl.M(20.83f);
                spb spbVar2 = this.N;
                if (spbVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.M;
                    f4 = measuredWidth;
                    long j5 = this.I;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = spbVar2.c + gl.M(10.0f);
                        float M2 = gl.M(14.33f);
                        RectF rectF = gl.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-gl.M(1.33f), gl.M(-1.33f));
                        int v0 = ctb.v0(ctb.h5, ysbVar2);
                        Paint paint = this.L;
                        paint.setColor(v0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(gl.M(1.33f), gl.M(1.33f));
                        paint.setColor(ctb.v0(ctb.B5, ysbVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        spbVar = this.N;
                        if (spbVar == null) {
                            ysbVar = ysbVar2;
                            spbVar.c(gl.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            ysbVar = ysbVar2;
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
                spbVar2 = new spb(l4b.T0(sb.toString(), 0.65f, null), 9.33f, gl.o());
                this.N = spbVar2;
                float M3 = spbVar2.c + gl.M(10.0f);
                float M22 = gl.M(14.33f);
                RectF rectF2 = gl.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-gl.M(1.33f), gl.M(-1.33f));
                int v02 = ctb.v0(ctb.h5, ysbVar2);
                Paint paint2 = this.L;
                paint2.setColor(v02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(gl.M(1.33f), gl.M(1.33f));
                paint2.setColor(ctb.v0(ctb.B5, ysbVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                spbVar = this.N;
                if (spbVar == null) {
                }
            } else {
                ysbVar = ysbVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float d2 = this.F.d(this.G);
            if (d2 > f) {
                int bottom = ne0Var.getBottom() - gl.M(9.0f);
                int right = ne0Var.getRight() - gl.M(f2);
                canvas.save();
                ctb.s0.setColor(ctb.v0(ctb.d6, ysbVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, gl.M(12.0f) * d2, ctb.s0);
                qp8 qp8Var2 = this.J;
                if (qp8Var2 == null) {
                    qp8Var = new qp8(ctb.Ck, ctb.Dk, -1, -1, this.E);
                    this.J = qp8Var;
                } else {
                    qp8Var = qp8Var2;
                }
                qp8Var.d(right - gl.M(10.0f), 0.0f, bottom - gl.M(10.0f), gl.M(10.0f) + right, 0.0f, gl.M(10.0f) + bottom);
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
                    if ((userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || fg7.s1(i).a0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = ne0Var.getBottom() - gl.M(6.0f);
                            int right2 = ne0Var.getRight() - gl.M(10.0f);
                            ctb.s0.setColor(ctb.v0(ctb.d6, ysbVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - d2;
                            float f13 = 1.0f - d;
                            canvas.drawCircle(f10, f11, gl.M(7.0f) * this.r * f12 * f13, ctb.s0);
                            ctb.s0.setColor(ctb.v0(ctb.T8, ysbVar));
                            canvas.drawCircle(f10, f11, nsb.C(gl.M(f3), this.r, f12, f13), ctb.s0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    ne0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                ne0Var.invalidate();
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
            int bottom22 = ne0Var.getBottom() - gl.M(6.0f);
            int right22 = ne0Var.getRight() - gl.M(10.0f);
            ctb.s0.setColor(ctb.v0(ctb.d6, ysbVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - d2;
            float f132 = 1.0f - d;
            canvas.drawCircle(f102, f112, gl.M(7.0f) * this.r * f122 * f132, ctb.s0);
            ctb.s0.setColor(ctb.v0(ctb.T8, ysbVar));
            canvas.drawCircle(f102, f112, nsb.C(gl.M(f3), this.r, f122, f132), ctb.s0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public ne0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.y).b(this, nr7.j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.y).n(this, nr7.j3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ne0 ne0Var = this.a;
        int measuredWidth = (ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft();
        int measuredHeight = (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop();
        ctb.n0.setColor(ctb.v0(ctb.B5, this.E));
        ctb.n0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = gl.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = gl.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, ne0Var.getRoundRadius()[0], ne0Var.getRoundRadius()[0], ctb.n0);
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
