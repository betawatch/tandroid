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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class he8 extends zo5 {
    public final gn d;
    public final gn e;
    public final tf1 f;
    public final gn h;
    public final gn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ ze8 w;
    public final /* synthetic */ gmb x;
    public final /* synthetic */ bf8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he8(bf8 bf8Var, Context context, ze8 ze8Var, gmb gmbVar) {
        super(context);
        this.y = bf8Var;
        this.w = ze8Var;
        this.x = gmbVar;
        f73 f73Var = f73.f;
        this.d = new gn(150L, this, f73Var);
        this.e = new gn(150L, this, f73Var);
        this.f = new tf1(32, ov7.m1, ov7.O3);
        gn gnVar = new gn(this);
        this.h = gnVar;
        gn gnVar2 = new gn(this);
        this.n = gnVar2;
        gnVar.g = 500L;
        gnVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        rfb rfbVar;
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
        fmb fmbVar;
        fmb fmbVar2;
        bf8 bf8Var = this.y;
        float f13 = bf8Var.j1;
        fe8 fe8Var = bf8Var.K0;
        k40 k40Var = bf8Var.n2;
        af8 af8Var = bf8Var.p1;
        hm hmVar = bf8Var.F0;
        if (hmVar.E() || ((af8Var.e && k40Var.a) || (af8Var.f && k40Var.a))) {
            bf8 bf8Var2 = af8Var.k;
            TL_stories.PeerStories peerStories = bf8Var2.V0;
            gmb gmbVar = bf8Var2.k0;
            if (peerStories == null && (peerStories = bf8Var2.t1.x(bf8Var2.c1)) == null && (Y1 = ij7.s1(bf8Var2.d2).Y1(bf8Var2.c1)) != null) {
                peerStories = Y1.stories;
            }
            if (bf8Var2.l1 && (storyItem2 = af8Var.a) != null && peerStories != null && ((!ogb.v(storyItem2) && ((i = af8Var.a.id) > peerStories.max_read_id || i > bf8Var2.t1.f.get(bf8Var2.c1, 0))) || bf8Var2.d1)) {
                TL_stories.PeerStories peerStories2 = gmbVar.Q0;
                yfb yfbVar = bf8Var2.t1;
                if (peerStories2 == null) {
                    long j = bf8Var2.c1;
                    TL_stories.StoryItem storyItem3 = af8Var.a;
                    TL_stories.PeerStories x = yfbVar.x(j);
                    if (x == null) {
                        x = yfbVar.y(j);
                    }
                    if (yfbVar.X(x, storyItem3, false)) {
                        gmbVar.c1 = true;
                    }
                } else if (yfbVar.X(peerStories2, af8Var.a, true)) {
                    gmbVar.c1 = true;
                }
            } else if (bf8Var2.l1 && (storyItem = af8Var.a) != null && (rfbVar = gmbVar.O0) != null && rfbVar.r(storyItem.id)) {
                gmbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = bf8Var.getHideInterfaceAlpha();
        if (af8Var.e) {
            fmb fmbVar3 = (fmb) k40Var.c;
            if (fmbVar3 != null) {
                i2 = Utilities.i(fmbVar3.getPlaybackProgress(bf8Var.s2), 1.0f, 0.0f);
                if (k40Var.a && fe8Var != null) {
                    fe8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (bf8Var.s1 || !bf8Var.l1 || bf8Var.u1 || bf8Var.v1 || bf8Var.w1 || !hmVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(bf8Var.x0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = bf8Var.y0;
            if (j2 == 0 || bf8Var.K2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (bf8Var.x0 <= 0 && currentTimeMillis - j2 > 0 && fe8Var != null) {
                    fe8Var.e();
                }
                bf8Var.x0 = (currentTimeMillis - bf8Var.y0) + bf8Var.x0;
            }
            bf8Var.y0 = currentTimeMillis;
            i2 = Utilities.i(bf8Var.x0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (k40Var != null && (fmbVar2 = (fmb) k40Var.c) != null) {
            f2 = fmbVar2.currentSeek;
        }
        f2 = i2;
        if (!bf8Var.z0 && i2 == 1.0f && ((!af8Var.e || !bf8Var.K2) && !bf8Var.m2)) {
            bf8Var.z0 = true;
            post(new e38(this, (byte) 16));
        }
        gmb gmbVar2 = this.x;
        rfb rfbVar2 = gmbVar2.O0;
        if (rfbVar2 == null || rfbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            ovf ovfVar = bf8Var.R0;
            if (ovfVar == null) {
                ovfVar = new ovf((byte) 3);
                bf8Var.R0 = ovfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - bf8Var.E3) * f * f13;
            int i7 = bf8Var.m1;
            f3 = 1.0f;
            int g = gmbVar2.O0.g();
            f5 = 2.0f;
            ye8 ye8Var = bf8Var.P0;
            f6 = 8.0f;
            io ioVar = (io) ovfVar.d;
            int i8 = (g << 12) + i7;
            if (ovfVar.a != i8) {
                ovfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) ovfVar.b).append((CharSequence) "/").append((CharSequence) ovfVar.c).append((CharSequence) String.valueOf(g));
                ioVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = ye8Var.getY();
            og0 og0Var = ye8Var.b;
            float top = ((ioVar.e / 2.0f) + (y + og0Var.getTop())) - 1.0f;
            og0Var.setRightPadding((int) ioVar.c());
            canvas.translate((og0Var.getRightDrawableWidth() + (og0Var.getTextWidth() + (og0Var.getLeft() + (ye8Var.getLeft() + bm.M(4.0f))))) - Utilities.j(((og0Var.getRightDrawableWidth() + og0Var.getTextWidth()) + r0) - og0Var.getWidth(), r0, 0), top);
            float M = bm.M(8.0f);
            float M2 = bm.M(2.0f);
            bm.P.set(-M, -M2, ioVar.c() + M, ioVar.e + M2);
            ioVar.C = (int) (f14 * 160.0f);
            ioVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, bm.M(f6) - (bm.M(f6) * bf8Var.E3));
        boolean z = af8Var.e && (fmbVar = (fmb) k40Var.c) != null && fmbVar.isBuffering();
        boolean z2 = bf8Var.m2;
        boolean z3 = z2 && af8Var != null && af8Var.e && gmbVar2.l0;
        float d = bf8Var.q2.d(!z2 || z3);
        yhb yhbVar = bf8Var.Q0;
        int measuredWidth = getMeasuredWidth();
        int i9 = bf8Var.n1;
        int i10 = bf8Var.o1;
        float f15 = (f3 - bf8Var.E3) * f13;
        TextPaint textPaint = yhbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (yhbVar.i != i9) {
                yhbVar.g = 0.0f;
                yhbVar.h = true;
            }
            yhbVar.i = i9;
            ze8 ze8Var = yhbVar.a;
            Paint paint2 = ze8Var.a;
            Paint paint3 = ze8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? bm.M(f3) : bm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - bm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, bm.M(f3));
            float d2 = yhbVar.b.d(z3);
            if (d2 > 0.0f) {
                float U1 = bm.U1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(f3), vxb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - yhbVar.f) / f5) - yhbVar.e, bm.X1(d2, bm.M(f4), bm.M(16.0f)));
                yhbVar.d.draw(canvas);
                canvas.restore();
                i2 = U1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + bm.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float U12 = bm.U1(min, bm.O(f5), d2);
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
                            RectF rectF = bm.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, bm.U1(bm.O(f5), bm.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = yhbVar.h;
                                float f17 = yhbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    yhbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        yhbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    yhbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        yhbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) c4c.B(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(bm.U1(rectF.left, bm.M(5.0f) + (i12 * i4), d2), i4 - bm.M(5.0f), bm.M(5.0f));
                                rectF.right = Utilities.i(bm.U1(rectF.right, ((i12 + 1) * i4) - bm.M(5.0f), d2), i4 - bm.M(5.0f), bm.M(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, U12, U12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = bm.P;
                        rectF2.set(M5, 0.0f, f10, bm.U1(bm.O(f5), bm.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(bm.U1(rectF2.left, bm.M(5.0f) + (i13 * i4), d2), i4 - bm.M(5.0f), bm.M(5.0f));
                            rectF2.right = Utilities.i(bm.U1(rectF2.right, ((i13 + 1) * i4) - bm.M(5.0f), d2), i4 - bm.M(5.0f), bm.M(5.0f));
                        }
                        rectF2.right = bm.U1(rectF2.left, rectF2.right, f11);
                        if (i11 <= i9) {
                            paint3.setAlpha((int) (f15 * 255.0f * f7));
                            paint = paint3;
                        } else {
                            paint2.setAlpha((int) (85.0f * f15 * f7));
                            paint = paint2;
                        }
                        canvas.drawRoundRect(rectF2, U12, U12, paint);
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
    
        if (((fmb) r2.c).paused != false) goto L95;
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
        ze8 ze8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        sy3 sy3Var;
        bca bcaVar;
        boolean z2;
        float f5;
        boolean z3;
        gn gnVar;
        boolean E;
        k55 k55Var;
        fmb fmbVar;
        mib mibVar;
        Canvas canvas2 = canvas;
        bf8 bf8Var = this.y;
        he8 he8Var = bf8Var.D0;
        fe8 fe8Var = bf8Var.K0;
        af8 af8Var = bf8Var.p1;
        hm hmVar = bf8Var.F0;
        k40 k40Var = bf8Var.n2;
        le8 le8Var = bf8Var.l0;
        if (!bf8Var.l1) {
            bf8Var.P0.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = bf8Var.D2;
        ze8 ze8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(hp2.f(0.2f, -16777216, -1));
        } else {
            if (((gy) k40Var.e) != null || (fe8Var != null && (((mibVar = fe8Var.b) != null && (mibVar.x || mibVar.s)) || fe8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            um8 um8Var = bf8Var.y2;
            if (um8Var.n) {
                canvas2.save();
                float f6 = um8Var.O;
                float f7 = um8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, um8Var.o + um8Var.s, um8Var.p + um8Var.t);
                float f9 = um8Var.o;
                float f10 = um8Var.J;
                float f11 = um8Var.A;
                canvas2.translate((f10 * f11) + f9, (um8Var.K * f11) + um8Var.p);
            }
            if (((gy) k40Var.e) != null) {
                if (k40Var.a || ((ng6) k40Var.b) != null) {
                    if (!hmVar.B()) {
                        ze8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        ze8Var2.f.draw(canvas2);
                    }
                    hmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    hmVar.h(canvas2, null);
                    if (bf8Var.l1) {
                        gmb gmbVar = this.x;
                        boolean z5 = gmbVar.a;
                        if (z5 && (fmbVar = (fmb) k40Var.c) != null && fmbVar.paused && fmbVar.playerStubBitmap != null && fmbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((fmb) k40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((fmb) k40Var.c).playerStubBitmap.getHeight());
                            fmb fmbVar2 = (fmb) k40Var.c;
                            canvas2.drawBitmap(fmbVar2.playerStubBitmap, 0.0f, 0.0f, fmbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (k55Var = bf8Var.h3) != null && canvas2 == k55Var.s;
                            if (!z5 || (bf8Var.C0 && !gmbVar.H0 && !z6)) {
                                ((gy) k40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = bf8Var.z2;
                    gn gnVar2 = this.h;
                    gnVar = this.n;
                    if (z3) {
                        gnVar2.e(true, f5);
                        gnVar.e(true, f5);
                    }
                    if (af8Var.f) {
                        ng6 ng6Var = (ng6) k40Var.b;
                        if (ng6Var != null) {
                            if (!k40Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (af8Var.e) {
                        if (((gy) k40Var.e) != null) {
                            fmb fmbVar3 = (fmb) k40Var.c;
                            if (fmbVar3 != null) {
                                if (k40Var.a) {
                                    if (fmbVar3.progress == 0.0f) {
                                        if (fmbVar3 != null) {
                                            if (fmbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    E = true;
                                }
                            }
                        }
                        E = false;
                    } else {
                        E = hmVar.E();
                    }
                    gnVar2.e(false, (bf8Var.l1 || E || af8Var.b != null) ? 0.0f : 1.0f);
                    gnVar.e(false, gnVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (gnVar.c > 0.0f) {
                        RectF rectF = bm.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (gnVar.c * 255.0f);
                        tf1 tf1Var = this.f;
                        tf1Var.a.setAlpha(i);
                        tf1Var.c.setAlpha(i);
                        tf1Var.f = getMeasuredWidth() << 1;
                        tf1Var.n = 1.3f;
                        tf1Var.a(bm.M(10.0f), canvas2, rectF, this);
                    }
                    bf8Var.z2 = false;
                } else {
                    invalidate();
                }
            }
            if (af8Var.d) {
                canvas2.drawColor(hp2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = bf8Var.z2;
                gn gnVar22 = this.h;
                gnVar = this.n;
                if (z3) {
                }
                if (af8Var.f) {
                }
                gnVar22.e(false, (bf8Var.l1 || E || af8Var.b != null) ? 0.0f : 1.0f);
                gnVar.e(false, gnVar22.c == 1.0f ? 1.0f : 0.0f);
                if (gnVar.c > 0.0f) {
                }
                bf8Var.z2 = false;
            } else {
                if (!hmVar.B()) {
                    ze8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    ze8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                hmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                hmVar.h(canvas2, null);
                canvas2.restore();
                z3 = bf8Var.z2;
                gn gnVar222 = this.h;
                gnVar = this.n;
                if (z3) {
                }
                if (af8Var.f) {
                }
                gnVar222.e(false, (bf8Var.l1 || E || af8Var.b != null) ? 0.0f : 1.0f);
                gnVar.e(false, gnVar222.c == 1.0f ? 1.0f : 0.0f);
                if (gnVar.c > 0.0f) {
                }
                bf8Var.z2 = false;
            }
        }
        if (le8Var.getAlpha() > 0.0f) {
            if (le8Var.getAlpha() == 1.0f) {
                canvas2.save();
                ze8Var = ze8Var2;
                z2 = false;
            } else {
                z2 = false;
                ze8Var = ze8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, le8Var.getMeasuredWidth(), le8Var.getMeasuredHeight(), (int) (le8Var.getAlpha() * 255.0f), 31);
            }
            fe8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            ze8Var = ze8Var2;
            r15 = 0;
        }
        if (!bf8Var.A0 && hmVar.E()) {
            bf8Var.A0 = true;
            bf8Var.invalidate();
        }
        hideInterfaceAlpha = bf8Var.getHideInterfaceAlpha();
        Drawable drawable = ze8Var.d;
        Paint paint = ze8Var.c;
        Drawable drawable2 = ze8Var.e;
        drawable.setAlpha(ov7.d4);
        ze8Var.d.draw(canvas2);
        if (bf8Var.d1 || !bf8Var.Y1 || le8Var.getVisibility() == 0) {
            if (le8Var.getVisibility() == 0) {
                int M = bm.M(72.0f);
                int top = le8Var.getTop() + ((int) (le8Var.getTextTop() - bm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / bm.M(60.0f) > 0.0f && le8Var.w0 && le8Var.r0.getBottom() - le8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (le8Var.getTop() + ((int) (le8Var.getMaxTop() - bm.M(24.0f))))) / bm.M(60.0f) > 0.0f) {
                        bf8Var.H2 = true;
                    }
                    f = 0.0f;
                } else if (bf8Var.I2) {
                    bf8Var.I2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (le8Var.getTop() + ((int) (le8Var.getMaxTop() - bm.M(24.0f))))) / bm.M(60.0f) > 0.0f) {
                        bf8Var.H2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (le8Var.getProgressToBlackout() == 0.0f) {
                        bf8Var.H2 = r15;
                    }
                }
                float e = this.e.e(r15, bf8Var.H2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(hp2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !af8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(hp2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || le8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (le8Var.t0) {
                        le8Var.t0 = r15;
                        le8Var.invalidate();
                    }
                    if (le8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (le8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(le8Var.getX(), le8Var.getY() - le8Var.getScrollY());
                    le8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (le8Var.t0 != z7) {
                    le8Var.t0 = z7;
                    le8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = bf8Var.N0;
                if (f3 != 0.0f || (bcaVar = bf8Var.M0) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = bf8Var.b3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    cca ccaVar = bcaVar.f;
                    ImageReceiver imageReceiver = bcaVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (bcaVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        bcaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = ccaVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (bm.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (bm.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (ccaVar.K / 2.0f), (imageReceiver.x() - (bm.M(8.0f) * f13)) - bcaVar.c.getHeight());
                        bcaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !bf8Var.h2 ? f4 : 0.0f);
                if (bf8Var.l1) {
                    boolean z8 = (le8Var.getVisibility() == 0 && (bf8Var.H2 || le8Var.w0)) ? z : r15;
                    bf8Var.K2 = (le8Var.getVisibility() != 0 || le8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    gmb gmbVar2 = ((xlb) bf8Var.r1).d;
                    gmbVar2.L0 = z8;
                    gmbVar2.U();
                    ((xlb) bf8Var.r1).d.m1 = bf8Var.K2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                sy3Var = bf8Var.L0;
                if (sy3Var == null) {
                    sy3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!af8Var.f) {
                int M2 = bm.M(bf8Var.Y1 ? 56.0f : 110.0f);
                if ((bf8Var.d1 || !bf8Var.Y1) && le8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, he8Var.getMeasuredHeight() - M2, getMeasuredWidth(), he8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = bf8Var.N0;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !bf8Var.h2 ? f4 : 0.0f);
        if (bf8Var.l1) {
        }
        if (f2 <= 0.0f) {
        }
        sy3Var = bf8Var.L0;
        if (sy3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ng6 ng6Var;
        bf8 bf8Var = this.y;
        k40 k40Var = bf8Var.n2;
        if (!bf8Var.l1 || bf8Var.D2 || ((gy) k40Var.e) == null || (ng6Var = (ng6) k40Var.b) == null || !ng6Var.p() || !((gy) k40Var.e).dispatchTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y.K0) {
            return true;
        }
        if (!this.r) {
            return super.drawChild(canvas, view, j);
        }
        e41 e41Var = e41.x;
        if (e41Var == null || view != e41Var.e) {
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
        this.y.L0.i();
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 15));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bf8 bf8Var = this.y;
        bf8Var.L0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        xe8 xe8Var = bf8Var.r1;
        if (xe8Var != null) {
            gmb gmbVar = ((xlb) xe8Var).d;
            gmbVar.Y0 = false;
            gmbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.W.getLayoutParams();
        layoutParams.rightMargin = bm.M(42.0f);
        layoutParams.topMargin = bm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
