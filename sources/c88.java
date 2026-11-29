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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class c88 extends mk5 {
    public final mn d;
    public final mn e;
    public final ff1 f;
    public final mn h;
    public final mn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ v88 w;
    public final /* synthetic */ lfb x;
    public final /* synthetic */ x88 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c88(x88 x88Var, Context context, v88 v88Var, lfb lfbVar) {
        super(context);
        this.y = x88Var;
        this.w = v88Var;
        this.x = lfbVar;
        r53 r53Var = r53.f;
        this.d = new mn(150L, this, r53Var);
        this.e = new mn(150L, this, r53Var);
        this.f = new ff1(32, op7.m1, op7.O3);
        mn mnVar = new mn(this);
        this.h = mnVar;
        mn mnVar2 = new mn(this);
        this.n = mnVar2;
        mnVar.g = 500L;
        mnVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        s8b s8bVar;
        TL_stories.StoryItem storyItem2;
        int i;
        TLRPC.UserFull Z1;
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
        kfb kfbVar;
        kfb kfbVar2;
        x88 x88Var = this.y;
        float f13 = x88Var.y1;
        a88 a88Var = x88Var.Z0;
        c40 c40Var = x88Var.C2;
        w88 w88Var = x88Var.E1;
        nm nmVar = x88Var.U0;
        if (nmVar.E() || ((w88Var.e && c40Var.a) || (w88Var.f && c40Var.a))) {
            x88 x88Var2 = w88Var.k;
            TL_stories.PeerStories peerStories = x88Var2.k1;
            lfb lfbVar = x88Var2.z0;
            if (peerStories == null && (peerStories = x88Var2.I1.x(x88Var2.r1)) == null && (Z1 = ye7.t1(x88Var2.s2).Z1(x88Var2.r1)) != null) {
                peerStories = Z1.stories;
            }
            if (x88Var2.A1 && (storyItem2 = w88Var.a) != null && peerStories != null && ((!q9b.v(storyItem2) && ((i = w88Var.a.id) > peerStories.max_read_id || i > x88Var2.I1.f.get(x88Var2.r1, 0))) || x88Var2.s1)) {
                TL_stories.PeerStories peerStories2 = lfbVar.Q0;
                z8b z8bVar = x88Var2.I1;
                if (peerStories2 == null) {
                    long j = x88Var2.r1;
                    TL_stories.StoryItem storyItem3 = w88Var.a;
                    TL_stories.PeerStories x = z8bVar.x(j);
                    if (x == null) {
                        x = z8bVar.y(j);
                    }
                    if (z8bVar.X(x, storyItem3, false)) {
                        lfbVar.c1 = true;
                    }
                } else if (z8bVar.X(peerStories2, w88Var.a, true)) {
                    lfbVar.c1 = true;
                }
            } else if (x88Var2.A1 && (storyItem = w88Var.a) != null && (s8bVar = lfbVar.O0) != null && s8bVar.r(storyItem.id)) {
                lfbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = x88Var.getHideInterfaceAlpha();
        if (w88Var.e) {
            kfb kfbVar3 = (kfb) c40Var.c;
            if (kfbVar3 != null) {
                i2 = Utilities.i(kfbVar3.getPlaybackProgress(x88Var.H2), 1.0f, 0.0f);
                if (c40Var.a && a88Var != null) {
                    a88Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (x88Var.H1 || !x88Var.A1 || x88Var.J1 || x88Var.K1 || x88Var.L1 || !nmVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(x88Var.M0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = x88Var.N0;
            if (j2 == 0 || x88Var.Z2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (x88Var.M0 <= 0 && currentTimeMillis - j2 > 0 && a88Var != null) {
                    a88Var.e();
                }
                x88Var.M0 = (currentTimeMillis - x88Var.N0) + x88Var.M0;
            }
            x88Var.N0 = currentTimeMillis;
            i2 = Utilities.i(x88Var.M0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (c40Var != null && (kfbVar2 = (kfb) c40Var.c) != null) {
            f2 = kfbVar2.currentSeek;
        }
        f2 = i2;
        if (!x88Var.O0 && i2 == 1.0f && ((!w88Var.e || !x88Var.Z2) && !x88Var.B2)) {
            x88Var.O0 = true;
            post(new z48(this, (byte) 5));
        }
        lfb lfbVar2 = this.x;
        s8b s8bVar2 = lfbVar2.O0;
        if (s8bVar2 == null || s8bVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            hof hofVar = x88Var.g1;
            if (hofVar == null) {
                hofVar = new hof((byte) 3);
                x88Var.g1 = hofVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - x88Var.T3) * f * f13;
            int i7 = x88Var.B1;
            f3 = 1.0f;
            int g = lfbVar2.O0.g();
            f5 = 2.0f;
            u88 u88Var = x88Var.e1;
            f6 = 8.0f;
            io ioVar = (io) hofVar.d;
            int i8 = (g << 12) + i7;
            if (hofVar.a != i8) {
                hofVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) hofVar.b).append((CharSequence) "/").append((CharSequence) hofVar.c).append((CharSequence) String.valueOf(g));
                ioVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = u88Var.getY();
            fg0 fg0Var = u88Var.b;
            float top = ((ioVar.e / 2.0f) + (y + fg0Var.getTop())) - 1.0f;
            fg0Var.setRightPadding((int) ioVar.c());
            canvas.translate((fg0Var.getRightDrawableWidth() + (fg0Var.getTextWidth() + (fg0Var.getLeft() + (u88Var.getLeft() + hm.L(4.0f))))) - Utilities.j(((fg0Var.getRightDrawableWidth() + fg0Var.getTextWidth()) + r0) - fg0Var.getWidth(), r0, 0), top);
            float L = hm.L(8.0f);
            float L2 = hm.L(2.0f);
            hm.P.set(-L, -L2, ioVar.c() + L, ioVar.e + L2);
            ioVar.C = (int) (f14 * 160.0f);
            ioVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, hm.L(f6) - (hm.L(f6) * x88Var.T3));
        boolean z = w88Var.e && (kfbVar = (kfb) c40Var.c) != null && kfbVar.isBuffering();
        boolean z2 = x88Var.B2;
        boolean z3 = z2 && w88Var != null && w88Var.e && lfbVar2.l0;
        float d = x88Var.F2.d(!z2 || z3);
        bbb bbbVar = x88Var.f1;
        int measuredWidth = getMeasuredWidth();
        int i9 = x88Var.C1;
        int i10 = x88Var.D1;
        float f15 = (f3 - x88Var.T3) * f13;
        TextPaint textPaint = bbbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (bbbVar.i != i9) {
                bbbVar.g = 0.0f;
                bbbVar.h = true;
            }
            bbbVar.i = i9;
            v88 v88Var = bbbVar.a;
            Paint paint2 = v88Var.a;
            Paint paint3 = v88Var.b;
            int L3 = i10 > 100 ? 1 : i10 >= 50 ? hm.L(f3) : hm.L(f5);
            boolean z5 = z4;
            float L4 = ((measuredWidth - hm.L(10.0f)) - ((i10 - 1) * L3)) / i10;
            float min = Math.min(L4 / f5, hm.L(f3));
            float d2 = bbbVar.b.d(z3);
            if (d2 > 0.0f) {
                float R1 = hm.R1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = L3;
                textPaint.setShadowLayer(hm.L(3.0f), 0.0f, hm.L(f3), brb.p1(d2, 805306368));
                canvas.translate(((measuredWidth - bbbVar.f) / f5) - bbbVar.e, hm.U1(d2, hm.L(f4), hm.L(16.0f)));
                bbbVar.d.draw(canvas);
                canvas.restore();
                i2 = R1;
            } else {
                i3 = L3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float L5 = (i11 * L4) + hm.L(5.0f) + (-0.0f) + (i3 * i11);
                if (L5 <= measuredWidth) {
                    float f16 = L5 + L4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float R12 = hm.R1(min, hm.N(f5), d2);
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
                            RectF rectF = hm.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(L5, 0.0f, f16, hm.R1(hm.N(f5), hm.N(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = bbbVar.h;
                                float f17 = bbbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    bbbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        bbbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    bbbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        bbbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) yqb.C(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(hm.R1(rectF.left, hm.L(5.0f) + (i12 * i4), d2), i4 - hm.L(5.0f), hm.L(5.0f));
                                rectF.right = Utilities.i(hm.R1(rectF.right, ((i12 + 1) * i4) - hm.L(5.0f), d2), i4 - hm.L(5.0f), hm.L(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, R12, R12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = hm.P;
                        rectF2.set(L5, 0.0f, f10, hm.R1(hm.N(f5), hm.N(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(hm.R1(rectF2.left, hm.L(5.0f) + (i13 * i4), d2), i4 - hm.L(5.0f), hm.L(5.0f));
                            rectF2.right = Utilities.i(hm.R1(rectF2.right, ((i13 + 1) * i4) - hm.L(5.0f), d2), i4 - hm.L(5.0f), hm.L(5.0f));
                        }
                        rectF2.right = hm.R1(rectF2.left, rectF2.right, f11);
                        if (i11 <= i9) {
                            paint3.setAlpha((int) (f15 * 255.0f * f7));
                            paint = paint3;
                        } else {
                            paint2.setAlpha((int) (85.0f * f15 * f7));
                            paint = paint2;
                        }
                        canvas.drawRoundRect(rectF2, R12, R12, paint);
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
    
        if (((kfb) r2.c).paused != false) goto L95;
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
        v88 v88Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        yw3 yw3Var;
        y5a y5aVar;
        boolean z2;
        float f5;
        boolean z3;
        mn mnVar;
        boolean E;
        k15 k15Var;
        kfb kfbVar;
        qbb qbbVar;
        Canvas canvas2 = canvas;
        x88 x88Var = this.y;
        c88 c88Var = x88Var.S0;
        a88 a88Var = x88Var.Z0;
        w88 w88Var = x88Var.E1;
        nm nmVar = x88Var.U0;
        c40 c40Var = x88Var.C2;
        h88 h88Var = x88Var.A0;
        if (!x88Var.A1) {
            x88Var.e1.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = x88Var.S2;
        v88 v88Var2 = this.w;
        if (z4) {
            canvas2.drawColor(co2.f(0.2f, -16777216, -1));
        } else {
            if (((jy) c40Var.e) != null || (a88Var != null && (((qbbVar = a88Var.b) != null && (qbbVar.x || qbbVar.s)) || a88Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            og8 og8Var = x88Var.N2;
            if (og8Var.n) {
                canvas2.save();
                float f6 = og8Var.O;
                float f7 = og8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, og8Var.o + og8Var.s, og8Var.p + og8Var.t);
                float f9 = og8Var.o;
                float f10 = og8Var.J;
                float f11 = og8Var.A;
                canvas2.translate((f10 * f11) + f9, (og8Var.K * f11) + og8Var.p);
            }
            if (((jy) c40Var.e) != null) {
                if (c40Var.a || ((wb6) c40Var.b) != null) {
                    if (!nmVar.B()) {
                        v88Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        v88Var2.f.draw(canvas2);
                    }
                    nmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    nmVar.h(canvas2, null);
                    if (x88Var.A1) {
                        lfb lfbVar = this.x;
                        boolean z5 = lfbVar.a;
                        if (z5 && (kfbVar = (kfb) c40Var.c) != null && kfbVar.paused && kfbVar.playerStubBitmap != null && kfbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((kfb) c40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((kfb) c40Var.c).playerStubBitmap.getHeight());
                            kfb kfbVar2 = (kfb) c40Var.c;
                            canvas2.drawBitmap(kfbVar2.playerStubBitmap, 0.0f, 0.0f, kfbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (k15Var = x88Var.w3) != null && canvas2 == k15Var.s;
                            if (!z5 || (x88Var.R0 && !lfbVar.H0 && !z6)) {
                                ((jy) c40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = x88Var.O2;
                    mn mnVar2 = this.h;
                    mnVar = this.n;
                    if (z3) {
                        mnVar2.e(true, f5);
                        mnVar.e(true, f5);
                    }
                    if (w88Var.f) {
                        wb6 wb6Var = (wb6) c40Var.b;
                        if (wb6Var != null) {
                            if (!c40Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (w88Var.e) {
                        if (((jy) c40Var.e) != null) {
                            kfb kfbVar3 = (kfb) c40Var.c;
                            if (kfbVar3 != null) {
                                if (c40Var.a) {
                                    if (kfbVar3.progress == 0.0f) {
                                        if (kfbVar3 != null) {
                                            if (kfbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    E = true;
                                }
                            }
                        }
                        E = false;
                    } else {
                        E = nmVar.E();
                    }
                    mnVar2.e(false, (x88Var.A1 || E || w88Var.b != null) ? 0.0f : 1.0f);
                    mnVar.e(false, mnVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (mnVar.c > 0.0f) {
                        RectF rectF = hm.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (mnVar.c * 255.0f);
                        ff1 ff1Var = this.f;
                        ff1Var.a.setAlpha(i);
                        ff1Var.c.setAlpha(i);
                        ff1Var.f = getMeasuredWidth() << 1;
                        ff1Var.n = 1.3f;
                        ff1Var.a(hm.L(10.0f), canvas2, rectF, this);
                    }
                    x88Var.O2 = false;
                } else {
                    invalidate();
                }
            }
            if (w88Var.d) {
                canvas2.drawColor(co2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = x88Var.O2;
                mn mnVar22 = this.h;
                mnVar = this.n;
                if (z3) {
                }
                if (w88Var.f) {
                }
                mnVar22.e(false, (x88Var.A1 || E || w88Var.b != null) ? 0.0f : 1.0f);
                mnVar.e(false, mnVar22.c == 1.0f ? 1.0f : 0.0f);
                if (mnVar.c > 0.0f) {
                }
                x88Var.O2 = false;
            } else {
                if (!nmVar.B()) {
                    v88Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    v88Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                nmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                nmVar.h(canvas2, null);
                canvas2.restore();
                z3 = x88Var.O2;
                mn mnVar222 = this.h;
                mnVar = this.n;
                if (z3) {
                }
                if (w88Var.f) {
                }
                mnVar222.e(false, (x88Var.A1 || E || w88Var.b != null) ? 0.0f : 1.0f);
                mnVar.e(false, mnVar222.c == 1.0f ? 1.0f : 0.0f);
                if (mnVar.c > 0.0f) {
                }
                x88Var.O2 = false;
            }
        }
        if (h88Var.getAlpha() > 0.0f) {
            if (h88Var.getAlpha() == 1.0f) {
                canvas2.save();
                v88Var = v88Var2;
                z2 = false;
            } else {
                z2 = false;
                v88Var = v88Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, h88Var.getMeasuredWidth(), h88Var.getMeasuredHeight(), (int) (h88Var.getAlpha() * 255.0f), 31);
            }
            a88Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            v88Var = v88Var2;
            r15 = 0;
        }
        if (!x88Var.P0 && nmVar.E()) {
            x88Var.P0 = true;
            x88Var.invalidate();
        }
        hideInterfaceAlpha = x88Var.getHideInterfaceAlpha();
        Drawable drawable = v88Var.d;
        Paint paint = v88Var.c;
        Drawable drawable2 = v88Var.e;
        drawable.setAlpha(op7.d4);
        v88Var.d.draw(canvas2);
        if (x88Var.s1 || !x88Var.n2 || h88Var.getVisibility() == 0) {
            if (h88Var.getVisibility() == 0) {
                int L = hm.L(72.0f);
                int top = h88Var.getTop() + ((int) (h88Var.getTextTop() - hm.L(24.0f)));
                int i2 = L + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / hm.L(60.0f) > 0.0f && h88Var.w0 && h88Var.r0.getBottom() - h88Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (h88Var.getTop() + ((int) (h88Var.getMaxTop() - hm.L(24.0f))))) / hm.L(60.0f) > 0.0f) {
                        x88Var.W2 = true;
                    }
                    f = 0.0f;
                } else if (x88Var.X2) {
                    x88Var.X2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (h88Var.getTop() + ((int) (h88Var.getMaxTop() - hm.L(24.0f))))) / hm.L(60.0f) > 0.0f) {
                        x88Var.W2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (h88Var.getProgressToBlackout() == 0.0f) {
                        x88Var.W2 = r15;
                    }
                }
                float e = this.e.e(r15, x88Var.W2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(co2.p(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !w88Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(co2.p(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || h88Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (h88Var.t0) {
                        h88Var.t0 = r15;
                        h88Var.invalidate();
                    }
                    if (h88Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (h88Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(h88Var.getX(), h88Var.getY() - h88Var.getScrollY());
                    h88Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (h88Var.t0 != z7) {
                    h88Var.t0 = z7;
                    h88Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = x88Var.c1;
                if (f3 != 0.0f || (y5aVar = x88Var.b1) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = x88Var.q3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    z5a z5aVar = y5aVar.f;
                    ImageReceiver imageReceiver = y5aVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (y5aVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        y5aVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = z5aVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (hm.L(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (hm.L(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (z5aVar.K / 2.0f), (imageReceiver.x() - (hm.L(8.0f) * f13)) - y5aVar.c.getHeight());
                        y5aVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !x88Var.w2 ? f4 : 0.0f);
                if (x88Var.A1) {
                    boolean z8 = (h88Var.getVisibility() == 0 && (x88Var.W2 || h88Var.w0)) ? z : r15;
                    x88Var.Z2 = (h88Var.getVisibility() != 0 || h88Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    lfb lfbVar2 = ((cfb) x88Var.G1).d;
                    lfbVar2.L0 = z8;
                    lfbVar2.U();
                    ((cfb) x88Var.G1).d.m1 = x88Var.Z2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                yw3Var = x88Var.a1;
                if (yw3Var == null) {
                    yw3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!w88Var.f) {
                int L2 = hm.L(x88Var.n2 ? 56.0f : 110.0f);
                if ((x88Var.s1 || !x88Var.n2) && h88Var.getVisibility() == 0) {
                    L2 = (int) (L2 * 2.5f);
                }
                drawable2.setBounds(r15, c88Var.getMeasuredHeight() - L2, getMeasuredWidth(), c88Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = x88Var.c1;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !x88Var.w2 ? f4 : 0.0f);
        if (x88Var.A1) {
        }
        if (f2 <= 0.0f) {
        }
        yw3Var = x88Var.a1;
        if (yw3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wb6 wb6Var;
        x88 x88Var = this.y;
        c40 c40Var = x88Var.C2;
        if (!x88Var.A1 || x88Var.S2 || ((jy) c40Var.e) == null || (wb6Var = (wb6) c40Var.b) == null || !wb6Var.p() || !((jy) c40Var.e).dispatchTouchEvent(motionEvent)) {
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
        v31 v31Var = v31.x;
        if (v31Var == null || view != v31Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new s20(this, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x88 x88Var = this.y;
        x88Var.a1.j();
        setTag(R.id.bulletin_delegate_tag, null);
        s88 s88Var = x88Var.G1;
        if (s88Var != null) {
            lfb lfbVar = ((cfb) s88Var).d;
            lfbVar.Y0 = false;
            lfbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.o0.getLayoutParams();
        layoutParams.rightMargin = hm.L(42.0f);
        layoutParams.topMargin = hm.L(15.0f);
        super.onMeasure(i, i2);
    }
}
