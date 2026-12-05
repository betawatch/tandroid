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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class dc8 extends vm5 {
    public final um d;
    public final um e;
    public final gf1 f;
    public final um h;
    public final um n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ uc8 w;
    public final /* synthetic */ ujb x;
    public final /* synthetic */ wc8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc8(wc8 wc8Var, Context context, uc8 uc8Var, ujb ujbVar) {
        super(context);
        this.y = wc8Var;
        this.w = uc8Var;
        this.x = ujbVar;
        j63 j63Var = j63.f;
        this.d = new um(150L, this, j63Var);
        this.e = new um(150L, this, j63Var);
        this.f = new gf1(32, rt7.m1, rt7.O3);
        um umVar = new um(this);
        this.h = umVar;
        um umVar2 = new um(this);
        this.n = umVar2;
        umVar.g = 500L;
        umVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        fdb fdbVar;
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
        tjb tjbVar;
        tjb tjbVar2;
        wc8 wc8Var = this.y;
        float f13 = wc8Var.C1;
        ac8 ac8Var = wc8Var.d1;
        a40 a40Var = wc8Var.G2;
        vc8 vc8Var = wc8Var.I1;
        vl vlVar = wc8Var.Y0;
        if (vlVar.E() || ((vc8Var.e && a40Var.a) || (vc8Var.f && a40Var.a))) {
            wc8 wc8Var2 = vc8Var.k;
            TL_stories.PeerStories peerStories = wc8Var2.o1;
            ujb ujbVar = wc8Var2.D0;
            if (peerStories == null && (peerStories = wc8Var2.M1.x(wc8Var2.v1)) == null && (Y1 = kh7.s1(wc8Var2.w2).Y1(wc8Var2.v1)) != null) {
                peerStories = Y1.stories;
            }
            if (wc8Var2.E1 && (storyItem2 = vc8Var.a) != null && peerStories != null && ((!deb.v(storyItem2) && ((i = vc8Var.a.id) > peerStories.max_read_id || i > wc8Var2.M1.f.get(wc8Var2.v1, 0))) || wc8Var2.w1)) {
                TL_stories.PeerStories peerStories2 = ujbVar.Q0;
                mdb mdbVar = wc8Var2.M1;
                if (peerStories2 == null) {
                    long j = wc8Var2.v1;
                    TL_stories.StoryItem storyItem3 = vc8Var.a;
                    TL_stories.PeerStories x = mdbVar.x(j);
                    if (x == null) {
                        x = mdbVar.y(j);
                    }
                    if (mdbVar.X(x, storyItem3, false)) {
                        ujbVar.c1 = true;
                    }
                } else if (mdbVar.X(peerStories2, vc8Var.a, true)) {
                    ujbVar.c1 = true;
                }
            } else if (wc8Var2.E1 && (storyItem = vc8Var.a) != null && (fdbVar = ujbVar.O0) != null && fdbVar.r(storyItem.id)) {
                ujbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = wc8Var.getHideInterfaceAlpha();
        if (vc8Var.e) {
            tjb tjbVar3 = (tjb) a40Var.c;
            if (tjbVar3 != null) {
                i2 = Utilities.i(tjbVar3.getPlaybackProgress(wc8Var.L2), 1.0f, 0.0f);
                if (a40Var.a && ac8Var != null) {
                    ac8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (wc8Var.L1 || !wc8Var.E1 || wc8Var.N1 || wc8Var.O1 || wc8Var.P1 || !vlVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(wc8Var.Q0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = wc8Var.R0;
            if (j2 == 0 || wc8Var.d3) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (wc8Var.Q0 <= 0 && currentTimeMillis - j2 > 0 && ac8Var != null) {
                    ac8Var.e();
                }
                wc8Var.Q0 = (currentTimeMillis - wc8Var.R0) + wc8Var.Q0;
            }
            wc8Var.R0 = currentTimeMillis;
            i2 = Utilities.i(wc8Var.Q0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (a40Var != null && (tjbVar2 = (tjb) a40Var.c) != null) {
            f2 = tjbVar2.currentSeek;
        }
        f2 = i2;
        if (!wc8Var.S0 && i2 == 1.0f && ((!vc8Var.e || !wc8Var.d3) && !wc8Var.F2)) {
            wc8Var.S0 = true;
            post(new s58(this, (byte) 11));
        }
        ujb ujbVar2 = this.x;
        fdb fdbVar2 = ujbVar2.O0;
        if (fdbVar2 == null || fdbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            etf etfVar = wc8Var.k1;
            if (etfVar == null) {
                etfVar = new etf((byte) 3);
                wc8Var.k1 = etfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - wc8Var.X3) * f * f13;
            int i7 = wc8Var.F1;
            f3 = 1.0f;
            int g = ujbVar2.O0.g();
            f5 = 2.0f;
            tc8 tc8Var = wc8Var.i1;
            f6 = 8.0f;
            un unVar = (un) etfVar.d;
            int i8 = (g << 12) + i7;
            if (etfVar.a != i8) {
                etfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) etfVar.b).append((CharSequence) "/").append((CharSequence) etfVar.c).append((CharSequence) String.valueOf(g));
                unVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = tc8Var.getY();
            dg0 dg0Var = tc8Var.b;
            float top = ((unVar.e / 2.0f) + (y + dg0Var.getTop())) - 1.0f;
            dg0Var.setRightPadding((int) unVar.c());
            canvas.translate((dg0Var.getRightDrawableWidth() + (dg0Var.getTextWidth() + (dg0Var.getLeft() + (tc8Var.getLeft() + pl.M(4.0f))))) - Utilities.j(((dg0Var.getRightDrawableWidth() + dg0Var.getTextWidth()) + r0) - dg0Var.getWidth(), r0, 0), top);
            float M = pl.M(8.0f);
            float M2 = pl.M(2.0f);
            pl.P.set(-M, -M2, unVar.c() + M, unVar.e + M2);
            unVar.C = (int) (f14 * 160.0f);
            unVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, pl.M(f6) - (pl.M(f6) * wc8Var.X3));
        boolean z = vc8Var.e && (tjbVar = (tjb) a40Var.c) != null && tjbVar.isBuffering();
        boolean z2 = wc8Var.F2;
        boolean z3 = z2 && vc8Var != null && vc8Var.e && ujbVar2.l0;
        float d = wc8Var.J2.d(!z2 || z3);
        nfb nfbVar = wc8Var.j1;
        int measuredWidth = getMeasuredWidth();
        int i9 = wc8Var.G1;
        int i10 = wc8Var.H1;
        float f15 = (f3 - wc8Var.X3) * f13;
        TextPaint textPaint = nfbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (nfbVar.i != i9) {
                nfbVar.g = 0.0f;
                nfbVar.h = true;
            }
            nfbVar.i = i9;
            uc8 uc8Var = nfbVar.a;
            Paint paint2 = uc8Var.a;
            Paint paint3 = uc8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? pl.M(f3) : pl.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - pl.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, pl.M(f3));
            float d2 = nfbVar.b.d(z3);
            if (d2 > 0.0f) {
                float T1 = pl.T1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(pl.M(3.0f), 0.0f, pl.M(f3), lvb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - nfbVar.f) / f5) - nfbVar.e, pl.W1(d2, pl.M(f4), pl.M(16.0f)));
                nfbVar.d.draw(canvas);
                canvas.restore();
                i2 = T1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + pl.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float T12 = pl.T1(min, pl.O(f5), d2);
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
                            RectF rectF = pl.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, pl.T1(pl.O(f5), pl.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = nfbVar.h;
                                float f17 = nfbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    nfbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        nfbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    nfbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        nfbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) wub.C(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(pl.T1(rectF.left, pl.M(5.0f) + (i12 * i4), d2), i4 - pl.M(5.0f), pl.M(5.0f));
                                rectF.right = Utilities.i(pl.T1(rectF.right, ((i12 + 1) * i4) - pl.M(5.0f), d2), i4 - pl.M(5.0f), pl.M(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, T12, T12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = pl.P;
                        rectF2.set(M5, 0.0f, f10, pl.T1(pl.O(f5), pl.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(pl.T1(rectF2.left, pl.M(5.0f) + (i13 * i4), d2), i4 - pl.M(5.0f), pl.M(5.0f));
                            rectF2.right = Utilities.i(pl.T1(rectF2.right, ((i13 + 1) * i4) - pl.M(5.0f), d2), i4 - pl.M(5.0f), pl.M(5.0f));
                        }
                        rectF2.right = pl.T1(rectF2.left, rectF2.right, f11);
                        if (i11 <= i9) {
                            paint3.setAlpha((int) (f15 * 255.0f * f7));
                            paint = paint3;
                        } else {
                            paint2.setAlpha((int) (85.0f * f15 * f7));
                            paint = paint2;
                        }
                        canvas.drawRoundRect(rectF2, T12, T12, paint);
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
    
        if (((tjb) r2.c).paused != false) goto L95;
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
        uc8 uc8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        yx3 yx3Var;
        y9a y9aVar;
        boolean z2;
        float f5;
        boolean z3;
        um umVar;
        boolean E;
        k35 k35Var;
        tjb tjbVar;
        bgb bgbVar;
        Canvas canvas2 = canvas;
        wc8 wc8Var = this.y;
        dc8 dc8Var = wc8Var.W0;
        ac8 ac8Var = wc8Var.d1;
        vc8 vc8Var = wc8Var.I1;
        vl vlVar = wc8Var.Y0;
        a40 a40Var = wc8Var.G2;
        hc8 hc8Var = wc8Var.E0;
        if (!wc8Var.E1) {
            wc8Var.i1.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = wc8Var.W2;
        uc8 uc8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(mo2.f(0.2f, -16777216, -1));
        } else {
            if (((vx) a40Var.e) != null || (ac8Var != null && (((bgbVar = ac8Var.b) != null && (bgbVar.x || bgbVar.s)) || ac8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            qk8 qk8Var = wc8Var.R2;
            if (qk8Var.n) {
                canvas2.save();
                float f6 = qk8Var.O;
                float f7 = qk8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, qk8Var.o + qk8Var.s, qk8Var.p + qk8Var.t);
                float f9 = qk8Var.o;
                float f10 = qk8Var.J;
                float f11 = qk8Var.A;
                canvas2.translate((f10 * f11) + f9, (qk8Var.K * f11) + qk8Var.p);
            }
            if (((vx) a40Var.e) != null) {
                if (a40Var.a || ((ie6) a40Var.b) != null) {
                    if (!vlVar.B()) {
                        uc8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        uc8Var2.f.draw(canvas2);
                    }
                    vlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    vlVar.h(canvas2, null);
                    if (wc8Var.E1) {
                        ujb ujbVar = this.x;
                        boolean z5 = ujbVar.a;
                        if (z5 && (tjbVar = (tjb) a40Var.c) != null && tjbVar.paused && tjbVar.playerStubBitmap != null && tjbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((tjb) a40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((tjb) a40Var.c).playerStubBitmap.getHeight());
                            tjb tjbVar2 = (tjb) a40Var.c;
                            canvas2.drawBitmap(tjbVar2.playerStubBitmap, 0.0f, 0.0f, tjbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (k35Var = wc8Var.A3) != null && canvas2 == k35Var.s;
                            if (!z5 || (wc8Var.V0 && !ujbVar.H0 && !z6)) {
                                ((vx) a40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = wc8Var.S2;
                    um umVar2 = this.h;
                    umVar = this.n;
                    if (z3) {
                        umVar2.e(true, f5);
                        umVar.e(true, f5);
                    }
                    if (vc8Var.f) {
                        ie6 ie6Var = (ie6) a40Var.b;
                        if (ie6Var != null) {
                            if (!a40Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (vc8Var.e) {
                        if (((vx) a40Var.e) != null) {
                            tjb tjbVar3 = (tjb) a40Var.c;
                            if (tjbVar3 != null) {
                                if (a40Var.a) {
                                    if (tjbVar3.progress == 0.0f) {
                                        if (tjbVar3 != null) {
                                            if (tjbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    E = true;
                                }
                            }
                        }
                        E = false;
                    } else {
                        E = vlVar.E();
                    }
                    umVar2.e(false, (wc8Var.E1 || E || vc8Var.b != null) ? 0.0f : 1.0f);
                    umVar.e(false, umVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (umVar.c > 0.0f) {
                        RectF rectF = pl.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (umVar.c * 255.0f);
                        gf1 gf1Var = this.f;
                        gf1Var.a.setAlpha(i);
                        gf1Var.c.setAlpha(i);
                        gf1Var.f = getMeasuredWidth() << 1;
                        gf1Var.n = 1.3f;
                        gf1Var.a(pl.M(10.0f), canvas2, rectF, this);
                    }
                    wc8Var.S2 = false;
                } else {
                    invalidate();
                }
            }
            if (vc8Var.d) {
                canvas2.drawColor(mo2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = wc8Var.S2;
                um umVar22 = this.h;
                umVar = this.n;
                if (z3) {
                }
                if (vc8Var.f) {
                }
                umVar22.e(false, (wc8Var.E1 || E || vc8Var.b != null) ? 0.0f : 1.0f);
                umVar.e(false, umVar22.c == 1.0f ? 1.0f : 0.0f);
                if (umVar.c > 0.0f) {
                }
                wc8Var.S2 = false;
            } else {
                if (!vlVar.B()) {
                    uc8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    uc8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                vlVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                vlVar.h(canvas2, null);
                canvas2.restore();
                z3 = wc8Var.S2;
                um umVar222 = this.h;
                umVar = this.n;
                if (z3) {
                }
                if (vc8Var.f) {
                }
                umVar222.e(false, (wc8Var.E1 || E || vc8Var.b != null) ? 0.0f : 1.0f);
                umVar.e(false, umVar222.c == 1.0f ? 1.0f : 0.0f);
                if (umVar.c > 0.0f) {
                }
                wc8Var.S2 = false;
            }
        }
        if (hc8Var.getAlpha() > 0.0f) {
            if (hc8Var.getAlpha() == 1.0f) {
                canvas2.save();
                uc8Var = uc8Var2;
                z2 = false;
            } else {
                z2 = false;
                uc8Var = uc8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, hc8Var.getMeasuredWidth(), hc8Var.getMeasuredHeight(), (int) (hc8Var.getAlpha() * 255.0f), 31);
            }
            ac8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            uc8Var = uc8Var2;
            r15 = 0;
        }
        if (!wc8Var.T0 && vlVar.E()) {
            wc8Var.T0 = true;
            wc8Var.invalidate();
        }
        hideInterfaceAlpha = wc8Var.getHideInterfaceAlpha();
        Drawable drawable = uc8Var.d;
        Paint paint = uc8Var.c;
        Drawable drawable2 = uc8Var.e;
        drawable.setAlpha(rt7.d4);
        uc8Var.d.draw(canvas2);
        if (wc8Var.w1 || !wc8Var.r2 || hc8Var.getVisibility() == 0) {
            if (hc8Var.getVisibility() == 0) {
                int M = pl.M(72.0f);
                int top = hc8Var.getTop() + ((int) (hc8Var.getTextTop() - pl.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / pl.M(60.0f) > 0.0f && hc8Var.w0 && hc8Var.r0.getBottom() - hc8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (hc8Var.getTop() + ((int) (hc8Var.getMaxTop() - pl.M(24.0f))))) / pl.M(60.0f) > 0.0f) {
                        wc8Var.a3 = true;
                    }
                    f = 0.0f;
                } else if (wc8Var.b3) {
                    wc8Var.b3 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (hc8Var.getTop() + ((int) (hc8Var.getMaxTop() - pl.M(24.0f))))) / pl.M(60.0f) > 0.0f) {
                        wc8Var.a3 = true;
                    }
                } else {
                    f = 0.0f;
                    if (hc8Var.getProgressToBlackout() == 0.0f) {
                        wc8Var.a3 = r15;
                    }
                }
                float e = this.e.e(r15, wc8Var.a3 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(mo2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !vc8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(mo2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || hc8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (hc8Var.t0) {
                        hc8Var.t0 = r15;
                        hc8Var.invalidate();
                    }
                    if (hc8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (hc8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(hc8Var.getX(), hc8Var.getY() - hc8Var.getScrollY());
                    hc8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (hc8Var.t0 != z7) {
                    hc8Var.t0 = z7;
                    hc8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = wc8Var.g1;
                if (f3 != 0.0f || (y9aVar = wc8Var.f1) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = wc8Var.u3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    z9a z9aVar = y9aVar.f;
                    ImageReceiver imageReceiver = y9aVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (y9aVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        y9aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = z9aVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (pl.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (pl.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (z9aVar.K / 2.0f), (imageReceiver.x() - (pl.M(8.0f) * f13)) - y9aVar.c.getHeight());
                        y9aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !wc8Var.A2 ? f4 : 0.0f);
                if (wc8Var.E1) {
                    boolean z8 = (hc8Var.getVisibility() == 0 && (wc8Var.a3 || hc8Var.w0)) ? z : r15;
                    wc8Var.d3 = (hc8Var.getVisibility() != 0 || hc8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    ujb ujbVar2 = ((ljb) wc8Var.K1).d;
                    ujbVar2.L0 = z8;
                    ujbVar2.U();
                    ((ljb) wc8Var.K1).d.m1 = wc8Var.d3;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                yx3Var = wc8Var.e1;
                if (yx3Var == null) {
                    yx3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!vc8Var.f) {
                int M2 = pl.M(wc8Var.r2 ? 56.0f : 110.0f);
                if ((wc8Var.w1 || !wc8Var.r2) && hc8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, dc8Var.getMeasuredHeight() - M2, getMeasuredWidth(), dc8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = wc8Var.g1;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !wc8Var.A2 ? f4 : 0.0f);
        if (wc8Var.E1) {
        }
        if (f2 <= 0.0f) {
        }
        yx3Var = wc8Var.e1;
        if (yx3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ie6 ie6Var;
        wc8 wc8Var = this.y;
        a40 a40Var = wc8Var.G2;
        if (!wc8Var.E1 || wc8Var.W2 || ((vx) a40Var.e) == null || (ie6Var = (ie6) a40Var.b) == null || !ie6Var.p() || !((vx) a40Var.e).dispatchTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y.d1) {
            return true;
        }
        if (!this.r) {
            return super.drawChild(canvas, view, j);
        }
        u31 u31Var = u31.x;
        if (u31Var == null || view != u31Var.e) {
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
        this.y.e1.i();
        setTag(R.id.bulletin_delegate_tag, new ty(this, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wc8 wc8Var = this.y;
        wc8Var.e1.j();
        setTag(R.id.bulletin_delegate_tag, null);
        sc8 sc8Var = wc8Var.K1;
        if (sc8Var != null) {
            ujb ujbVar = ((ljb) sc8Var).d;
            ujbVar.Y0 = false;
            ujbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.s0.getLayoutParams();
        layoutParams.rightMargin = pl.M(42.0f);
        layoutParams.topMargin = pl.M(15.0f);
        super.onMeasure(i, i2);
    }
}
