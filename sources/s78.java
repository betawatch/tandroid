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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class s78 extends rj5 {
    public final lm d;
    public final lm e;
    public final he1 f;
    public final lm h;
    public final lm n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ k88 w;
    public final /* synthetic */ cfb x;
    public final /* synthetic */ m88 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s78(m88 m88Var, Context context, k88 k88Var, cfb cfbVar) {
        super(context);
        this.y = m88Var;
        this.w = k88Var;
        this.x = cfbVar;
        t43 t43Var = t43.f;
        this.d = new lm(150L, this, t43Var);
        this.e = new lm(150L, this, t43Var);
        this.f = new he1(32, ep7.m1, ep7.O3);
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
        l8b l8bVar;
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
        int i3;
        float f6;
        float f7;
        float f8;
        int i4;
        int i5;
        float f9;
        float f10;
        Paint paint;
        int i6;
        float f11;
        bfb bfbVar;
        bfb bfbVar2;
        m88 m88Var = this.y;
        float f12 = m88Var.s1;
        q78 q78Var = m88Var.T0;
        c30 c30Var = m88Var.w2;
        l88 l88Var = m88Var.y1;
        ml mlVar = m88Var.O0;
        if (mlVar.E() || ((l88Var.e && c30Var.a) || (l88Var.f && c30Var.a))) {
            m88 m88Var2 = l88Var.k;
            TL_stories.PeerStories peerStories = m88Var2.e1;
            cfb cfbVar = m88Var2.t0;
            if (peerStories == null && (peerStories = m88Var2.C1.x(m88Var2.l1)) == null && (Y1 = ce7.s1(m88Var2.m2).Y1(m88Var2.l1)) != null) {
                peerStories = Y1.stories;
            }
            if (m88Var2.u1 && (storyItem2 = l88Var.a) != null && peerStories != null && ((!i9b.v(storyItem2) && ((i = l88Var.a.id) > peerStories.max_read_id || i > m88Var2.C1.f.get(m88Var2.l1, 0))) || m88Var2.m1)) {
                TL_stories.PeerStories peerStories2 = cfbVar.Q0;
                s8b s8bVar = m88Var2.C1;
                if (peerStories2 == null) {
                    long j = m88Var2.l1;
                    TL_stories.StoryItem storyItem3 = l88Var.a;
                    TL_stories.PeerStories x = s8bVar.x(j);
                    if (x == null) {
                        x = s8bVar.y(j);
                    }
                    if (s8bVar.X(x, storyItem3, false)) {
                        cfbVar.c1 = true;
                    }
                } else if (s8bVar.X(peerStories2, l88Var.a, true)) {
                    cfbVar.c1 = true;
                }
            } else if (m88Var2.u1 && (storyItem = l88Var.a) != null && (l8bVar = cfbVar.O0) != null && l8bVar.r(storyItem.id)) {
                cfbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = m88Var.getHideInterfaceAlpha();
        if (l88Var.e) {
            bfb bfbVar3 = (bfb) c30Var.c;
            if (bfbVar3 != null) {
                i2 = Utilities.i(bfbVar3.getPlaybackProgress(m88Var.B2), 1.0f, 0.0f);
                if (c30Var.a && q78Var != null) {
                    q78Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (m88Var.B1 || !m88Var.u1 || m88Var.D1 || m88Var.E1 || m88Var.F1 || !mlVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(m88Var.G0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = m88Var.H0;
            if (j2 == 0 || m88Var.T2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (m88Var.G0 <= 0 && currentTimeMillis - j2 > 0 && q78Var != null) {
                    q78Var.e();
                }
                m88Var.G0 = (currentTimeMillis - m88Var.H0) + m88Var.G0;
            }
            m88Var.H0 = currentTimeMillis;
            i2 = Utilities.i(m88Var.G0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (c30Var != null && (bfbVar2 = (bfb) c30Var.c) != null) {
            f2 = bfbVar2.currentSeek;
        }
        f2 = i2;
        byte b = 3;
        if (!m88Var.I0 && i2 == 1.0f && ((!l88Var.e || !m88Var.T2) && !m88Var.v2)) {
            m88Var.I0 = true;
            post(new h58(this, b));
        }
        cfb cfbVar2 = this.x;
        l8b l8bVar2 = cfbVar2.O0;
        if (l8bVar2 == null || l8bVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
        } else {
            vnf vnfVar = m88Var.a1;
            if (vnfVar == null) {
                vnfVar = new vnf((byte) 3);
                m88Var.a1 = vnfVar;
            }
            float f13 = f * f12 * (1.0f - m88Var.N3);
            int i7 = m88Var.v1;
            f3 = 1.0f;
            int g = cfbVar2.O0.g();
            f4 = 4.0f;
            j88 j88Var = m88Var.Y0;
            f5 = 2.0f;
            gn gnVar = (gn) vnfVar.d;
            int i8 = (g << 12) + i7;
            if (vnfVar.a != i8) {
                vnfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) vnfVar.b).append((CharSequence) "/").append((CharSequence) vnfVar.c).append((CharSequence) String.valueOf(g));
                gnVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = j88Var.getY();
            ff0 ff0Var = j88Var.b;
            float top = ((gnVar.e / 2.0f) + (y + ff0Var.getTop())) - 1.0f;
            ff0Var.setRightPadding((int) gnVar.c());
            canvas.translate((ff0Var.getRightDrawableWidth() + (ff0Var.getTextWidth() + (ff0Var.getLeft() + (j88Var.getLeft() + gl.M(4.0f))))) - Utilities.j(((ff0Var.getRightDrawableWidth() + ff0Var.getTextWidth()) + r0) - ff0Var.getWidth(), r0, 0), top);
            float M = gl.M(8.0f);
            float M2 = gl.M(2.0f);
            gl.P.set(-M, -M2, gnVar.c() + M, gnVar.e + M2);
            gnVar.C = (int) (f13 * 160.0f);
            gnVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, gl.M(8.0f) - (gl.M(8.0f) * m88Var.N3));
        boolean z = l88Var.e && (bfbVar = (bfb) c30Var.c) != null && bfbVar.isBuffering();
        boolean z2 = m88Var.v2;
        boolean z3 = z2 && l88Var != null && l88Var.e && cfbVar2.l0;
        float d = m88Var.z2.d(!z2 || z3);
        tab tabVar = m88Var.Z0;
        int measuredWidth = getMeasuredWidth();
        int i9 = m88Var.w1;
        int i10 = m88Var.x1;
        float f14 = (f3 - m88Var.N3) * f12;
        TextPaint textPaint = tabVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (tabVar.i != i9) {
                tabVar.g = 0.0f;
                tabVar.h = true;
            }
            tabVar.i = i9;
            k88 k88Var = tabVar.a;
            Paint paint2 = k88Var.a;
            Paint paint3 = k88Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? gl.M(f3) : gl.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - gl.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, gl.M(f3));
            float d2 = tabVar.b.d(z3);
            if (d2 > 0.0f) {
                float S1 = gl.S1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(f3), pqb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - tabVar.f) / f5) - tabVar.e, gl.V1(d2, gl.M(f4), gl.M(16.0f)));
                tabVar.d.draw(canvas);
                canvas.restore();
                i2 = S1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + gl.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f15 = M5 + M4;
                    if (f15 >= 0.0f && f14 > 0.0f) {
                        float S12 = gl.S1(min, gl.O(f5), d2);
                        if (i11 > i9 || i11 != i9) {
                            f6 = d;
                            f7 = min;
                            f8 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            f9 = f15;
                            f10 = f3;
                        } else {
                            f7 = min;
                            RectF rectF = gl.P;
                            f8 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f15, gl.S1(gl.O(f5), gl.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = tabVar.h;
                                float f16 = tabVar.g;
                                if (z6) {
                                    f11 = f16 + 0.026666667f;
                                    tabVar.g = f11;
                                    if (f11 > 0.5f) {
                                        tabVar.h = false;
                                    }
                                } else {
                                    f11 = f16 - 0.026666667f;
                                    tabVar.g = f11;
                                    if (f11 < -0.5f) {
                                        tabVar.h = true;
                                    }
                                }
                                f9 = f15;
                                i6 = (int) mqb.C(f14, 51.0f, d, f11);
                            } else {
                                f9 = f15;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f14 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f6 = d;
                                rectF.left = Utilities.i(gl.S1(rectF.left, gl.M(5.0f) + (i12 * i4), d2), i4 - gl.M(5.0f), gl.M(5.0f));
                                rectF.right = Utilities.i(gl.S1(rectF.right, ((i12 + 1) * i4) - gl.M(5.0f), d2), i4 - gl.M(5.0f), gl.M(5.0f));
                            } else {
                                f6 = d;
                            }
                            canvas.drawRoundRect(rectF, S12, S12, paint2);
                            f10 = f8;
                        }
                        RectF rectF2 = gl.P;
                        rectF2.set(M5, 0.0f, f9, gl.S1(gl.O(f5), gl.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(gl.S1(rectF2.left, gl.M(5.0f) + (i13 * i4), d2), i4 - gl.M(5.0f), gl.M(5.0f));
                            rectF2.right = Utilities.i(gl.S1(rectF2.right, ((i13 + 1) * i4) - gl.M(5.0f), d2), i4 - gl.M(5.0f), gl.M(5.0f));
                        }
                        rectF2.right = gl.S1(rectF2.left, rectF2.right, f10);
                        if (i11 <= i9) {
                            paint3.setAlpha((int) (f14 * 255.0f * f6));
                            paint = paint3;
                        } else {
                            paint2.setAlpha((int) (85.0f * f14 * f6));
                            paint = paint2;
                        }
                        canvas.drawRoundRect(rectF2, S12, S12, paint);
                        i11++;
                        min = f7;
                        i2 = f8;
                        measuredWidth = i4;
                        i10 = i5;
                        d = f6;
                    }
                }
                f6 = d;
                f7 = min;
                f8 = i2;
                i4 = measuredWidth;
                i5 = i10;
                i11++;
                min = f7;
                i2 = f8;
                measuredWidth = i4;
                i10 = i5;
                d = f6;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:227:0x01d0, code lost:
    
        if (((bfb) r2.c).paused != false) goto L95;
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
        k88 k88Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        cw3 cw3Var;
        r5a r5aVar;
        boolean z2;
        float f5;
        boolean z3;
        lm lmVar;
        boolean E;
        o05 o05Var;
        bfb bfbVar;
        jbb jbbVar;
        Canvas canvas2 = canvas;
        m88 m88Var = this.y;
        s78 s78Var = m88Var.M0;
        q78 q78Var = m88Var.T0;
        l88 l88Var = m88Var.y1;
        ml mlVar = m88Var.O0;
        c30 c30Var = m88Var.w2;
        w78 w78Var = m88Var.u0;
        if (!m88Var.u1) {
            m88Var.Y0.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = m88Var.M2;
        k88 k88Var2 = this.w;
        if (z4) {
            canvas2.drawColor(en2.f(0.2f, -16777216, -1));
        } else {
            if (((ix) c30Var.e) != null || (q78Var != null && (((jbbVar = q78Var.b) != null && (jbbVar.x || jbbVar.s)) || q78Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            fg8 fg8Var = m88Var.H2;
            if (fg8Var.n) {
                canvas2.save();
                float f6 = fg8Var.O;
                float f7 = fg8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, fg8Var.o + fg8Var.s, fg8Var.p + fg8Var.t);
                float f9 = fg8Var.o;
                float f10 = fg8Var.J;
                float f11 = fg8Var.A;
                canvas2.translate((f10 * f11) + f9, (fg8Var.K * f11) + fg8Var.p);
            }
            if (((ix) c30Var.e) != null) {
                if (c30Var.a || ((ab6) c30Var.b) != null) {
                    if (!mlVar.B()) {
                        k88Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        k88Var2.f.draw(canvas2);
                    }
                    mlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    mlVar.h(canvas2, null);
                    if (m88Var.u1) {
                        cfb cfbVar = this.x;
                        boolean z5 = cfbVar.a;
                        if (z5 && (bfbVar = (bfb) c30Var.c) != null && bfbVar.paused && bfbVar.playerStubBitmap != null && bfbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((bfb) c30Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((bfb) c30Var.c).playerStubBitmap.getHeight());
                            bfb bfbVar2 = (bfb) c30Var.c;
                            canvas2.drawBitmap(bfbVar2.playerStubBitmap, 0.0f, 0.0f, bfbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (o05Var = m88Var.q3) != null && canvas2 == o05Var.s;
                            if (!z5 || (m88Var.L0 && !cfbVar.H0 && !z6)) {
                                ((ix) c30Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = m88Var.I2;
                    lm lmVar2 = this.h;
                    lmVar = this.n;
                    if (z3) {
                        lmVar2.e(true, f5);
                        lmVar.e(true, f5);
                    }
                    if (l88Var.f) {
                        ab6 ab6Var = (ab6) c30Var.b;
                        if (ab6Var != null) {
                            if (!c30Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (l88Var.e) {
                        if (((ix) c30Var.e) != null) {
                            bfb bfbVar3 = (bfb) c30Var.c;
                            if (bfbVar3 != null) {
                                if (c30Var.a) {
                                    if (bfbVar3.progress == 0.0f) {
                                        if (bfbVar3 != null) {
                                            if (bfbVar3.isBuffering()) {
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
                    lmVar2.e(false, (m88Var.u1 || E || l88Var.b != null) ? 0.0f : 1.0f);
                    lmVar.e(false, lmVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (lmVar.c > 0.0f) {
                        RectF rectF = gl.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (lmVar.c * 255.0f);
                        he1 he1Var = this.f;
                        he1Var.a.setAlpha(i);
                        he1Var.c.setAlpha(i);
                        he1Var.f = getMeasuredWidth() << 1;
                        he1Var.n = 1.3f;
                        he1Var.a(gl.M(10.0f), canvas2, rectF, this);
                    }
                    m88Var.I2 = false;
                } else {
                    invalidate();
                }
            }
            if (l88Var.d) {
                canvas2.drawColor(en2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = m88Var.I2;
                lm lmVar22 = this.h;
                lmVar = this.n;
                if (z3) {
                }
                if (l88Var.f) {
                }
                lmVar22.e(false, (m88Var.u1 || E || l88Var.b != null) ? 0.0f : 1.0f);
                lmVar.e(false, lmVar22.c == 1.0f ? 1.0f : 0.0f);
                if (lmVar.c > 0.0f) {
                }
                m88Var.I2 = false;
            } else {
                if (!mlVar.B()) {
                    k88Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    k88Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                mlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                mlVar.h(canvas2, null);
                canvas2.restore();
                z3 = m88Var.I2;
                lm lmVar222 = this.h;
                lmVar = this.n;
                if (z3) {
                }
                if (l88Var.f) {
                }
                lmVar222.e(false, (m88Var.u1 || E || l88Var.b != null) ? 0.0f : 1.0f);
                lmVar.e(false, lmVar222.c == 1.0f ? 1.0f : 0.0f);
                if (lmVar.c > 0.0f) {
                }
                m88Var.I2 = false;
            }
        }
        if (w78Var.getAlpha() > 0.0f) {
            if (w78Var.getAlpha() == 1.0f) {
                canvas2.save();
                k88Var = k88Var2;
                z2 = false;
            } else {
                z2 = false;
                k88Var = k88Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, w78Var.getMeasuredWidth(), w78Var.getMeasuredHeight(), (int) (w78Var.getAlpha() * 255.0f), 31);
            }
            q78Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            k88Var = k88Var2;
            r15 = 0;
        }
        if (!m88Var.J0 && mlVar.E()) {
            m88Var.J0 = true;
            m88Var.invalidate();
        }
        hideInterfaceAlpha = m88Var.getHideInterfaceAlpha();
        Drawable drawable = k88Var.d;
        Paint paint = k88Var.c;
        Drawable drawable2 = k88Var.e;
        drawable.setAlpha(ep7.d4);
        k88Var.d.draw(canvas2);
        if (m88Var.m1 || !m88Var.h2 || w78Var.getVisibility() == 0) {
            if (w78Var.getVisibility() == 0) {
                int M = gl.M(72.0f);
                int top = w78Var.getTop() + ((int) (w78Var.getTextTop() - gl.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / gl.M(60.0f) > 0.0f && w78Var.w0 && w78Var.r0.getBottom() - w78Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (w78Var.getTop() + ((int) (w78Var.getMaxTop() - gl.M(24.0f))))) / gl.M(60.0f) > 0.0f) {
                        m88Var.Q2 = true;
                    }
                    f = 0.0f;
                } else if (m88Var.R2) {
                    m88Var.R2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (w78Var.getTop() + ((int) (w78Var.getMaxTop() - gl.M(24.0f))))) / gl.M(60.0f) > 0.0f) {
                        m88Var.Q2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (w78Var.getProgressToBlackout() == 0.0f) {
                        m88Var.Q2 = r15;
                    }
                }
                float e = this.e.e(r15, m88Var.Q2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(en2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !l88Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(en2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || w78Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (w78Var.t0) {
                        w78Var.t0 = r15;
                        w78Var.invalidate();
                    }
                    if (w78Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (w78Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(w78Var.getX(), w78Var.getY() - w78Var.getScrollY());
                    w78Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (w78Var.t0 != z7) {
                    w78Var.t0 = z7;
                    w78Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = m88Var.W0;
                if (f3 != 0.0f || (r5aVar = m88Var.V0) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = m88Var.k3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    s5a s5aVar = r5aVar.f;
                    ImageReceiver imageReceiver = r5aVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (r5aVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        r5aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = s5aVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (gl.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (gl.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (s5aVar.K / 2.0f), (imageReceiver.x() - (gl.M(8.0f) * f13)) - r5aVar.c.getHeight());
                        r5aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !m88Var.q2 ? f4 : 0.0f);
                if (m88Var.u1) {
                    boolean z8 = (w78Var.getVisibility() == 0 && (m88Var.Q2 || w78Var.w0)) ? z : r15;
                    m88Var.T2 = (w78Var.getVisibility() != 0 || w78Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    cfb cfbVar2 = ((teb) m88Var.A1).d;
                    cfbVar2.L0 = z8;
                    cfbVar2.U();
                    ((teb) m88Var.A1).d.m1 = m88Var.T2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                cw3Var = m88Var.U0;
                if (cw3Var == null) {
                    cw3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!l88Var.f) {
                int M2 = gl.M(m88Var.h2 ? 56.0f : 110.0f);
                if ((m88Var.m1 || !m88Var.h2) && w78Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, s78Var.getMeasuredHeight() - M2, getMeasuredWidth(), s78Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = m88Var.W0;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !m88Var.q2 ? f4 : 0.0f);
        if (m88Var.u1) {
        }
        if (f2 <= 0.0f) {
        }
        cw3Var = m88Var.U0;
        if (cw3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ab6 ab6Var;
        m88 m88Var = this.y;
        c30 c30Var = m88Var.w2;
        if (!m88Var.u1 || m88Var.M2 || ((ix) c30Var.e) == null || (ab6Var = (ab6) c30Var.b) == null || !ab6Var.p() || !((ix) c30Var.e).dispatchTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y.T0) {
            return true;
        }
        if (!this.r) {
            return super.drawChild(canvas, view, j);
        }
        w21 w21Var = w21.x;
        if (w21Var == null || view != w21Var.e) {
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
        this.y.U0.i();
        setTag(R.id.bulletin_delegate_tag, new s10(this, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m88 m88Var = this.y;
        m88Var.U0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        i88 i88Var = m88Var.A1;
        if (i88Var != null) {
            cfb cfbVar = ((teb) i88Var).d;
            cfbVar.Y0 = false;
            cfbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.i0.getLayoutParams();
        layoutParams.rightMargin = gl.M(42.0f);
        layoutParams.topMargin = gl.M(15.0f);
        super.onMeasure(i, i2);
    }
}
