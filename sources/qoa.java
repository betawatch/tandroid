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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class qoa extends FrameLayout implements ax7 {
    public final ule H;
    public final sn I;
    public boolean J;
    public final sn K;
    public long L;
    public gv8 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public mie Q;
    public final cg0 a;
    public final r87 b;
    public final bwa c;
    public final ki2 d;
    public final ooa e;
    public poa f;
    public k2d h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public qoa(int i, ule uleVar, Context context) {
        super(context);
        this.y = t9f.w0;
        i63 i63Var = i63.h;
        this.I = new sn(this, 0L, 350L, i63Var);
        this.K = new sn(this, 0L, 350L, i63Var);
        this.O = new Paint();
        this.H = uleVar;
        this.e = new ooa(this, uleVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(28.0f));
        if (i == 2) {
            addView(cg0Var, euh.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(cg0Var, euh.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        r87 r87Var = new r87(context, (byte) 7);
        this.b = r87Var;
        ex7.i(r87Var);
        ane.X(r87Var, this.J ? yle.w6 : yle.d5, uleVar);
        r87Var.setTextSize(1, 12.0f);
        r87Var.setMaxLines(2);
        r87Var.setGravity(49);
        r87Var.setLines(2);
        r87Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(r87Var, euh.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        ane.W(bwaVar, yle.d5, uleVar);
        bwaVar.setTextSize(12);
        bwaVar.setMaxLines(2);
        bwaVar.setGravity(49);
        bwaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(bwaVar, euh.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.d = ki2Var;
        ki2Var.b(yle.v5, yle.b5, yle.w5);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(4);
        ki2Var.setProgressDelegate(new w6a(this, (byte) 6));
        addView(ki2Var, euh.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = yle.c6;
        Drawable W = yle.W(yle.u0(i2, uleVar), nm.M(2.0f), nm.M(2.0f));
        wme M = ane.M(i2);
        setBackground(W);
        ane.j(this, W, null, M, uleVar);
    }

    public String a() {
        return fj6.M0(2131750368, null);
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
        ooa ooaVar = this.e;
        ooaVar.p = 1.0f;
        r87 r87Var = this.b;
        cg0 cg0Var = this.a;
        if (j == Long.MAX_VALUE) {
            r87Var.setText(a());
            poa poaVar = this.f;
            if (poaVar == null) {
                poa poaVar2 = new poa(getContext(), cg0Var, true, R.drawable.large_repost_story, this.H);
                this.f = poaVar2;
                poaVar = poaVar2;
            }
            cg0Var.m(null, null, poaVar, null);
        } else {
            boolean D = gj3.D(j);
            sn snVar = this.K;
            sn snVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = mk7.w1(i).b2(Long.valueOf(j));
                koc R2 = mk7.w1(i).R2(j);
                this.J = R2 instanceof noc;
                this.L = gj3.j(R2);
                int i2 = this.J ? yle.w6 : yle.d5;
                ule uleVar = this.H;
                ane.X(r87Var, i2, uleVar);
                snVar2.a(this.J);
                snVar.a(this.L > 0);
                invalidate();
                ooaVar.p(this.h);
                if (this.n != 2) {
                    if (faf.B(this.h)) {
                        r87Var.setText(fj6.M0(2131745795, null));
                        ooaVar.f(12);
                        cg0Var.m(null, null, ooaVar, this.h);
                    } else if (faf.D(this.h)) {
                        r87Var.setText(fj6.M0(2131745430, null));
                        ooaVar.f(1);
                        cg0Var.m(null, null, ooaVar, this.h);
                    }
                    cg0Var.setRoundRadius(nm.M(28.0f));
                }
                if (str == null) {
                    k2d k2dVar = this.h;
                    str = k2dVar != null ? jx2.m(0, k2dVar.first_name, k2dVar.last_name) : "";
                }
                if (this.h != null && mk7.w1(i).v2(j)) {
                    z3a z3aVar = new z3a(2);
                    z3aVar.b(yle.u0(yle.d9, uleVar));
                    to2 to2Var = new to2(2, z3aVar);
                    to2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                r87Var.setText(str);
                cg0Var.g(this.h, ooaVar);
                cg0Var.setRoundRadius(nm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                snVar2.f(true, 0.0f);
                this.L = mk7.w1(i).Q1(j);
                snVar.getClass();
                snVar.f(true, 0.0f);
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
                if (str != null) {
                    r87Var.setText(str);
                } else if (O0 == null) {
                    r87Var.setText("");
                } else if (O0.monoforum) {
                    r87Var.setText(lt4.i(i, O0, false));
                } else {
                    r87Var.setText(O0.title);
                }
                if (qe2.p0(O0)) {
                    lt4.n(i, O0, ooaVar, cg0Var);
                } else {
                    ooaVar.o(O0);
                    cg0Var.g(O0, ooaVar);
                }
                cg0Var.setRoundRadius((O0 == null || !(O0.forum || O0.monoforum)) ? nm.M(28.0f) : nm.M(16.0f));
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
        bwa bwaVar = this.c;
        sza szaVar = (sza) bwaVar.getTag(R.id.spring_tag);
        if (szaVar != null) {
            szaVar.d();
        }
        if (z4) {
            if (z) {
                bwaVar.l(mk7.w1(this.y).E1(gj3.n(tL_forumTopic.from_id), false), false);
            } else {
                bwaVar.l(lt4.j(tL_forumTopic, bwaVar.getTextPaint(), null), false);
            }
            bwaVar.requestLayout();
        }
        if (z2) {
            sza szaVar2 = new sza(new pp4(z4 ? 0.0f : 1000.0f));
            tza tzaVar = new tza(z4 ? 1000.0f : 0.0f);
            tzaVar.b(1500.0f);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            szaVar2.b(new j30(this, (byte) 16));
            szaVar2.a(new yx0(this, (byte) 13));
            bwaVar.setTag(R.id.spring_tag, szaVar2);
            szaVar2.h();
        } else {
            r87 r87Var = this.b;
            if (z4) {
                bwaVar.setAlpha(1.0f);
                r87Var.setAlpha(0.0f);
                bwaVar.setTranslationX(0.0f);
                r87Var.setTranslationX(nm.M(10.0f));
            } else {
                bwaVar.setAlpha(0.0f);
                r87Var.setAlpha(1.0f);
                bwaVar.setTranslationX(-nm.M(10.0f));
                r87Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.o3) {
            k2d k2dVar = this.h;
            int i3 = this.y;
            koc R2 = k2dVar != null ? mk7.w1(i3).R2(this.h.id) : null;
            long Q1 = this.w < 0 ? mk7.w1(i3).Q1(this.w) : gj3.j(R2);
            boolean z = R2 instanceof noc;
            if (this.J == z && this.L == Q1) {
                return;
            }
            this.J = z;
            this.L = Q1;
            ane.X(this.b, z ? yle.w6 : yle.d5, this.H);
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
        k2d k2dVar;
        ule uleVar;
        float f;
        float f2;
        float f3;
        boolean z;
        gv8 gv8Var;
        float f4;
        mie mieVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        cg0 cg0Var = this.a;
        if (view == cg0Var && this.n != 2 && (k2dVar = this.h) != null && !mk7.O2(k2dVar)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.K.e(this.L > 0);
            ule uleVar2 = this.H;
            if (e > 0.0f) {
                float measuredWidth = (cg0Var.getMeasuredWidth() / 2.0f) + cg0Var.getLeft() + nm.M(18.0f);
                float measuredHeight = ((cg0Var.getMeasuredHeight() / 2.0f) + cg0Var.getTop()) - nm.M(20.83f);
                mie mieVar2 = this.Q;
                if (mieVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = mieVar2.c + nm.M(10.0f);
                        float M2 = nm.M(14.33f);
                        RectF rectF = nm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-nm.M(1.33f), nm.M(-1.33f));
                        int u0 = yle.u0(yle.b5, uleVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(nm.M(1.33f), nm.M(1.33f));
                        paint.setColor(yle.u0(yle.v5, uleVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        mieVar = this.Q;
                        if (mieVar == null) {
                            uleVar = uleVar2;
                            mieVar.c(nm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            uleVar = uleVar2;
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
                sb.append(nm.p0((int) j6, 0));
                f2 = 9.33f;
                mieVar2 = new mie(l9b.c1(sb.toString(), 0.65f, null), 9.33f, nm.o());
                this.Q = mieVar2;
                float M3 = mieVar2.c + nm.M(10.0f);
                float M22 = nm.M(14.33f);
                RectF rectF2 = nm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-nm.M(1.33f), nm.M(-1.33f));
                int u02 = yle.u0(yle.b5, uleVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(nm.M(1.33f), nm.M(1.33f));
                paint2.setColor(yle.u0(yle.v5, uleVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                mieVar = this.Q;
                if (mieVar == null) {
                }
            } else {
                uleVar = uleVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.I.e(this.J);
            if (e2 > f) {
                int bottom = cg0Var.getBottom() - nm.M(9.0f);
                int right = cg0Var.getRight() - nm.M(f2);
                canvas.save();
                yle.q0.setColor(yle.u0(yle.X5, uleVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, nm.M(12.0f) * e2, yle.q0);
                gv8 gv8Var2 = this.M;
                if (gv8Var2 == null) {
                    gv8Var = new gv8(yle.uk, yle.vk, -1, -1, this.H);
                    this.M = gv8Var;
                } else {
                    gv8Var = gv8Var2;
                }
                gv8Var.d(right - nm.M(10.0f), 0.0f, bottom - nm.M(10.0f), nm.M(10.0f) + right, 0.0f, nm.M(10.0f) + bottom);
                canvas.drawCircle(f8, f9, nm.M(10.0f) * e2, this.M.f);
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
                k2d k2dVar2 = this.h;
                if (!k2dVar2.self && !k2dVar2.bot) {
                    h3d h3dVar = k2dVar2.status;
                    int i = this.y;
                    if ((h3dVar != null && h3dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || mk7.w1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = cg0Var.getBottom() - nm.M(6.0f);
                            int right2 = cg0Var.getRight() - nm.M(10.0f);
                            yle.q0.setColor(yle.u0(yle.X5, uleVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, nm.M(7.0f) * this.r * f12 * f13, yle.q0);
                            yle.q0.setColor(yle.u0(yle.N8, uleVar));
                            canvas.drawCircle(f10, f11, mob.C(nm.M(f3), this.r, f12, f13), yle.q0);
                            float f14 = this.r;
                            if (z) {
                                if (f14 > f) {
                                    float f15 = f14 - (j3 / 150.0f);
                                    this.r = f15;
                                    if (f15 < f) {
                                        this.r = f;
                                    }
                                    cg0Var.invalidate();
                                    invalidate();
                                }
                            } else if (f14 < 1.0f) {
                                float f16 = (j3 / 150.0f) + f14;
                                this.r = f16;
                                if (f16 > 1.0f) {
                                    this.r = 1.0f;
                                }
                                cg0Var.invalidate();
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
            int bottom22 = cg0Var.getBottom() - nm.M(6.0f);
            int right22 = cg0Var.getRight() - nm.M(10.0f);
            yle.q0.setColor(yle.u0(yle.X5, uleVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, nm.M(7.0f) * this.r * f122 * f132, yle.q0);
            yle.q0.setColor(yle.u0(yle.N8, uleVar));
            canvas.drawCircle(f102, f112, mob.C(nm.M(f3), this.r, f122, f132), yle.q0);
            float f142 = this.r;
            if (z) {
            }
        }
        return drawChild;
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public cg0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.y).b(this, ex7.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.y).n(this, ex7.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cg0 cg0Var = this.a;
        int measuredWidth = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
        int measuredHeight = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
        yle.l0.setColor(yle.u0(yle.v5, this.H));
        yle.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = nm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = nm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, cg0Var.getRoundRadius()[0], cg0Var.getRoundRadius()[0], yle.l0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(this.n == 2 ? 95.0f : 103.0f), TLObject.FLAG_30));
    }
}
