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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class da8 extends sl5 {
    public final lm d;
    public final lm e;
    public final te1 f;
    public final lm h;
    public final lm n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ wa8 w;
    public final /* synthetic */ ohb x;
    public final /* synthetic */ ya8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da8(ya8 ya8Var, Context context, wa8 wa8Var, ohb ohbVar) {
        super(context);
        this.y = ya8Var;
        this.w = wa8Var;
        this.x = ohbVar;
        q53 q53Var = q53.f;
        this.d = new lm(150L, this, q53Var);
        this.e = new lm(150L, this, q53Var);
        this.f = new te1(32, or7.m1, or7.O3);
        lm lmVar = new lm(this);
        this.h = lmVar;
        lm lmVar2 = new lm(this);
        this.n = lmVar2;
        lmVar.g = 500L;
        lmVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        xab xabVar;
        TL_stories.StoryItem storyItem2;
        int i;
        TLRPC.UserFull Y1;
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
        nhb nhbVar;
        nhb nhbVar2;
        ya8 ya8Var = this.y;
        float f13 = ya8Var.y1;
        ba8 ba8Var = ya8Var.Z0;
        m30 m30Var = ya8Var.C2;
        xa8 xa8Var = ya8Var.E1;
        ml mlVar = ya8Var.U0;
        if (mlVar.E() || ((xa8Var.e && m30Var.a) || (xa8Var.f && m30Var.a))) {
            ya8 ya8Var2 = xa8Var.k;
            TL_stories.PeerStories peerStories = ya8Var2.k1;
            ohb ohbVar = ya8Var2.z0;
            if (peerStories == null && (peerStories = ya8Var2.I1.x(ya8Var2.r1)) == null && (Y1 = fg7.s1(ya8Var2.s2).Y1(ya8Var2.r1)) != null) {
                peerStories = Y1.stories;
            }
            if (ya8Var2.A1 && (storyItem2 = xa8Var.a) != null && peerStories != null && ((!vbb.v(storyItem2) && ((i = xa8Var.a.id) > peerStories.max_read_id || i > ya8Var2.I1.f.get(ya8Var2.r1, 0))) || ya8Var2.s1)) {
                TL_stories.PeerStories peerStories2 = ohbVar.Q0;
                ebb ebbVar = ya8Var2.I1;
                if (peerStories2 == null) {
                    long j = ya8Var2.r1;
                    TL_stories.StoryItem storyItem3 = xa8Var.a;
                    TL_stories.PeerStories x = ebbVar.x(j);
                    if (x == null) {
                        x = ebbVar.y(j);
                    }
                    if (ebbVar.X(x, storyItem3, false)) {
                        ohbVar.c1 = true;
                    }
                } else if (ebbVar.X(peerStories2, xa8Var.a, true)) {
                    ohbVar.c1 = true;
                }
            } else if (ya8Var2.A1 && (storyItem = xa8Var.a) != null && (xabVar = ohbVar.O0) != null && xabVar.r(storyItem.id)) {
                ohbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = ya8Var.getHideInterfaceAlpha();
        if (xa8Var.e) {
            nhb nhbVar3 = (nhb) m30Var.c;
            if (nhbVar3 != null) {
                i2 = Utilities.i(nhbVar3.getPlaybackProgress(ya8Var.H2), 1.0f, 0.0f);
                if (m30Var.a && ba8Var != null) {
                    ba8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (ya8Var.H1 || !ya8Var.A1 || ya8Var.J1 || ya8Var.K1 || ya8Var.L1 || !mlVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(ya8Var.M0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = ya8Var.N0;
            if (j2 == 0 || ya8Var.Z2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (ya8Var.M0 <= 0 && currentTimeMillis - j2 > 0 && ba8Var != null) {
                    ba8Var.e();
                }
                ya8Var.M0 = (currentTimeMillis - ya8Var.N0) + ya8Var.M0;
            }
            ya8Var.N0 = currentTimeMillis;
            i2 = Utilities.i(ya8Var.M0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (m30Var != null && (nhbVar2 = (nhb) m30Var.c) != null) {
            f2 = nhbVar2.currentSeek;
        }
        f2 = i2;
        if (!ya8Var.O0 && i2 == 1.0f && ((!xa8Var.e || !ya8Var.Z2) && !ya8Var.B2)) {
            ya8Var.O0 = true;
            post(new f58(this, (byte) 8));
        }
        ohb ohbVar2 = this.x;
        xab xabVar2 = ohbVar2.O0;
        if (xabVar2 == null || xabVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            qqf qqfVar = ya8Var.g1;
            if (qqfVar == null) {
                qqfVar = new qqf((byte) 3);
                ya8Var.g1 = qqfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - ya8Var.T3) * f * f13;
            int i7 = ya8Var.B1;
            f3 = 1.0f;
            int g = ohbVar2.O0.g();
            f5 = 2.0f;
            va8 va8Var = ya8Var.e1;
            f6 = 8.0f;
            gn gnVar = (gn) qqfVar.d;
            int i8 = (g << 12) + i7;
            if (qqfVar.a != i8) {
                qqfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) qqfVar.b).append((CharSequence) "/").append((CharSequence) qqfVar.c).append((CharSequence) String.valueOf(g));
                gnVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = va8Var.getY();
            pf0 pf0Var = va8Var.b;
            float top = ((gnVar.e / 2.0f) + (y + pf0Var.getTop())) - 1.0f;
            pf0Var.setRightPadding((int) gnVar.c());
            canvas.translate((pf0Var.getRightDrawableWidth() + (pf0Var.getTextWidth() + (pf0Var.getLeft() + (va8Var.getLeft() + gl.M(4.0f))))) - Utilities.j(((pf0Var.getRightDrawableWidth() + pf0Var.getTextWidth()) + r0) - pf0Var.getWidth(), r0, 0), top);
            float M = gl.M(8.0f);
            float M2 = gl.M(2.0f);
            gl.P.set(-M, -M2, gnVar.c() + M, gnVar.e + M2);
            gnVar.C = (int) (f14 * 160.0f);
            gnVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, gl.M(f6) - (gl.M(f6) * ya8Var.T3));
        boolean z = xa8Var.e && (nhbVar = (nhb) m30Var.c) != null && nhbVar.isBuffering();
        boolean z2 = ya8Var.B2;
        boolean z3 = z2 && xa8Var != null && xa8Var.e && ohbVar2.l0;
        float d = ya8Var.F2.d(!z2 || z3);
        fdb fdbVar = ya8Var.f1;
        int measuredWidth = getMeasuredWidth();
        int i9 = ya8Var.C1;
        int i10 = ya8Var.D1;
        float f15 = (f3 - ya8Var.T3) * f13;
        TextPaint textPaint = fdbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (fdbVar.i != i9) {
                fdbVar.g = 0.0f;
                fdbVar.h = true;
            }
            fdbVar.i = i9;
            wa8 wa8Var = fdbVar.a;
            Paint paint2 = wa8Var.a;
            Paint paint3 = wa8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? gl.M(f3) : gl.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - gl.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, gl.M(f3));
            float d2 = fdbVar.b.d(z3);
            if (d2 > 0.0f) {
                float S1 = gl.S1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(f3), etb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - fdbVar.f) / f5) - fdbVar.e, gl.V1(d2, gl.M(f4), gl.M(16.0f)));
                fdbVar.d.draw(canvas);
                canvas.restore();
                i2 = S1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + gl.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float S12 = gl.S1(min, gl.O(f5), d2);
                        if (i11 > i9 || i11 != i9) {
                            f7 = d;
                            f8 = min;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            f10 = f16;
                            f11 = f3;
                        } else {
                            f8 = min;
                            RectF rectF = gl.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, gl.S1(gl.O(f5), gl.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = fdbVar.h;
                                float f17 = fdbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    fdbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        fdbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    fdbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        fdbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) psb.C(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(gl.S1(rectF.left, gl.M(5.0f) + (i12 * i4), d2), i4 - gl.M(5.0f), gl.M(5.0f));
                                rectF.right = Utilities.i(gl.S1(rectF.right, ((i12 + 1) * i4) - gl.M(5.0f), d2), i4 - gl.M(5.0f), gl.M(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, S12, S12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = gl.P;
                        rectF2.set(M5, 0.0f, f10, gl.S1(gl.O(f5), gl.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(gl.S1(rectF2.left, gl.M(5.0f) + (i13 * i4), d2), i4 - gl.M(5.0f), gl.M(5.0f));
                            rectF2.right = Utilities.i(gl.S1(rectF2.right, ((i13 + 1) * i4) - gl.M(5.0f), d2), i4 - gl.M(5.0f), gl.M(5.0f));
                        }
                        rectF2.right = gl.S1(rectF2.left, rectF2.right, f11);
                        if (i11 <= i9) {
                            paint3.setAlpha((int) (f15 * 255.0f * f7));
                            paint = paint3;
                        } else {
                            paint2.setAlpha((int) (85.0f * f15 * f7));
                            paint = paint2;
                        }
                        canvas.drawRoundRect(rectF2, S12, S12, paint);
                        i11++;
                        min = f8;
                        i2 = f9;
                        measuredWidth = i4;
                        i10 = i5;
                        d = f7;
                    }
                }
                f7 = d;
                f8 = min;
                f9 = i2;
                i4 = measuredWidth;
                i5 = i10;
                i11++;
                min = f8;
                i2 = f9;
                measuredWidth = i4;
                i10 = i5;
                d = f7;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:227:0x01d0, code lost:
    
        if (((nhb) r2.c).paused != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a3, code lost:
    
        if (r4.p() != false) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ff  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        wa8 wa8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        dx3 dx3Var;
        c8a c8aVar;
        boolean z2;
        float f5;
        boolean z3;
        lm lmVar;
        boolean E;
        g25 g25Var;
        nhb nhbVar;
        udb udbVar;
        Canvas canvas2 = canvas;
        ya8 ya8Var = this.y;
        da8 da8Var = ya8Var.S0;
        ba8 ba8Var = ya8Var.Z0;
        xa8 xa8Var = ya8Var.E1;
        ml mlVar = ya8Var.U0;
        m30 m30Var = ya8Var.C2;
        ha8 ha8Var = ya8Var.A0;
        if (!ya8Var.A1) {
            ya8Var.e1.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = ya8Var.S2;
        wa8 wa8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(yn2.f(0.2f, -16777216, -1));
        } else {
            if (((hx) m30Var.e) != null || (ba8Var != null && (((udbVar = ba8Var.b) != null && (udbVar.x || udbVar.s)) || ba8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            si8 si8Var = ya8Var.N2;
            if (si8Var.n) {
                canvas2.save();
                float f6 = si8Var.O;
                float f7 = si8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, si8Var.o + si8Var.s, si8Var.p + si8Var.t);
                float f9 = si8Var.o;
                float f10 = si8Var.J;
                float f11 = si8Var.A;
                canvas2.translate((f10 * f11) + f9, (si8Var.K * f11) + si8Var.p);
            }
            if (((hx) m30Var.e) != null) {
                if (m30Var.a || ((cd6) m30Var.b) != null) {
                    if (!mlVar.B()) {
                        wa8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        wa8Var2.f.draw(canvas2);
                    }
                    mlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    mlVar.h(canvas2, null);
                    if (ya8Var.A1) {
                        ohb ohbVar = this.x;
                        boolean z5 = ohbVar.a;
                        if (z5 && (nhbVar = (nhb) m30Var.c) != null && nhbVar.paused && nhbVar.playerStubBitmap != null && nhbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((nhb) m30Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((nhb) m30Var.c).playerStubBitmap.getHeight());
                            nhb nhbVar2 = (nhb) m30Var.c;
                            canvas2.drawBitmap(nhbVar2.playerStubBitmap, 0.0f, 0.0f, nhbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (g25Var = ya8Var.w3) != null && canvas2 == g25Var.s;
                            if (!z5 || (ya8Var.R0 && !ohbVar.H0 && !z6)) {
                                ((hx) m30Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = ya8Var.O2;
                    lm lmVar2 = this.h;
                    lmVar = this.n;
                    if (z3) {
                        lmVar2.e(true, f5);
                        lmVar.e(true, f5);
                    }
                    if (xa8Var.f) {
                        cd6 cd6Var = (cd6) m30Var.b;
                        if (cd6Var != null) {
                            if (!m30Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (xa8Var.e) {
                        if (((hx) m30Var.e) != null) {
                            nhb nhbVar3 = (nhb) m30Var.c;
                            if (nhbVar3 != null) {
                                if (m30Var.a) {
                                    if (nhbVar3.progress == 0.0f) {
                                        if (nhbVar3 != null) {
                                            if (nhbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    E = true;
                                }
                            }
                        }
                        E = false;
                    } else {
                        E = mlVar.E();
                    }
                    lmVar2.e(false, (ya8Var.A1 || E || xa8Var.b != null) ? 0.0f : 1.0f);
                    lmVar.e(false, lmVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (lmVar.c > 0.0f) {
                        RectF rectF = gl.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (lmVar.c * 255.0f);
                        te1 te1Var = this.f;
                        te1Var.a.setAlpha(i);
                        te1Var.c.setAlpha(i);
                        te1Var.f = getMeasuredWidth() << 1;
                        te1Var.n = 1.3f;
                        te1Var.a(gl.M(10.0f), canvas2, rectF, this);
                    }
                    ya8Var.O2 = false;
                } else {
                    invalidate();
                }
            }
            if (xa8Var.d) {
                canvas2.drawColor(yn2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = ya8Var.O2;
                lm lmVar22 = this.h;
                lmVar = this.n;
                if (z3) {
                }
                if (xa8Var.f) {
                }
                lmVar22.e(false, (ya8Var.A1 || E || xa8Var.b != null) ? 0.0f : 1.0f);
                lmVar.e(false, lmVar22.c == 1.0f ? 1.0f : 0.0f);
                if (lmVar.c > 0.0f) {
                }
                ya8Var.O2 = false;
            } else {
                if (!mlVar.B()) {
                    wa8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    wa8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                mlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                mlVar.h(canvas2, null);
                canvas2.restore();
                z3 = ya8Var.O2;
                lm lmVar222 = this.h;
                lmVar = this.n;
                if (z3) {
                }
                if (xa8Var.f) {
                }
                lmVar222.e(false, (ya8Var.A1 || E || xa8Var.b != null) ? 0.0f : 1.0f);
                lmVar.e(false, lmVar222.c == 1.0f ? 1.0f : 0.0f);
                if (lmVar.c > 0.0f) {
                }
                ya8Var.O2 = false;
            }
        }
        if (ha8Var.getAlpha() > 0.0f) {
            if (ha8Var.getAlpha() == 1.0f) {
                canvas2.save();
                wa8Var = wa8Var2;
                z2 = false;
            } else {
                z2 = false;
                wa8Var = wa8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ha8Var.getMeasuredWidth(), ha8Var.getMeasuredHeight(), (int) (ha8Var.getAlpha() * 255.0f), 31);
            }
            ba8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            wa8Var = wa8Var2;
            r15 = 0;
        }
        if (!ya8Var.P0 && mlVar.E()) {
            ya8Var.P0 = true;
            ya8Var.invalidate();
        }
        hideInterfaceAlpha = ya8Var.getHideInterfaceAlpha();
        Drawable drawable = wa8Var.d;
        Paint paint = wa8Var.c;
        Drawable drawable2 = wa8Var.e;
        drawable.setAlpha(or7.d4);
        wa8Var.d.draw(canvas2);
        if (ya8Var.s1 || !ya8Var.n2 || ha8Var.getVisibility() == 0) {
            if (ha8Var.getVisibility() == 0) {
                int M = gl.M(72.0f);
                int top = ha8Var.getTop() + ((int) (ha8Var.getTextTop() - gl.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / gl.M(60.0f) > 0.0f && ha8Var.w0 && ha8Var.r0.getBottom() - ha8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (ha8Var.getTop() + ((int) (ha8Var.getMaxTop() - gl.M(24.0f))))) / gl.M(60.0f) > 0.0f) {
                        ya8Var.W2 = true;
                    }
                    f = 0.0f;
                } else if (ya8Var.X2) {
                    ya8Var.X2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (ha8Var.getTop() + ((int) (ha8Var.getMaxTop() - gl.M(24.0f))))) / gl.M(60.0f) > 0.0f) {
                        ya8Var.W2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (ha8Var.getProgressToBlackout() == 0.0f) {
                        ya8Var.W2 = r15;
                    }
                }
                float e = this.e.e(r15, ya8Var.W2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(yn2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !xa8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(yn2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || ha8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (ha8Var.t0) {
                        ha8Var.t0 = r15;
                        ha8Var.invalidate();
                    }
                    if (ha8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (ha8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(ha8Var.getX(), ha8Var.getY() - ha8Var.getScrollY());
                    ha8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (ha8Var.t0 != z7) {
                    ha8Var.t0 = z7;
                    ha8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = ya8Var.c1;
                if (f3 != 0.0f || (c8aVar = ya8Var.b1) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = ya8Var.q3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    d8a d8aVar = c8aVar.f;
                    ImageReceiver imageReceiver = c8aVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (c8aVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        c8aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = d8aVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (gl.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (gl.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (d8aVar.K / 2.0f), (imageReceiver.x() - (gl.M(8.0f) * f13)) - c8aVar.c.getHeight());
                        c8aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !ya8Var.w2 ? f4 : 0.0f);
                if (ya8Var.A1) {
                    boolean z8 = (ha8Var.getVisibility() == 0 && (ya8Var.W2 || ha8Var.w0)) ? z : r15;
                    ya8Var.Z2 = (ha8Var.getVisibility() != 0 || ha8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    ohb ohbVar2 = ((fhb) ya8Var.G1).d;
                    ohbVar2.L0 = z8;
                    ohbVar2.U();
                    ((fhb) ya8Var.G1).d.m1 = ya8Var.Z2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                dx3Var = ya8Var.a1;
                if (dx3Var == null) {
                    dx3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!xa8Var.f) {
                int M2 = gl.M(ya8Var.n2 ? 56.0f : 110.0f);
                if ((ya8Var.s1 || !ya8Var.n2) && ha8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, da8Var.getMeasuredHeight() - M2, getMeasuredWidth(), da8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = ya8Var.c1;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !ya8Var.w2 ? f4 : 0.0f);
        if (ya8Var.A1) {
        }
        if (f2 <= 0.0f) {
        }
        dx3Var = ya8Var.a1;
        if (dx3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cd6 cd6Var;
        ya8 ya8Var = this.y;
        m30 m30Var = ya8Var.C2;
        if (!ya8Var.A1 || ya8Var.S2 || ((hx) m30Var.e) == null || (cd6Var = (cd6) m30Var.b) == null || !cd6Var.p() || !((hx) m30Var.e).dispatchTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y.Z0) {
            return true;
        }
        if (!this.r) {
            return super.drawChild(canvas, view, j);
        }
        h31 h31Var = h31.x;
        if (h31Var == null || view != h31Var.e) {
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
        this.y.a1.i();
        setTag(R.id.bulletin_delegate_tag, new fy(this, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ya8 ya8Var = this.y;
        ya8Var.a1.j();
        setTag(R.id.bulletin_delegate_tag, null);
        ta8 ta8Var = ya8Var.G1;
        if (ta8Var != null) {
            ohb ohbVar = ((fhb) ta8Var).d;
            ohbVar.Y0 = false;
            ohbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.o0.getLayoutParams();
        layoutParams.rightMargin = gl.M(42.0f);
        layoutParams.topMargin = gl.M(15.0f);
        super.onMeasure(i, i2);
    }
}
