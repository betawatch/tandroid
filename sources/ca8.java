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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ca8 extends tl5 {
    public final lm d;
    public final lm e;
    public final te1 f;
    public final lm h;
    public final lm n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ va8 w;
    public final /* synthetic */ nhb x;
    public final /* synthetic */ xa8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca8(xa8 xa8Var, Context context, va8 va8Var, nhb nhbVar) {
        super(context);
        this.y = xa8Var;
        this.w = va8Var;
        this.x = nhbVar;
        q53 q53Var = q53.f;
        this.d = new lm(150L, this, q53Var);
        this.e = new lm(150L, this, q53Var);
        this.f = new te1(32, nr7.m1, nr7.O3);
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
        wab wabVar;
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
        mhb mhbVar;
        mhb mhbVar2;
        xa8 xa8Var = this.y;
        float f13 = xa8Var.y1;
        aa8 aa8Var = xa8Var.Z0;
        m30 m30Var = xa8Var.C2;
        wa8 wa8Var = xa8Var.E1;
        ml mlVar = xa8Var.U0;
        if (mlVar.E() || ((wa8Var.e && m30Var.a) || (wa8Var.f && m30Var.a))) {
            xa8 xa8Var2 = wa8Var.k;
            TL_stories.PeerStories peerStories = xa8Var2.k1;
            nhb nhbVar = xa8Var2.z0;
            if (peerStories == null && (peerStories = xa8Var2.I1.x(xa8Var2.r1)) == null && (Y1 = fg7.s1(xa8Var2.s2).Y1(xa8Var2.r1)) != null) {
                peerStories = Y1.stories;
            }
            if (xa8Var2.A1 && (storyItem2 = wa8Var.a) != null && peerStories != null && ((!tbb.v(storyItem2) && ((i = wa8Var.a.id) > peerStories.max_read_id || i > xa8Var2.I1.f.get(xa8Var2.r1, 0))) || xa8Var2.s1)) {
                TL_stories.PeerStories peerStories2 = nhbVar.Q0;
                dbb dbbVar = xa8Var2.I1;
                if (peerStories2 == null) {
                    long j = xa8Var2.r1;
                    TL_stories.StoryItem storyItem3 = wa8Var.a;
                    TL_stories.PeerStories x = dbbVar.x(j);
                    if (x == null) {
                        x = dbbVar.y(j);
                    }
                    if (dbbVar.X(x, storyItem3, false)) {
                        nhbVar.c1 = true;
                    }
                } else if (dbbVar.X(peerStories2, wa8Var.a, true)) {
                    nhbVar.c1 = true;
                }
            } else if (xa8Var2.A1 && (storyItem = wa8Var.a) != null && (wabVar = nhbVar.O0) != null && wabVar.r(storyItem.id)) {
                nhbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = xa8Var.getHideInterfaceAlpha();
        if (wa8Var.e) {
            mhb mhbVar3 = (mhb) m30Var.c;
            if (mhbVar3 != null) {
                i2 = Utilities.i(mhbVar3.getPlaybackProgress(xa8Var.H2), 1.0f, 0.0f);
                if (m30Var.a && aa8Var != null) {
                    aa8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (xa8Var.H1 || !xa8Var.A1 || xa8Var.J1 || xa8Var.K1 || xa8Var.L1 || !mlVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(xa8Var.M0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = xa8Var.N0;
            if (j2 == 0 || xa8Var.Z2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (xa8Var.M0 <= 0 && currentTimeMillis - j2 > 0 && aa8Var != null) {
                    aa8Var.e();
                }
                xa8Var.M0 = (currentTimeMillis - xa8Var.N0) + xa8Var.M0;
            }
            xa8Var.N0 = currentTimeMillis;
            i2 = Utilities.i(xa8Var.M0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (m30Var != null && (mhbVar2 = (mhb) m30Var.c) != null) {
            f2 = mhbVar2.currentSeek;
        }
        f2 = i2;
        if (!xa8Var.O0 && i2 == 1.0f && ((!wa8Var.e || !xa8Var.Z2) && !xa8Var.B2)) {
            xa8Var.O0 = true;
            post(new a78(this, (byte) 5));
        }
        nhb nhbVar2 = this.x;
        wab wabVar2 = nhbVar2.O0;
        if (wabVar2 == null || wabVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            pqf pqfVar = xa8Var.g1;
            if (pqfVar == null) {
                pqfVar = new pqf((byte) 3);
                xa8Var.g1 = pqfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - xa8Var.T3) * f * f13;
            int i7 = xa8Var.B1;
            f3 = 1.0f;
            int g = nhbVar2.O0.g();
            f5 = 2.0f;
            ua8 ua8Var = xa8Var.e1;
            f6 = 8.0f;
            gn gnVar = (gn) pqfVar.d;
            int i8 = (g << 12) + i7;
            if (pqfVar.a != i8) {
                pqfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) pqfVar.b).append((CharSequence) "/").append((CharSequence) pqfVar.c).append((CharSequence) String.valueOf(g));
                gnVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = ua8Var.getY();
            pf0 pf0Var = ua8Var.b;
            float top = ((gnVar.e / 2.0f) + (y + pf0Var.getTop())) - 1.0f;
            pf0Var.setRightPadding((int) gnVar.c());
            canvas.translate((pf0Var.getRightDrawableWidth() + (pf0Var.getTextWidth() + (pf0Var.getLeft() + (ua8Var.getLeft() + gl.M(4.0f))))) - Utilities.j(((pf0Var.getRightDrawableWidth() + pf0Var.getTextWidth()) + r0) - pf0Var.getWidth(), r0, 0), top);
            float M = gl.M(8.0f);
            float M2 = gl.M(2.0f);
            gl.P.set(-M, -M2, gnVar.c() + M, gnVar.e + M2);
            gnVar.C = (int) (f14 * 160.0f);
            gnVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, gl.M(f6) - (gl.M(f6) * xa8Var.T3));
        boolean z = wa8Var.e && (mhbVar = (mhb) m30Var.c) != null && mhbVar.isBuffering();
        boolean z2 = xa8Var.B2;
        boolean z3 = z2 && wa8Var != null && wa8Var.e && nhbVar2.l0;
        float d = xa8Var.F2.d(!z2 || z3);
        edb edbVar = xa8Var.f1;
        int measuredWidth = getMeasuredWidth();
        int i9 = xa8Var.C1;
        int i10 = xa8Var.D1;
        float f15 = (f3 - xa8Var.T3) * f13;
        TextPaint textPaint = edbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (edbVar.i != i9) {
                edbVar.g = 0.0f;
                edbVar.h = true;
            }
            edbVar.i = i9;
            va8 va8Var = edbVar.a;
            Paint paint2 = va8Var.a;
            Paint paint3 = va8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? gl.M(f3) : gl.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - gl.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, gl.M(f3));
            float d2 = edbVar.b.d(z3);
            if (d2 > 0.0f) {
                float S1 = gl.S1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(f3), ctb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - edbVar.f) / f5) - edbVar.e, gl.V1(d2, gl.M(f4), gl.M(16.0f)));
                edbVar.d.draw(canvas);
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
                                boolean z6 = edbVar.h;
                                float f17 = edbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    edbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        edbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    edbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        edbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) nsb.C(f15, 51.0f, d, f12);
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
    
        if (((mhb) r2.c).paused != false) goto L95;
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
        va8 va8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        dx3 dx3Var;
        b8a b8aVar;
        boolean z2;
        float f5;
        boolean z3;
        lm lmVar;
        boolean E;
        h25 h25Var;
        mhb mhbVar;
        tdb tdbVar;
        Canvas canvas2 = canvas;
        xa8 xa8Var = this.y;
        ca8 ca8Var = xa8Var.S0;
        aa8 aa8Var = xa8Var.Z0;
        wa8 wa8Var = xa8Var.E1;
        ml mlVar = xa8Var.U0;
        m30 m30Var = xa8Var.C2;
        ga8 ga8Var = xa8Var.A0;
        if (!xa8Var.A1) {
            xa8Var.e1.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = xa8Var.S2;
        va8 va8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(yn2.f(0.2f, -16777216, -1));
        } else {
            if (((hx) m30Var.e) != null || (aa8Var != null && (((tdbVar = aa8Var.b) != null && (tdbVar.x || tdbVar.s)) || aa8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            ri8 ri8Var = xa8Var.N2;
            if (ri8Var.n) {
                canvas2.save();
                float f6 = ri8Var.O;
                float f7 = ri8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, ri8Var.o + ri8Var.s, ri8Var.p + ri8Var.t);
                float f9 = ri8Var.o;
                float f10 = ri8Var.J;
                float f11 = ri8Var.A;
                canvas2.translate((f10 * f11) + f9, (ri8Var.K * f11) + ri8Var.p);
            }
            if (((hx) m30Var.e) != null) {
                if (m30Var.a || ((dd6) m30Var.b) != null) {
                    if (!mlVar.B()) {
                        va8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        va8Var2.f.draw(canvas2);
                    }
                    mlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    mlVar.h(canvas2, null);
                    if (xa8Var.A1) {
                        nhb nhbVar = this.x;
                        boolean z5 = nhbVar.a;
                        if (z5 && (mhbVar = (mhb) m30Var.c) != null && mhbVar.paused && mhbVar.playerStubBitmap != null && mhbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((mhb) m30Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((mhb) m30Var.c).playerStubBitmap.getHeight());
                            mhb mhbVar2 = (mhb) m30Var.c;
                            canvas2.drawBitmap(mhbVar2.playerStubBitmap, 0.0f, 0.0f, mhbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (h25Var = xa8Var.w3) != null && canvas2 == h25Var.s;
                            if (!z5 || (xa8Var.R0 && !nhbVar.H0 && !z6)) {
                                ((hx) m30Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = xa8Var.O2;
                    lm lmVar2 = this.h;
                    lmVar = this.n;
                    if (z3) {
                        lmVar2.e(true, f5);
                        lmVar.e(true, f5);
                    }
                    if (wa8Var.f) {
                        dd6 dd6Var = (dd6) m30Var.b;
                        if (dd6Var != null) {
                            if (!m30Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (wa8Var.e) {
                        if (((hx) m30Var.e) != null) {
                            mhb mhbVar3 = (mhb) m30Var.c;
                            if (mhbVar3 != null) {
                                if (m30Var.a) {
                                    if (mhbVar3.progress == 0.0f) {
                                        if (mhbVar3 != null) {
                                            if (mhbVar3.isBuffering()) {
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
                    lmVar2.e(false, (xa8Var.A1 || E || wa8Var.b != null) ? 0.0f : 1.0f);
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
                    xa8Var.O2 = false;
                } else {
                    invalidate();
                }
            }
            if (wa8Var.d) {
                canvas2.drawColor(yn2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = xa8Var.O2;
                lm lmVar22 = this.h;
                lmVar = this.n;
                if (z3) {
                }
                if (wa8Var.f) {
                }
                lmVar22.e(false, (xa8Var.A1 || E || wa8Var.b != null) ? 0.0f : 1.0f);
                lmVar.e(false, lmVar22.c == 1.0f ? 1.0f : 0.0f);
                if (lmVar.c > 0.0f) {
                }
                xa8Var.O2 = false;
            } else {
                if (!mlVar.B()) {
                    va8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    va8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                mlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                mlVar.h(canvas2, null);
                canvas2.restore();
                z3 = xa8Var.O2;
                lm lmVar222 = this.h;
                lmVar = this.n;
                if (z3) {
                }
                if (wa8Var.f) {
                }
                lmVar222.e(false, (xa8Var.A1 || E || wa8Var.b != null) ? 0.0f : 1.0f);
                lmVar.e(false, lmVar222.c == 1.0f ? 1.0f : 0.0f);
                if (lmVar.c > 0.0f) {
                }
                xa8Var.O2 = false;
            }
        }
        if (ga8Var.getAlpha() > 0.0f) {
            if (ga8Var.getAlpha() == 1.0f) {
                canvas2.save();
                va8Var = va8Var2;
                z2 = false;
            } else {
                z2 = false;
                va8Var = va8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ga8Var.getMeasuredWidth(), ga8Var.getMeasuredHeight(), (int) (ga8Var.getAlpha() * 255.0f), 31);
            }
            aa8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            va8Var = va8Var2;
            r15 = 0;
        }
        if (!xa8Var.P0 && mlVar.E()) {
            xa8Var.P0 = true;
            xa8Var.invalidate();
        }
        hideInterfaceAlpha = xa8Var.getHideInterfaceAlpha();
        Drawable drawable = va8Var.d;
        Paint paint = va8Var.c;
        Drawable drawable2 = va8Var.e;
        drawable.setAlpha(nr7.d4);
        va8Var.d.draw(canvas2);
        if (xa8Var.s1 || !xa8Var.n2 || ga8Var.getVisibility() == 0) {
            if (ga8Var.getVisibility() == 0) {
                int M = gl.M(72.0f);
                int top = ga8Var.getTop() + ((int) (ga8Var.getTextTop() - gl.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / gl.M(60.0f) > 0.0f && ga8Var.w0 && ga8Var.r0.getBottom() - ga8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (ga8Var.getTop() + ((int) (ga8Var.getMaxTop() - gl.M(24.0f))))) / gl.M(60.0f) > 0.0f) {
                        xa8Var.W2 = true;
                    }
                    f = 0.0f;
                } else if (xa8Var.X2) {
                    xa8Var.X2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (ga8Var.getTop() + ((int) (ga8Var.getMaxTop() - gl.M(24.0f))))) / gl.M(60.0f) > 0.0f) {
                        xa8Var.W2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (ga8Var.getProgressToBlackout() == 0.0f) {
                        xa8Var.W2 = r15;
                    }
                }
                float e = this.e.e(r15, xa8Var.W2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(yn2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !wa8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(yn2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || ga8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (ga8Var.t0) {
                        ga8Var.t0 = r15;
                        ga8Var.invalidate();
                    }
                    if (ga8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (ga8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(ga8Var.getX(), ga8Var.getY() - ga8Var.getScrollY());
                    ga8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (ga8Var.t0 != z7) {
                    ga8Var.t0 = z7;
                    ga8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = xa8Var.c1;
                if (f3 != 0.0f || (b8aVar = xa8Var.b1) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = xa8Var.q3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    c8a c8aVar = b8aVar.f;
                    ImageReceiver imageReceiver = b8aVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (b8aVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        b8aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = c8aVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (gl.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (gl.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (c8aVar.K / 2.0f), (imageReceiver.x() - (gl.M(8.0f) * f13)) - b8aVar.c.getHeight());
                        b8aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !xa8Var.w2 ? f4 : 0.0f);
                if (xa8Var.A1) {
                    boolean z8 = (ga8Var.getVisibility() == 0 && (xa8Var.W2 || ga8Var.w0)) ? z : r15;
                    xa8Var.Z2 = (ga8Var.getVisibility() != 0 || ga8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    nhb nhbVar2 = ((ehb) xa8Var.G1).d;
                    nhbVar2.L0 = z8;
                    nhbVar2.U();
                    ((ehb) xa8Var.G1).d.m1 = xa8Var.Z2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                dx3Var = xa8Var.a1;
                if (dx3Var == null) {
                    dx3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!wa8Var.f) {
                int M2 = gl.M(xa8Var.n2 ? 56.0f : 110.0f);
                if ((xa8Var.s1 || !xa8Var.n2) && ga8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, ca8Var.getMeasuredHeight() - M2, getMeasuredWidth(), ca8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = xa8Var.c1;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !xa8Var.w2 ? f4 : 0.0f);
        if (xa8Var.A1) {
        }
        if (f2 <= 0.0f) {
        }
        dx3Var = xa8Var.a1;
        if (dx3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dd6 dd6Var;
        xa8 xa8Var = this.y;
        m30 m30Var = xa8Var.C2;
        if (!xa8Var.A1 || xa8Var.S2 || ((hx) m30Var.e) == null || (dd6Var = (dd6) m30Var.b) == null || !dd6Var.p() || !((hx) m30Var.e).dispatchTouchEvent(motionEvent)) {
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
        xa8 xa8Var = this.y;
        xa8Var.a1.j();
        setTag(R.id.bulletin_delegate_tag, null);
        sa8 sa8Var = xa8Var.G1;
        if (sa8Var != null) {
            nhb nhbVar = ((ehb) sa8Var).d;
            nhbVar.Y0 = false;
            nhbVar.U();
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
