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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class eia extends FrameLayout implements ss7 {
    public final wue H;
    public final un I;
    public boolean J;
    public final un K;
    public long L;
    public jq8 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public ore Q;
    public final wf0 a;
    public final s47 b;
    public final kpa c;
    public final xg2 d;
    public final cia e;
    public dia f;
    public s8d h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public eia(int i, wue wueVar, Context context) {
        super(context);
        this.y = zhf.w0;
        t43 t43Var = t43.h;
        this.I = new un(this, 0L, 350L, t43Var);
        this.K = new un(this, 0L, 350L, t43Var);
        this.O = new Paint();
        this.H = wueVar;
        this.e = new cia(this, wueVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(28.0f));
        if (i == 2) {
            addView(wf0Var, g2i.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(wf0Var, g2i.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        s47 s47Var = new s47(context, (byte) 7);
        this.b = s47Var;
        ws7.i(s47Var);
        bwe.X(s47Var, this.J ? ave.w6 : ave.d5, wueVar);
        s47Var.setTextSize(1, 12.0f);
        s47Var.setMaxLines(2);
        s47Var.setGravity(49);
        s47Var.setLines(2);
        s47Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(s47Var, g2i.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        bwe.W(kpaVar, ave.d5, wueVar);
        kpaVar.setTextSize(12);
        kpaVar.setMaxLines(2);
        kpaVar.setGravity(49);
        kpaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(kpaVar, g2i.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.d = xg2Var;
        xg2Var.b(ave.v5, ave.b5, ave.w5);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(4);
        xg2Var.setProgressDelegate(new uv9(this, (byte) 8));
        addView(xg2Var, g2i.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = ave.c6;
        Drawable W = ave.W(ave.u0(i2, wueVar), pm.M(2.0f), pm.M(2.0f));
        xve M = bwe.M(i2);
        setBackground(W);
        bwe.j(this, W, null, M, wueVar);
    }

    public String a() {
        return rf6.M0(2131750368, null);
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
        cia ciaVar = this.e;
        ciaVar.p = 1.0f;
        s47 s47Var = this.b;
        wf0 wf0Var = this.a;
        if (j == Long.MAX_VALUE) {
            s47Var.setText(a());
            dia diaVar = this.f;
            if (diaVar == null) {
                dia diaVar2 = new dia(getContext(), wf0Var, true, R.drawable.large_repost_story, this.H);
                this.f = diaVar2;
                diaVar = diaVar2;
            }
            wf0Var.n(null, null, diaVar, null);
        } else {
            boolean D = nth.D(j);
            un unVar = this.K;
            un unVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = gg7.w1(i).b2(Long.valueOf(j));
                nrc R2 = gg7.w1(i).R2(j);
                this.J = R2 instanceof qrc;
                this.L = nth.j(R2);
                int i2 = this.J ? ave.w6 : ave.d5;
                wue wueVar = this.H;
                bwe.X(s47Var, i2, wueVar);
                unVar2.a(this.J);
                unVar.a(this.L > 0);
                invalidate();
                ciaVar.p(this.h);
                if (this.n != 2) {
                    if (iif.B(this.h)) {
                        s47Var.setText(rf6.M0(2131745795, null));
                        ciaVar.f(12);
                        wf0Var.n(null, null, ciaVar, this.h);
                    } else if (iif.D(this.h)) {
                        s47Var.setText(rf6.M0(2131745430, null));
                        ciaVar.f(1);
                        wf0Var.n(null, null, ciaVar, this.h);
                    }
                    wf0Var.setRoundRadius(pm.M(28.0f));
                }
                if (str == null) {
                    s8d s8dVar = this.h;
                    str = s8dVar != null ? uv2.m(0, s8dVar.first_name, s8dVar.last_name) : "";
                }
                if (this.h != null && gg7.w1(i).v2(j)) {
                    by9 by9Var = new by9(2);
                    by9Var.b(ave.u0(ave.d9, wueVar));
                    fn2 fn2Var = new fn2(2, by9Var);
                    fn2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                s47Var.setText(str);
                wf0Var.g(this.h, ciaVar);
                wf0Var.setRoundRadius(pm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                unVar2.f(true, 0.0f);
                this.L = gg7.w1(i).Q1(j);
                unVar.getClass();
                unVar.f(true, 0.0f);
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                if (str != null) {
                    s47Var.setText(str);
                } else if (O0 == null) {
                    s47Var.setText("");
                } else if (O0.monoforum) {
                    s47Var.setText(xq4.i(i, O0, false));
                } else {
                    s47Var.setText(O0.title);
                }
                if (gd2.p0(O0)) {
                    xq4.n(i, O0, ciaVar, wf0Var);
                } else {
                    ciaVar.o(O0);
                    wf0Var.g(O0, ciaVar);
                }
                wf0Var.setRoundRadius((O0 == null || !(O0.forum || O0.monoforum)) ? pm.M(28.0f) : pm.M(16.0f));
            }
        }
        this.w = j;
        this.d.a(z, false);
    }

    public final void d(fyb fybVar, boolean z, boolean z2) {
        boolean z3 = this.x;
        boolean z4 = fybVar != null;
        if (z3 == z4 && z2) {
            return;
        }
        kpa kpaVar = this.c;
        ata ataVar = (ata) kpaVar.getTag(R.id.spring_tag);
        if (ataVar != null) {
            ataVar.d();
        }
        if (z4) {
            if (z) {
                kpaVar.l(gg7.w1(this.y).E1(nth.n(fybVar.from_id), false), false);
            } else {
                kpaVar.l(xq4.j(fybVar, kpaVar.getTextPaint(), null), false);
            }
            kpaVar.requestLayout();
        }
        if (z2) {
            ata ataVar2 = new ata(new dn4(z4 ? 0.0f : 1000.0f));
            bta btaVar = new bta(z4 ? 1000.0f : 0.0f);
            btaVar.b(1500.0f);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            ataVar2.b(new e30(this, (byte) 16));
            ataVar2.a(new nx0(this, (byte) 13));
            kpaVar.setTag(R.id.spring_tag, ataVar2);
            ataVar2.h();
        } else {
            s47 s47Var = this.b;
            if (z4) {
                kpaVar.setAlpha(1.0f);
                s47Var.setAlpha(0.0f);
                kpaVar.setTranslationX(0.0f);
                s47Var.setTranslationX(pm.M(10.0f));
            } else {
                kpaVar.setAlpha(0.0f);
                s47Var.setAlpha(1.0f);
                kpaVar.setTranslationX(-pm.M(10.0f));
                s47Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.o3) {
            s8d s8dVar = this.h;
            int i3 = this.y;
            nrc R2 = s8dVar != null ? gg7.w1(i3).R2(this.h.id) : null;
            long Q1 = this.w < 0 ? gg7.w1(i3).Q1(this.w) : nth.j(R2);
            boolean z = R2 instanceof qrc;
            if (this.J == z && this.L == Q1) {
                return;
            }
            this.J = z;
            this.L = Q1;
            bwe.X(this.b, z ? ave.w6 : ave.d5, this.H);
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
        s8d s8dVar;
        wue wueVar;
        float f;
        float f2;
        float f3;
        boolean z;
        jq8 jq8Var;
        float f4;
        ore oreVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        wf0 wf0Var = this.a;
        if (view == wf0Var && this.n != 2 && (s8dVar = this.h) != null && !gg7.O2(s8dVar)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.K.e(this.L > 0);
            wue wueVar2 = this.H;
            if (e > 0.0f) {
                float measuredWidth = (wf0Var.getMeasuredWidth() / 2.0f) + wf0Var.getLeft() + pm.M(18.0f);
                float measuredHeight = ((wf0Var.getMeasuredHeight() / 2.0f) + wf0Var.getTop()) - pm.M(20.83f);
                ore oreVar2 = this.Q;
                if (oreVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = oreVar2.c + pm.M(10.0f);
                        float M2 = pm.M(14.33f);
                        RectF rectF = pm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-pm.M(1.33f), pm.M(-1.33f));
                        int u0 = ave.u0(ave.b5, wueVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(pm.M(1.33f), pm.M(1.33f));
                        paint.setColor(ave.u0(ave.v5, wueVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        oreVar = this.Q;
                        if (oreVar == null) {
                            wueVar = wueVar2;
                            oreVar.c(pm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            wueVar = wueVar2;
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
                oreVar2 = new ore(n2b.d1(sb.toString(), 0.65f, null), 9.33f, pm.o());
                this.Q = oreVar2;
                float M3 = oreVar2.c + pm.M(10.0f);
                float M22 = pm.M(14.33f);
                RectF rectF2 = pm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-pm.M(1.33f), pm.M(-1.33f));
                int u02 = ave.u0(ave.b5, wueVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(pm.M(1.33f), pm.M(1.33f));
                paint2.setColor(ave.u0(ave.v5, wueVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                oreVar = this.Q;
                if (oreVar == null) {
                }
            } else {
                wueVar = wueVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.I.e(this.J);
            if (e2 > f) {
                int bottom = wf0Var.getBottom() - pm.M(9.0f);
                int right = wf0Var.getRight() - pm.M(f2);
                canvas.save();
                ave.q0.setColor(ave.u0(ave.X5, wueVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, pm.M(12.0f) * e2, ave.q0);
                jq8 jq8Var2 = this.M;
                if (jq8Var2 == null) {
                    jq8Var = new jq8(ave.uk, ave.vk, -1, -1, this.H);
                    this.M = jq8Var;
                } else {
                    jq8Var = jq8Var2;
                }
                jq8Var.d(right - pm.M(10.0f), 0.0f, bottom - pm.M(10.0f), pm.M(10.0f) + right, 0.0f, pm.M(10.0f) + bottom);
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
                s8d s8dVar2 = this.h;
                if (!s8dVar2.self && !s8dVar2.bot) {
                    t9d t9dVar = s8dVar2.status;
                    int i = this.y;
                    if ((t9dVar != null && t9dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || gg7.w1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = wf0Var.getBottom() - pm.M(6.0f);
                            int right2 = wf0Var.getRight() - pm.M(10.0f);
                            ave.q0.setColor(ave.u0(ave.X5, wueVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, pm.M(7.0f) * this.r * f12 * f13, ave.q0);
                            ave.q0.setColor(ave.u0(ave.N8, wueVar));
                            canvas.drawCircle(f10, f11, loa.C(pm.M(f3), this.r, f12, f13), ave.q0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    wf0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                wf0Var.invalidate();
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
            int bottom22 = wf0Var.getBottom() - pm.M(6.0f);
            int right22 = wf0Var.getRight() - pm.M(10.0f);
            ave.q0.setColor(ave.u0(ave.X5, wueVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, pm.M(7.0f) * this.r * f122 * f132, ave.q0);
            ave.q0.setColor(ave.u0(ave.N8, wueVar));
            canvas.drawCircle(f102, f112, loa.C(pm.M(f3), this.r, f122, f132), ave.q0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public wf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.y).b(this, ws7.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.y).n(this, ws7.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wf0 wf0Var = this.a;
        int measuredWidth = (wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft();
        int measuredHeight = (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop();
        ave.l0.setColor(ave.u0(ave.v5, this.H));
        ave.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = pm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = pm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, wf0Var.getRoundRadius()[0], wf0Var.getRoundRadius()[0], ave.l0);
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
