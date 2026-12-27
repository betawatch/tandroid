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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ml8 extends su5 {
    public final go d;
    public final go e;
    public final ch1 f;
    public final go h;
    public final go n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ dm8 w;
    public final /* synthetic */ gvb x;
    public final /* synthetic */ fm8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml8(fm8 fm8Var, Context context, dm8 dm8Var, gvb gvbVar) {
        super(context);
        this.y = fm8Var;
        this.w = dm8Var;
        this.x = gvbVar;
        c93 c93Var = c93.f;
        this.d = new go(150L, this, c93Var);
        this.e = new go(150L, this, c93Var);
        this.f = new ch1(32, q28.m1, q28.P3);
        go goVar = new go(this);
        this.h = goVar;
        go goVar2 = new go(this);
        this.n = goVar2;
        goVar.g = 500L;
        goVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        gob gobVar;
        TL_stories.StoryItem storyItem2;
        int i;
        TLRPC.UserFull c2;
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
        fvb fvbVar;
        fvb fvbVar2;
        fm8 fm8Var = this.y;
        float f13 = fm8Var.m1;
        kl8 kl8Var = fm8Var.N0;
        s50 s50Var = fm8Var.q2;
        em8 em8Var = fm8Var.s1;
        gn gnVar = fm8Var.I0;
        if (gnVar.D() || ((em8Var.e && s50Var.a) || (em8Var.f && s50Var.a))) {
            fm8 fm8Var2 = em8Var.k;
            TL_stories.PeerStories peerStories = fm8Var2.Y0;
            gvb gvbVar = fm8Var2.n0;
            if (peerStories == null && (peerStories = fm8Var2.w1.x(fm8Var2.f1)) == null && (c2 = wp7.w1(fm8Var2.g2).c2(fm8Var2.f1)) != null) {
                peerStories = c2.stories;
            }
            if (fm8Var2.o1 && (storyItem2 = em8Var.a) != null && peerStories != null && ((!epb.v(storyItem2) && ((i = em8Var.a.id) > peerStories.max_read_id || i > fm8Var2.w1.f.get(fm8Var2.f1, 0))) || fm8Var2.g1)) {
                TL_stories.PeerStories peerStories2 = gvbVar.T0;
                nob nobVar = fm8Var2.w1;
                if (peerStories2 == null) {
                    long j = fm8Var2.f1;
                    TL_stories.StoryItem storyItem3 = em8Var.a;
                    TL_stories.PeerStories x = nobVar.x(j);
                    if (x == null) {
                        x = nobVar.y(j);
                    }
                    if (nobVar.X(x, storyItem3, false)) {
                        gvbVar.f1 = true;
                    }
                } else if (nobVar.X(peerStories2, em8Var.a, true)) {
                    gvbVar.f1 = true;
                }
            } else if (fm8Var2.o1 && (storyItem = em8Var.a) != null && (gobVar = gvbVar.R0) != null && gobVar.r(storyItem.id)) {
                gvbVar.f1 = true;
            }
        }
        hideInterfaceAlpha = fm8Var.getHideInterfaceAlpha();
        if (em8Var.e) {
            fvb fvbVar3 = (fvb) s50Var.c;
            if (fvbVar3 != null) {
                i2 = Utilities.i(fvbVar3.getPlaybackProgress(fm8Var.v2), 1.0f, 0.0f);
                if (s50Var.a && kl8Var != null) {
                    kl8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (fm8Var.v1 || !fm8Var.o1 || fm8Var.x1 || fm8Var.y1 || fm8Var.z1 || !gnVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(fm8Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = fm8Var.B0;
            if (j2 == 0 || fm8Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (fm8Var.A0 <= 0 && currentTimeMillis - j2 > 0 && kl8Var != null) {
                    kl8Var.e();
                }
                fm8Var.A0 = (currentTimeMillis - fm8Var.B0) + fm8Var.A0;
            }
            fm8Var.B0 = currentTimeMillis;
            i2 = Utilities.i(fm8Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (s50Var != null && (fvbVar2 = (fvb) s50Var.c) != null) {
            f2 = fvbVar2.currentSeek;
        }
        f2 = i2;
        if (!fm8Var.C0 && i2 == 1.0f && ((!em8Var.e || !fm8Var.N2) && !fm8Var.p2)) {
            fm8Var.C0 = true;
            post(new e28(this, (byte) 24));
        }
        gvb gvbVar2 = this.x;
        gob gobVar2 = gvbVar2.R0;
        if (gobVar2 == null || gobVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            mqh mqhVar = fm8Var.U0;
            if (mqhVar == null) {
                mqhVar = new mqh((byte) 5);
                fm8Var.U0 = mqhVar;
            }
            mqh mqhVar2 = mqhVar;
            f4 = 4.0f;
            float f14 = (1.0f - fm8Var.H3) * f * f13;
            int i7 = fm8Var.p1;
            f3 = 1.0f;
            int g = gvbVar2.R0.g();
            f5 = 2.0f;
            cm8 cm8Var = fm8Var.S0;
            f6 = 8.0f;
            hp hpVar = (hp) mqhVar2.d;
            int i8 = (g << 12) + i7;
            if (mqhVar2.a != i8) {
                mqhVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) mqhVar2.b).append((CharSequence) "/").append((CharSequence) mqhVar2.c).append((CharSequence) String.valueOf(g));
                hpVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = cm8Var.getY();
            xh0 xh0Var = cm8Var.b;
            float top = ((hpVar.e / 2.0f) + (y + xh0Var.getTop())) - 1.0f;
            xh0Var.setRightPadding((int) hpVar.c());
            canvas.translate((xh0Var.getRightDrawableWidth() + (xh0Var.getTextWidth() + (xh0Var.getLeft() + (cm8Var.getLeft() + an.M(4.0f))))) - Utilities.j(((xh0Var.getRightDrawableWidth() + xh0Var.getTextWidth()) + r0) - xh0Var.getWidth(), r0, 0), top);
            float M = an.M(8.0f);
            float M2 = an.M(2.0f);
            an.P.set(-M, -M2, hpVar.c() + M, hpVar.e + M2);
            hpVar.C = (int) (f14 * 160.0f);
            hpVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, an.M(f6) - (an.M(f6) * fm8Var.H3));
        boolean z = em8Var.e && (fvbVar = (fvb) s50Var.c) != null && fvbVar.isBuffering();
        boolean z2 = fm8Var.p2;
        boolean z3 = z2 && em8Var != null && em8Var.e && gvbVar2.o0;
        float e = fm8Var.t2.e(!z2 || z3);
        xqb xqbVar = fm8Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = fm8Var.q1;
        int i10 = fm8Var.r1;
        float f15 = (f3 - fm8Var.H3) * f13;
        TextPaint textPaint = xqbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (xqbVar.i != i9) {
                xqbVar.g = 0.0f;
                xqbVar.h = true;
            }
            xqbVar.i = i9;
            dm8 dm8Var = xqbVar.a;
            Paint paint2 = dm8Var.a;
            Paint paint3 = dm8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? an.M(f3) : an.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - an.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, an.M(f3));
            float e2 = xqbVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = an.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(an.M(3.0f), 0.0f, an.M(f3), fqd.q1(e2, 805306368));
                canvas.translate(((measuredWidth - xqbVar.f) / f5) - xqbVar.e, an.Y1(e2, an.M(f4), an.M(16.0f)));
                xqbVar.d.draw(canvas);
                canvas.restore();
                i2 = V1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + an.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float V12 = an.V1(min, an.O(f5), e2);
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
                            RectF rectF = an.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, an.V1(an.O(f5), an.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                            if (z5) {
                                boolean z6 = xqbVar.h;
                                float f17 = xqbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    xqbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        xqbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    xqbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        xqbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) uwb.C(f15, 51.0f, e, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * e)) + i6);
                            if (e2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = e;
                                rectF.left = Utilities.i(an.V1(rectF.left, an.M(5.0f) + (i12 * i4), e2), i4 - an.M(5.0f), an.M(5.0f));
                                rectF.right = Utilities.i(an.V1(rectF.right, ((i12 + 1) * i4) - an.M(5.0f), e2), i4 - an.M(5.0f), an.M(5.0f));
                            } else {
                                f7 = e;
                            }
                            canvas.drawRoundRect(rectF, V12, V12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = an.P;
                        rectF2.set(M5, 0.0f, f10, an.V1(an.O(f5), an.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                        if (e2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(an.V1(rectF2.left, an.M(5.0f) + (i13 * i4), e2), i4 - an.M(5.0f), an.M(5.0f));
                            rectF2.right = Utilities.i(an.V1(rectF2.right, ((i13 + 1) * i4) - an.M(5.0f), e2), i4 - an.M(5.0f), an.M(5.0f));
                        }
                        rectF2.right = an.V1(rectF2.left, rectF2.right, f11);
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
    
        if (((fvb) r2.c).paused != false) goto L95;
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
        dm8 dm8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        s24 s24Var;
        lka lkaVar;
        boolean z2;
        float f6;
        boolean z3;
        go goVar;
        boolean D;
        eb5 eb5Var;
        fvb fvbVar;
        mrb mrbVar;
        Canvas canvas2 = canvas;
        fm8 fm8Var = this.y;
        ml8 ml8Var = fm8Var.G0;
        kl8 kl8Var = fm8Var.N0;
        em8 em8Var = fm8Var.s1;
        gn gnVar = fm8Var.I0;
        s50 s50Var = fm8Var.q2;
        ql8 ql8Var = fm8Var.o0;
        if (!fm8Var.o1) {
            fm8Var.S0.a.getImageReceiver().u0(true, true);
        }
        boolean z4 = fm8Var.G2;
        dm8 dm8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(fr2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((gz) s50Var.e) != null || (kl8Var != null && (((mrbVar = kl8Var.b) != null && (mrbVar.x || mrbVar.s)) || kl8Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            yt8 yt8Var = fm8Var.B2;
            if (yt8Var.n) {
                canvas2.save();
                float f7 = yt8Var.O;
                float f8 = yt8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, yt8Var.o + yt8Var.s, yt8Var.p + yt8Var.t);
                float f10 = yt8Var.o;
                float f11 = yt8Var.J;
                float f12 = yt8Var.A;
                canvas2.translate((f11 * f12) + f10, (yt8Var.K * f12) + yt8Var.p);
            }
            if (((gz) s50Var.e) != null) {
                if (s50Var.a || ((wm6) s50Var.b) != null) {
                    if (!gnVar.A()) {
                        dm8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        dm8Var2.f.draw(canvas2);
                    }
                    gnVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    gnVar.g(canvas2);
                    if (fm8Var.o1) {
                        gvb gvbVar = this.x;
                        boolean z5 = gvbVar.a;
                        if (z5 && (fvbVar = (fvb) s50Var.c) != null && fvbVar.paused && fvbVar.playerStubBitmap != null && fvbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((fvb) s50Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((fvb) s50Var.c).playerStubBitmap.getHeight());
                            fvb fvbVar2 = (fvb) s50Var.c;
                            canvas2.drawBitmap(fvbVar2.playerStubBitmap, 0.0f, 0.0f, fvbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (eb5Var = fm8Var.k3) != null && canvas2 == eb5Var.s;
                            if (!z5 || (fm8Var.F0 && !gvbVar.K0 && !z6)) {
                                ((gz) s50Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = fm8Var.C2;
                    go goVar2 = this.h;
                    goVar = this.n;
                    if (z3) {
                        goVar2.f(true, f6);
                        goVar.f(true, f6);
                    }
                    if (em8Var.f) {
                        wm6 wm6Var = (wm6) s50Var.b;
                        if (wm6Var != null) {
                            if (!s50Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (em8Var.e) {
                        if (((gz) s50Var.e) != null) {
                            fvb fvbVar3 = (fvb) s50Var.c;
                            if (fvbVar3 != null) {
                                if (s50Var.a) {
                                    if (fvbVar3.progress == 0.0f) {
                                        if (fvbVar3 != null) {
                                            if (fvbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    D = true;
                                }
                            }
                        }
                        D = false;
                    } else {
                        D = gnVar.D();
                    }
                    goVar2.f(false, (fm8Var.o1 || D || em8Var.b != null) ? 0.0f : 1.0f);
                    goVar.f(false, goVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (goVar.c > 0.0f) {
                        RectF rectF = an.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (goVar.c * 255.0f);
                        ch1 ch1Var = this.f;
                        ch1Var.a.setAlpha(i);
                        ch1Var.c.setAlpha(i);
                        ch1Var.f = getMeasuredWidth() << 1;
                        ch1Var.n = 1.3f;
                        ch1Var.a(an.M(10.0f), canvas2, rectF, this);
                    }
                    fm8Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (em8Var.d) {
                canvas2.drawColor(fr2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = fm8Var.C2;
                go goVar22 = this.h;
                goVar = this.n;
                if (z3) {
                }
                if (em8Var.f) {
                }
                goVar22.f(false, (fm8Var.o1 || D || em8Var.b != null) ? 0.0f : 1.0f);
                goVar.f(false, goVar22.c == 1.0f ? 1.0f : 0.0f);
                if (goVar.c > 0.0f) {
                }
                fm8Var.C2 = false;
            } else {
                if (!gnVar.A()) {
                    dm8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    dm8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                gnVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                gnVar.g(canvas2);
                canvas2.restore();
                z3 = fm8Var.C2;
                go goVar222 = this.h;
                goVar = this.n;
                if (z3) {
                }
                if (em8Var.f) {
                }
                goVar222.f(false, (fm8Var.o1 || D || em8Var.b != null) ? 0.0f : 1.0f);
                goVar.f(false, goVar222.c == 1.0f ? 1.0f : 0.0f);
                if (goVar.c > 0.0f) {
                }
                fm8Var.C2 = false;
            }
        }
        if (ql8Var.getAlpha() > 0.0f) {
            if (ql8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                dm8Var = dm8Var2;
            } else {
                dm8Var = dm8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ql8Var.getMeasuredWidth(), ql8Var.getMeasuredHeight(), (int) (ql8Var.getAlpha() * 255.0f), 31);
            }
            kl8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            dm8Var = dm8Var2;
        }
        if (!fm8Var.D0 && gnVar.D()) {
            fm8Var.D0 = true;
            fm8Var.invalidate();
        }
        hideInterfaceAlpha = fm8Var.getHideInterfaceAlpha();
        Drawable drawable = dm8Var.d;
        Paint paint = dm8Var.c;
        Drawable drawable2 = dm8Var.e;
        drawable.setAlpha(q28.d4);
        dm8Var.d.draw(canvas2);
        if (fm8Var.g1 || !fm8Var.b2 || ql8Var.getVisibility() == 0) {
            if (ql8Var.getVisibility() == 0) {
                int M = an.M(72.0f);
                int top = ql8Var.getTop() + ((int) (ql8Var.getTextTop() - an.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / an.M(60.0f) > 0.0f && ql8Var.z0 && ql8Var.u0.getBottom() - ql8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (ql8Var.getTop() + ((int) (ql8Var.getMaxTop() - an.M(24.0f))))) / an.M(60.0f) > 0.0f) {
                        fm8Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (fm8Var.L2) {
                    fm8Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (ql8Var.getTop() + ((int) (ql8Var.getMaxTop() - an.M(24.0f))))) / an.M(60.0f) > 0.0f) {
                        fm8Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (ql8Var.getProgressToBlackout() == 0.0f) {
                        fm8Var.K2 = r15;
                    }
                }
                float f13 = this.e.f(r15, fm8Var.K2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(fr2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !em8Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(fr2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || ql8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (ql8Var.w0) {
                        ql8Var.w0 = r15;
                        ql8Var.invalidate();
                    }
                    if (ql8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (ql8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(ql8Var.getX(), ql8Var.getY() - ql8Var.getScrollY());
                    ql8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (ql8Var.w0 != z7) {
                    ql8Var.w0 = z7;
                    ql8Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = fm8Var.Q0;
                if (f4 != 0.0f || (lkaVar = fm8Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = fm8Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    mka mkaVar = lkaVar.f;
                    ImageReceiver imageReceiver = lkaVar.a;
                    imageReceiver.h0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (lkaVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        lkaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = mkaVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (an.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (an.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (mkaVar.N / 2.0f), (imageReceiver.w() - (an.M(8.0f) * f15)) - lkaVar.c.getHeight());
                        lkaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!fm8Var.k2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (fm8Var.o1) {
                    boolean z8 = (ql8Var.getVisibility() == 0 && (fm8Var.K2 || ql8Var.z0)) ? z : r15;
                    fm8Var.N2 = (ql8Var.getVisibility() != 0 || ql8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    gvb gvbVar2 = ((xub) fm8Var.u1).d;
                    gvbVar2.O0 = z8;
                    gvbVar2.U();
                    ((xub) fm8Var.u1).d.p1 = fm8Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                s24Var = fm8Var.O0;
                if (s24Var == null) {
                    s24Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!em8Var.f) {
                int M2 = an.M(fm8Var.b2 ? 56.0f : 110.0f);
                if ((fm8Var.g1 || !fm8Var.b2) && ql8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, ml8Var.getMeasuredHeight() - M2, getMeasuredWidth(), ml8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = fm8Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!fm8Var.k2) {
        }
        this.d.f(r15, f5);
        if (fm8Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        s24Var = fm8Var.O0;
        if (s24Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wm6 wm6Var;
        fm8 fm8Var = this.y;
        s50 s50Var = fm8Var.q2;
        if (!fm8Var.o1 || fm8Var.G2 || ((gz) s50Var.e) == null || (wm6Var = (wm6) s50Var.b) == null || !wm6Var.p() || !((gz) s50Var.e).dispatchTouchEvent(motionEvent)) {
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
        p51 p51Var = p51.x;
        if (p51Var == null || view != p51Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new i00(this, (byte) 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fm8 fm8Var = this.y;
        fm8Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        bm8 bm8Var = fm8Var.u1;
        if (bm8Var != null) {
            gvb gvbVar = ((xub) bm8Var).d;
            gvbVar.b1 = false;
            gvbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = an.M(42.0f);
        layoutParams.topMargin = an.M(15.0f);
        super.onMeasure(i, i2);
    }
}
