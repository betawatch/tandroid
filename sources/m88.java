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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class m88 extends fk5 {
    public final un d;
    public final un e;
    public final af1 f;
    public final un h;
    public final un n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ d98 w;
    public final /* synthetic */ v9b x;
    public final /* synthetic */ f98 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m88(f98 f98Var, Context context, d98 d98Var, v9b v9bVar) {
        super(context);
        this.y = f98Var;
        this.w = d98Var;
        this.x = v9bVar;
        q33 q33Var = q33.f;
        this.d = new un(150L, this, q33Var);
        this.e = new un(150L, this, q33Var);
        this.f = new af1(32, jq7.m1, 240);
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
        i0d i0dVar;
        g3b g3bVar;
        i0d i0dVar2;
        int i;
        x8d c2;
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
        u9b u9bVar;
        u9b u9bVar2;
        f98 f98Var = this.y;
        float f13 = f98Var.m1;
        l88 l88Var = f98Var.N0;
        x40 x40Var = f98Var.q2;
        e98 e98Var = f98Var.s1;
        vm vmVar = f98Var.I0;
        if (vmVar.D() || ((e98Var.e && x40Var.a) || (e98Var.f && x40Var.a))) {
            f98 f98Var2 = e98Var.k;
            nmc nmcVar = f98Var2.Y0;
            v9b v9bVar = f98Var2.n0;
            if (nmcVar == null && (nmcVar = f98Var2.w1.x(f98Var2.f1)) == null && (c2 = rd7.w1(f98Var2.g2).c2(f98Var2.f1)) != null) {
                nmcVar = c2.stories;
            }
            if (f98Var2.o1 && (i0dVar2 = e98Var.a) != null && nmcVar != null && ((!c4b.v(i0dVar2) && ((i = e98Var.a.id) > nmcVar.max_read_id || i > f98Var2.w1.f.get(f98Var2.f1, 0))) || f98Var2.g1)) {
                nmc nmcVar2 = v9bVar.T0;
                o3b o3bVar = f98Var2.w1;
                if (nmcVar2 == null) {
                    long j = f98Var2.f1;
                    i0d i0dVar3 = e98Var.a;
                    nmc x = o3bVar.x(j);
                    if (x == null) {
                        x = o3bVar.y(j);
                    }
                    if (o3bVar.X(x, i0dVar3, false)) {
                        v9bVar.f1 = true;
                    }
                } else if (o3bVar.X(nmcVar2, e98Var.a, true)) {
                    v9bVar.f1 = true;
                }
            } else if (f98Var2.o1 && (i0dVar = e98Var.a) != null && (g3bVar = v9bVar.R0) != null && g3bVar.r(i0dVar.id)) {
                v9bVar.f1 = true;
            }
        }
        hideInterfaceAlpha = f98Var.getHideInterfaceAlpha();
        if (e98Var.e) {
            u9b u9bVar3 = (u9b) x40Var.c;
            if (u9bVar3 != null) {
                i2 = Utilities.i(u9bVar3.getPlaybackProgress(f98Var.v2), 1.0f, 0.0f);
                if (x40Var.a && l88Var != null) {
                    l88Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (f98Var.v1 || !f98Var.o1 || f98Var.x1 || f98Var.y1 || f98Var.z1 || !vmVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(f98Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = f98Var.B0;
            if (j2 == 0 || f98Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (f98Var.A0 <= 0 && currentTimeMillis - j2 > 0 && l88Var != null) {
                    l88Var.e();
                }
                f98Var.A0 = (currentTimeMillis - f98Var.B0) + f98Var.A0;
            }
            f98Var.B0 = currentTimeMillis;
            i2 = Utilities.i(f98Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (x40Var != null && (u9bVar2 = (u9b) x40Var.c) != null) {
            f2 = u9bVar2.currentSeek;
        }
        f2 = i2;
        if (!f98Var.C0 && i2 == 1.0f && ((!e98Var.e || !f98Var.N2) && !f98Var.p2)) {
            f98Var.C0 = true;
            post(new xp7(this, (byte) 24));
        }
        v9b v9bVar2 = this.x;
        g3b g3bVar2 = v9bVar2.R0;
        if (g3bVar2 == null || g3bVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            gti gtiVar = f98Var.U0;
            if (gtiVar == null) {
                gtiVar = new gti((byte) 5);
                f98Var.U0 = gtiVar;
            }
            gti gtiVar2 = gtiVar;
            f4 = 4.0f;
            float f14 = (1.0f - f98Var.H3) * f * f13;
            int i7 = f98Var.p1;
            f3 = 1.0f;
            int g = v9bVar2.R0.g();
            f5 = 2.0f;
            c98 c98Var = f98Var.S0;
            f6 = 8.0f;
            wo woVar = (wo) gtiVar2.d;
            int i8 = (g << 12) + i7;
            if (gtiVar2.a != i8) {
                gtiVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) gtiVar2.b).append((CharSequence) "/").append((CharSequence) gtiVar2.c).append((CharSequence) String.valueOf(g));
                woVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = c98Var.getY();
            xg0 xg0Var = c98Var.b;
            float top = ((woVar.e / 2.0f) + (y + xg0Var.getTop())) - 1.0f;
            xg0Var.setRightPadding((int) woVar.c());
            canvas.translate((xg0Var.getRightDrawableWidth() + (xg0Var.getTextWidth() + (xg0Var.getLeft() + (c98Var.getLeft() + pm.M(4.0f))))) - Utilities.j(((xg0Var.getRightDrawableWidth() + xg0Var.getTextWidth()) + r0) - xg0Var.getWidth(), r0, 0), top);
            float M = pm.M(8.0f);
            float M2 = pm.M(2.0f);
            pm.P.set(-M, -M2, woVar.c() + M, woVar.e + M2);
            woVar.C = (int) (f14 * 160.0f);
            woVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, pm.M(f6) - (pm.M(f6) * f98Var.H3));
        boolean z = e98Var.e && (u9bVar = (u9b) x40Var.c) != null && u9bVar.isBuffering();
        boolean z2 = f98Var.p2;
        boolean z3 = z2 && e98Var != null && e98Var.e && v9bVar2.o0;
        float e = f98Var.t2.e(!z2 || z3);
        u5b u5bVar = f98Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = f98Var.q1;
        int i10 = f98Var.r1;
        float f15 = (f3 - f98Var.H3) * f13;
        TextPaint textPaint = u5bVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (u5bVar.i != i9) {
                u5bVar.g = 0.0f;
                u5bVar.h = true;
            }
            u5bVar.i = i9;
            d98 d98Var = u5bVar.a;
            Paint paint2 = d98Var.a;
            Paint paint3 = d98Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? pm.M(f3) : pm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - pm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, pm.M(f3));
            float e2 = u5bVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = pm.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(f3), eve.q1(e2, 805306368));
                canvas.translate(((measuredWidth - u5bVar.f) / f5) - u5bVar.e, pm.Y1(e2, pm.M(f4), pm.M(16.0f)));
                u5bVar.d.draw(canvas);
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
                                boolean z6 = u5bVar.h;
                                float f17 = u5bVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    u5bVar.g = f12;
                                    if (f12 > 0.5f) {
                                        u5bVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    u5bVar.g = f12;
                                    if (f12 < -0.5f) {
                                        u5bVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) dja.B(f15, 51.0f, e, f12);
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
    
        if (((u9b) r2.c).paused != false) goto L95;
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
        d98 d98Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        pw3 pw3Var;
        r2a r2aVar;
        boolean z2;
        float f6;
        boolean z3;
        un unVar;
        boolean D;
        o25 o25Var;
        u9b u9bVar;
        i6b i6bVar;
        Canvas canvas2 = canvas;
        f98 f98Var = this.y;
        m88 m88Var = f98Var.G0;
        l88 l88Var = f98Var.N0;
        e98 e98Var = f98Var.s1;
        vm vmVar = f98Var.I0;
        x40 x40Var = f98Var.q2;
        q88 q88Var = f98Var.o0;
        if (!f98Var.o1) {
            f98Var.S0.a.getImageReceiver().t0(true, true);
        }
        boolean z4 = f98Var.G2;
        d98 d98Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(im2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((my) x40Var.e) != null || (l88Var != null && (((i6bVar = l88Var.b) != null && (i6bVar.x || i6bVar.s)) || l88Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            sg8 sg8Var = f98Var.B2;
            if (sg8Var.n) {
                canvas2.save();
                float f7 = sg8Var.O;
                float f8 = sg8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, sg8Var.o + sg8Var.s, sg8Var.p + sg8Var.t);
                float f10 = sg8Var.o;
                float f11 = sg8Var.J;
                float f12 = sg8Var.A;
                canvas2.translate((f11 * f12) + f10, (sg8Var.K * f12) + sg8Var.p);
            }
            if (((my) x40Var.e) != null) {
                if (x40Var.a || ((gb6) x40Var.b) != null) {
                    if (!vmVar.A()) {
                        d98Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        d98Var2.f.draw(canvas2);
                    }
                    vmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    vmVar.g(canvas2);
                    if (f98Var.o1) {
                        v9b v9bVar = this.x;
                        boolean z5 = v9bVar.a;
                        if (z5 && (u9bVar = (u9b) x40Var.c) != null && u9bVar.paused && u9bVar.playerStubBitmap != null && u9bVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((u9b) x40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((u9b) x40Var.c).playerStubBitmap.getHeight());
                            u9b u9bVar2 = (u9b) x40Var.c;
                            canvas2.drawBitmap(u9bVar2.playerStubBitmap, 0.0f, 0.0f, u9bVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (o25Var = f98Var.k3) != null && canvas2 == o25Var.s;
                            if (!z5 || (f98Var.F0 && !v9bVar.K0 && !z6)) {
                                ((my) x40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = f98Var.C2;
                    un unVar2 = this.h;
                    unVar = this.n;
                    if (z3) {
                        unVar2.f(true, f6);
                        unVar.f(true, f6);
                    }
                    if (e98Var.f) {
                        gb6 gb6Var = (gb6) x40Var.b;
                        if (gb6Var != null) {
                            if (!x40Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (e98Var.e) {
                        if (((my) x40Var.e) != null) {
                            u9b u9bVar3 = (u9b) x40Var.c;
                            if (u9bVar3 != null) {
                                if (x40Var.a) {
                                    if (u9bVar3.progress == 0.0f) {
                                        if (u9bVar3 != null) {
                                            if (u9bVar3.isBuffering()) {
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
                    unVar2.f(false, (f98Var.o1 || D || e98Var.b != null) ? 0.0f : 1.0f);
                    unVar.f(false, unVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (unVar.c > 0.0f) {
                        RectF rectF = pm.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (unVar.c * 255.0f);
                        af1 af1Var = this.f;
                        af1Var.a.setAlpha(i);
                        af1Var.c.setAlpha(i);
                        af1Var.f = getMeasuredWidth() << 1;
                        af1Var.n = 1.3f;
                        af1Var.a(pm.M(10.0f), canvas2, rectF, this);
                    }
                    f98Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (e98Var.d) {
                canvas2.drawColor(im2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = f98Var.C2;
                un unVar22 = this.h;
                unVar = this.n;
                if (z3) {
                }
                if (e98Var.f) {
                }
                unVar22.f(false, (f98Var.o1 || D || e98Var.b != null) ? 0.0f : 1.0f);
                unVar.f(false, unVar22.c == 1.0f ? 1.0f : 0.0f);
                if (unVar.c > 0.0f) {
                }
                f98Var.C2 = false;
            } else {
                if (!vmVar.A()) {
                    d98Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    d98Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                vmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                vmVar.g(canvas2);
                canvas2.restore();
                z3 = f98Var.C2;
                un unVar222 = this.h;
                unVar = this.n;
                if (z3) {
                }
                if (e98Var.f) {
                }
                unVar222.f(false, (f98Var.o1 || D || e98Var.b != null) ? 0.0f : 1.0f);
                unVar.f(false, unVar222.c == 1.0f ? 1.0f : 0.0f);
                if (unVar.c > 0.0f) {
                }
                f98Var.C2 = false;
            }
        }
        if (q88Var.getAlpha() > 0.0f) {
            if (q88Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                d98Var = d98Var2;
            } else {
                d98Var = d98Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, q88Var.getMeasuredWidth(), q88Var.getMeasuredHeight(), (int) (q88Var.getAlpha() * 255.0f), 31);
            }
            l88Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            d98Var = d98Var2;
        }
        if (!f98Var.D0 && vmVar.D()) {
            f98Var.D0 = true;
            f98Var.invalidate();
        }
        hideInterfaceAlpha = f98Var.getHideInterfaceAlpha();
        Drawable drawable = d98Var.d;
        Paint paint = d98Var.c;
        Drawable drawable2 = d98Var.e;
        drawable.setAlpha(jq7.d4);
        d98Var.d.draw(canvas2);
        if (f98Var.g1 || !f98Var.b2 || q88Var.getVisibility() == 0) {
            if (q88Var.getVisibility() == 0) {
                int M = pm.M(72.0f);
                int top = q88Var.getTop() + ((int) (q88Var.getTextTop() - pm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / pm.M(60.0f) > 0.0f && q88Var.z0 && q88Var.u0.getBottom() - q88Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (q88Var.getTop() + ((int) (q88Var.getMaxTop() - pm.M(24.0f))))) / pm.M(60.0f) > 0.0f) {
                        f98Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (f98Var.L2) {
                    f98Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (q88Var.getTop() + ((int) (q88Var.getMaxTop() - pm.M(24.0f))))) / pm.M(60.0f) > 0.0f) {
                        f98Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (q88Var.getProgressToBlackout() == 0.0f) {
                        f98Var.K2 = r15;
                    }
                }
                float f13 = this.e.f(r15, f98Var.K2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(im2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !e98Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(im2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || q88Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (q88Var.w0) {
                        q88Var.w0 = r15;
                        q88Var.invalidate();
                    }
                    if (q88Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (q88Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(q88Var.getX(), q88Var.getY() - q88Var.getScrollY());
                    q88Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (q88Var.w0 != z7) {
                    q88Var.w0 = z7;
                    q88Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = f98Var.Q0;
                if (f4 != 0.0f || (r2aVar = f98Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = f98Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    s2a s2aVar = r2aVar.f;
                    ImageReceiver imageReceiver = r2aVar.a;
                    imageReceiver.g0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (r2aVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        r2aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = s2aVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (pm.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (pm.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (s2aVar.N / 2.0f), (imageReceiver.w() - (pm.M(8.0f) * f15)) - r2aVar.c.getHeight());
                        r2aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!f98Var.k2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (f98Var.o1) {
                    boolean z8 = (q88Var.getVisibility() == 0 && (f98Var.K2 || q88Var.z0)) ? z : r15;
                    f98Var.N2 = (q88Var.getVisibility() != 0 || q88Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    v9b v9bVar2 = ((n9b) f98Var.u1).d;
                    v9bVar2.O0 = z8;
                    v9bVar2.U();
                    ((n9b) f98Var.u1).d.p1 = f98Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                pw3Var = f98Var.O0;
                if (pw3Var == null) {
                    pw3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!e98Var.f) {
                int M2 = pm.M(f98Var.b2 ? 56.0f : 110.0f);
                if ((f98Var.g1 || !f98Var.b2) && q88Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, m88Var.getMeasuredHeight() - M2, getMeasuredWidth(), m88Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = f98Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!f98Var.k2) {
        }
        this.d.f(r15, f5);
        if (f98Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        pw3Var = f98Var.O0;
        if (pw3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gb6 gb6Var;
        f98 f98Var = this.y;
        x40 x40Var = f98Var.q2;
        if (!f98Var.o1 || f98Var.G2 || ((my) x40Var.e) == null || (gb6Var = (gb6) x40Var.b) == null || !gb6Var.p() || !((my) x40Var.e).dispatchTouchEvent(motionEvent)) {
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
        w31 w31Var = w31.x;
        if (w31Var == null || view != w31Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new oz(this, (byte) 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f98 f98Var = this.y;
        f98Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        b98 b98Var = f98Var.u1;
        if (b98Var != null) {
            v9b v9bVar = ((n9b) b98Var).d;
            v9bVar.b1 = false;
            v9bVar.U();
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
