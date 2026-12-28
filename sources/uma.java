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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class uma extends FrameLayout implements uv7 {
    public final wie H;
    public final sn I;
    public boolean J;
    public final sn K;
    public long L;
    public ot8 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public qfe Q;
    public final cg0 a;
    public final l77 b;
    public final hua c;
    public final ji2 d;
    public final sma e;
    public tma f;
    public qzc h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public uma(int i, wie wieVar, Context context) {
        super(context);
        this.y = b6f.w0;
        h63 h63Var = h63.h;
        this.I = new sn(this, 0L, 350L, h63Var);
        this.K = new sn(this, 0L, 350L, h63Var);
        this.O = new Paint();
        this.H = wieVar;
        this.e = new sma(this, wieVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(28.0f));
        byte b = 2;
        if (i == 2) {
            addView(cg0Var, nqh.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(cg0Var, nqh.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        l77 l77Var = new l77(context, (byte) 7);
        this.b = l77Var;
        yv7.i(l77Var);
        cke.X(l77Var, this.J ? aje.w6 : aje.d5, wieVar);
        l77Var.setTextSize(1, 12.0f);
        l77Var.setMaxLines(2);
        l77Var.setGravity(49);
        l77Var.setLines(2);
        l77Var.setEllipsize(TextUtils.TruncateAt.END);
        addView(l77Var, nqh.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        hua huaVar = new hua(context);
        this.c = huaVar;
        cke.W(huaVar, aje.d5, wieVar);
        huaVar.setTextSize(12);
        huaVar.setMaxLines(2);
        huaVar.setGravity(49);
        huaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        addView(huaVar, nqh.d(-1, -2.0f, 51, 6.0f, i == 2 ? 58.0f : 66.0f, 6.0f, 0.0f));
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.d = ji2Var;
        ji2Var.b(aje.v5, aje.b5, aje.w5);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(4);
        ji2Var.setProgressDelegate(new saa(this, b));
        addView(ji2Var, nqh.d(24, 24.0f, 49, 19.0f, i == 2 ? -40.0f : 42.0f, 0.0f, 0.0f));
        int i2 = aje.c6;
        Drawable W = aje.W(aje.u0(i2, wieVar), nm.M(2.0f), nm.M(2.0f));
        yje M = cke.M(i2);
        setBackground(W);
        cke.j(this, W, null, M, wieVar);
    }

    public String a() {
        return ki6.M0(2131750368, null);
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
        sma smaVar = this.e;
        smaVar.p = 1.0f;
        l77 l77Var = this.b;
        cg0 cg0Var = this.a;
        if (j == Long.MAX_VALUE) {
            l77Var.setText(a());
            tma tmaVar = this.f;
            if (tmaVar == null) {
                tma tmaVar2 = new tma(getContext(), cg0Var, true, R.drawable.large_repost_story, this.H);
                this.f = tmaVar2;
                tmaVar = tmaVar2;
            }
            cg0Var.m(null, null, tmaVar, null);
        } else {
            boolean D = fj3.D(j);
            sn snVar = this.K;
            sn snVar2 = this.I;
            int i = this.y;
            if (D) {
                this.h = gj7.w1(i).b2(Long.valueOf(j));
                slc T2 = gj7.w1(i).T2(j);
                this.J = T2 instanceof vlc;
                this.L = fj3.j(T2);
                int i2 = this.J ? aje.w6 : aje.d5;
                wie wieVar = this.H;
                cke.X(l77Var, i2, wieVar);
                snVar2.a(this.J);
                snVar.a(this.L > 0);
                invalidate();
                smaVar.p(this.h);
                if (this.n != 2) {
                    if (n6f.B(this.h)) {
                        l77Var.setText(ki6.M0(2131745828, null));
                        smaVar.f(12);
                        cg0Var.m(null, null, smaVar, this.h);
                    } else if (n6f.D(this.h)) {
                        l77Var.setText(ki6.M0(2131745463, null));
                        smaVar.f(1);
                        cg0Var.m(null, null, smaVar, this.h);
                    }
                    cg0Var.setRoundRadius(nm.M(28.0f));
                }
                if (str == null) {
                    qzc qzcVar = this.h;
                    str = qzcVar != null ? hx2.m(0, qzcVar.first_name, qzcVar.last_name) : "";
                }
                if (this.h != null && gj7.w1(i).v2(j)) {
                    e2a e2aVar = new e2a(2);
                    e2aVar.b(aje.u0(aje.d9, wieVar));
                    so2 so2Var = new so2(2, e2aVar);
                    so2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.append((CharSequence) "  ");
                    spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    str = spannableStringBuilder;
                }
                l77Var.setText(str);
                cg0Var.g(this.h, smaVar);
                cg0Var.setRoundRadius(nm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                snVar2.f(true, 0.0f);
                this.L = gj7.w1(i).Q1(j);
                snVar.getClass();
                snVar.f(true, 0.0f);
                tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                if (str != null) {
                    l77Var.setText(str);
                } else if (O0 == null) {
                    l77Var.setText("");
                } else if (O0.monoforum) {
                    l77Var.setText(kt4.i(i, O0, false));
                } else {
                    l77Var.setText(O0.title);
                }
                if (pe2.p0(O0)) {
                    kt4.n(i, O0, smaVar, cg0Var);
                } else {
                    smaVar.o(O0);
                    cg0Var.g(O0, smaVar);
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
        hua huaVar = this.c;
        xxa xxaVar = (xxa) huaVar.getTag(R.id.spring_tag);
        if (xxaVar != null) {
            xxaVar.d();
        }
        if (z4) {
            if (z) {
                huaVar.l(gj7.w1(this.y).E1(fj3.n(tL_forumTopic.from_id), false), false);
            } else {
                huaVar.l(kt4.j(tL_forumTopic, huaVar.getTextPaint(), null), false);
            }
            huaVar.requestLayout();
        }
        if (z2) {
            xxa xxaVar2 = new xxa(new op4(z4 ? 0.0f : 1000.0f));
            yxa yxaVar = new yxa(z4 ? 1000.0f : 0.0f);
            yxaVar.b(1500.0f);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            xxaVar2.b(new j30(this, (byte) 16));
            xxaVar2.a(new yx0(this, (byte) 13));
            huaVar.setTag(R.id.spring_tag, xxaVar2);
            xxaVar2.h();
        } else {
            l77 l77Var = this.b;
            if (z4) {
                huaVar.setAlpha(1.0f);
                l77Var.setAlpha(0.0f);
                huaVar.setTranslationX(0.0f);
                l77Var.setTranslationX(nm.M(10.0f));
            } else {
                huaVar.setAlpha(0.0f);
                l77Var.setAlpha(1.0f);
                huaVar.setTranslationX(-nm.M(10.0f));
                l77Var.setTranslationX(0.0f);
            }
        }
        this.x = z4;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.o3) {
            qzc qzcVar = this.h;
            int i3 = this.y;
            slc T2 = qzcVar != null ? gj7.w1(i3).T2(this.h.id) : null;
            long Q1 = this.w < 0 ? gj7.w1(i3).Q1(this.w) : fj3.j(T2);
            boolean z = T2 instanceof vlc;
            if (this.J == z && this.L == Q1) {
                return;
            }
            this.J = z;
            this.L = Q1;
            cke.X(this.b, z ? aje.w6 : aje.d5, this.H);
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
        qzc qzcVar;
        wie wieVar;
        float f;
        float f2;
        float f3;
        boolean z;
        ot8 ot8Var;
        float f4;
        qfe qfeVar;
        boolean drawChild = super.drawChild(canvas, view, j);
        cg0 cg0Var = this.a;
        if (view == cg0Var && this.n != 2 && (qzcVar = this.h) != null && !gj7.O2(qzcVar)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.s;
            long j3 = j2 <= 17 ? j2 : 17L;
            this.s = elapsedRealtime;
            float e = this.K.e(this.L > 0);
            wie wieVar2 = this.H;
            if (e > 0.0f) {
                float measuredWidth = (cg0Var.getMeasuredWidth() / 2.0f) + cg0Var.getLeft() + nm.M(18.0f);
                float measuredHeight = ((cg0Var.getMeasuredHeight() / 2.0f) + cg0Var.getTop()) - nm.M(20.83f);
                qfe qfeVar2 = this.Q;
                if (qfeVar2 != null) {
                    f = 0.0f;
                    f3 = 5.0f;
                    long j4 = this.P;
                    f4 = measuredWidth;
                    long j5 = this.L;
                    if (j4 == j5 || j5 <= 0) {
                        f2 = 9.33f;
                        float M = qfeVar2.c + nm.M(10.0f);
                        float M2 = nm.M(14.33f);
                        RectF rectF = nm.P;
                        float f5 = M / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = M2 / 2.0f;
                        rectF.set(f6, measuredHeight - f7, f4 + f5, f7 + measuredHeight);
                        rectF.inset(-nm.M(1.33f), nm.M(-1.33f));
                        int u0 = aje.u0(aje.b5, wieVar2);
                        Paint paint = this.O;
                        paint.setColor(u0);
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        rectF.inset(nm.M(1.33f), nm.M(1.33f));
                        paint.setColor(aje.u0(aje.v5, wieVar2));
                        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                        qfeVar = this.Q;
                        if (qfeVar == null) {
                            wieVar = wieVar2;
                            qfeVar.c(nm.M(f3) + f6, measuredHeight, 1.0f, -1, canvas);
                        } else {
                            wieVar = wieVar2;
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
                qfeVar2 = new qfe(s7b.c1(sb.toString(), 0.65f, null), 9.33f, nm.o());
                this.Q = qfeVar2;
                float M3 = qfeVar2.c + nm.M(10.0f);
                float M22 = nm.M(14.33f);
                RectF rectF2 = nm.P;
                float f52 = M3 / 2.0f;
                float f62 = f4 - f52;
                float f72 = M22 / 2.0f;
                rectF2.set(f62, measuredHeight - f72, f4 + f52, f72 + measuredHeight);
                rectF2.inset(-nm.M(1.33f), nm.M(-1.33f));
                int u02 = aje.u0(aje.b5, wieVar2);
                Paint paint2 = this.O;
                paint2.setColor(u02);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                rectF2.inset(nm.M(1.33f), nm.M(1.33f));
                paint2.setColor(aje.u0(aje.v5, wieVar2));
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                qfeVar = this.Q;
                if (qfeVar == null) {
                }
            } else {
                wieVar = wieVar2;
                f = 0.0f;
                f2 = 9.33f;
                f3 = 5.0f;
            }
            float e2 = this.I.e(this.J);
            if (e2 > f) {
                int bottom = cg0Var.getBottom() - nm.M(9.0f);
                int right = cg0Var.getRight() - nm.M(f2);
                canvas.save();
                aje.q0.setColor(aje.u0(aje.X5, wieVar));
                float f8 = right;
                float f9 = bottom;
                canvas.drawCircle(f8, f9, nm.M(12.0f) * e2, aje.q0);
                ot8 ot8Var2 = this.M;
                if (ot8Var2 == null) {
                    ot8Var = new ot8(aje.uk, aje.vk, -1, -1, this.H);
                    this.M = ot8Var;
                } else {
                    ot8Var = ot8Var2;
                }
                ot8Var.d(right - nm.M(10.0f), 0.0f, bottom - nm.M(10.0f), nm.M(10.0f) + right, 0.0f, nm.M(10.0f) + bottom);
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
                qzc qzcVar2 = this.h;
                if (!qzcVar2.self && !qzcVar2.bot) {
                    n0d n0dVar = qzcVar2.status;
                    int i = this.y;
                    if ((n0dVar != null && n0dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || gj7.w1(i).f0.containsKey(Long.valueOf(this.h.id))) {
                        z = true;
                        if (!z || this.r != f) {
                            int bottom2 = cg0Var.getBottom() - nm.M(6.0f);
                            int right2 = cg0Var.getRight() - nm.M(10.0f);
                            aje.q0.setColor(aje.u0(aje.X5, wieVar));
                            float f10 = right2;
                            float f11 = bottom2;
                            float f12 = 1.0f - e2;
                            float f13 = 1.0f - e;
                            canvas.drawCircle(f10, f11, nm.M(7.0f) * this.r * f12 * f13, aje.q0);
                            aje.q0.setColor(aje.u0(aje.N8, wieVar));
                            canvas.drawCircle(f10, f11, emb.C(nm.M(f3), this.r, f12, f13), aje.q0);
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
            aje.q0.setColor(aje.u0(aje.X5, wieVar));
            float f102 = right22;
            float f112 = bottom22;
            float f122 = 1.0f - e2;
            float f132 = 1.0f - e;
            canvas.drawCircle(f102, f112, nm.M(7.0f) * this.r * f122 * f132, aje.q0);
            aje.q0.setColor(aje.u0(aje.N8, wieVar));
            canvas.drawCircle(f102, f112, emb.C(nm.M(f3), this.r, f122, f132), aje.q0);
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
        yv7.f(this.y).b(this, yv7.o3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.y).n(this, yv7.o3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cg0 cg0Var = this.a;
        int measuredWidth = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
        int measuredHeight = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
        aje.l0.setColor(aje.u0(aje.v5, this.H));
        aje.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        int M = nm.M(this.n == 2 ? 24.0f : 28.0f);
        RectF rectF = nm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, cg0Var.getRoundRadius()[0], cg0Var.getRoundRadius()[0], aje.l0);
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
