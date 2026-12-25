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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ql8 extends zu5 {
    public final io d;
    public final io e;
    public final hh1 f;
    public final io h;
    public final io n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ hm8 w;
    public final /* synthetic */ nvb x;
    public final /* synthetic */ jm8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql8(jm8 jm8Var, Context context, hm8 hm8Var, nvb nvbVar) {
        super(context);
        this.y = jm8Var;
        this.w = hm8Var;
        this.x = nvbVar;
        k93 k93Var = k93.f;
        this.d = new io(150L, this, k93Var);
        this.e = new io(150L, this, k93Var);
        this.f = new hh1(32, v28.m1, v28.P3);
        io ioVar = new io(this);
        this.h = ioVar;
        io ioVar2 = new io(this);
        this.n = ioVar2;
        ioVar.g = 500L;
        ioVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        nob nobVar;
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
        mvb mvbVar;
        mvb mvbVar2;
        jm8 jm8Var = this.y;
        float f13 = jm8Var.m1;
        ol8 ol8Var = jm8Var.N0;
        u50 u50Var = jm8Var.q2;
        im8 im8Var = jm8Var.s1;
        in inVar = jm8Var.I0;
        if (inVar.D() || ((im8Var.e && u50Var.a) || (im8Var.f && u50Var.a))) {
            jm8 jm8Var2 = im8Var.k;
            TL_stories.PeerStories peerStories = jm8Var2.Y0;
            nvb nvbVar = jm8Var2.n0;
            if (peerStories == null && (peerStories = jm8Var2.w1.x(jm8Var2.f1)) == null && (c2 = cq7.w1(jm8Var2.g2).c2(jm8Var2.f1)) != null) {
                peerStories = c2.stories;
            }
            if (jm8Var2.o1 && (storyItem2 = im8Var.a) != null && peerStories != null && ((!lpb.v(storyItem2) && ((i = im8Var.a.id) > peerStories.max_read_id || i > jm8Var2.w1.f.get(jm8Var2.f1, 0))) || jm8Var2.g1)) {
                TL_stories.PeerStories peerStories2 = nvbVar.T0;
                uob uobVar = jm8Var2.w1;
                if (peerStories2 == null) {
                    long j = jm8Var2.f1;
                    TL_stories.StoryItem storyItem3 = im8Var.a;
                    TL_stories.PeerStories x = uobVar.x(j);
                    if (x == null) {
                        x = uobVar.y(j);
                    }
                    if (uobVar.X(x, storyItem3, false)) {
                        nvbVar.f1 = true;
                    }
                } else if (uobVar.X(peerStories2, im8Var.a, true)) {
                    nvbVar.f1 = true;
                }
            } else if (jm8Var2.o1 && (storyItem = im8Var.a) != null && (nobVar = nvbVar.R0) != null && nobVar.r(storyItem.id)) {
                nvbVar.f1 = true;
            }
        }
        hideInterfaceAlpha = jm8Var.getHideInterfaceAlpha();
        if (im8Var.e) {
            mvb mvbVar3 = (mvb) u50Var.c;
            if (mvbVar3 != null) {
                i2 = Utilities.i(mvbVar3.getPlaybackProgress(jm8Var.v2), 1.0f, 0.0f);
                if (u50Var.a && ol8Var != null) {
                    ol8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (jm8Var.v1 || !jm8Var.o1 || jm8Var.x1 || jm8Var.y1 || jm8Var.z1 || !inVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(jm8Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = jm8Var.B0;
            if (j2 == 0 || jm8Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (jm8Var.A0 <= 0 && currentTimeMillis - j2 > 0 && ol8Var != null) {
                    ol8Var.e();
                }
                jm8Var.A0 = (currentTimeMillis - jm8Var.B0) + jm8Var.A0;
            }
            jm8Var.B0 = currentTimeMillis;
            i2 = Utilities.i(jm8Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (u50Var != null && (mvbVar2 = (mvb) u50Var.c) != null) {
            f2 = mvbVar2.currentSeek;
        }
        f2 = i2;
        if (!jm8Var.C0 && i2 == 1.0f && ((!im8Var.e || !jm8Var.N2) && !jm8Var.p2)) {
            jm8Var.C0 = true;
            post(new p18(this, (byte) 26));
        }
        nvb nvbVar2 = this.x;
        nob nobVar2 = nvbVar2.R0;
        if (nobVar2 == null || nobVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            l7g l7gVar = jm8Var.U0;
            if (l7gVar == null) {
                l7gVar = new l7g((byte) 5);
                jm8Var.U0 = l7gVar;
            }
            l7g l7gVar2 = l7gVar;
            f4 = 4.0f;
            float f14 = (1.0f - jm8Var.H3) * f * f13;
            int i7 = jm8Var.p1;
            f3 = 1.0f;
            int g = nvbVar2.R0.g();
            f5 = 2.0f;
            gm8 gm8Var = jm8Var.S0;
            f6 = 8.0f;
            jp jpVar = (jp) l7gVar2.d;
            int i8 = (g << 12) + i7;
            if (l7gVar2.a != i8) {
                l7gVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) l7gVar2.b).append((CharSequence) "/").append((CharSequence) l7gVar2.c).append((CharSequence) String.valueOf(g));
                jpVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = gm8Var.getY();
            ai0 ai0Var = gm8Var.b;
            float top = ((jpVar.e / 2.0f) + (y + ai0Var.getTop())) - 1.0f;
            ai0Var.setRightPadding((int) jpVar.c());
            canvas.translate((ai0Var.getRightDrawableWidth() + (ai0Var.getTextWidth() + (ai0Var.getLeft() + (gm8Var.getLeft() + cn.M(4.0f))))) - Utilities.j(((ai0Var.getRightDrawableWidth() + ai0Var.getTextWidth()) + r0) - ai0Var.getWidth(), r0, 0), top);
            float M = cn.M(8.0f);
            float M2 = cn.M(2.0f);
            cn.P.set(-M, -M2, jpVar.c() + M, jpVar.e + M2);
            jpVar.C = (int) (f14 * 160.0f);
            jpVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, cn.M(f6) - (cn.M(f6) * jm8Var.H3));
        boolean z = im8Var.e && (mvbVar = (mvb) u50Var.c) != null && mvbVar.isBuffering();
        boolean z2 = jm8Var.p2;
        boolean z3 = z2 && im8Var != null && im8Var.e && nvbVar2.o0;
        float e = jm8Var.t2.e(!z2 || z3);
        erb erbVar = jm8Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = jm8Var.q1;
        int i10 = jm8Var.r1;
        float f15 = (f3 - jm8Var.H3) * f13;
        TextPaint textPaint = erbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (erbVar.i != i9) {
                erbVar.g = 0.0f;
                erbVar.h = true;
            }
            erbVar.i = i9;
            hm8 hm8Var = erbVar.a;
            Paint paint2 = hm8Var.a;
            Paint paint3 = hm8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? cn.M(f3) : cn.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - cn.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, cn.M(f3));
            float e2 = erbVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = cn.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(cn.M(3.0f), 0.0f, cn.M(f3), d7c.q1(e2, 805306368));
                canvas.translate(((measuredWidth - erbVar.f) / f5) - erbVar.e, cn.Y1(e2, cn.M(f4), cn.M(16.0f)));
                erbVar.d.draw(canvas);
                canvas.restore();
                i2 = V1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + cn.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float V12 = cn.V1(min, cn.O(f5), e2);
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
                            RectF rectF = cn.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, cn.V1(cn.O(f5), cn.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                            if (z5) {
                                boolean z6 = erbVar.h;
                                float f17 = erbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    erbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        erbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    erbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        erbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) bxb.C(f15, 51.0f, e, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * e)) + i6);
                            if (e2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = e;
                                rectF.left = Utilities.i(cn.V1(rectF.left, cn.M(5.0f) + (i12 * i4), e2), i4 - cn.M(5.0f), cn.M(5.0f));
                                rectF.right = Utilities.i(cn.V1(rectF.right, ((i12 + 1) * i4) - cn.M(5.0f), e2), i4 - cn.M(5.0f), cn.M(5.0f));
                            } else {
                                f7 = e;
                            }
                            canvas.drawRoundRect(rectF, V12, V12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = cn.P;
                        rectF2.set(M5, 0.0f, f10, cn.V1(cn.O(f5), cn.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                        if (e2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(cn.V1(rectF2.left, cn.M(5.0f) + (i13 * i4), e2), i4 - cn.M(5.0f), cn.M(5.0f));
                            rectF2.right = Utilities.i(cn.V1(rectF2.right, ((i13 + 1) * i4) - cn.M(5.0f), e2), i4 - cn.M(5.0f), cn.M(5.0f));
                        }
                        rectF2.right = cn.V1(rectF2.left, rectF2.right, f11);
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
    
        if (((mvb) r2.c).paused != false) goto L95;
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
        hm8 hm8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        w24 w24Var;
        ska skaVar;
        boolean z2;
        float f6;
        boolean z3;
        io ioVar;
        boolean D;
        jb5 jb5Var;
        mvb mvbVar;
        trb trbVar;
        Canvas canvas2 = canvas;
        jm8 jm8Var = this.y;
        ql8 ql8Var = jm8Var.G0;
        ol8 ol8Var = jm8Var.N0;
        im8 im8Var = jm8Var.s1;
        in inVar = jm8Var.I0;
        u50 u50Var = jm8Var.q2;
        ul8 ul8Var = jm8Var.o0;
        if (!jm8Var.o1) {
            jm8Var.S0.a.getImageReceiver().u0(true, true);
        }
        boolean z4 = jm8Var.G2;
        hm8 hm8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(mr2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((iz) u50Var.e) != null || (ol8Var != null && (((trbVar = ol8Var.b) != null && (trbVar.x || trbVar.s)) || ol8Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            cu8 cu8Var = jm8Var.B2;
            if (cu8Var.n) {
                canvas2.save();
                float f7 = cu8Var.O;
                float f8 = cu8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, cu8Var.o + cu8Var.s, cu8Var.p + cu8Var.t);
                float f10 = cu8Var.o;
                float f11 = cu8Var.J;
                float f12 = cu8Var.A;
                canvas2.translate((f11 * f12) + f10, (cu8Var.K * f12) + cu8Var.p);
            }
            if (((iz) u50Var.e) != null) {
                if (u50Var.a || ((cn6) u50Var.b) != null) {
                    if (!inVar.A()) {
                        hm8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        hm8Var2.f.draw(canvas2);
                    }
                    inVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    inVar.g(canvas2);
                    if (jm8Var.o1) {
                        nvb nvbVar = this.x;
                        boolean z5 = nvbVar.a;
                        if (z5 && (mvbVar = (mvb) u50Var.c) != null && mvbVar.paused && mvbVar.playerStubBitmap != null && mvbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((mvb) u50Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((mvb) u50Var.c).playerStubBitmap.getHeight());
                            mvb mvbVar2 = (mvb) u50Var.c;
                            canvas2.drawBitmap(mvbVar2.playerStubBitmap, 0.0f, 0.0f, mvbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (jb5Var = jm8Var.k3) != null && canvas2 == jb5Var.s;
                            if (!z5 || (jm8Var.F0 && !nvbVar.K0 && !z6)) {
                                ((iz) u50Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = jm8Var.C2;
                    io ioVar2 = this.h;
                    ioVar = this.n;
                    if (z3) {
                        ioVar2.f(true, f6);
                        ioVar.f(true, f6);
                    }
                    if (im8Var.f) {
                        cn6 cn6Var = (cn6) u50Var.b;
                        if (cn6Var != null) {
                            if (!u50Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (im8Var.e) {
                        if (((iz) u50Var.e) != null) {
                            mvb mvbVar3 = (mvb) u50Var.c;
                            if (mvbVar3 != null) {
                                if (u50Var.a) {
                                    if (mvbVar3.progress == 0.0f) {
                                        if (mvbVar3 != null) {
                                            if (mvbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    D = true;
                                }
                            }
                        }
                        D = false;
                    } else {
                        D = inVar.D();
                    }
                    ioVar2.f(false, (jm8Var.o1 || D || im8Var.b != null) ? 0.0f : 1.0f);
                    ioVar.f(false, ioVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (ioVar.c > 0.0f) {
                        RectF rectF = cn.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (ioVar.c * 255.0f);
                        hh1 hh1Var = this.f;
                        hh1Var.a.setAlpha(i);
                        hh1Var.c.setAlpha(i);
                        hh1Var.f = getMeasuredWidth() << 1;
                        hh1Var.n = 1.3f;
                        hh1Var.a(cn.M(10.0f), canvas2, rectF, this);
                    }
                    jm8Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (im8Var.d) {
                canvas2.drawColor(mr2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = jm8Var.C2;
                io ioVar22 = this.h;
                ioVar = this.n;
                if (z3) {
                }
                if (im8Var.f) {
                }
                ioVar22.f(false, (jm8Var.o1 || D || im8Var.b != null) ? 0.0f : 1.0f);
                ioVar.f(false, ioVar22.c == 1.0f ? 1.0f : 0.0f);
                if (ioVar.c > 0.0f) {
                }
                jm8Var.C2 = false;
            } else {
                if (!inVar.A()) {
                    hm8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    hm8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                inVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                inVar.g(canvas2);
                canvas2.restore();
                z3 = jm8Var.C2;
                io ioVar222 = this.h;
                ioVar = this.n;
                if (z3) {
                }
                if (im8Var.f) {
                }
                ioVar222.f(false, (jm8Var.o1 || D || im8Var.b != null) ? 0.0f : 1.0f);
                ioVar.f(false, ioVar222.c == 1.0f ? 1.0f : 0.0f);
                if (ioVar.c > 0.0f) {
                }
                jm8Var.C2 = false;
            }
        }
        if (ul8Var.getAlpha() > 0.0f) {
            if (ul8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                hm8Var = hm8Var2;
            } else {
                hm8Var = hm8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ul8Var.getMeasuredWidth(), ul8Var.getMeasuredHeight(), (int) (ul8Var.getAlpha() * 255.0f), 31);
            }
            ol8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            hm8Var = hm8Var2;
        }
        if (!jm8Var.D0 && inVar.D()) {
            jm8Var.D0 = true;
            jm8Var.invalidate();
        }
        hideInterfaceAlpha = jm8Var.getHideInterfaceAlpha();
        Drawable drawable = hm8Var.d;
        Paint paint = hm8Var.c;
        Drawable drawable2 = hm8Var.e;
        drawable.setAlpha(v28.d4);
        hm8Var.d.draw(canvas2);
        if (jm8Var.g1 || !jm8Var.b2 || ul8Var.getVisibility() == 0) {
            if (ul8Var.getVisibility() == 0) {
                int M = cn.M(72.0f);
                int top = ul8Var.getTop() + ((int) (ul8Var.getTextTop() - cn.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / cn.M(60.0f) > 0.0f && ul8Var.z0 && ul8Var.u0.getBottom() - ul8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (ul8Var.getTop() + ((int) (ul8Var.getMaxTop() - cn.M(24.0f))))) / cn.M(60.0f) > 0.0f) {
                        jm8Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (jm8Var.L2) {
                    jm8Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (ul8Var.getTop() + ((int) (ul8Var.getMaxTop() - cn.M(24.0f))))) / cn.M(60.0f) > 0.0f) {
                        jm8Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (ul8Var.getProgressToBlackout() == 0.0f) {
                        jm8Var.K2 = r15;
                    }
                }
                float f13 = this.e.f(r15, jm8Var.K2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(mr2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !im8Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(mr2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || ul8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (ul8Var.w0) {
                        ul8Var.w0 = r15;
                        ul8Var.invalidate();
                    }
                    if (ul8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (ul8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(ul8Var.getX(), ul8Var.getY() - ul8Var.getScrollY());
                    ul8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (ul8Var.w0 != z7) {
                    ul8Var.w0 = z7;
                    ul8Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = jm8Var.Q0;
                if (f4 != 0.0f || (skaVar = jm8Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = jm8Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    tka tkaVar = skaVar.f;
                    ImageReceiver imageReceiver = skaVar.a;
                    imageReceiver.h0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (skaVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        skaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = tkaVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (cn.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (cn.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (tkaVar.N / 2.0f), (imageReceiver.w() - (cn.M(8.0f) * f15)) - skaVar.c.getHeight());
                        skaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!jm8Var.k2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (jm8Var.o1) {
                    boolean z8 = (ul8Var.getVisibility() == 0 && (jm8Var.K2 || ul8Var.z0)) ? z : r15;
                    jm8Var.N2 = (ul8Var.getVisibility() != 0 || ul8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    nvb nvbVar2 = ((evb) jm8Var.u1).d;
                    nvbVar2.O0 = z8;
                    nvbVar2.U();
                    ((evb) jm8Var.u1).d.p1 = jm8Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                w24Var = jm8Var.O0;
                if (w24Var == null) {
                    w24Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!im8Var.f) {
                int M2 = cn.M(jm8Var.b2 ? 56.0f : 110.0f);
                if ((jm8Var.g1 || !jm8Var.b2) && ul8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, ql8Var.getMeasuredHeight() - M2, getMeasuredWidth(), ql8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = jm8Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!jm8Var.k2) {
        }
        this.d.f(r15, f5);
        if (jm8Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        w24Var = jm8Var.O0;
        if (w24Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cn6 cn6Var;
        jm8 jm8Var = this.y;
        u50 u50Var = jm8Var.q2;
        if (!jm8Var.o1 || jm8Var.G2 || ((iz) u50Var.e) == null || (cn6Var = (cn6) u50Var.b) == null || !cn6Var.p() || !((iz) u50Var.e).dispatchTouchEvent(motionEvent)) {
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
        u51 u51Var = u51.x;
        if (u51Var == null || view != u51Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new k00(this, (byte) 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jm8 jm8Var = this.y;
        jm8Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        fm8 fm8Var = jm8Var.u1;
        if (fm8Var != null) {
            nvb nvbVar = ((evb) fm8Var).d;
            nvbVar.b1 = false;
            nvbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = cn.M(42.0f);
        layoutParams.topMargin = cn.M(15.0f);
        super.onMeasure(i, i2);
    }
}
