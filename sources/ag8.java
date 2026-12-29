// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ag8 extends hp5 {
    public final sn d;
    public final sn e;
    public final vf1 f;
    public final sn h;
    public final sn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ rg8 w;
    public final /* synthetic */ lmb x;
    public final /* synthetic */ tg8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag8(tg8 tg8Var, Context context, rg8 rg8Var, lmb lmbVar) {
        super(context);
        this.y = tg8Var;
        this.w = rg8Var;
        this.x = lmbVar;
        i63 i63Var = i63.f;
        this.d = new sn(150L, this, i63Var);
        this.e = new sn(150L, this, i63Var);
        this.f = new vf1(32, ex7.m1, 240);
        sn snVar = new sn(this);
        this.h = snVar;
        sn snVar2 = new sn(this);
        this.n = snVar2;
        snVar.g = 500L;
        snVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        pfb pfbVar;
        TL_stories.StoryItem storyItem2;
        int i;
        l2d c2;
        float hideInterfaceAlpha;
        float f;
        float i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        float f7;
        float f8;
        float f9;
        int i4;
        int i5;
        float f10;
        float f11;
        Paint paint;
        int i6;
        float f12;
        kmb kmbVar;
        kmb kmbVar2;
        tg8 tg8Var = this.y;
        float f13 = tg8Var.m1;
        yf8 yf8Var = tg8Var.N0;
        d50 d50Var = tg8Var.q2;
        sg8 sg8Var = tg8Var.s1;
        tm tmVar = tg8Var.I0;
        if (tmVar.D() || ((sg8Var.e && d50Var.a) || (sg8Var.f && d50Var.a))) {
            tg8 tg8Var2 = sg8Var.k;
            flc flcVar = tg8Var2.Y0;
            lmb lmbVar = tg8Var2.n0;
            if (flcVar == null && (flcVar = tg8Var2.w1.x(tg8Var2.f1)) == null && (c2 = mk7.w1(tg8Var2.g2).c2(tg8Var2.f1)) != null) {
                flcVar = c2.stories;
            }
            if (tg8Var2.o1 && (storyItem2 = sg8Var.a) != null && flcVar != null && ((!mgb.v(storyItem2) && ((i = sg8Var.a.id) > flcVar.max_read_id || i > tg8Var2.w1.f.get(tg8Var2.f1, 0))) || tg8Var2.g1)) {
                flc flcVar2 = lmbVar.T0;
                xfb xfbVar = tg8Var2.w1;
                if (flcVar2 == null) {
                    long j = tg8Var2.f1;
                    TL_stories.StoryItem storyItem3 = sg8Var.a;
                    flc x = xfbVar.x(j);
                    if (x == null) {
                        x = xfbVar.y(j);
                    }
                    if (xfbVar.X(x, storyItem3, false)) {
                        lmbVar.f1 = true;
                    }
                } else if (xfbVar.X(flcVar2, sg8Var.a, true)) {
                    lmbVar.f1 = true;
                }
            } else if (tg8Var2.o1 && (storyItem = sg8Var.a) != null && (pfbVar = lmbVar.R0) != null && pfbVar.r(storyItem.id)) {
                lmbVar.f1 = true;
            }
        }
        hideInterfaceAlpha = tg8Var.getHideInterfaceAlpha();
        if (sg8Var.e) {
            kmb kmbVar3 = (kmb) d50Var.c;
            if (kmbVar3 != null) {
                i2 = Utilities.i(kmbVar3.getPlaybackProgress(tg8Var.v2), 1.0f, 0.0f);
                if (d50Var.a && yf8Var != null) {
                    yf8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (tg8Var.v1 || !tg8Var.o1 || tg8Var.x1 || tg8Var.y1 || tg8Var.z1 || !tmVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(tg8Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = tg8Var.B0;
            if (j2 == 0 || tg8Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (tg8Var.A0 <= 0 && currentTimeMillis - j2 > 0 && yf8Var != null) {
                    yf8Var.e();
                }
                tg8Var.A0 = (currentTimeMillis - tg8Var.B0) + tg8Var.A0;
            }
            tg8Var.B0 = currentTimeMillis;
            i2 = Utilities.i(tg8Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (d50Var != null && (kmbVar2 = (kmb) d50Var.c) != null) {
            f2 = kmbVar2.currentSeek;
        }
        f2 = i2;
        if (!tg8Var.C0 && i2 == 1.0f && ((!sg8Var.e || !tg8Var.N2) && !tg8Var.p2)) {
            tg8Var.C0 = true;
            post(new kv7(this, (byte) 28));
        }
        lmb lmbVar2 = this.x;
        pfb pfbVar2 = lmbVar2.R0;
        if (pfbVar2 == null || pfbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            cmi cmiVar = tg8Var.U0;
            if (cmiVar == null) {
                cmiVar = new cmi((byte) 5);
                tg8Var.U0 = cmiVar;
            }
            cmi cmiVar2 = cmiVar;
            f4 = 4.0f;
            float f14 = (1.0f - tg8Var.H3) * f * f13;
            int i7 = tg8Var.p1;
            f3 = 1.0f;
            int g = lmbVar2.R0.g();
            f5 = 2.0f;
            qg8 qg8Var = tg8Var.S0;
            f6 = 8.0f;
            uo uoVar = (uo) cmiVar2.d;
            int i8 = (g << 12) + i7;
            if (cmiVar2.a != i8) {
                cmiVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) cmiVar2.b).append((CharSequence) "/").append((CharSequence) cmiVar2.c).append((CharSequence) String.valueOf(g));
                uoVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = qg8Var.getY();
            eh0 eh0Var = qg8Var.b;
            float top = ((uoVar.e / 2.0f) + (y + eh0Var.getTop())) - 1.0f;
            eh0Var.setRightPadding((int) uoVar.c());
            canvas.translate((eh0Var.getRightDrawableWidth() + (eh0Var.getTextWidth() + (eh0Var.getLeft() + (qg8Var.getLeft() + nm.M(4.0f))))) - Utilities.j(((eh0Var.getRightDrawableWidth() + eh0Var.getTextWidth()) + r0) - eh0Var.getWidth(), r0, 0), top);
            float M = nm.M(8.0f);
            float M2 = nm.M(2.0f);
            nm.P.set(-M, -M2, uoVar.c() + M, uoVar.e + M2);
            uoVar.C = (int) (f14 * 160.0f);
            uoVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, nm.M(f6) - (nm.M(f6) * tg8Var.H3));
        boolean z = sg8Var.e && (kmbVar = (kmb) d50Var.c) != null && kmbVar.isBuffering();
        boolean z2 = tg8Var.p2;
        boolean z3 = z2 && sg8Var != null && sg8Var.e && lmbVar2.o0;
        float e = tg8Var.t2.e(!z2 || z3);
        hib hibVar = tg8Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = tg8Var.q1;
        int i10 = tg8Var.r1;
        float f15 = (f3 - tg8Var.H3) * f13;
        TextPaint textPaint = hibVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (hibVar.i != i9) {
                hibVar.g = 0.0f;
                hibVar.h = true;
            }
            hibVar.i = i9;
            rg8 rg8Var = hibVar.a;
            Paint paint2 = rg8Var.a;
            Paint paint3 = rg8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? nm.M(f3) : nm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - nm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, nm.M(f3));
            float e2 = hibVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = nm.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(nm.M(3.0f), 0.0f, nm.M(f3), yle.q1(e2, 805306368));
                canvas.translate(((measuredWidth - hibVar.f) / f5) - hibVar.e, nm.Y1(e2, nm.M(f4), nm.M(16.0f)));
                hibVar.d.draw(canvas);
                canvas.restore();
                i2 = V1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + nm.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float V12 = nm.V1(min, nm.O(f5), e2);
                        if (i11 > i9 || i11 != i9) {
                            f7 = e;
                            f8 = min;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            f10 = f16;
                            f11 = f3;
                        } else {
                            f8 = min;
                            RectF rectF = nm.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, nm.V1(nm.O(f5), nm.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                            if (z5) {
                                boolean z6 = hibVar.h;
                                float f17 = hibVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    hibVar.g = f12;
                                    if (f12 > 0.5f) {
                                        hibVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    hibVar.g = f12;
                                    if (f12 < -0.5f) {
                                        hibVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) mob.C(f15, 51.0f, e, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * e)) + i6);
                            if (e2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = e;
                                rectF.left = Utilities.i(nm.V1(rectF.left, nm.M(5.0f) + (i12 * i4), e2), i4 - nm.M(5.0f), nm.M(5.0f));
                                rectF.right = Utilities.i(nm.V1(rectF.right, ((i12 + 1) * i4) - nm.M(5.0f), e2), i4 - nm.M(5.0f), nm.M(5.0f));
                            } else {
                                f7 = e;
                            }
                            canvas.drawRoundRect(rectF, V12, V12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = nm.P;
                        rectF2.set(M5, 0.0f, f10, nm.V1(nm.O(f5), nm.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                        if (e2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(nm.V1(rectF2.left, nm.M(5.0f) + (i13 * i4), e2), i4 - nm.M(5.0f), nm.M(5.0f));
                            rectF2.right = Utilities.i(nm.V1(rectF2.right, ((i13 + 1) * i4) - nm.M(5.0f), e2), i4 - nm.M(5.0f), nm.M(5.0f));
                        }
                        rectF2.right = nm.V1(rectF2.left, rectF2.right, f11);
                        if (i11 <= i9) {
                            paint3.setAlpha((int) (f15 * 255.0f * f7));
                            paint = paint3;
                        } else {
                            paint2.setAlpha((int) (85.0f * f15 * f7));
                            paint = paint2;
                        }
                        canvas.drawRoundRect(rectF2, V12, V12, paint);
                        i11++;
                        min = f8;
                        i2 = f9;
                        measuredWidth = i4;
                        i10 = i5;
                        e = f7;
                    }
                }
                f7 = e;
                f8 = min;
                f9 = i2;
                i4 = measuredWidth;
                i5 = i10;
                i11++;
                min = f8;
                i2 = f9;
                measuredWidth = i4;
                i10 = i5;
                e = f7;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x01ce, code lost:
    
        if (((kmb) r2.c).paused != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a1, code lost:
    
        if (r4.p() != false) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01dc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fd  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ?? r15;
        rg8 rg8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        sz3 sz3Var;
        dda ddaVar;
        boolean z2;
        float f6;
        boolean z3;
        sn snVar;
        boolean D;
        e75 e75Var;
        kmb kmbVar;
        wib wibVar;
        Canvas canvas2 = canvas;
        tg8 tg8Var = this.y;
        ag8 ag8Var = tg8Var.G0;
        yf8 yf8Var = tg8Var.N0;
        sg8 sg8Var = tg8Var.s1;
        tm tmVar = tg8Var.I0;
        d50 d50Var = tg8Var.q2;
        eg8 eg8Var = tg8Var.o0;
        if (!tg8Var.o1) {
            tg8Var.S0.a.getImageReceiver().t0(true, true);
        }
        boolean z4 = tg8Var.G2;
        rg8 rg8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(so2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((ry) d50Var.e) != null || (yf8Var != null && (((wibVar = yf8Var.b) != null && (wibVar.x || wibVar.s)) || yf8Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            go8 go8Var = tg8Var.B2;
            if (go8Var.n) {
                canvas2.save();
                float f7 = go8Var.O;
                float f8 = go8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, go8Var.o + go8Var.s, go8Var.p + go8Var.t);
                float f10 = go8Var.o;
                float f11 = go8Var.J;
                float f12 = go8Var.A;
                canvas2.translate((f11 * f12) + f10, (go8Var.K * f12) + go8Var.p);
            }
            if (((ry) d50Var.e) != null) {
                if (d50Var.a || ((wg6) d50Var.b) != null) {
                    if (!tmVar.A()) {
                        rg8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        rg8Var2.f.draw(canvas2);
                    }
                    tmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    tmVar.g(canvas2);
                    if (tg8Var.o1) {
                        lmb lmbVar = this.x;
                        boolean z5 = lmbVar.a;
                        if (z5 && (kmbVar = (kmb) d50Var.c) != null && kmbVar.paused && kmbVar.playerStubBitmap != null && kmbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((kmb) d50Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((kmb) d50Var.c).playerStubBitmap.getHeight());
                            kmb kmbVar2 = (kmb) d50Var.c;
                            canvas2.drawBitmap(kmbVar2.playerStubBitmap, 0.0f, 0.0f, kmbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (e75Var = tg8Var.k3) != null && canvas2 == e75Var.s;
                            if (!z5 || (tg8Var.F0 && !lmbVar.K0 && !z6)) {
                                ((ry) d50Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = tg8Var.C2;
                    sn snVar2 = this.h;
                    snVar = this.n;
                    if (z3) {
                        snVar2.f(true, f6);
                        snVar.f(true, f6);
                    }
                    if (sg8Var.f) {
                        wg6 wg6Var = (wg6) d50Var.b;
                        if (wg6Var != null) {
                            if (!d50Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (sg8Var.e) {
                        if (((ry) d50Var.e) != null) {
                            kmb kmbVar3 = (kmb) d50Var.c;
                            if (kmbVar3 != null) {
                                if (d50Var.a) {
                                    if (kmbVar3.progress == 0.0f) {
                                        if (kmbVar3 != null) {
                                            if (kmbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    D = true;
                                }
                            }
                        }
                        D = false;
                    } else {
                        D = tmVar.D();
                    }
                    snVar2.f(false, (tg8Var.o1 || D || sg8Var.b != null) ? 0.0f : 1.0f);
                    snVar.f(false, snVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (snVar.c > 0.0f) {
                        RectF rectF = nm.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (snVar.c * 255.0f);
                        vf1 vf1Var = this.f;
                        vf1Var.a.setAlpha(i);
                        vf1Var.c.setAlpha(i);
                        vf1Var.f = getMeasuredWidth() << 1;
                        vf1Var.n = 1.3f;
                        vf1Var.a(nm.M(10.0f), canvas2, rectF, this);
                    }
                    tg8Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (sg8Var.d) {
                canvas2.drawColor(so2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = tg8Var.C2;
                sn snVar22 = this.h;
                snVar = this.n;
                if (z3) {
                }
                if (sg8Var.f) {
                }
                snVar22.f(false, (tg8Var.o1 || D || sg8Var.b != null) ? 0.0f : 1.0f);
                snVar.f(false, snVar22.c == 1.0f ? 1.0f : 0.0f);
                if (snVar.c > 0.0f) {
                }
                tg8Var.C2 = false;
            } else {
                if (!tmVar.A()) {
                    rg8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    rg8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                tmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                tmVar.g(canvas2);
                canvas2.restore();
                z3 = tg8Var.C2;
                sn snVar222 = this.h;
                snVar = this.n;
                if (z3) {
                }
                if (sg8Var.f) {
                }
                snVar222.f(false, (tg8Var.o1 || D || sg8Var.b != null) ? 0.0f : 1.0f);
                snVar.f(false, snVar222.c == 1.0f ? 1.0f : 0.0f);
                if (snVar.c > 0.0f) {
                }
                tg8Var.C2 = false;
            }
        }
        if (eg8Var.getAlpha() > 0.0f) {
            if (eg8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                rg8Var = rg8Var2;
            } else {
                rg8Var = rg8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, eg8Var.getMeasuredWidth(), eg8Var.getMeasuredHeight(), (int) (eg8Var.getAlpha() * 255.0f), 31);
            }
            yf8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            rg8Var = rg8Var2;
        }
        if (!tg8Var.D0 && tmVar.D()) {
            tg8Var.D0 = true;
            tg8Var.invalidate();
        }
        hideInterfaceAlpha = tg8Var.getHideInterfaceAlpha();
        Drawable drawable = rg8Var.d;
        Paint paint = rg8Var.c;
        Drawable drawable2 = rg8Var.e;
        drawable.setAlpha(ex7.d4);
        rg8Var.d.draw(canvas2);
        if (tg8Var.g1 || !tg8Var.b2 || eg8Var.getVisibility() == 0) {
            if (eg8Var.getVisibility() == 0) {
                int M = nm.M(72.0f);
                int top = eg8Var.getTop() + ((int) (eg8Var.getTextTop() - nm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / nm.M(60.0f) > 0.0f && eg8Var.z0 && eg8Var.u0.getBottom() - eg8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (eg8Var.getTop() + ((int) (eg8Var.getMaxTop() - nm.M(24.0f))))) / nm.M(60.0f) > 0.0f) {
                        tg8Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (tg8Var.L2) {
                    tg8Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (eg8Var.getTop() + ((int) (eg8Var.getMaxTop() - nm.M(24.0f))))) / nm.M(60.0f) > 0.0f) {
                        tg8Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (eg8Var.getProgressToBlackout() == 0.0f) {
                        tg8Var.K2 = r15;
                    }
                }
                float f13 = this.e.f(r15, tg8Var.K2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(so2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !sg8Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(so2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || eg8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (eg8Var.w0) {
                        eg8Var.w0 = r15;
                        eg8Var.invalidate();
                    }
                    if (eg8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (eg8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(eg8Var.getX(), eg8Var.getY() - eg8Var.getScrollY());
                    eg8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (eg8Var.w0 != z7) {
                    eg8Var.w0 = z7;
                    eg8Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = tg8Var.Q0;
                if (f4 != 0.0f || (ddaVar = tg8Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = tg8Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    eda edaVar = ddaVar.f;
                    ImageReceiver imageReceiver = ddaVar.a;
                    imageReceiver.g0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (ddaVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        ddaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = edaVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (nm.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (nm.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (edaVar.N / 2.0f), (imageReceiver.w() - (nm.M(8.0f) * f15)) - ddaVar.c.getHeight());
                        ddaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!tg8Var.k2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (tg8Var.o1) {
                    boolean z8 = (eg8Var.getVisibility() == 0 && (tg8Var.K2 || eg8Var.z0)) ? z : r15;
                    tg8Var.N2 = (eg8Var.getVisibility() != 0 || eg8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    lmb lmbVar2 = ((cmb) tg8Var.u1).d;
                    lmbVar2.O0 = z8;
                    lmbVar2.U();
                    ((cmb) tg8Var.u1).d.p1 = tg8Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                sz3Var = tg8Var.O0;
                if (sz3Var == null) {
                    sz3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!sg8Var.f) {
                int M2 = nm.M(tg8Var.b2 ? 56.0f : 110.0f);
                if ((tg8Var.g1 || !tg8Var.b2) && eg8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, ag8Var.getMeasuredHeight() - M2, getMeasuredWidth(), ag8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = tg8Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!tg8Var.k2) {
        }
        this.d.f(r15, f5);
        if (tg8Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        sz3Var = tg8Var.O0;
        if (sz3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wg6 wg6Var;
        tg8 tg8Var = this.y;
        d50 d50Var = tg8Var.q2;
        if (!tg8Var.o1 || tg8Var.G2 || ((ry) d50Var.e) == null || (wg6Var = (wg6) d50Var.b) == null || !wg6Var.p() || !((ry) d50Var.e).dispatchTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y.N0) {
            return true;
        }
        if (!this.r) {
            return super.drawChild(canvas, view, j);
        }
        o41 o41Var = o41.x;
        if (o41Var == null || view != o41Var.e) {
            return super.drawChild(canvas, view, j);
        }
        if (this.s) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y.O0.i();
        setTag(R.id.bulletin_delegate_tag, new tz(this, (byte) 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tg8 tg8Var = this.y;
        tg8Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        pg8 pg8Var = tg8Var.u1;
        if (pg8Var != null) {
            lmb lmbVar = ((cmb) pg8Var).d;
            lmbVar.b1 = false;
            lmbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = nm.M(42.0f);
        layoutParams.topMargin = nm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
