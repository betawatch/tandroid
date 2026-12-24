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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qm8 extends dv5 {
    public final io d;
    public final io e;
    public final jh1 f;
    public final io h;
    public final io n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ hn8 w;
    public final /* synthetic */ lwb x;
    public final /* synthetic */ jn8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm8(jn8 jn8Var, Context context, hn8 hn8Var, lwb lwbVar) {
        super(context);
        this.y = jn8Var;
        this.w = hn8Var;
        this.x = lwbVar;
        m93 m93Var = m93.f;
        this.d = new io(150L, this, m93Var);
        this.e = new io(150L, this, m93Var);
        this.f = new jh1(32, j38.m1, 240);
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
        mpb mpbVar;
        TL_stories.StoryItem storyItem2;
        int i;
        TLRPC.UserFull b2;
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
        kwb kwbVar;
        kwb kwbVar2;
        jn8 jn8Var = this.y;
        float f13 = jn8Var.m1;
        om8 om8Var = jn8Var.N0;
        u50 u50Var = jn8Var.q2;
        in8 in8Var = jn8Var.s1;
        in inVar = jn8Var.I0;
        if (inVar.D() || ((in8Var.e && u50Var.a) || (in8Var.f && u50Var.a))) {
            jn8 jn8Var2 = in8Var.k;
            TL_stories.PeerStories peerStories = jn8Var2.Y0;
            lwb lwbVar = jn8Var2.n0;
            if (peerStories == null && (peerStories = jn8Var2.w1.x(jn8Var2.f1)) == null && (b2 = pq7.v1(jn8Var2.g2).b2(jn8Var2.f1)) != null) {
                peerStories = b2.stories;
            }
            if (jn8Var2.o1 && (storyItem2 = in8Var.a) != null && peerStories != null && ((!kqb.v(storyItem2) && ((i = in8Var.a.id) > peerStories.max_read_id || i > jn8Var2.w1.f.get(jn8Var2.f1, 0))) || jn8Var2.g1)) {
                TL_stories.PeerStories peerStories2 = lwbVar.T0;
                upb upbVar = jn8Var2.w1;
                if (peerStories2 == null) {
                    long j = jn8Var2.f1;
                    TL_stories.StoryItem storyItem3 = in8Var.a;
                    TL_stories.PeerStories x = upbVar.x(j);
                    if (x == null) {
                        x = upbVar.y(j);
                    }
                    if (upbVar.X(x, storyItem3, false)) {
                        lwbVar.f1 = true;
                    }
                } else if (upbVar.X(peerStories2, in8Var.a, true)) {
                    lwbVar.f1 = true;
                }
            } else if (jn8Var2.o1 && (storyItem = in8Var.a) != null && (mpbVar = lwbVar.R0) != null && mpbVar.r(storyItem.id)) {
                lwbVar.f1 = true;
            }
        }
        hideInterfaceAlpha = jn8Var.getHideInterfaceAlpha();
        if (in8Var.e) {
            kwb kwbVar3 = (kwb) u50Var.c;
            if (kwbVar3 != null) {
                i2 = Utilities.i(kwbVar3.getPlaybackProgress(jn8Var.v2), 1.0f, 0.0f);
                if (u50Var.a && om8Var != null) {
                    om8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (jn8Var.v1 || !jn8Var.o1 || jn8Var.x1 || jn8Var.y1 || jn8Var.z1 || !inVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(jn8Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = jn8Var.B0;
            if (j2 == 0 || jn8Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (jn8Var.A0 <= 0 && currentTimeMillis - j2 > 0 && om8Var != null) {
                    om8Var.e();
                }
                jn8Var.A0 = (currentTimeMillis - jn8Var.B0) + jn8Var.A0;
            }
            jn8Var.B0 = currentTimeMillis;
            i2 = Utilities.i(jn8Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (u50Var != null && (kwbVar2 = (kwb) u50Var.c) != null) {
            f2 = kwbVar2.currentSeek;
        }
        f2 = i2;
        if (!jn8Var.C0 && i2 == 1.0f && ((!in8Var.e || !jn8Var.N2) && !jn8Var.p2)) {
            jn8Var.C0 = true;
            post(new x28(this, (byte) 24));
        }
        lwb lwbVar2 = this.x;
        mpb mpbVar2 = lwbVar2.R0;
        if (mpbVar2 == null || mpbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            u8g u8gVar = jn8Var.U0;
            if (u8gVar == null) {
                u8gVar = new u8g((byte) 5);
                jn8Var.U0 = u8gVar;
            }
            u8g u8gVar2 = u8gVar;
            f4 = 4.0f;
            float f14 = (1.0f - jn8Var.H3) * f * f13;
            int i7 = jn8Var.p1;
            f3 = 1.0f;
            int g = lwbVar2.R0.g();
            f5 = 2.0f;
            gn8 gn8Var = jn8Var.S0;
            f6 = 8.0f;
            jp jpVar = (jp) u8gVar2.d;
            int i8 = (g << 12) + i7;
            if (u8gVar2.a != i8) {
                u8gVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) u8gVar2.b).append((CharSequence) "/").append((CharSequence) u8gVar2.c).append((CharSequence) String.valueOf(g));
                jpVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = gn8Var.getY();
            ai0 ai0Var = gn8Var.b;
            float top = ((jpVar.e / 2.0f) + (y + ai0Var.getTop())) - 1.0f;
            ai0Var.setRightPadding((int) jpVar.c());
            canvas.translate((ai0Var.getRightDrawableWidth() + (ai0Var.getTextWidth() + (ai0Var.getLeft() + (gn8Var.getLeft() + cn.M(4.0f))))) - Utilities.j(((ai0Var.getRightDrawableWidth() + ai0Var.getTextWidth()) + r0) - ai0Var.getWidth(), r0, 0), top);
            float M = cn.M(8.0f);
            float M2 = cn.M(2.0f);
            cn.P.set(-M, -M2, jpVar.c() + M, jpVar.e + M2);
            jpVar.C = (int) (f14 * 160.0f);
            jpVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, cn.M(f6) - (cn.M(f6) * jn8Var.H3));
        boolean z = in8Var.e && (kwbVar = (kwb) u50Var.c) != null && kwbVar.isBuffering();
        boolean z2 = jn8Var.p2;
        boolean z3 = z2 && in8Var != null && in8Var.e && lwbVar2.o0;
        float e = jn8Var.t2.e(!z2 || z3);
        dsb dsbVar = jn8Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = jn8Var.q1;
        int i10 = jn8Var.r1;
        float f15 = (f3 - jn8Var.H3) * f13;
        TextPaint textPaint = dsbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (dsbVar.i != i9) {
                dsbVar.g = 0.0f;
                dsbVar.h = true;
            }
            dsbVar.i = i9;
            hn8 hn8Var = dsbVar.a;
            Paint paint2 = hn8Var.a;
            Paint paint3 = hn8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? cn.M(f3) : cn.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - cn.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, cn.M(f3));
            float e2 = dsbVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = cn.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(cn.M(3.0f), 0.0f, cn.M(f3), l8c.q1(e2, 805306368));
                canvas.translate(((measuredWidth - dsbVar.f) / f5) - dsbVar.e, cn.Y1(e2, cn.M(f4), cn.M(16.0f)));
                dsbVar.d.draw(canvas);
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
                                boolean z6 = dsbVar.h;
                                float f17 = dsbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    dsbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        dsbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    dsbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        dsbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) xyb.C(f15, 51.0f, e, f12);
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
    
        if (((kwb) r2.c).paused != false) goto L95;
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
        hn8 hn8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        y24 y24Var;
        tla tlaVar;
        boolean z2;
        float f6;
        boolean z3;
        io ioVar;
        boolean D;
        lb5 lb5Var;
        kwb kwbVar;
        rsb rsbVar;
        Canvas canvas2 = canvas;
        jn8 jn8Var = this.y;
        qm8 qm8Var = jn8Var.G0;
        om8 om8Var = jn8Var.N0;
        in8 in8Var = jn8Var.s1;
        in inVar = jn8Var.I0;
        u50 u50Var = jn8Var.q2;
        um8 um8Var = jn8Var.o0;
        if (!jn8Var.o1) {
            jn8Var.S0.a.getImageReceiver().u0(true, true);
        }
        boolean z4 = jn8Var.G2;
        hn8 hn8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(or2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((iz) u50Var.e) != null || (om8Var != null && (((rsbVar = om8Var.b) != null && (rsbVar.x || rsbVar.s)) || om8Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            cv8 cv8Var = jn8Var.B2;
            if (cv8Var.n) {
                canvas2.save();
                float f7 = cv8Var.O;
                float f8 = cv8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, cv8Var.o + cv8Var.s, cv8Var.p + cv8Var.t);
                float f10 = cv8Var.o;
                float f11 = cv8Var.J;
                float f12 = cv8Var.A;
                canvas2.translate((f11 * f12) + f10, (cv8Var.K * f12) + cv8Var.p);
            }
            if (((iz) u50Var.e) != null) {
                if (u50Var.a || ((fn6) u50Var.b) != null) {
                    if (!inVar.A()) {
                        hn8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        hn8Var2.f.draw(canvas2);
                    }
                    inVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    inVar.g(canvas2);
                    if (jn8Var.o1) {
                        lwb lwbVar = this.x;
                        boolean z5 = lwbVar.a;
                        if (z5 && (kwbVar = (kwb) u50Var.c) != null && kwbVar.paused && kwbVar.playerStubBitmap != null && kwbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((kwb) u50Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((kwb) u50Var.c).playerStubBitmap.getHeight());
                            kwb kwbVar2 = (kwb) u50Var.c;
                            canvas2.drawBitmap(kwbVar2.playerStubBitmap, 0.0f, 0.0f, kwbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (lb5Var = jn8Var.k3) != null && canvas2 == lb5Var.s;
                            if (!z5 || (jn8Var.F0 && !lwbVar.K0 && !z6)) {
                                ((iz) u50Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = jn8Var.C2;
                    io ioVar2 = this.h;
                    ioVar = this.n;
                    if (z3) {
                        ioVar2.f(true, f6);
                        ioVar.f(true, f6);
                    }
                    if (in8Var.f) {
                        fn6 fn6Var = (fn6) u50Var.b;
                        if (fn6Var != null) {
                            if (!u50Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (in8Var.e) {
                        if (((iz) u50Var.e) != null) {
                            kwb kwbVar3 = (kwb) u50Var.c;
                            if (kwbVar3 != null) {
                                if (u50Var.a) {
                                    if (kwbVar3.progress == 0.0f) {
                                        if (kwbVar3 != null) {
                                            if (kwbVar3.isBuffering()) {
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
                    ioVar2.f(false, (jn8Var.o1 || D || in8Var.b != null) ? 0.0f : 1.0f);
                    ioVar.f(false, ioVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (ioVar.c > 0.0f) {
                        RectF rectF = cn.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (ioVar.c * 255.0f);
                        jh1 jh1Var = this.f;
                        jh1Var.a.setAlpha(i);
                        jh1Var.c.setAlpha(i);
                        jh1Var.f = getMeasuredWidth() << 1;
                        jh1Var.n = 1.3f;
                        jh1Var.a(cn.M(10.0f), canvas2, rectF, this);
                    }
                    jn8Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (in8Var.d) {
                canvas2.drawColor(or2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = jn8Var.C2;
                io ioVar22 = this.h;
                ioVar = this.n;
                if (z3) {
                }
                if (in8Var.f) {
                }
                ioVar22.f(false, (jn8Var.o1 || D || in8Var.b != null) ? 0.0f : 1.0f);
                ioVar.f(false, ioVar22.c == 1.0f ? 1.0f : 0.0f);
                if (ioVar.c > 0.0f) {
                }
                jn8Var.C2 = false;
            } else {
                if (!inVar.A()) {
                    hn8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    hn8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                inVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                inVar.g(canvas2);
                canvas2.restore();
                z3 = jn8Var.C2;
                io ioVar222 = this.h;
                ioVar = this.n;
                if (z3) {
                }
                if (in8Var.f) {
                }
                ioVar222.f(false, (jn8Var.o1 || D || in8Var.b != null) ? 0.0f : 1.0f);
                ioVar.f(false, ioVar222.c == 1.0f ? 1.0f : 0.0f);
                if (ioVar.c > 0.0f) {
                }
                jn8Var.C2 = false;
            }
        }
        if (um8Var.getAlpha() > 0.0f) {
            if (um8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                hn8Var = hn8Var2;
            } else {
                hn8Var = hn8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, um8Var.getMeasuredWidth(), um8Var.getMeasuredHeight(), (int) (um8Var.getAlpha() * 255.0f), 31);
            }
            om8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            hn8Var = hn8Var2;
        }
        if (!jn8Var.D0 && inVar.D()) {
            jn8Var.D0 = true;
            jn8Var.invalidate();
        }
        hideInterfaceAlpha = jn8Var.getHideInterfaceAlpha();
        Drawable drawable = hn8Var.d;
        Paint paint = hn8Var.c;
        Drawable drawable2 = hn8Var.e;
        drawable.setAlpha(j38.d4);
        hn8Var.d.draw(canvas2);
        if (jn8Var.g1 || !jn8Var.b2 || um8Var.getVisibility() == 0) {
            if (um8Var.getVisibility() == 0) {
                int M = cn.M(72.0f);
                int top = um8Var.getTop() + ((int) (um8Var.getTextTop() - cn.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / cn.M(60.0f) > 0.0f && um8Var.z0 && um8Var.u0.getBottom() - um8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (um8Var.getTop() + ((int) (um8Var.getMaxTop() - cn.M(24.0f))))) / cn.M(60.0f) > 0.0f) {
                        jn8Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (jn8Var.L2) {
                    jn8Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (um8Var.getTop() + ((int) (um8Var.getMaxTop() - cn.M(24.0f))))) / cn.M(60.0f) > 0.0f) {
                        jn8Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (um8Var.getProgressToBlackout() == 0.0f) {
                        jn8Var.K2 = r15;
                    }
                }
                float f13 = this.e.f(r15, jn8Var.K2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(or2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !in8Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(or2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || um8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (um8Var.w0) {
                        um8Var.w0 = r15;
                        um8Var.invalidate();
                    }
                    if (um8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (um8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(um8Var.getX(), um8Var.getY() - um8Var.getScrollY());
                    um8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (um8Var.w0 != z7) {
                    um8Var.w0 = z7;
                    um8Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = jn8Var.Q0;
                if (f4 != 0.0f || (tlaVar = jn8Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = jn8Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    ula ulaVar = tlaVar.f;
                    ImageReceiver imageReceiver = tlaVar.a;
                    imageReceiver.h0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (tlaVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        tlaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = ulaVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (cn.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (cn.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (ulaVar.N / 2.0f), (imageReceiver.w() - (cn.M(8.0f) * f15)) - tlaVar.c.getHeight());
                        tlaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!jn8Var.k2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (jn8Var.o1) {
                    boolean z8 = (um8Var.getVisibility() == 0 && (jn8Var.K2 || um8Var.z0)) ? z : r15;
                    jn8Var.N2 = (um8Var.getVisibility() != 0 || um8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    lwb lwbVar2 = ((cwb) jn8Var.u1).d;
                    lwbVar2.O0 = z8;
                    lwbVar2.U();
                    ((cwb) jn8Var.u1).d.p1 = jn8Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                y24Var = jn8Var.O0;
                if (y24Var == null) {
                    y24Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!in8Var.f) {
                int M2 = cn.M(jn8Var.b2 ? 56.0f : 110.0f);
                if ((jn8Var.g1 || !jn8Var.b2) && um8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, qm8Var.getMeasuredHeight() - M2, getMeasuredWidth(), qm8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = jn8Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!jn8Var.k2) {
        }
        this.d.f(r15, f5);
        if (jn8Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        y24Var = jn8Var.O0;
        if (y24Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        fn6 fn6Var;
        jn8 jn8Var = this.y;
        u50 u50Var = jn8Var.q2;
        if (!jn8Var.o1 || jn8Var.G2 || ((iz) u50Var.e) == null || (fn6Var = (fn6) u50Var.b) == null || !fn6Var.p() || !((iz) u50Var.e).dispatchTouchEvent(motionEvent)) {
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
        w51 w51Var = w51.x;
        if (w51Var == null || view != w51Var.e) {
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
        jn8 jn8Var = this.y;
        jn8Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        fn8 fn8Var = jn8Var.u1;
        if (fn8Var != null) {
            lwb lwbVar = ((cwb) fn8Var).d;
            lwbVar.b1 = false;
            lwbVar.U();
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
