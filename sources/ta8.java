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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ta8 extends nm5 {
    public final tm d;
    public final tm e;
    public final gf1 f;
    public final tm h;
    public final tm n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ mb8 w;
    public final /* synthetic */ hib x;
    public final /* synthetic */ ob8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta8(ob8 ob8Var, Context context, mb8 mb8Var, hib hibVar) {
        super(context);
        this.y = ob8Var;
        this.w = mb8Var;
        this.x = hibVar;
        j63 j63Var = j63.f;
        this.d = new tm(150L, this, j63Var);
        this.e = new tm(150L, this, j63Var);
        this.f = new gf1(32, es7.m1, es7.O3);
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
        qbb qbbVar;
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
        gib gibVar;
        gib gibVar2;
        ob8 ob8Var = this.y;
        float f13 = ob8Var.C1;
        ra8 ra8Var = ob8Var.d1;
        z30 z30Var = ob8Var.G2;
        nb8 nb8Var = ob8Var.I1;
        ul ulVar = ob8Var.Y0;
        if (ulVar.E() || ((nb8Var.e && z30Var.a) || (nb8Var.f && z30Var.a))) {
            ob8 ob8Var2 = nb8Var.k;
            TL_stories.PeerStories peerStories = ob8Var2.o1;
            hib hibVar = ob8Var2.D0;
            if (peerStories == null && (peerStories = ob8Var2.M1.x(ob8Var2.v1)) == null && (Y1 = zg7.s1(ob8Var2.w2).Y1(ob8Var2.v1)) != null) {
                peerStories = Y1.stories;
            }
            if (ob8Var2.E1 && (storyItem2 = nb8Var.a) != null && peerStories != null && ((!ncb.v(storyItem2) && ((i = nb8Var.a.id) > peerStories.max_read_id || i > ob8Var2.M1.f.get(ob8Var2.v1, 0))) || ob8Var2.w1)) {
                TL_stories.PeerStories peerStories2 = hibVar.Q0;
                xbb xbbVar = ob8Var2.M1;
                if (peerStories2 == null) {
                    long j = ob8Var2.v1;
                    TL_stories.StoryItem storyItem3 = nb8Var.a;
                    TL_stories.PeerStories x = xbbVar.x(j);
                    if (x == null) {
                        x = xbbVar.y(j);
                    }
                    if (xbbVar.X(x, storyItem3, false)) {
                        hibVar.c1 = true;
                    }
                } else if (xbbVar.X(peerStories2, nb8Var.a, true)) {
                    hibVar.c1 = true;
                }
            } else if (ob8Var2.E1 && (storyItem = nb8Var.a) != null && (qbbVar = hibVar.O0) != null && qbbVar.r(storyItem.id)) {
                hibVar.c1 = true;
            }
        }
        hideInterfaceAlpha = ob8Var.getHideInterfaceAlpha();
        if (nb8Var.e) {
            gib gibVar3 = (gib) z30Var.c;
            if (gibVar3 != null) {
                i2 = Utilities.i(gibVar3.getPlaybackProgress(ob8Var.L2), 1.0f, 0.0f);
                if (z30Var.a && ra8Var != null) {
                    ra8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (ob8Var.L1 || !ob8Var.E1 || ob8Var.N1 || ob8Var.O1 || ob8Var.P1 || !ulVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(ob8Var.Q0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = ob8Var.R0;
            if (j2 == 0 || ob8Var.d3) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (ob8Var.Q0 <= 0 && currentTimeMillis - j2 > 0 && ra8Var != null) {
                    ra8Var.e();
                }
                ob8Var.Q0 = (currentTimeMillis - ob8Var.R0) + ob8Var.Q0;
            }
            ob8Var.R0 = currentTimeMillis;
            i2 = Utilities.i(ob8Var.Q0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (z30Var != null && (gibVar2 = (gib) z30Var.c) != null) {
            f2 = gibVar2.currentSeek;
        }
        f2 = i2;
        if (!ob8Var.S0 && i2 == 1.0f && ((!nb8Var.e || !ob8Var.d3) && !ob8Var.F2)) {
            ob8Var.S0 = true;
            post(new v58(this, (byte) 7));
        }
        hib hibVar2 = this.x;
        qbb qbbVar2 = hibVar2.O0;
        if (qbbVar2 == null || qbbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            qrf qrfVar = ob8Var.k1;
            if (qrfVar == null) {
                qrfVar = new qrf((byte) 3);
                ob8Var.k1 = qrfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - ob8Var.X3) * f * f13;
            int i7 = ob8Var.F1;
            f3 = 1.0f;
            int g = hibVar2.O0.g();
            f5 = 2.0f;
            lb8 lb8Var = ob8Var.i1;
            f6 = 8.0f;
            tn tnVar = (tn) qrfVar.d;
            int i8 = (g << 12) + i7;
            if (qrfVar.a != i8) {
                qrfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) qrfVar.b).append((CharSequence) "/").append((CharSequence) qrfVar.c).append((CharSequence) String.valueOf(g));
                tnVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = lb8Var.getY();
            cg0 cg0Var = lb8Var.b;
            float top = ((tnVar.e / 2.0f) + (y + cg0Var.getTop())) - 1.0f;
            cg0Var.setRightPadding((int) tnVar.c());
            canvas.translate((cg0Var.getRightDrawableWidth() + (cg0Var.getTextWidth() + (cg0Var.getLeft() + (lb8Var.getLeft() + ol.M(4.0f))))) - Utilities.j(((cg0Var.getRightDrawableWidth() + cg0Var.getTextWidth()) + r0) - cg0Var.getWidth(), r0, 0), top);
            float M = ol.M(8.0f);
            float M2 = ol.M(2.0f);
            ol.P.set(-M, -M2, tnVar.c() + M, tnVar.e + M2);
            tnVar.C = (int) (f14 * 160.0f);
            tnVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, ol.M(f6) - (ol.M(f6) * ob8Var.X3));
        boolean z = nb8Var.e && (gibVar = (gib) z30Var.c) != null && gibVar.isBuffering();
        boolean z2 = ob8Var.F2;
        boolean z3 = z2 && nb8Var != null && nb8Var.e && hibVar2.l0;
        float d = ob8Var.J2.d(!z2 || z3);
        ydb ydbVar = ob8Var.j1;
        int measuredWidth = getMeasuredWidth();
        int i9 = ob8Var.G1;
        int i10 = ob8Var.H1;
        float f15 = (f3 - ob8Var.X3) * f13;
        TextPaint textPaint = ydbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (ydbVar.i != i9) {
                ydbVar.g = 0.0f;
                ydbVar.h = true;
            }
            ydbVar.i = i9;
            mb8 mb8Var = ydbVar.a;
            Paint paint2 = mb8Var.a;
            Paint paint3 = mb8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? ol.M(f3) : ol.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - ol.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, ol.M(f3));
            float d2 = ydbVar.b.d(z3);
            if (d2 > 0.0f) {
                float S1 = ol.S1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(ol.M(3.0f), 0.0f, ol.M(f3), xtb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - ydbVar.f) / f5) - ydbVar.e, ol.V1(d2, ol.M(f4), ol.M(16.0f)));
                ydbVar.d.draw(canvas);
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
                                boolean z6 = ydbVar.h;
                                float f17 = ydbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    ydbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        ydbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    ydbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        ydbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) utb.C(f15, 51.0f, d, f12);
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
    
        if (((gib) r2.c).paused != false) goto L95;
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
        mb8 mb8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        wx3 wx3Var;
        r8a r8aVar;
        boolean z2;
        float f5;
        boolean z3;
        tm tmVar;
        boolean E;
        b35 b35Var;
        gib gibVar;
        neb nebVar;
        Canvas canvas2 = canvas;
        ob8 ob8Var = this.y;
        ta8 ta8Var = ob8Var.W0;
        ra8 ra8Var = ob8Var.d1;
        nb8 nb8Var = ob8Var.I1;
        ul ulVar = ob8Var.Y0;
        z30 z30Var = ob8Var.G2;
        xa8 xa8Var = ob8Var.E0;
        if (!ob8Var.E1) {
            ob8Var.i1.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = ob8Var.W2;
        mb8 mb8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(lo2.f(0.2f, -16777216, -1));
        } else {
            if (((ux) z30Var.e) != null || (ra8Var != null && (((nebVar = ra8Var.b) != null && (nebVar.x || nebVar.s)) || ra8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            ij8 ij8Var = ob8Var.R2;
            if (ij8Var.n) {
                canvas2.save();
                float f6 = ij8Var.O;
                float f7 = ij8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, ij8Var.o + ij8Var.s, ij8Var.p + ij8Var.t);
                float f9 = ij8Var.o;
                float f10 = ij8Var.J;
                float f11 = ij8Var.A;
                canvas2.translate((f10 * f11) + f9, (ij8Var.K * f11) + ij8Var.p);
            }
            if (((ux) z30Var.e) != null) {
                if (z30Var.a || ((xd6) z30Var.b) != null) {
                    if (!ulVar.B()) {
                        mb8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        mb8Var2.f.draw(canvas2);
                    }
                    ulVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    ulVar.h(canvas2, null);
                    if (ob8Var.E1) {
                        hib hibVar = this.x;
                        boolean z5 = hibVar.a;
                        if (z5 && (gibVar = (gib) z30Var.c) != null && gibVar.paused && gibVar.playerStubBitmap != null && gibVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((gib) z30Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((gib) z30Var.c).playerStubBitmap.getHeight());
                            gib gibVar2 = (gib) z30Var.c;
                            canvas2.drawBitmap(gibVar2.playerStubBitmap, 0.0f, 0.0f, gibVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (b35Var = ob8Var.A3) != null && canvas2 == b35Var.s;
                            if (!z5 || (ob8Var.V0 && !hibVar.H0 && !z6)) {
                                ((ux) z30Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = ob8Var.S2;
                    tm tmVar2 = this.h;
                    tmVar = this.n;
                    if (z3) {
                        tmVar2.e(true, f5);
                        tmVar.e(true, f5);
                    }
                    if (nb8Var.f) {
                        xd6 xd6Var = (xd6) z30Var.b;
                        if (xd6Var != null) {
                            if (!z30Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (nb8Var.e) {
                        if (((ux) z30Var.e) != null) {
                            gib gibVar3 = (gib) z30Var.c;
                            if (gibVar3 != null) {
                                if (z30Var.a) {
                                    if (gibVar3.progress == 0.0f) {
                                        if (gibVar3 != null) {
                                            if (gibVar3.isBuffering()) {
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
                    tmVar2.e(false, (ob8Var.E1 || E || nb8Var.b != null) ? 0.0f : 1.0f);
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
                    ob8Var.S2 = false;
                } else {
                    invalidate();
                }
            }
            if (nb8Var.d) {
                canvas2.drawColor(lo2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = ob8Var.S2;
                tm tmVar22 = this.h;
                tmVar = this.n;
                if (z3) {
                }
                if (nb8Var.f) {
                }
                tmVar22.e(false, (ob8Var.E1 || E || nb8Var.b != null) ? 0.0f : 1.0f);
                tmVar.e(false, tmVar22.c == 1.0f ? 1.0f : 0.0f);
                if (tmVar.c > 0.0f) {
                }
                ob8Var.S2 = false;
            } else {
                if (!ulVar.B()) {
                    mb8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    mb8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                ulVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                ulVar.h(canvas2, null);
                canvas2.restore();
                z3 = ob8Var.S2;
                tm tmVar222 = this.h;
                tmVar = this.n;
                if (z3) {
                }
                if (nb8Var.f) {
                }
                tmVar222.e(false, (ob8Var.E1 || E || nb8Var.b != null) ? 0.0f : 1.0f);
                tmVar.e(false, tmVar222.c == 1.0f ? 1.0f : 0.0f);
                if (tmVar.c > 0.0f) {
                }
                ob8Var.S2 = false;
            }
        }
        if (xa8Var.getAlpha() > 0.0f) {
            if (xa8Var.getAlpha() == 1.0f) {
                canvas2.save();
                mb8Var = mb8Var2;
                z2 = false;
            } else {
                z2 = false;
                mb8Var = mb8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, xa8Var.getMeasuredWidth(), xa8Var.getMeasuredHeight(), (int) (xa8Var.getAlpha() * 255.0f), 31);
            }
            ra8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            mb8Var = mb8Var2;
            r15 = 0;
        }
        if (!ob8Var.T0 && ulVar.E()) {
            ob8Var.T0 = true;
            ob8Var.invalidate();
        }
        hideInterfaceAlpha = ob8Var.getHideInterfaceAlpha();
        Drawable drawable = mb8Var.d;
        Paint paint = mb8Var.c;
        Drawable drawable2 = mb8Var.e;
        drawable.setAlpha(es7.d4);
        mb8Var.d.draw(canvas2);
        if (ob8Var.w1 || !ob8Var.r2 || xa8Var.getVisibility() == 0) {
            if (xa8Var.getVisibility() == 0) {
                int M = ol.M(72.0f);
                int top = xa8Var.getTop() + ((int) (xa8Var.getTextTop() - ol.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / ol.M(60.0f) > 0.0f && xa8Var.w0 && xa8Var.r0.getBottom() - xa8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (xa8Var.getTop() + ((int) (xa8Var.getMaxTop() - ol.M(24.0f))))) / ol.M(60.0f) > 0.0f) {
                        ob8Var.a3 = true;
                    }
                    f = 0.0f;
                } else if (ob8Var.b3) {
                    ob8Var.b3 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (xa8Var.getTop() + ((int) (xa8Var.getMaxTop() - ol.M(24.0f))))) / ol.M(60.0f) > 0.0f) {
                        ob8Var.a3 = true;
                    }
                } else {
                    f = 0.0f;
                    if (xa8Var.getProgressToBlackout() == 0.0f) {
                        ob8Var.a3 = r15;
                    }
                }
                float e = this.e.e(r15, ob8Var.a3 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(lo2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !nb8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(lo2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || xa8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (xa8Var.t0) {
                        xa8Var.t0 = r15;
                        xa8Var.invalidate();
                    }
                    if (xa8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (xa8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(xa8Var.getX(), xa8Var.getY() - xa8Var.getScrollY());
                    xa8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (xa8Var.t0 != z7) {
                    xa8Var.t0 = z7;
                    xa8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = ob8Var.g1;
                if (f3 != 0.0f || (r8aVar = ob8Var.f1) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = ob8Var.u3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    s8a s8aVar = r8aVar.f;
                    ImageReceiver imageReceiver = r8aVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (r8aVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        r8aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = s8aVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (ol.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (ol.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (s8aVar.K / 2.0f), (imageReceiver.x() - (ol.M(8.0f) * f13)) - r8aVar.c.getHeight());
                        r8aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !ob8Var.A2 ? f4 : 0.0f);
                if (ob8Var.E1) {
                    boolean z8 = (xa8Var.getVisibility() == 0 && (ob8Var.a3 || xa8Var.w0)) ? z : r15;
                    ob8Var.d3 = (xa8Var.getVisibility() != 0 || xa8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    hib hibVar2 = ((yhb) ob8Var.K1).d;
                    hibVar2.L0 = z8;
                    hibVar2.U();
                    ((yhb) ob8Var.K1).d.m1 = ob8Var.d3;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                wx3Var = ob8Var.e1;
                if (wx3Var == null) {
                    wx3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!nb8Var.f) {
                int M2 = ol.M(ob8Var.r2 ? 56.0f : 110.0f);
                if ((ob8Var.w1 || !ob8Var.r2) && xa8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, ta8Var.getMeasuredHeight() - M2, getMeasuredWidth(), ta8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = ob8Var.g1;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !ob8Var.A2 ? f4 : 0.0f);
        if (ob8Var.E1) {
        }
        if (f2 <= 0.0f) {
        }
        wx3Var = ob8Var.e1;
        if (wx3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xd6 xd6Var;
        ob8 ob8Var = this.y;
        z30 z30Var = ob8Var.G2;
        if (!ob8Var.E1 || ob8Var.W2 || ((ux) z30Var.e) == null || (xd6Var = (xd6) z30Var.b) == null || !xd6Var.p() || !((ux) z30Var.e).dispatchTouchEvent(motionEvent)) {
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
        ob8 ob8Var = this.y;
        ob8Var.e1.j();
        setTag(R.id.bulletin_delegate_tag, null);
        jb8 jb8Var = ob8Var.K1;
        if (jb8Var != null) {
            hib hibVar = ((yhb) jb8Var).d;
            hibVar.Y0 = false;
            hibVar.U();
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
