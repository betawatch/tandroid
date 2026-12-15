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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ne8 extends ep5 {
    public final gn d;
    public final gn e;
    public final tf1 f;
    public final gn h;
    public final gn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ ff8 w;
    public final /* synthetic */ smb x;
    public final /* synthetic */ hf8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne8(hf8 hf8Var, Context context, ff8 ff8Var, smb smbVar) {
        super(context);
        this.y = hf8Var;
        this.w = ff8Var;
        this.x = smbVar;
        f73 f73Var = f73.f;
        this.d = new gn(150L, this, f73Var);
        this.e = new gn(150L, this, f73Var);
        this.f = new tf1(32, uv7.m1, uv7.O3);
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
        xfb xfbVar;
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
        rmb rmbVar;
        rmb rmbVar2;
        hf8 hf8Var = this.y;
        float f13 = hf8Var.j1;
        le8 le8Var = hf8Var.K0;
        k40 k40Var = hf8Var.n2;
        gf8 gf8Var = hf8Var.p1;
        hm hmVar = hf8Var.F0;
        if (hmVar.E() || ((gf8Var.e && k40Var.a) || (gf8Var.f && k40Var.a))) {
            hf8 hf8Var2 = gf8Var.k;
            TL_stories.PeerStories peerStories = hf8Var2.V0;
            smb smbVar = hf8Var2.k0;
            if (peerStories == null && (peerStories = hf8Var2.t1.x(hf8Var2.c1)) == null && (Y1 = oj7.s1(hf8Var2.d2).Y1(hf8Var2.c1)) != null) {
                peerStories = Y1.stories;
            }
            if (hf8Var2.l1 && (storyItem2 = gf8Var.a) != null && peerStories != null && ((!ugb.v(storyItem2) && ((i = gf8Var.a.id) > peerStories.max_read_id || i > hf8Var2.t1.f.get(hf8Var2.c1, 0))) || hf8Var2.d1)) {
                TL_stories.PeerStories peerStories2 = smbVar.Q0;
                egb egbVar = hf8Var2.t1;
                if (peerStories2 == null) {
                    long j = hf8Var2.c1;
                    TL_stories.StoryItem storyItem3 = gf8Var.a;
                    TL_stories.PeerStories x = egbVar.x(j);
                    if (x == null) {
                        x = egbVar.y(j);
                    }
                    if (egbVar.X(x, storyItem3, false)) {
                        smbVar.c1 = true;
                    }
                } else if (egbVar.X(peerStories2, gf8Var.a, true)) {
                    smbVar.c1 = true;
                }
            } else if (hf8Var2.l1 && (storyItem = gf8Var.a) != null && (xfbVar = smbVar.O0) != null && xfbVar.r(storyItem.id)) {
                smbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = hf8Var.getHideInterfaceAlpha();
        if (gf8Var.e) {
            rmb rmbVar3 = (rmb) k40Var.c;
            if (rmbVar3 != null) {
                i2 = Utilities.i(rmbVar3.getPlaybackProgress(hf8Var.s2), 1.0f, 0.0f);
                if (k40Var.a && le8Var != null) {
                    le8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (hf8Var.s1 || !hf8Var.l1 || hf8Var.u1 || hf8Var.v1 || hf8Var.w1 || !hmVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(hf8Var.x0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = hf8Var.y0;
            if (j2 == 0 || hf8Var.K2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (hf8Var.x0 <= 0 && currentTimeMillis - j2 > 0 && le8Var != null) {
                    le8Var.e();
                }
                hf8Var.x0 = (currentTimeMillis - hf8Var.y0) + hf8Var.x0;
            }
            hf8Var.y0 = currentTimeMillis;
            i2 = Utilities.i(hf8Var.x0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (k40Var != null && (rmbVar2 = (rmb) k40Var.c) != null) {
            f2 = rmbVar2.currentSeek;
        }
        f2 = i2;
        if (!hf8Var.z0 && i2 == 1.0f && ((!gf8Var.e || !hf8Var.K2) && !hf8Var.m2)) {
            hf8Var.z0 = true;
            post(new j28(this, (byte) 17));
        }
        smb smbVar2 = this.x;
        xfb xfbVar2 = smbVar2.O0;
        if (xfbVar2 == null || xfbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            cwf cwfVar = hf8Var.R0;
            if (cwfVar == null) {
                cwfVar = new cwf((byte) 3);
                hf8Var.R0 = cwfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - hf8Var.E3) * f * f13;
            int i7 = hf8Var.m1;
            f3 = 1.0f;
            int g = smbVar2.O0.g();
            f5 = 2.0f;
            ef8 ef8Var = hf8Var.P0;
            f6 = 8.0f;
            io ioVar = (io) cwfVar.d;
            int i8 = (g << 12) + i7;
            if (cwfVar.a != i8) {
                cwfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) cwfVar.b).append((CharSequence) "/").append((CharSequence) cwfVar.c).append((CharSequence) String.valueOf(g));
                ioVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = ef8Var.getY();
            og0 og0Var = ef8Var.b;
            float top = ((ioVar.e / 2.0f) + (y + og0Var.getTop())) - 1.0f;
            og0Var.setRightPadding((int) ioVar.c());
            canvas.translate((og0Var.getRightDrawableWidth() + (og0Var.getTextWidth() + (og0Var.getLeft() + (ef8Var.getLeft() + bm.M(4.0f))))) - Utilities.j(((og0Var.getRightDrawableWidth() + og0Var.getTextWidth()) + r0) - og0Var.getWidth(), r0, 0), top);
            float M = bm.M(8.0f);
            float M2 = bm.M(2.0f);
            bm.P.set(-M, -M2, ioVar.c() + M, ioVar.e + M2);
            ioVar.C = (int) (f14 * 160.0f);
            ioVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, bm.M(f6) - (bm.M(f6) * hf8Var.E3));
        boolean z = gf8Var.e && (rmbVar = (rmb) k40Var.c) != null && rmbVar.isBuffering();
        boolean z2 = hf8Var.m2;
        boolean z3 = z2 && gf8Var != null && gf8Var.e && smbVar2.l0;
        float d = hf8Var.q2.d(!z2 || z3);
        kib kibVar = hf8Var.Q0;
        int measuredWidth = getMeasuredWidth();
        int i9 = hf8Var.n1;
        int i10 = hf8Var.o1;
        float f15 = (f3 - hf8Var.E3) * f13;
        TextPaint textPaint = kibVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (kibVar.i != i9) {
                kibVar.g = 0.0f;
                kibVar.h = true;
            }
            kibVar.i = i9;
            ff8 ff8Var = kibVar.a;
            Paint paint2 = ff8Var.a;
            Paint paint3 = ff8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? bm.M(f3) : bm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - bm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, bm.M(f3));
            float d2 = kibVar.b.d(z3);
            if (d2 > 0.0f) {
                float U1 = bm.U1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(f3), gyb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - kibVar.f) / f5) - kibVar.e, bm.X1(d2, bm.M(f4), bm.M(16.0f)));
                kibVar.d.draw(canvas);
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
                                boolean z6 = kibVar.h;
                                float f17 = kibVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    kibVar.g = f12;
                                    if (f12 > 0.5f) {
                                        kibVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    kibVar.g = f12;
                                    if (f12 < -0.5f) {
                                        kibVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) n4c.B(f15, 51.0f, d, f12);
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
    
        if (((rmb) r2.c).paused != false) goto L95;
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
        ff8 ff8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        vy3 vy3Var;
        hca hcaVar;
        boolean z2;
        float f5;
        boolean z3;
        gn gnVar;
        boolean E;
        p55 p55Var;
        rmb rmbVar;
        yib yibVar;
        Canvas canvas2 = canvas;
        hf8 hf8Var = this.y;
        ne8 ne8Var = hf8Var.D0;
        le8 le8Var = hf8Var.K0;
        gf8 gf8Var = hf8Var.p1;
        hm hmVar = hf8Var.F0;
        k40 k40Var = hf8Var.n2;
        re8 re8Var = hf8Var.l0;
        if (!hf8Var.l1) {
            hf8Var.P0.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = hf8Var.D2;
        ff8 ff8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(hp2.f(0.2f, -16777216, -1));
        } else {
            if (((gy) k40Var.e) != null || (le8Var != null && (((yibVar = le8Var.b) != null && (yibVar.x || yibVar.s)) || le8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            an8 an8Var = hf8Var.y2;
            if (an8Var.n) {
                canvas2.save();
                float f6 = an8Var.O;
                float f7 = an8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, an8Var.o + an8Var.s, an8Var.p + an8Var.t);
                float f9 = an8Var.o;
                float f10 = an8Var.J;
                float f11 = an8Var.A;
                canvas2.translate((f10 * f11) + f9, (an8Var.K * f11) + an8Var.p);
            }
            if (((gy) k40Var.e) != null) {
                if (k40Var.a || ((sg6) k40Var.b) != null) {
                    if (!hmVar.B()) {
                        ff8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        ff8Var2.f.draw(canvas2);
                    }
                    hmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    hmVar.h(canvas2, null);
                    if (hf8Var.l1) {
                        smb smbVar = this.x;
                        boolean z5 = smbVar.a;
                        if (z5 && (rmbVar = (rmb) k40Var.c) != null && rmbVar.paused && rmbVar.playerStubBitmap != null && rmbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((rmb) k40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((rmb) k40Var.c).playerStubBitmap.getHeight());
                            rmb rmbVar2 = (rmb) k40Var.c;
                            canvas2.drawBitmap(rmbVar2.playerStubBitmap, 0.0f, 0.0f, rmbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (p55Var = hf8Var.h3) != null && canvas2 == p55Var.s;
                            if (!z5 || (hf8Var.C0 && !smbVar.H0 && !z6)) {
                                ((gy) k40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = hf8Var.z2;
                    gn gnVar2 = this.h;
                    gnVar = this.n;
                    if (z3) {
                        gnVar2.e(true, f5);
                        gnVar.e(true, f5);
                    }
                    if (gf8Var.f) {
                        sg6 sg6Var = (sg6) k40Var.b;
                        if (sg6Var != null) {
                            if (!k40Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (gf8Var.e) {
                        if (((gy) k40Var.e) != null) {
                            rmb rmbVar3 = (rmb) k40Var.c;
                            if (rmbVar3 != null) {
                                if (k40Var.a) {
                                    if (rmbVar3.progress == 0.0f) {
                                        if (rmbVar3 != null) {
                                            if (rmbVar3.isBuffering()) {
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
                    gnVar2.e(false, (hf8Var.l1 || E || gf8Var.b != null) ? 0.0f : 1.0f);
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
                    hf8Var.z2 = false;
                } else {
                    invalidate();
                }
            }
            if (gf8Var.d) {
                canvas2.drawColor(hp2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = hf8Var.z2;
                gn gnVar22 = this.h;
                gnVar = this.n;
                if (z3) {
                }
                if (gf8Var.f) {
                }
                gnVar22.e(false, (hf8Var.l1 || E || gf8Var.b != null) ? 0.0f : 1.0f);
                gnVar.e(false, gnVar22.c == 1.0f ? 1.0f : 0.0f);
                if (gnVar.c > 0.0f) {
                }
                hf8Var.z2 = false;
            } else {
                if (!hmVar.B()) {
                    ff8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    ff8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                hmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                hmVar.h(canvas2, null);
                canvas2.restore();
                z3 = hf8Var.z2;
                gn gnVar222 = this.h;
                gnVar = this.n;
                if (z3) {
                }
                if (gf8Var.f) {
                }
                gnVar222.e(false, (hf8Var.l1 || E || gf8Var.b != null) ? 0.0f : 1.0f);
                gnVar.e(false, gnVar222.c == 1.0f ? 1.0f : 0.0f);
                if (gnVar.c > 0.0f) {
                }
                hf8Var.z2 = false;
            }
        }
        if (re8Var.getAlpha() > 0.0f) {
            if (re8Var.getAlpha() == 1.0f) {
                canvas2.save();
                ff8Var = ff8Var2;
                z2 = false;
            } else {
                z2 = false;
                ff8Var = ff8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, re8Var.getMeasuredWidth(), re8Var.getMeasuredHeight(), (int) (re8Var.getAlpha() * 255.0f), 31);
            }
            le8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            ff8Var = ff8Var2;
            r15 = 0;
        }
        if (!hf8Var.A0 && hmVar.E()) {
            hf8Var.A0 = true;
            hf8Var.invalidate();
        }
        hideInterfaceAlpha = hf8Var.getHideInterfaceAlpha();
        Drawable drawable = ff8Var.d;
        Paint paint = ff8Var.c;
        Drawable drawable2 = ff8Var.e;
        drawable.setAlpha(uv7.d4);
        ff8Var.d.draw(canvas2);
        if (hf8Var.d1 || !hf8Var.Y1 || re8Var.getVisibility() == 0) {
            if (re8Var.getVisibility() == 0) {
                int M = bm.M(72.0f);
                int top = re8Var.getTop() + ((int) (re8Var.getTextTop() - bm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / bm.M(60.0f) > 0.0f && re8Var.w0 && re8Var.r0.getBottom() - re8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (re8Var.getTop() + ((int) (re8Var.getMaxTop() - bm.M(24.0f))))) / bm.M(60.0f) > 0.0f) {
                        hf8Var.H2 = true;
                    }
                    f = 0.0f;
                } else if (hf8Var.I2) {
                    hf8Var.I2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (re8Var.getTop() + ((int) (re8Var.getMaxTop() - bm.M(24.0f))))) / bm.M(60.0f) > 0.0f) {
                        hf8Var.H2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (re8Var.getProgressToBlackout() == 0.0f) {
                        hf8Var.H2 = r15;
                    }
                }
                float e = this.e.e(r15, hf8Var.H2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(hp2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !gf8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(hp2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || re8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (re8Var.t0) {
                        re8Var.t0 = r15;
                        re8Var.invalidate();
                    }
                    if (re8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (re8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(re8Var.getX(), re8Var.getY() - re8Var.getScrollY());
                    re8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (re8Var.t0 != z7) {
                    re8Var.t0 = z7;
                    re8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = hf8Var.N0;
                if (f3 != 0.0f || (hcaVar = hf8Var.M0) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = hf8Var.b3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    ica icaVar = hcaVar.f;
                    ImageReceiver imageReceiver = hcaVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (hcaVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        hcaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = icaVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (bm.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (bm.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (icaVar.K / 2.0f), (imageReceiver.x() - (bm.M(8.0f) * f13)) - hcaVar.c.getHeight());
                        hcaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !hf8Var.h2 ? f4 : 0.0f);
                if (hf8Var.l1) {
                    boolean z8 = (re8Var.getVisibility() == 0 && (hf8Var.H2 || re8Var.w0)) ? z : r15;
                    hf8Var.K2 = (re8Var.getVisibility() != 0 || re8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    smb smbVar2 = ((jmb) hf8Var.r1).d;
                    smbVar2.L0 = z8;
                    smbVar2.U();
                    ((jmb) hf8Var.r1).d.m1 = hf8Var.K2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                vy3Var = hf8Var.L0;
                if (vy3Var == null) {
                    vy3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!gf8Var.f) {
                int M2 = bm.M(hf8Var.Y1 ? 56.0f : 110.0f);
                if ((hf8Var.d1 || !hf8Var.Y1) && re8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, ne8Var.getMeasuredHeight() - M2, getMeasuredWidth(), ne8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = hf8Var.N0;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !hf8Var.h2 ? f4 : 0.0f);
        if (hf8Var.l1) {
        }
        if (f2 <= 0.0f) {
        }
        vy3Var = hf8Var.L0;
        if (vy3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sg6 sg6Var;
        hf8 hf8Var = this.y;
        k40 k40Var = hf8Var.n2;
        if (!hf8Var.l1 || hf8Var.D2 || ((gy) k40Var.e) == null || (sg6Var = (sg6) k40Var.b) == null || !sg6Var.p() || !((gy) k40Var.e).dispatchTouchEvent(motionEvent)) {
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
        hf8 hf8Var = this.y;
        hf8Var.L0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        df8 df8Var = hf8Var.r1;
        if (df8Var != null) {
            smb smbVar = ((jmb) df8Var).d;
            smbVar.Y0 = false;
            smbVar.U();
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
