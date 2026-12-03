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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class sa8 extends mm5 {
    public final tm d;
    public final tm e;
    public final gf1 f;
    public final tm h;
    public final tm n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ lb8 w;
    public final /* synthetic */ gib x;
    public final /* synthetic */ nb8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa8(nb8 nb8Var, Context context, lb8 lb8Var, gib gibVar) {
        super(context);
        this.y = nb8Var;
        this.w = lb8Var;
        this.x = gibVar;
        j63 j63Var = j63.f;
        this.d = new tm(150L, this, j63Var);
        this.e = new tm(150L, this, j63Var);
        this.f = new gf1(32, ds7.m1, ds7.O3);
        tm tmVar = new tm(this);
        this.h = tmVar;
        tm tmVar2 = new tm(this);
        this.n = tmVar2;
        tmVar.g = 500L;
        tmVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        pbb pbbVar;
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
        fib fibVar;
        fib fibVar2;
        nb8 nb8Var = this.y;
        float f13 = nb8Var.C1;
        qa8 qa8Var = nb8Var.d1;
        z30 z30Var = nb8Var.G2;
        mb8 mb8Var = nb8Var.I1;
        ul ulVar = nb8Var.Y0;
        if (ulVar.E() || ((mb8Var.e && z30Var.a) || (mb8Var.f && z30Var.a))) {
            nb8 nb8Var2 = mb8Var.k;
            TL_stories.PeerStories peerStories = nb8Var2.o1;
            gib gibVar = nb8Var2.D0;
            if (peerStories == null && (peerStories = nb8Var2.M1.x(nb8Var2.v1)) == null && (Y1 = yg7.s1(nb8Var2.w2).Y1(nb8Var2.v1)) != null) {
                peerStories = Y1.stories;
            }
            if (nb8Var2.E1 && (storyItem2 = mb8Var.a) != null && peerStories != null && ((!mcb.v(storyItem2) && ((i = mb8Var.a.id) > peerStories.max_read_id || i > nb8Var2.M1.f.get(nb8Var2.v1, 0))) || nb8Var2.w1)) {
                TL_stories.PeerStories peerStories2 = gibVar.Q0;
                wbb wbbVar = nb8Var2.M1;
                if (peerStories2 == null) {
                    long j = nb8Var2.v1;
                    TL_stories.StoryItem storyItem3 = mb8Var.a;
                    TL_stories.PeerStories x = wbbVar.x(j);
                    if (x == null) {
                        x = wbbVar.y(j);
                    }
                    if (wbbVar.X(x, storyItem3, false)) {
                        gibVar.c1 = true;
                    }
                } else if (wbbVar.X(peerStories2, mb8Var.a, true)) {
                    gibVar.c1 = true;
                }
            } else if (nb8Var2.E1 && (storyItem = mb8Var.a) != null && (pbbVar = gibVar.O0) != null && pbbVar.r(storyItem.id)) {
                gibVar.c1 = true;
            }
        }
        hideInterfaceAlpha = nb8Var.getHideInterfaceAlpha();
        if (mb8Var.e) {
            fib fibVar3 = (fib) z30Var.c;
            if (fibVar3 != null) {
                i2 = Utilities.i(fibVar3.getPlaybackProgress(nb8Var.L2), 1.0f, 0.0f);
                if (z30Var.a && qa8Var != null) {
                    qa8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (nb8Var.L1 || !nb8Var.E1 || nb8Var.N1 || nb8Var.O1 || nb8Var.P1 || !ulVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(nb8Var.Q0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = nb8Var.R0;
            if (j2 == 0 || nb8Var.d3) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (nb8Var.Q0 <= 0 && currentTimeMillis - j2 > 0 && qa8Var != null) {
                    qa8Var.e();
                }
                nb8Var.Q0 = (currentTimeMillis - nb8Var.R0) + nb8Var.Q0;
            }
            nb8Var.R0 = currentTimeMillis;
            i2 = Utilities.i(nb8Var.Q0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (z30Var != null && (fibVar2 = (fib) z30Var.c) != null) {
            f2 = fibVar2.currentSeek;
        }
        f2 = i2;
        if (!nb8Var.S0 && i2 == 1.0f && ((!mb8Var.e || !nb8Var.d3) && !nb8Var.F2)) {
            nb8Var.S0 = true;
            post(new u58(this, (byte) 7));
        }
        gib gibVar2 = this.x;
        pbb pbbVar2 = gibVar2.O0;
        if (pbbVar2 == null || pbbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            prf prfVar = nb8Var.k1;
            if (prfVar == null) {
                prfVar = new prf((byte) 3);
                nb8Var.k1 = prfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - nb8Var.X3) * f * f13;
            int i7 = nb8Var.F1;
            f3 = 1.0f;
            int g = gibVar2.O0.g();
            f5 = 2.0f;
            kb8 kb8Var = nb8Var.i1;
            f6 = 8.0f;
            tn tnVar = (tn) prfVar.d;
            int i8 = (g << 12) + i7;
            if (prfVar.a != i8) {
                prfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) prfVar.b).append((CharSequence) "/").append((CharSequence) prfVar.c).append((CharSequence) String.valueOf(g));
                tnVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = kb8Var.getY();
            cg0 cg0Var = kb8Var.b;
            float top = ((tnVar.e / 2.0f) + (y + cg0Var.getTop())) - 1.0f;
            cg0Var.setRightPadding((int) tnVar.c());
            canvas.translate((cg0Var.getRightDrawableWidth() + (cg0Var.getTextWidth() + (cg0Var.getLeft() + (kb8Var.getLeft() + ol.M(4.0f))))) - Utilities.j(((cg0Var.getRightDrawableWidth() + cg0Var.getTextWidth()) + r0) - cg0Var.getWidth(), r0, 0), top);
            float M = ol.M(8.0f);
            float M2 = ol.M(2.0f);
            ol.P.set(-M, -M2, tnVar.c() + M, tnVar.e + M2);
            tnVar.C = (int) (f14 * 160.0f);
            tnVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, ol.M(f6) - (ol.M(f6) * nb8Var.X3));
        boolean z = mb8Var.e && (fibVar = (fib) z30Var.c) != null && fibVar.isBuffering();
        boolean z2 = nb8Var.F2;
        boolean z3 = z2 && mb8Var != null && mb8Var.e && gibVar2.l0;
        float d = nb8Var.J2.d(!z2 || z3);
        xdb xdbVar = nb8Var.j1;
        int measuredWidth = getMeasuredWidth();
        int i9 = nb8Var.G1;
        int i10 = nb8Var.H1;
        float f15 = (f3 - nb8Var.X3) * f13;
        TextPaint textPaint = xdbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (xdbVar.i != i9) {
                xdbVar.g = 0.0f;
                xdbVar.h = true;
            }
            xdbVar.i = i9;
            lb8 lb8Var = xdbVar.a;
            Paint paint2 = lb8Var.a;
            Paint paint3 = lb8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? ol.M(f3) : ol.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - ol.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, ol.M(f3));
            float d2 = xdbVar.b.d(z3);
            if (d2 > 0.0f) {
                float S1 = ol.S1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(ol.M(3.0f), 0.0f, ol.M(f3), wtb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - xdbVar.f) / f5) - xdbVar.e, ol.V1(d2, ol.M(f4), ol.M(16.0f)));
                xdbVar.d.draw(canvas);
                canvas.restore();
                i2 = S1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + ol.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float S12 = ol.S1(min, ol.O(f5), d2);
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
                            RectF rectF = ol.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, ol.S1(ol.O(f5), ol.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = xdbVar.h;
                                float f17 = xdbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    xdbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        xdbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    xdbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        xdbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) ttb.C(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(ol.S1(rectF.left, ol.M(5.0f) + (i12 * i4), d2), i4 - ol.M(5.0f), ol.M(5.0f));
                                rectF.right = Utilities.i(ol.S1(rectF.right, ((i12 + 1) * i4) - ol.M(5.0f), d2), i4 - ol.M(5.0f), ol.M(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, S12, S12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = ol.P;
                        rectF2.set(M5, 0.0f, f10, ol.S1(ol.O(f5), ol.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(ol.S1(rectF2.left, ol.M(5.0f) + (i13 * i4), d2), i4 - ol.M(5.0f), ol.M(5.0f));
                            rectF2.right = Utilities.i(ol.S1(rectF2.right, ((i13 + 1) * i4) - ol.M(5.0f), d2), i4 - ol.M(5.0f), ol.M(5.0f));
                        }
                        rectF2.right = ol.S1(rectF2.left, rectF2.right, f11);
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
    
        if (((fib) r2.c).paused != false) goto L95;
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
        lb8 lb8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        wx3 wx3Var;
        q8a q8aVar;
        boolean z2;
        float f5;
        boolean z3;
        tm tmVar;
        boolean E;
        a35 a35Var;
        fib fibVar;
        meb mebVar;
        Canvas canvas2 = canvas;
        nb8 nb8Var = this.y;
        sa8 sa8Var = nb8Var.W0;
        qa8 qa8Var = nb8Var.d1;
        mb8 mb8Var = nb8Var.I1;
        ul ulVar = nb8Var.Y0;
        z30 z30Var = nb8Var.G2;
        wa8 wa8Var = nb8Var.E0;
        if (!nb8Var.E1) {
            nb8Var.i1.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = nb8Var.W2;
        lb8 lb8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(lo2.f(0.2f, -16777216, -1));
        } else {
            if (((ux) z30Var.e) != null || (qa8Var != null && (((mebVar = qa8Var.b) != null && (mebVar.x || mebVar.s)) || qa8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            hj8 hj8Var = nb8Var.R2;
            if (hj8Var.n) {
                canvas2.save();
                float f6 = hj8Var.O;
                float f7 = hj8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, hj8Var.o + hj8Var.s, hj8Var.p + hj8Var.t);
                float f9 = hj8Var.o;
                float f10 = hj8Var.J;
                float f11 = hj8Var.A;
                canvas2.translate((f10 * f11) + f9, (hj8Var.K * f11) + hj8Var.p);
            }
            if (((ux) z30Var.e) != null) {
                if (z30Var.a || ((wd6) z30Var.b) != null) {
                    if (!ulVar.B()) {
                        lb8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        lb8Var2.f.draw(canvas2);
                    }
                    ulVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    ulVar.h(canvas2, null);
                    if (nb8Var.E1) {
                        gib gibVar = this.x;
                        boolean z5 = gibVar.a;
                        if (z5 && (fibVar = (fib) z30Var.c) != null && fibVar.paused && fibVar.playerStubBitmap != null && fibVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((fib) z30Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((fib) z30Var.c).playerStubBitmap.getHeight());
                            fib fibVar2 = (fib) z30Var.c;
                            canvas2.drawBitmap(fibVar2.playerStubBitmap, 0.0f, 0.0f, fibVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (a35Var = nb8Var.A3) != null && canvas2 == a35Var.s;
                            if (!z5 || (nb8Var.V0 && !gibVar.H0 && !z6)) {
                                ((ux) z30Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = nb8Var.S2;
                    tm tmVar2 = this.h;
                    tmVar = this.n;
                    if (z3) {
                        tmVar2.e(true, f5);
                        tmVar.e(true, f5);
                    }
                    if (mb8Var.f) {
                        wd6 wd6Var = (wd6) z30Var.b;
                        if (wd6Var != null) {
                            if (!z30Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (mb8Var.e) {
                        if (((ux) z30Var.e) != null) {
                            fib fibVar3 = (fib) z30Var.c;
                            if (fibVar3 != null) {
                                if (z30Var.a) {
                                    if (fibVar3.progress == 0.0f) {
                                        if (fibVar3 != null) {
                                            if (fibVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    E = true;
                                }
                            }
                        }
                        E = false;
                    } else {
                        E = ulVar.E();
                    }
                    tmVar2.e(false, (nb8Var.E1 || E || mb8Var.b != null) ? 0.0f : 1.0f);
                    tmVar.e(false, tmVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (tmVar.c > 0.0f) {
                        RectF rectF = ol.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (tmVar.c * 255.0f);
                        gf1 gf1Var = this.f;
                        gf1Var.a.setAlpha(i);
                        gf1Var.c.setAlpha(i);
                        gf1Var.f = getMeasuredWidth() << 1;
                        gf1Var.n = 1.3f;
                        gf1Var.a(ol.M(10.0f), canvas2, rectF, this);
                    }
                    nb8Var.S2 = false;
                } else {
                    invalidate();
                }
            }
            if (mb8Var.d) {
                canvas2.drawColor(lo2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = nb8Var.S2;
                tm tmVar22 = this.h;
                tmVar = this.n;
                if (z3) {
                }
                if (mb8Var.f) {
                }
                tmVar22.e(false, (nb8Var.E1 || E || mb8Var.b != null) ? 0.0f : 1.0f);
                tmVar.e(false, tmVar22.c == 1.0f ? 1.0f : 0.0f);
                if (tmVar.c > 0.0f) {
                }
                nb8Var.S2 = false;
            } else {
                if (!ulVar.B()) {
                    lb8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    lb8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                ulVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                ulVar.h(canvas2, null);
                canvas2.restore();
                z3 = nb8Var.S2;
                tm tmVar222 = this.h;
                tmVar = this.n;
                if (z3) {
                }
                if (mb8Var.f) {
                }
                tmVar222.e(false, (nb8Var.E1 || E || mb8Var.b != null) ? 0.0f : 1.0f);
                tmVar.e(false, tmVar222.c == 1.0f ? 1.0f : 0.0f);
                if (tmVar.c > 0.0f) {
                }
                nb8Var.S2 = false;
            }
        }
        if (wa8Var.getAlpha() > 0.0f) {
            if (wa8Var.getAlpha() == 1.0f) {
                canvas2.save();
                lb8Var = lb8Var2;
                z2 = false;
            } else {
                z2 = false;
                lb8Var = lb8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, wa8Var.getMeasuredWidth(), wa8Var.getMeasuredHeight(), (int) (wa8Var.getAlpha() * 255.0f), 31);
            }
            qa8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            lb8Var = lb8Var2;
            r15 = 0;
        }
        if (!nb8Var.T0 && ulVar.E()) {
            nb8Var.T0 = true;
            nb8Var.invalidate();
        }
        hideInterfaceAlpha = nb8Var.getHideInterfaceAlpha();
        Drawable drawable = lb8Var.d;
        Paint paint = lb8Var.c;
        Drawable drawable2 = lb8Var.e;
        drawable.setAlpha(ds7.d4);
        lb8Var.d.draw(canvas2);
        if (nb8Var.w1 || !nb8Var.r2 || wa8Var.getVisibility() == 0) {
            if (wa8Var.getVisibility() == 0) {
                int M = ol.M(72.0f);
                int top = wa8Var.getTop() + ((int) (wa8Var.getTextTop() - ol.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / ol.M(60.0f) > 0.0f && wa8Var.w0 && wa8Var.r0.getBottom() - wa8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (wa8Var.getTop() + ((int) (wa8Var.getMaxTop() - ol.M(24.0f))))) / ol.M(60.0f) > 0.0f) {
                        nb8Var.a3 = true;
                    }
                    f = 0.0f;
                } else if (nb8Var.b3) {
                    nb8Var.b3 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (wa8Var.getTop() + ((int) (wa8Var.getMaxTop() - ol.M(24.0f))))) / ol.M(60.0f) > 0.0f) {
                        nb8Var.a3 = true;
                    }
                } else {
                    f = 0.0f;
                    if (wa8Var.getProgressToBlackout() == 0.0f) {
                        nb8Var.a3 = r15;
                    }
                }
                float e = this.e.e(r15, nb8Var.a3 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(lo2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !mb8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(lo2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || wa8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (wa8Var.t0) {
                        wa8Var.t0 = r15;
                        wa8Var.invalidate();
                    }
                    if (wa8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (wa8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(wa8Var.getX(), wa8Var.getY() - wa8Var.getScrollY());
                    wa8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (wa8Var.t0 != z7) {
                    wa8Var.t0 = z7;
                    wa8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = nb8Var.g1;
                if (f3 != 0.0f || (q8aVar = nb8Var.f1) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = nb8Var.u3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    r8a r8aVar = q8aVar.f;
                    ImageReceiver imageReceiver = q8aVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (q8aVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        q8aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = r8aVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (ol.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (ol.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (r8aVar.K / 2.0f), (imageReceiver.x() - (ol.M(8.0f) * f13)) - q8aVar.c.getHeight());
                        q8aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !nb8Var.A2 ? f4 : 0.0f);
                if (nb8Var.E1) {
                    boolean z8 = (wa8Var.getVisibility() == 0 && (nb8Var.a3 || wa8Var.w0)) ? z : r15;
                    nb8Var.d3 = (wa8Var.getVisibility() != 0 || wa8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    gib gibVar2 = ((xhb) nb8Var.K1).d;
                    gibVar2.L0 = z8;
                    gibVar2.U();
                    ((xhb) nb8Var.K1).d.m1 = nb8Var.d3;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                wx3Var = nb8Var.e1;
                if (wx3Var == null) {
                    wx3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!mb8Var.f) {
                int M2 = ol.M(nb8Var.r2 ? 56.0f : 110.0f);
                if ((nb8Var.w1 || !nb8Var.r2) && wa8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, sa8Var.getMeasuredHeight() - M2, getMeasuredWidth(), sa8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = nb8Var.g1;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !nb8Var.A2 ? f4 : 0.0f);
        if (nb8Var.E1) {
        }
        if (f2 <= 0.0f) {
        }
        wx3Var = nb8Var.e1;
        if (wx3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wd6 wd6Var;
        nb8 nb8Var = this.y;
        z30 z30Var = nb8Var.G2;
        if (!nb8Var.E1 || nb8Var.W2 || ((ux) z30Var.e) == null || (wd6Var = (wd6) z30Var.b) == null || !wd6Var.p() || !((ux) z30Var.e).dispatchTouchEvent(motionEvent)) {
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
        t31 t31Var = t31.x;
        if (t31Var == null || view != t31Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new sy(this, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nb8 nb8Var = this.y;
        nb8Var.e1.j();
        setTag(R.id.bulletin_delegate_tag, null);
        ib8 ib8Var = nb8Var.K1;
        if (ib8Var != null) {
            gib gibVar = ((xhb) ib8Var).d;
            gibVar.Y0 = false;
            gibVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.s0.getLayoutParams();
        layoutParams.rightMargin = ol.M(42.0f);
        layoutParams.topMargin = ol.M(15.0f);
        super.onMeasure(i, i2);
    }
}
