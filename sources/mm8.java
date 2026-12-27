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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class mm8 extends uu5 {
    public final go d;
    public final go e;
    public final dh1 f;
    public final go h;
    public final go n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ dn8 w;
    public final /* synthetic */ ewb x;
    public final /* synthetic */ fn8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm8(fn8 fn8Var, Context context, dn8 dn8Var, ewb ewbVar) {
        super(context);
        this.y = fn8Var;
        this.w = dn8Var;
        this.x = ewbVar;
        d93 d93Var = d93.f;
        this.d = new go(150L, this, d93Var);
        this.e = new go(150L, this, d93Var);
        this.f = new dh1(32, e38.m1, 240);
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
        fpb fpbVar;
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
        dwb dwbVar;
        dwb dwbVar2;
        fn8 fn8Var = this.y;
        float f13 = fn8Var.m1;
        km8 km8Var = fn8Var.N0;
        s50 s50Var = fn8Var.q2;
        en8 en8Var = fn8Var.s1;
        gn gnVar = fn8Var.I0;
        if (gnVar.D() || ((en8Var.e && s50Var.a) || (en8Var.f && s50Var.a))) {
            fn8 fn8Var2 = en8Var.k;
            TL_stories.PeerStories peerStories = fn8Var2.Y0;
            ewb ewbVar = fn8Var2.n0;
            if (peerStories == null && (peerStories = fn8Var2.w1.x(fn8Var2.f1)) == null && (c2 = kq7.w1(fn8Var2.g2).c2(fn8Var2.f1)) != null) {
                peerStories = c2.stories;
            }
            if (fn8Var2.o1 && (storyItem2 = en8Var.a) != null && peerStories != null && ((!dqb.v(storyItem2) && ((i = en8Var.a.id) > peerStories.max_read_id || i > fn8Var2.w1.f.get(fn8Var2.f1, 0))) || fn8Var2.g1)) {
                TL_stories.PeerStories peerStories2 = ewbVar.T0;
                npb npbVar = fn8Var2.w1;
                if (peerStories2 == null) {
                    long j = fn8Var2.f1;
                    TL_stories.StoryItem storyItem3 = en8Var.a;
                    TL_stories.PeerStories x = npbVar.x(j);
                    if (x == null) {
                        x = npbVar.y(j);
                    }
                    if (npbVar.X(x, storyItem3, false)) {
                        ewbVar.f1 = true;
                    }
                } else if (npbVar.X(peerStories2, en8Var.a, true)) {
                    ewbVar.f1 = true;
                }
            } else if (fn8Var2.o1 && (storyItem = en8Var.a) != null && (fpbVar = ewbVar.R0) != null && fpbVar.r(storyItem.id)) {
                ewbVar.f1 = true;
            }
        }
        hideInterfaceAlpha = fn8Var.getHideInterfaceAlpha();
        if (en8Var.e) {
            dwb dwbVar3 = (dwb) s50Var.c;
            if (dwbVar3 != null) {
                i2 = Utilities.i(dwbVar3.getPlaybackProgress(fn8Var.v2), 1.0f, 0.0f);
                if (s50Var.a && km8Var != null) {
                    km8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (fn8Var.v1 || !fn8Var.o1 || fn8Var.x1 || fn8Var.y1 || fn8Var.z1 || !gnVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(fn8Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = fn8Var.B0;
            if (j2 == 0 || fn8Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (fn8Var.A0 <= 0 && currentTimeMillis - j2 > 0 && km8Var != null) {
                    km8Var.e();
                }
                fn8Var.A0 = (currentTimeMillis - fn8Var.B0) + fn8Var.A0;
            }
            fn8Var.B0 = currentTimeMillis;
            i2 = Utilities.i(fn8Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (s50Var != null && (dwbVar2 = (dwb) s50Var.c) != null) {
            f2 = dwbVar2.currentSeek;
        }
        f2 = i2;
        if (!fn8Var.C0 && i2 == 1.0f && ((!en8Var.e || !fn8Var.N2) && !fn8Var.p2)) {
            fn8Var.C0 = true;
            post(new s28(this, (byte) 24));
        }
        ewb ewbVar2 = this.x;
        fpb fpbVar2 = ewbVar2.R0;
        if (fpbVar2 == null || fpbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            bsh bshVar = fn8Var.U0;
            if (bshVar == null) {
                bshVar = new bsh((byte) 5);
                fn8Var.U0 = bshVar;
            }
            bsh bshVar2 = bshVar;
            f4 = 4.0f;
            float f14 = (1.0f - fn8Var.H3) * f * f13;
            int i7 = fn8Var.p1;
            f3 = 1.0f;
            int g = ewbVar2.R0.g();
            f5 = 2.0f;
            cn8 cn8Var = fn8Var.S0;
            f6 = 8.0f;
            hp hpVar = (hp) bshVar2.d;
            int i8 = (g << 12) + i7;
            if (bshVar2.a != i8) {
                bshVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) bshVar2.b).append((CharSequence) "/").append((CharSequence) bshVar2.c).append((CharSequence) String.valueOf(g));
                hpVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = cn8Var.getY();
            xh0 xh0Var = cn8Var.b;
            float top = ((hpVar.e / 2.0f) + (y + xh0Var.getTop())) - 1.0f;
            xh0Var.setRightPadding((int) hpVar.c());
            canvas.translate((xh0Var.getRightDrawableWidth() + (xh0Var.getTextWidth() + (xh0Var.getLeft() + (cn8Var.getLeft() + an.M(4.0f))))) - Utilities.j(((xh0Var.getRightDrawableWidth() + xh0Var.getTextWidth()) + r0) - xh0Var.getWidth(), r0, 0), top);
            float M = an.M(8.0f);
            float M2 = an.M(2.0f);
            an.P.set(-M, -M2, hpVar.c() + M, hpVar.e + M2);
            hpVar.C = (int) (f14 * 160.0f);
            hpVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, an.M(f6) - (an.M(f6) * fn8Var.H3));
        boolean z = en8Var.e && (dwbVar = (dwb) s50Var.c) != null && dwbVar.isBuffering();
        boolean z2 = fn8Var.p2;
        boolean z3 = z2 && en8Var != null && en8Var.e && ewbVar2.o0;
        float e = fn8Var.t2.e(!z2 || z3);
        wrb wrbVar = fn8Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = fn8Var.q1;
        int i10 = fn8Var.r1;
        float f15 = (f3 - fn8Var.H3) * f13;
        TextPaint textPaint = wrbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (wrbVar.i != i9) {
                wrbVar.g = 0.0f;
                wrbVar.h = true;
            }
            wrbVar.i = i9;
            dn8 dn8Var = wrbVar.a;
            Paint paint2 = dn8Var.a;
            Paint paint3 = dn8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? an.M(f3) : an.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - an.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, an.M(f3));
            float e2 = wrbVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = an.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(an.M(3.0f), 0.0f, an.M(f3), ord.q1(e2, 805306368));
                canvas.translate(((measuredWidth - wrbVar.f) / f5) - wrbVar.e, an.Y1(e2, an.M(f4), an.M(16.0f)));
                wrbVar.d.draw(canvas);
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
                                boolean z6 = wrbVar.h;
                                float f17 = wrbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    wrbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        wrbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    wrbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        wrbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) ayb.C(f15, 51.0f, e, f12);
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
    
        if (((dwb) r2.c).paused != false) goto L95;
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
        dn8 dn8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        t24 t24Var;
        lla llaVar;
        boolean z2;
        float f6;
        boolean z3;
        go goVar;
        boolean D;
        fb5 fb5Var;
        dwb dwbVar;
        lsb lsbVar;
        Canvas canvas2 = canvas;
        fn8 fn8Var = this.y;
        mm8 mm8Var = fn8Var.G0;
        km8 km8Var = fn8Var.N0;
        en8 en8Var = fn8Var.s1;
        gn gnVar = fn8Var.I0;
        s50 s50Var = fn8Var.q2;
        qm8 qm8Var = fn8Var.o0;
        if (!fn8Var.o1) {
            fn8Var.S0.a.getImageReceiver().u0(true, true);
        }
        boolean z4 = fn8Var.G2;
        dn8 dn8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(gr2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((gz) s50Var.e) != null || (km8Var != null && (((lsbVar = km8Var.b) != null && (lsbVar.x || lsbVar.s)) || km8Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            yu8 yu8Var = fn8Var.B2;
            if (yu8Var.n) {
                canvas2.save();
                float f7 = yu8Var.O;
                float f8 = yu8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, yu8Var.o + yu8Var.s, yu8Var.p + yu8Var.t);
                float f10 = yu8Var.o;
                float f11 = yu8Var.J;
                float f12 = yu8Var.A;
                canvas2.translate((f11 * f12) + f10, (yu8Var.K * f12) + yu8Var.p);
            }
            if (((gz) s50Var.e) != null) {
                if (s50Var.a || ((ym6) s50Var.b) != null) {
                    if (!gnVar.A()) {
                        dn8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        dn8Var2.f.draw(canvas2);
                    }
                    gnVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    gnVar.g(canvas2);
                    if (fn8Var.o1) {
                        ewb ewbVar = this.x;
                        boolean z5 = ewbVar.a;
                        if (z5 && (dwbVar = (dwb) s50Var.c) != null && dwbVar.paused && dwbVar.playerStubBitmap != null && dwbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((dwb) s50Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((dwb) s50Var.c).playerStubBitmap.getHeight());
                            dwb dwbVar2 = (dwb) s50Var.c;
                            canvas2.drawBitmap(dwbVar2.playerStubBitmap, 0.0f, 0.0f, dwbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (fb5Var = fn8Var.k3) != null && canvas2 == fb5Var.s;
                            if (!z5 || (fn8Var.F0 && !ewbVar.K0 && !z6)) {
                                ((gz) s50Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = fn8Var.C2;
                    go goVar2 = this.h;
                    goVar = this.n;
                    if (z3) {
                        goVar2.f(true, f6);
                        goVar.f(true, f6);
                    }
                    if (en8Var.f) {
                        ym6 ym6Var = (ym6) s50Var.b;
                        if (ym6Var != null) {
                            if (!s50Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (en8Var.e) {
                        if (((gz) s50Var.e) != null) {
                            dwb dwbVar3 = (dwb) s50Var.c;
                            if (dwbVar3 != null) {
                                if (s50Var.a) {
                                    if (dwbVar3.progress == 0.0f) {
                                        if (dwbVar3 != null) {
                                            if (dwbVar3.isBuffering()) {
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
                    goVar2.f(false, (fn8Var.o1 || D || en8Var.b != null) ? 0.0f : 1.0f);
                    goVar.f(false, goVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (goVar.c > 0.0f) {
                        RectF rectF = an.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (goVar.c * 255.0f);
                        dh1 dh1Var = this.f;
                        dh1Var.a.setAlpha(i);
                        dh1Var.c.setAlpha(i);
                        dh1Var.f = getMeasuredWidth() << 1;
                        dh1Var.n = 1.3f;
                        dh1Var.a(an.M(10.0f), canvas2, rectF, this);
                    }
                    fn8Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (en8Var.d) {
                canvas2.drawColor(gr2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = fn8Var.C2;
                go goVar22 = this.h;
                goVar = this.n;
                if (z3) {
                }
                if (en8Var.f) {
                }
                goVar22.f(false, (fn8Var.o1 || D || en8Var.b != null) ? 0.0f : 1.0f);
                goVar.f(false, goVar22.c == 1.0f ? 1.0f : 0.0f);
                if (goVar.c > 0.0f) {
                }
                fn8Var.C2 = false;
            } else {
                if (!gnVar.A()) {
                    dn8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    dn8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                gnVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                gnVar.g(canvas2);
                canvas2.restore();
                z3 = fn8Var.C2;
                go goVar222 = this.h;
                goVar = this.n;
                if (z3) {
                }
                if (en8Var.f) {
                }
                goVar222.f(false, (fn8Var.o1 || D || en8Var.b != null) ? 0.0f : 1.0f);
                goVar.f(false, goVar222.c == 1.0f ? 1.0f : 0.0f);
                if (goVar.c > 0.0f) {
                }
                fn8Var.C2 = false;
            }
        }
        if (qm8Var.getAlpha() > 0.0f) {
            if (qm8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                dn8Var = dn8Var2;
            } else {
                dn8Var = dn8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, qm8Var.getMeasuredWidth(), qm8Var.getMeasuredHeight(), (int) (qm8Var.getAlpha() * 255.0f), 31);
            }
            km8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            dn8Var = dn8Var2;
        }
        if (!fn8Var.D0 && gnVar.D()) {
            fn8Var.D0 = true;
            fn8Var.invalidate();
        }
        hideInterfaceAlpha = fn8Var.getHideInterfaceAlpha();
        Drawable drawable = dn8Var.d;
        Paint paint = dn8Var.c;
        Drawable drawable2 = dn8Var.e;
        drawable.setAlpha(e38.d4);
        dn8Var.d.draw(canvas2);
        if (fn8Var.g1 || !fn8Var.b2 || qm8Var.getVisibility() == 0) {
            if (qm8Var.getVisibility() == 0) {
                int M = an.M(72.0f);
                int top = qm8Var.getTop() + ((int) (qm8Var.getTextTop() - an.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / an.M(60.0f) > 0.0f && qm8Var.z0 && qm8Var.u0.getBottom() - qm8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (qm8Var.getTop() + ((int) (qm8Var.getMaxTop() - an.M(24.0f))))) / an.M(60.0f) > 0.0f) {
                        fn8Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (fn8Var.L2) {
                    fn8Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (qm8Var.getTop() + ((int) (qm8Var.getMaxTop() - an.M(24.0f))))) / an.M(60.0f) > 0.0f) {
                        fn8Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (qm8Var.getProgressToBlackout() == 0.0f) {
                        fn8Var.K2 = r15;
                    }
                }
                float f13 = this.e.f(r15, fn8Var.K2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(gr2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !en8Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(gr2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || qm8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (qm8Var.w0) {
                        qm8Var.w0 = r15;
                        qm8Var.invalidate();
                    }
                    if (qm8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (qm8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(qm8Var.getX(), qm8Var.getY() - qm8Var.getScrollY());
                    qm8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (qm8Var.w0 != z7) {
                    qm8Var.w0 = z7;
                    qm8Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = fn8Var.Q0;
                if (f4 != 0.0f || (llaVar = fn8Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = fn8Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    mla mlaVar = llaVar.f;
                    ImageReceiver imageReceiver = llaVar.a;
                    imageReceiver.h0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (llaVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        llaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = mlaVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (an.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (an.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (mlaVar.N / 2.0f), (imageReceiver.w() - (an.M(8.0f) * f15)) - llaVar.c.getHeight());
                        llaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!fn8Var.k2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (fn8Var.o1) {
                    boolean z8 = (qm8Var.getVisibility() == 0 && (fn8Var.K2 || qm8Var.z0)) ? z : r15;
                    fn8Var.N2 = (qm8Var.getVisibility() != 0 || qm8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    ewb ewbVar2 = ((vvb) fn8Var.u1).d;
                    ewbVar2.O0 = z8;
                    ewbVar2.U();
                    ((vvb) fn8Var.u1).d.p1 = fn8Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                t24Var = fn8Var.O0;
                if (t24Var == null) {
                    t24Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!en8Var.f) {
                int M2 = an.M(fn8Var.b2 ? 56.0f : 110.0f);
                if ((fn8Var.g1 || !fn8Var.b2) && qm8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, mm8Var.getMeasuredHeight() - M2, getMeasuredWidth(), mm8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = fn8Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!fn8Var.k2) {
        }
        this.d.f(r15, f5);
        if (fn8Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        t24Var = fn8Var.O0;
        if (t24Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ym6 ym6Var;
        fn8 fn8Var = this.y;
        s50 s50Var = fn8Var.q2;
        if (!fn8Var.o1 || fn8Var.G2 || ((gz) s50Var.e) == null || (ym6Var = (ym6) s50Var.b) == null || !ym6Var.p() || !((gz) s50Var.e).dispatchTouchEvent(motionEvent)) {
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
        q51 q51Var = q51.x;
        if (q51Var == null || view != q51Var.e) {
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
        fn8 fn8Var = this.y;
        fn8Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        bn8 bn8Var = fn8Var.u1;
        if (bn8Var != null) {
            ewb ewbVar = ((vvb) bn8Var).d;
            ewbVar.b1 = false;
            ewbVar.U();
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
