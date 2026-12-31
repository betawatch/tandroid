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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class eb8 extends dm5 {
    public final un d;
    public final un e;
    public final gf1 f;
    public final un h;
    public final un n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ vb8 w;
    public final /* synthetic */ efb x;
    public final /* synthetic */ xb8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb8(xb8 xb8Var, Context context, vb8 vb8Var, efb efbVar) {
        super(context);
        this.y = xb8Var;
        this.w = vb8Var;
        this.x = efbVar;
        t43 t43Var = t43.f;
        this.d = new un(150L, this, t43Var);
        this.e = new un(150L, this, t43Var);
        this.f = new gf1(32, ws7.m1, 240);
        un unVar = new un(this);
        this.h = unVar;
        un unVar2 = new un(this);
        this.n = unVar2;
        unVar.g = 500L;
        unVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        e0d e0dVar;
        l8b l8bVar;
        e0d e0dVar2;
        int i;
        t8d c2;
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
        dfb dfbVar;
        dfb dfbVar2;
        xb8 xb8Var = this.y;
        float f13 = xb8Var.m1;
        cb8 cb8Var = xb8Var.N0;
        y40 y40Var = xb8Var.q2;
        wb8 wb8Var = xb8Var.s1;
        vm vmVar = xb8Var.I0;
        if (vmVar.D() || ((wb8Var.e && y40Var.a) || (wb8Var.f && y40Var.a))) {
            xb8 xb8Var2 = wb8Var.k;
            qnc qncVar = xb8Var2.Y0;
            efb efbVar = xb8Var2.n0;
            if (qncVar == null && (qncVar = xb8Var2.w1.x(xb8Var2.f1)) == null && (c2 = gg7.w1(xb8Var2.g2).c2(xb8Var2.f1)) != null) {
                qncVar = c2.stories;
            }
            if (xb8Var2.o1 && (e0dVar2 = wb8Var.a) != null && qncVar != null && ((!h9b.v(e0dVar2) && ((i = wb8Var.a.id) > qncVar.max_read_id || i > xb8Var2.w1.f.get(xb8Var2.f1, 0))) || xb8Var2.g1)) {
                qnc qncVar2 = efbVar.T0;
                t8b t8bVar = xb8Var2.w1;
                if (qncVar2 == null) {
                    long j = xb8Var2.f1;
                    e0d e0dVar3 = wb8Var.a;
                    qnc x = t8bVar.x(j);
                    if (x == null) {
                        x = t8bVar.y(j);
                    }
                    if (t8bVar.X(x, e0dVar3, false)) {
                        efbVar.f1 = true;
                    }
                } else if (t8bVar.X(qncVar2, wb8Var.a, true)) {
                    efbVar.f1 = true;
                }
            } else if (xb8Var2.o1 && (e0dVar = wb8Var.a) != null && (l8bVar = efbVar.R0) != null && l8bVar.r(e0dVar.id)) {
                efbVar.f1 = true;
            }
        }
        hideInterfaceAlpha = xb8Var.getHideInterfaceAlpha();
        if (wb8Var.e) {
            dfb dfbVar3 = (dfb) y40Var.c;
            if (dfbVar3 != null) {
                i2 = Utilities.i(dfbVar3.getPlaybackProgress(xb8Var.v2), 1.0f, 0.0f);
                if (y40Var.a && cb8Var != null) {
                    cb8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (xb8Var.v1 || !xb8Var.o1 || xb8Var.x1 || xb8Var.y1 || xb8Var.z1 || !vmVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(xb8Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = xb8Var.B0;
            if (j2 == 0 || xb8Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (xb8Var.A0 <= 0 && currentTimeMillis - j2 > 0 && cb8Var != null) {
                    cb8Var.e();
                }
                xb8Var.A0 = (currentTimeMillis - xb8Var.B0) + xb8Var.A0;
            }
            xb8Var.B0 = currentTimeMillis;
            i2 = Utilities.i(xb8Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (y40Var != null && (dfbVar2 = (dfb) y40Var.c) != null) {
            f2 = dfbVar2.currentSeek;
        }
        f2 = i2;
        if (!xb8Var.C0 && i2 == 1.0f && ((!wb8Var.e || !xb8Var.N2) && !xb8Var.p2)) {
            xb8Var.C0 = true;
            post(new sr7(this, (byte) 25));
        }
        efb efbVar2 = this.x;
        l8b l8bVar2 = efbVar2.R0;
        if (l8bVar2 == null || l8bVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            nti ntiVar = xb8Var.U0;
            if (ntiVar == null) {
                ntiVar = new nti((byte) 5);
                xb8Var.U0 = ntiVar;
            }
            nti ntiVar2 = ntiVar;
            f4 = 4.0f;
            float f14 = (1.0f - xb8Var.H3) * f * f13;
            int i7 = xb8Var.p1;
            f3 = 1.0f;
            int g = efbVar2.R0.g();
            f5 = 2.0f;
            ub8 ub8Var = xb8Var.S0;
            f6 = 8.0f;
            wo woVar = (wo) ntiVar2.d;
            int i8 = (g << 12) + i7;
            if (ntiVar2.a != i8) {
                ntiVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) ntiVar2.b).append((CharSequence) "/").append((CharSequence) ntiVar2.c).append((CharSequence) String.valueOf(g));
                woVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = ub8Var.getY();
            yg0 yg0Var = ub8Var.b;
            float top = ((woVar.e / 2.0f) + (y + yg0Var.getTop())) - 1.0f;
            yg0Var.setRightPadding((int) woVar.c());
            canvas.translate((yg0Var.getRightDrawableWidth() + (yg0Var.getTextWidth() + (yg0Var.getLeft() + (ub8Var.getLeft() + pm.M(4.0f))))) - Utilities.j(((yg0Var.getRightDrawableWidth() + yg0Var.getTextWidth()) + r0) - yg0Var.getWidth(), r0, 0), top);
            float M = pm.M(8.0f);
            float M2 = pm.M(2.0f);
            pm.P.set(-M, -M2, woVar.c() + M, woVar.e + M2);
            woVar.C = (int) (f14 * 160.0f);
            woVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, pm.M(f6) - (pm.M(f6) * xb8Var.H3));
        boolean z = wb8Var.e && (dfbVar = (dfb) y40Var.c) != null && dfbVar.isBuffering();
        boolean z2 = xb8Var.p2;
        boolean z3 = z2 && wb8Var != null && wb8Var.e && efbVar2.o0;
        float e = xb8Var.t2.e(!z2 || z3);
        dbb dbbVar = xb8Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = xb8Var.q1;
        int i10 = xb8Var.r1;
        float f15 = (f3 - xb8Var.H3) * f13;
        TextPaint textPaint = dbbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (dbbVar.i != i9) {
                dbbVar.g = 0.0f;
                dbbVar.h = true;
            }
            dbbVar.i = i9;
            vb8 vb8Var = dbbVar.a;
            Paint paint2 = vb8Var.a;
            Paint paint3 = vb8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? pm.M(f3) : pm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - pm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, pm.M(f3));
            float e2 = dbbVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = pm.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(f3), ave.q1(e2, 805306368));
                canvas.translate(((measuredWidth - dbbVar.f) / f5) - dbbVar.e, pm.Y1(e2, pm.M(f4), pm.M(16.0f)));
                dbbVar.d.draw(canvas);
                canvas.restore();
                i2 = V1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + pm.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float V12 = pm.V1(min, pm.O(f5), e2);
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
                            RectF rectF = pm.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, pm.V1(pm.O(f5), pm.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                            if (z5) {
                                boolean z6 = dbbVar.h;
                                float f17 = dbbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    dbbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        dbbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    dbbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        dbbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) loa.C(f15, 51.0f, e, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * e)) + i6);
                            if (e2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = e;
                                rectF.left = Utilities.i(pm.V1(rectF.left, pm.M(5.0f) + (i12 * i4), e2), i4 - pm.M(5.0f), pm.M(5.0f));
                                rectF.right = Utilities.i(pm.V1(rectF.right, ((i12 + 1) * i4) - pm.M(5.0f), e2), i4 - pm.M(5.0f), pm.M(5.0f));
                            } else {
                                f7 = e;
                            }
                            canvas.drawRoundRect(rectF, V12, V12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = pm.P;
                        rectF2.set(M5, 0.0f, f10, pm.V1(pm.O(f5), pm.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                        if (e2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(pm.V1(rectF2.left, pm.M(5.0f) + (i13 * i4), e2), i4 - pm.M(5.0f), pm.M(5.0f));
                            rectF2.right = Utilities.i(pm.V1(rectF2.right, ((i13 + 1) * i4) - pm.M(5.0f), e2), i4 - pm.M(5.0f), pm.M(5.0f));
                        }
                        rectF2.right = pm.V1(rectF2.left, rectF2.right, f11);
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
    
        if (((dfb) r2.c).paused != false) goto L95;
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
        vb8 vb8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        by3 by3Var;
        d7a d7aVar;
        boolean z2;
        float f6;
        boolean z3;
        un unVar;
        boolean D;
        k45 k45Var;
        dfb dfbVar;
        rbb rbbVar;
        Canvas canvas2 = canvas;
        xb8 xb8Var = this.y;
        eb8 eb8Var = xb8Var.G0;
        cb8 cb8Var = xb8Var.N0;
        wb8 wb8Var = xb8Var.s1;
        vm vmVar = xb8Var.I0;
        y40 y40Var = xb8Var.q2;
        ib8 ib8Var = xb8Var.o0;
        if (!xb8Var.o1) {
            xb8Var.S0.a.getImageReceiver().t0(true, true);
        }
        boolean z4 = xb8Var.G2;
        vb8 vb8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(en2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((ny) y40Var.e) != null || (cb8Var != null && (((rbbVar = cb8Var.b) != null && (rbbVar.x || rbbVar.s)) || cb8Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            mj8 mj8Var = xb8Var.B2;
            if (mj8Var.n) {
                canvas2.save();
                float f7 = mj8Var.O;
                float f8 = mj8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, mj8Var.o + mj8Var.s, mj8Var.p + mj8Var.t);
                float f10 = mj8Var.o;
                float f11 = mj8Var.J;
                float f12 = mj8Var.A;
                canvas2.translate((f11 * f12) + f10, (mj8Var.K * f12) + mj8Var.p);
            }
            if (((ny) y40Var.e) != null) {
                if (y40Var.a || ((id6) y40Var.b) != null) {
                    if (!vmVar.A()) {
                        vb8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        vb8Var2.f.draw(canvas2);
                    }
                    vmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    vmVar.g(canvas2);
                    if (xb8Var.o1) {
                        efb efbVar = this.x;
                        boolean z5 = efbVar.a;
                        if (z5 && (dfbVar = (dfb) y40Var.c) != null && dfbVar.paused && dfbVar.playerStubBitmap != null && dfbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((dfb) y40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((dfb) y40Var.c).playerStubBitmap.getHeight());
                            dfb dfbVar2 = (dfb) y40Var.c;
                            canvas2.drawBitmap(dfbVar2.playerStubBitmap, 0.0f, 0.0f, dfbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (k45Var = xb8Var.k3) != null && canvas2 == k45Var.s;
                            if (!z5 || (xb8Var.F0 && !efbVar.K0 && !z6)) {
                                ((ny) y40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = xb8Var.C2;
                    un unVar2 = this.h;
                    unVar = this.n;
                    if (z3) {
                        unVar2.f(true, f6);
                        unVar.f(true, f6);
                    }
                    if (wb8Var.f) {
                        id6 id6Var = (id6) y40Var.b;
                        if (id6Var != null) {
                            if (!y40Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (wb8Var.e) {
                        if (((ny) y40Var.e) != null) {
                            dfb dfbVar3 = (dfb) y40Var.c;
                            if (dfbVar3 != null) {
                                if (y40Var.a) {
                                    if (dfbVar3.progress == 0.0f) {
                                        if (dfbVar3 != null) {
                                            if (dfbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    D = true;
                                }
                            }
                        }
                        D = false;
                    } else {
                        D = vmVar.D();
                    }
                    unVar2.f(false, (xb8Var.o1 || D || wb8Var.b != null) ? 0.0f : 1.0f);
                    unVar.f(false, unVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (unVar.c > 0.0f) {
                        RectF rectF = pm.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (unVar.c * 255.0f);
                        gf1 gf1Var = this.f;
                        gf1Var.a.setAlpha(i);
                        gf1Var.c.setAlpha(i);
                        gf1Var.f = getMeasuredWidth() << 1;
                        gf1Var.n = 1.3f;
                        gf1Var.a(pm.M(10.0f), canvas2, rectF, this);
                    }
                    xb8Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (wb8Var.d) {
                canvas2.drawColor(en2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = xb8Var.C2;
                un unVar22 = this.h;
                unVar = this.n;
                if (z3) {
                }
                if (wb8Var.f) {
                }
                unVar22.f(false, (xb8Var.o1 || D || wb8Var.b != null) ? 0.0f : 1.0f);
                unVar.f(false, unVar22.c == 1.0f ? 1.0f : 0.0f);
                if (unVar.c > 0.0f) {
                }
                xb8Var.C2 = false;
            } else {
                if (!vmVar.A()) {
                    vb8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    vb8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                vmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                vmVar.g(canvas2);
                canvas2.restore();
                z3 = xb8Var.C2;
                un unVar222 = this.h;
                unVar = this.n;
                if (z3) {
                }
                if (wb8Var.f) {
                }
                unVar222.f(false, (xb8Var.o1 || D || wb8Var.b != null) ? 0.0f : 1.0f);
                unVar.f(false, unVar222.c == 1.0f ? 1.0f : 0.0f);
                if (unVar.c > 0.0f) {
                }
                xb8Var.C2 = false;
            }
        }
        if (ib8Var.getAlpha() > 0.0f) {
            if (ib8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                vb8Var = vb8Var2;
            } else {
                vb8Var = vb8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ib8Var.getMeasuredWidth(), ib8Var.getMeasuredHeight(), (int) (ib8Var.getAlpha() * 255.0f), 31);
            }
            cb8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            vb8Var = vb8Var2;
        }
        if (!xb8Var.D0 && vmVar.D()) {
            xb8Var.D0 = true;
            xb8Var.invalidate();
        }
        hideInterfaceAlpha = xb8Var.getHideInterfaceAlpha();
        Drawable drawable = vb8Var.d;
        Paint paint = vb8Var.c;
        Drawable drawable2 = vb8Var.e;
        drawable.setAlpha(ws7.d4);
        vb8Var.d.draw(canvas2);
        if (xb8Var.g1 || !xb8Var.b2 || ib8Var.getVisibility() == 0) {
            if (ib8Var.getVisibility() == 0) {
                int M = pm.M(72.0f);
                int top = ib8Var.getTop() + ((int) (ib8Var.getTextTop() - pm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / pm.M(60.0f) > 0.0f && ib8Var.z0 && ib8Var.u0.getBottom() - ib8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (ib8Var.getTop() + ((int) (ib8Var.getMaxTop() - pm.M(24.0f))))) / pm.M(60.0f) > 0.0f) {
                        xb8Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (xb8Var.L2) {
                    xb8Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (ib8Var.getTop() + ((int) (ib8Var.getMaxTop() - pm.M(24.0f))))) / pm.M(60.0f) > 0.0f) {
                        xb8Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (ib8Var.getProgressToBlackout() == 0.0f) {
                        xb8Var.K2 = r15;
                    }
                }
                float f13 = this.e.f(r15, xb8Var.K2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(en2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !wb8Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(en2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || ib8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (ib8Var.w0) {
                        ib8Var.w0 = r15;
                        ib8Var.invalidate();
                    }
                    if (ib8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (ib8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(ib8Var.getX(), ib8Var.getY() - ib8Var.getScrollY());
                    ib8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (ib8Var.w0 != z7) {
                    ib8Var.w0 = z7;
                    ib8Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = xb8Var.Q0;
                if (f4 != 0.0f || (d7aVar = xb8Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = xb8Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    e7a e7aVar = d7aVar.f;
                    ImageReceiver imageReceiver = d7aVar.a;
                    imageReceiver.g0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (d7aVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        d7aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = e7aVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (pm.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (pm.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (e7aVar.N / 2.0f), (imageReceiver.w() - (pm.M(8.0f) * f15)) - d7aVar.c.getHeight());
                        d7aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!xb8Var.k2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (xb8Var.o1) {
                    boolean z8 = (ib8Var.getVisibility() == 0 && (xb8Var.K2 || ib8Var.z0)) ? z : r15;
                    xb8Var.N2 = (ib8Var.getVisibility() != 0 || ib8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    efb efbVar2 = ((web) xb8Var.u1).d;
                    efbVar2.O0 = z8;
                    efbVar2.U();
                    ((web) xb8Var.u1).d.p1 = xb8Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                by3Var = xb8Var.O0;
                if (by3Var == null) {
                    by3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!wb8Var.f) {
                int M2 = pm.M(xb8Var.b2 ? 56.0f : 110.0f);
                if ((xb8Var.g1 || !xb8Var.b2) && ib8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, eb8Var.getMeasuredHeight() - M2, getMeasuredWidth(), eb8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = xb8Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!xb8Var.k2) {
        }
        this.d.f(r15, f5);
        if (xb8Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        by3Var = xb8Var.O0;
        if (by3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        id6 id6Var;
        xb8 xb8Var = this.y;
        y40 y40Var = xb8Var.q2;
        if (!xb8Var.o1 || xb8Var.G2 || ((ny) y40Var.e) == null || (id6Var = (id6) y40Var.b) == null || !id6Var.p() || !((ny) y40Var.e).dispatchTouchEvent(motionEvent)) {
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
        c41 c41Var = c41.x;
        if (c41Var == null || view != c41Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new pz(this, (byte) 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xb8 xb8Var = this.y;
        xb8Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        tb8 tb8Var = xb8Var.u1;
        if (tb8Var != null) {
            efb efbVar = ((web) tb8Var).d;
            efbVar.b1 = false;
            efbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = pm.M(42.0f);
        layoutParams.topMargin = pm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
