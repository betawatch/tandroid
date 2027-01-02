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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class oda extends FrameLayout implements fq7 {
    public final ave H;
    public final un I;
    public boolean J;
    public final un K;
    public long L;
    public jn8 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public tre Q;
    public final vf0 a;
    public final k27 b;
    public final nka c;
    public final cg2 d;
    public final mda e;
    public nda f;
    public w8d h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public oda(int i, ave aveVar, Context context) {
        super(context);
        this.y = yhf.w0;
        q33 q33Var = q33.h;
        this.I = new un(this, 0L, 350L, q33Var);
        this.K = new un(this, 0L, 350L, q33Var);
        this.O = new Paint();
        this.H = aveVar;
        this.e = new mda(this, aveVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(28.0f));
        if (i == 2) {
            addView(vf0Var, f2i.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(vf0Var, f2i.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        k27 k27Var = new k27(context, (byte) 7);
        this.b = k27Var;
        jq7.i(k27Var);
        fwe.X(k27Var, this.J ? eve.w6 : eve.d5, aveVar);
        k27Var.setTextSize(1, 12.0f);
        k27Var.setMaxLines(2);
        k27Var.setGravity(49);
        k27Var.setLines(2);
        k27Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(k27Var, f2i.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.c = nkaVar;
        fwe.W(nkaVar, eve.d5, aveVar);
        nkaVar.setTextSize(12);
        nkaVar.setMaxLines(2);
        nkaVar.setGravity(49);
        nkaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(nkaVar, f2i.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        cg2 cg2Var = new cg2(21, aveVar, context);
        this.d = cg2Var;
        cg2Var.b(eve.v5, eve.b5, eve.w5);
        cg2Var.setDrawUnchecked(false);
        cg2Var.setDrawBackgroundAsArc(4);
        cg2Var.setProgressDelegate(new mr9(this, (byte) 8));
        addView(cg2Var, f2i.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = eve.c6;
        Drawable W = eve.W(eve.u0(i2, aveVar), pm.M(2.0f), pm.M(2.0f));
        bwe M = fwe.M(i2);
        setBackground(W);
        fwe.j(this, W, null, M, aveVar);
    }

    public String a() {
        return md6.M0(2131750368, null);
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
        mda mdaVar = this.e;
        mdaVar.p = 1.0f;
        k27 k27Var = this.b;
        vf0 vf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            k27Var.setText(a());
            nda ndaVar = this.f;
            if (ndaVar == null) {
                nda ndaVar2 = new nda(getContext(), vf0Var, true, R.drawable.large_repost_story, this.H);
                this.f = ndaVar2;
                ndaVar = ndaVar2;
            }
            vf0Var.m(null, null, ndaVar, null);
        } else {
            boolean D = pth.D(j);
            un unVar = this.K;
            un unVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = rd7.w1(i).b2(Long.valueOf(j));
                jrc R2 = rd7.w1(i).R2(j);
                this.J = R2 instanceof mrc;
                this.L = pth.j(R2);
                int i2 = this.J ? eve.w6 : eve.d5;
                ave aveVar = this.H;
                fwe.X(k27Var, i2, aveVar);
                unVar2.a(this.J);
                unVar.a(this.L > 0);
                invalidate();
                mdaVar.p(this.h);
                if (this.n != 2) {
                    if (hif.B(this.h)) {
                        k27Var.setText(md6.M0(2131745795, null));
                        mdaVar.f(12);
                        vf0Var.m(null, null, mdaVar, this.h);
                    } else if (hif.D(this.h)) {
                        k27Var.setText(md6.M0(2131745430, null));
                        mdaVar.f(1);
                        vf0Var.m(null, null, mdaVar, this.h);
                    }
                    vf0Var.setRoundRadius(pm.M(28.0f));
                }
                if (str == null) {
                    w8d w8dVar = this.h;
                    str = w8dVar != null ? wu2.m(0, w8dVar.first_name, w8dVar.last_name) : "";
                }
                if (this.h != null && rd7.w1(i).v2(j)) {
                    tt9 tt9Var = new tt9(2);
                    tt9Var.b(eve.u0(eve.d9, aveVar));
                    jm2 jm2Var = new jm2(2, tt9Var);
                    jm2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                k27Var.setText(str);
                vf0Var.h(this.h, mdaVar);
                vf0Var.setRoundRadius(pm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                unVar2.f(true, 0.0f);
                this.L = rd7.w1(i).Q1(j);
                unVar.getClass();
                unVar.f(true, 0.0f);
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
                if (str != null) {
                    k27Var.setText(str);
                } else if (O0 == null) {
                    k27Var.setText("");
                } else if (O0.monoforum) {
                    k27Var.setText(dp4.i(i, O0, false));
                } else {
                    k27Var.setText(O0.title);
                }
                if (lc2.p0(O0)) {
                    dp4.n(i, O0, mdaVar, vf0Var);
                } else {
                    mdaVar.o(O0);
                    vf0Var.h(O0, mdaVar);
                }
                vf0Var.setRoundRadius((O0 == null || !(O0.forum || O0.monoforum)) ? pm.M(28.0f) : pm.M(16.0f));
            }
        }
        this.w = j;
        this.d.a(z, false);
    }

    public final void d(xvb xvbVar, boolean z, boolean z2) {
        boolean z3 = this.x;
        boolean z4 = xvbVar != null;
        if (z3 == z4 && z2) {
            return;
        }
        nka nkaVar = this.c;
        eoa eoaVar = (eoa) nkaVar.getTag(R.id.spring_tag);
        if (eoaVar != null) {
            eoaVar.d();
        }
        if (z4) {
            if (z) {
                nkaVar.l(rd7.w1(this.y).E1(pth.n(xvbVar.from_id), false), false);
            } else {
                nkaVar.l(dp4.j(xvbVar, nkaVar.getTextPaint(), null), false);
            }
            nkaVar.requestLayout();
        }
        if (z2) {
            eoa eoaVar2 = new eoa(new jl4(z4 ? 0.0f : 1000.0f));
            foa foaVar = new foa(z4 ? 1000.0f : 0.0f);
            foaVar.b(1500.0f);
            foaVar.a(1.0f);
            eoaVar2.m = foaVar;
            eoaVar2.b(new d30(this, (byte) 16));
            eoaVar2.a(new jx0(this, (byte) 13));
            nkaVar.setTag(R.id.spring_tag, eoaVar2);
            eoaVar2.h();
        } else {
            k27 k27Var = this.b;
            if (z4) {
                nkaVar.setAlpha(1.0f);
                k27Var.setAlpha(0.0f);
                nkaVar.setTranslationX(0.0f);
                k27Var.setTranslationX(pm.M(10.0f));
            } else {
                nkaVar.setAlpha(0.0f);
                k27Var.setAlpha(1.0f);
                nkaVar.setTranslationX(-pm.M(10.0f));
                k27Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.o3) {
            w8d w8dVar = this.h;
            int i3 = this.y;
            jrc R2 = w8dVar != null ? rd7.w1(i3).R2(this.h.id) : null;
            long Q1 = this.w < 0 ? rd7.w1(i3).Q1(this.w) : pth.j(R2);
            boolean z = R2 instanceof mrc;
            if (this.J == z && this.L == Q1) {
                return;
            }
            this.J = z;
            this.L = Q1;
            fwe.X(this.b, z ? eve.w6 : eve.d5, this.H);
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
        w8d w8dVar;
        ave aveVar;
        float f;
        float f2;
        float f3;
        boolean z;
        jn8 jn8Var;
        float f4;
        tre treVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        vf0 vf0Var = this.a;
        if (view == vf0Var && this.n != 2 && (w8dVar = this.h) != null && !rd7.O2(w8dVar)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.K.e(this.L > 0);
            ave aveVar2 = this.H;
            if (e > 0.0f) {
                float measuredWidth = (vf0Var.getMeasuredWidth() / 2.0f) + vf0Var.getLeft() + pm.M(18.0f);
                float measuredHeight = ((vf0Var.getMeasuredHeight() / 2.0f) + vf0Var.getTop()) - pm.M(20.83f);
                tre treVar2 = this.Q;
                if (treVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = treVar2.c + pm.M(10.0f);
                        float M2 = pm.M(14.33f);
                        RectF rectF = pm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-pm.M(1.33f), pm.M(-1.33f));
                        int u0 = eve.u0(eve.b5, aveVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(pm.M(1.33f), pm.M(1.33f));
                        paint.setColor(eve.u0(eve.v5, aveVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        treVar = this.Q;
                        if (treVar == null) {
                            aveVar = aveVar2;
                            treVar.c(pm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            aveVar = aveVar2;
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
                sb.append(pm.p0((int) j6, 0));
                f2 = 9.33f;
                treVar2 = new tre(oxa.d1(sb.toString(), 0.65f, null), 9.33f, pm.o());
                this.Q = treVar2;
                float M3 = treVar2.c + pm.M(10.0f);
                float M22 = pm.M(14.33f);
                RectF rectF2 = pm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-pm.M(1.33f), pm.M(-1.33f));
                int u02 = eve.u0(eve.b5, aveVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(pm.M(1.33f), pm.M(1.33f));
                paint2.setColor(eve.u0(eve.v5, aveVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                treVar = this.Q;
                if (treVar == null) {
                }
            } else {
                aveVar = aveVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.I.e(this.J);
            if (e2 > f) {
                int bottom = vf0Var.getBottom() - pm.M(9.0f);
                int right = vf0Var.getRight() - pm.M(f2);
                canvas.save();
                eve.q0.setColor(eve.u0(eve.X5, aveVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, pm.M(12.0f) * e2, eve.q0);
                jn8 jn8Var2 = this.M;
                if (jn8Var2 == null) {
                    jn8Var = new jn8(eve.uk, eve.vk, -1, -1, this.H);
                    this.M = jn8Var;
                } else {
                    jn8Var = jn8Var2;
                }
                jn8Var.d(right - pm.M(10.0f), 0.0f, bottom - pm.M(10.0f), pm.M(10.0f) + right, 0.0f, pm.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, pm.M(10.0f) * e2, this.M.f);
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
                w8d w8dVar2 = this.h;
                if (!w8dVar2.self && !w8dVar2.bot) {
                    x9d x9dVar = w8dVar2.status;
                    int i = this.y;
                    if ((x9dVar != null && x9dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || rd7.w1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = vf0Var.getBottom() - pm.M(6.0f);
                            int right2 = vf0Var.getRight() - pm.M(10.0f);
                            eve.q0.setColor(eve.u0(eve.X5, aveVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, pm.M(7.0f) * this.r * f12 * f13, eve.q0);
                            eve.q0.setColor(eve.u0(eve.N8, aveVar));
                            canvas.drawCircle(f10, f11, dja.B(pm.M(f3), this.r, f12, f13), eve.q0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    vf0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                vf0Var.invalidate();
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
            int bottom22 = vf0Var.getBottom() - pm.M(6.0f);
            int right22 = vf0Var.getRight() - pm.M(10.0f);
            eve.q0.setColor(eve.u0(eve.X5, aveVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, pm.M(7.0f) * this.r * f122 * f132, eve.q0);
            eve.q0.setColor(eve.u0(eve.N8, aveVar));
            canvas.drawCircle(f102, f112, dja.B(pm.M(f3), this.r, f122, f132), eve.q0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public vf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.y).b(this, jq7.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.y).n(this, jq7.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vf0 vf0Var = this.a;
        int measuredWidth = (vf0Var.getMeasuredWidth() / 2) + vf0Var.getLeft();
        int measuredHeight = (vf0Var.getMeasuredHeight() / 2) + vf0Var.getTop();
        eve.l0.setColor(eve.u0(eve.v5, this.H));
        eve.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = pm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = pm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, vf0Var.getRoundRadius()[0], vf0Var.getRoundRadius()[0], eve.l0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
