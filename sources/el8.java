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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class el8 extends wt5 {
    public final hn d;
    public final hn e;
    public final lg1 f;
    public final hn h;
    public final hn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ vl8 w;
    public final /* synthetic */ kub x;
    public final /* synthetic */ xl8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el8(xl8 xl8Var, Context context, vl8 vl8Var, kub kubVar) {
        super(context);
        this.y = xl8Var;
        this.w = vl8Var;
        this.x = kubVar;
        i83 i83Var = i83.f;
        this.d = new hn(150L, this, i83Var);
        this.e = new hn(150L, this, i83Var);
        this.f = new lg1(32, v18.m1, 240);
        hn hnVar = new hn(this);
        this.h = hnVar;
        hn hnVar2 = new hn(this);
        this.n = hnVar2;
        hnVar.g = 500L;
        hnVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        onb onbVar;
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
        jub jubVar;
        jub jubVar2;
        xl8 xl8Var = this.y;
        float f13 = xl8Var.m1;
        cl8 cl8Var = xl8Var.N0;
        u40 u40Var = xl8Var.q2;
        wl8 wl8Var = xl8Var.s1;
        im imVar = xl8Var.I0;
        if (imVar.D() || ((wl8Var.e && u40Var.a) || (wl8Var.f && u40Var.a))) {
            xl8 xl8Var2 = wl8Var.k;
            TL_stories.PeerStories peerStories = xl8Var2.Y0;
            kub kubVar = xl8Var2.n0;
            if (peerStories == null && (peerStories = xl8Var2.w1.x(xl8Var2.f1)) == null && (Y1 = ep7.s1(xl8Var2.g2).Y1(xl8Var2.f1)) != null) {
                peerStories = Y1.stories;
            }
            if (xl8Var2.o1 && (storyItem2 = wl8Var.a) != null && peerStories != null && ((!mob.v(storyItem2) && ((i = wl8Var.a.id) > peerStories.max_read_id || i > xl8Var2.w1.f.get(xl8Var2.f1, 0))) || xl8Var2.g1)) {
                TL_stories.PeerStories peerStories2 = kubVar.T0;
                vnb vnbVar = xl8Var2.w1;
                if (peerStories2 == null) {
                    long j = xl8Var2.f1;
                    TL_stories.StoryItem storyItem3 = wl8Var.a;
                    TL_stories.PeerStories x = vnbVar.x(j);
                    if (x == null) {
                        x = vnbVar.y(j);
                    }
                    if (vnbVar.X(x, storyItem3, false)) {
                        kubVar.f1 = true;
                    }
                } else if (vnbVar.X(peerStories2, wl8Var.a, true)) {
                    kubVar.f1 = true;
                }
            } else if (xl8Var2.o1 && (storyItem = wl8Var.a) != null && (onbVar = kubVar.R0) != null && onbVar.r(storyItem.id)) {
                kubVar.f1 = true;
            }
        }
        hideInterfaceAlpha = xl8Var.getHideInterfaceAlpha();
        if (wl8Var.e) {
            jub jubVar3 = (jub) u40Var.c;
            if (jubVar3 != null) {
                i2 = Utilities.i(jubVar3.getPlaybackProgress(xl8Var.v2), 1.0f, 0.0f);
                if (u40Var.a && cl8Var != null) {
                    cl8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (xl8Var.v1 || !xl8Var.o1 || xl8Var.x1 || xl8Var.y1 || xl8Var.z1 || !imVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(xl8Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = xl8Var.B0;
            if (j2 == 0 || xl8Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (xl8Var.A0 <= 0 && currentTimeMillis - j2 > 0 && cl8Var != null) {
                    cl8Var.e();
                }
                xl8Var.A0 = (currentTimeMillis - xl8Var.B0) + xl8Var.A0;
            }
            xl8Var.B0 = currentTimeMillis;
            i2 = Utilities.i(xl8Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (u40Var != null && (jubVar2 = (jub) u40Var.c) != null) {
            f2 = jubVar2.currentSeek;
        }
        f2 = i2;
        if (!xl8Var.C0 && i2 == 1.0f && ((!wl8Var.e || !xl8Var.N2) && !xl8Var.p2)) {
            xl8Var.C0 = true;
            post(new p88(this, (byte) 18));
        }
        kub kubVar2 = this.x;
        onb onbVar2 = kubVar2.R0;
        if (onbVar2 == null || onbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            i6g i6gVar = xl8Var.U0;
            if (i6gVar == null) {
                i6gVar = new i6g((byte) 5);
                xl8Var.U0 = i6gVar;
            }
            i6g i6gVar2 = i6gVar;
            f4 = 4.0f;
            float f14 = (1.0f - xl8Var.H3) * f * f13;
            int i7 = xl8Var.p1;
            f3 = 1.0f;
            int g = kubVar2.R0.g();
            f5 = 2.0f;
            ul8 ul8Var = xl8Var.S0;
            f6 = 8.0f;
            jo joVar = (jo) i6gVar2.d;
            int i8 = (g << 12) + i7;
            if (i6gVar2.a != i8) {
                i6gVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) i6gVar2.b).append((CharSequence) "/").append((CharSequence) i6gVar2.c).append((CharSequence) String.valueOf(g));
                joVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = ul8Var.getY();
            zg0 zg0Var = ul8Var.b;
            float top = ((joVar.e / 2.0f) + (y + zg0Var.getTop())) - 1.0f;
            zg0Var.setRightPadding((int) joVar.c());
            canvas.translate((zg0Var.getRightDrawableWidth() + (zg0Var.getTextWidth() + (zg0Var.getLeft() + (ul8Var.getLeft() + cm.M(4.0f))))) - Utilities.j(((zg0Var.getRightDrawableWidth() + zg0Var.getTextWidth()) + r0) - zg0Var.getWidth(), r0, 0), top);
            float M = cm.M(8.0f);
            float M2 = cm.M(2.0f);
            cm.P.set(-M, -M2, joVar.c() + M, joVar.e + M2);
            joVar.C = (int) (f14 * 160.0f);
            joVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, cm.M(f6) - (cm.M(f6) * xl8Var.H3));
        boolean z = wl8Var.e && (jubVar = (jub) u40Var.c) != null && jubVar.isBuffering();
        boolean z2 = xl8Var.p2;
        boolean z3 = z2 && wl8Var != null && wl8Var.e && kubVar2.o0;
        float d = xl8Var.t2.d(!z2 || z3);
        cqb cqbVar = xl8Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = xl8Var.q1;
        int i10 = xl8Var.r1;
        float f15 = (f3 - xl8Var.H3) * f13;
        TextPaint textPaint = cqbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (cqbVar.i != i9) {
                cqbVar.g = 0.0f;
                cqbVar.h = true;
            }
            cqbVar.i = i9;
            vl8 vl8Var = cqbVar.a;
            Paint paint2 = vl8Var.a;
            Paint paint3 = vl8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? cm.M(f3) : cm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - cm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, cm.M(f3));
            float d2 = cqbVar.b.d(z3);
            if (d2 > 0.0f) {
                float U1 = cm.U1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(cm.M(3.0f), 0.0f, cm.M(f3), j6c.p1(d2, 805306368));
                canvas.translate(((measuredWidth - cqbVar.f) / f5) - cqbVar.e, cm.X1(d2, cm.M(f4), cm.M(16.0f)));
                cqbVar.d.draw(canvas);
                canvas.restore();
                i2 = U1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + cm.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float U12 = cm.U1(min, cm.O(f5), d2);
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
                            RectF rectF = cm.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, cm.U1(cm.O(f5), cm.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = cqbVar.h;
                                float f17 = cqbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    cqbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        cqbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    cqbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        cqbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) cyb.C(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(cm.U1(rectF.left, cm.M(5.0f) + (i12 * i4), d2), i4 - cm.M(5.0f), cm.M(5.0f));
                                rectF.right = Utilities.i(cm.U1(rectF.right, ((i12 + 1) * i4) - cm.M(5.0f), d2), i4 - cm.M(5.0f), cm.M(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, U12, U12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = cm.P;
                        rectF2.set(M5, 0.0f, f10, cm.U1(cm.O(f5), cm.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(cm.U1(rectF2.left, cm.M(5.0f) + (i13 * i4), d2), i4 - cm.M(5.0f), cm.M(5.0f));
                            rectF2.right = Utilities.i(cm.U1(rectF2.right, ((i13 + 1) * i4) - cm.M(5.0f), d2), i4 - cm.M(5.0f), cm.M(5.0f));
                        }
                        rectF2.right = cm.U1(rectF2.left, rectF2.right, f11);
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

    /* JADX WARN: Code restructure failed: missing block: B:226:0x01ce, code lost:
    
        if (((jub) r2.c).paused != false) goto L95;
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
        vl8 vl8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        q14 q14Var;
        aka akaVar;
        boolean z2;
        float f6;
        boolean z3;
        hn hnVar;
        boolean D;
        ca5 ca5Var;
        jub jubVar;
        pqb pqbVar;
        Canvas canvas2 = canvas;
        xl8 xl8Var = this.y;
        el8 el8Var = xl8Var.G0;
        cl8 cl8Var = xl8Var.N0;
        wl8 wl8Var = xl8Var.s1;
        im imVar = xl8Var.I0;
        u40 u40Var = xl8Var.q2;
        il8 il8Var = xl8Var.o0;
        if (!xl8Var.o1) {
            xl8Var.S0.a.getImageReceiver().u0(true, true);
        }
        boolean z4 = xl8Var.G2;
        vl8 vl8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(lq2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((iy) u40Var.e) != null || (cl8Var != null && (((pqbVar = cl8Var.b) != null && (pqbVar.x || pqbVar.s)) || cl8Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            qt8 qt8Var = xl8Var.B2;
            if (qt8Var.n) {
                canvas2.save();
                float f7 = qt8Var.O;
                float f8 = qt8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, qt8Var.o + qt8Var.s, qt8Var.p + qt8Var.t);
                float f10 = qt8Var.o;
                float f11 = qt8Var.J;
                float f12 = qt8Var.A;
                canvas2.translate((f11 * f12) + f10, (qt8Var.K * f12) + qt8Var.p);
            }
            if (((iy) u40Var.e) != null) {
                if (u40Var.a || ((wl6) u40Var.b) != null) {
                    if (!imVar.A()) {
                        vl8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        vl8Var2.f.draw(canvas2);
                    }
                    imVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    imVar.g(canvas2);
                    if (xl8Var.o1) {
                        kub kubVar = this.x;
                        boolean z5 = kubVar.a;
                        if (z5 && (jubVar = (jub) u40Var.c) != null && jubVar.paused && jubVar.playerStubBitmap != null && jubVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((jub) u40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((jub) u40Var.c).playerStubBitmap.getHeight());
                            jub jubVar2 = (jub) u40Var.c;
                            canvas2.drawBitmap(jubVar2.playerStubBitmap, 0.0f, 0.0f, jubVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (ca5Var = xl8Var.k3) != null && canvas2 == ca5Var.s;
                            if (!z5 || (xl8Var.F0 && !kubVar.K0 && !z6)) {
                                ((iy) u40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = xl8Var.C2;
                    hn hnVar2 = this.h;
                    hnVar = this.n;
                    if (z3) {
                        hnVar2.e(true, f6);
                        hnVar.e(true, f6);
                    }
                    if (wl8Var.f) {
                        wl6 wl6Var = (wl6) u40Var.b;
                        if (wl6Var != null) {
                            if (!u40Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (wl8Var.e) {
                        if (((iy) u40Var.e) != null) {
                            jub jubVar3 = (jub) u40Var.c;
                            if (jubVar3 != null) {
                                if (u40Var.a) {
                                    if (jubVar3.progress == 0.0f) {
                                        if (jubVar3 != null) {
                                            if (jubVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    D = true;
                                }
                            }
                        }
                        D = false;
                    } else {
                        D = imVar.D();
                    }
                    hnVar2.e(false, (xl8Var.o1 || D || wl8Var.b != null) ? 0.0f : 1.0f);
                    hnVar.e(false, hnVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (hnVar.c > 0.0f) {
                        RectF rectF = cm.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (hnVar.c * 255.0f);
                        lg1 lg1Var = this.f;
                        lg1Var.a.setAlpha(i);
                        lg1Var.c.setAlpha(i);
                        lg1Var.f = getMeasuredWidth() << 1;
                        lg1Var.n = 1.3f;
                        lg1Var.a(cm.M(10.0f), canvas2, rectF, this);
                    }
                    xl8Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (wl8Var.d) {
                canvas2.drawColor(lq2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = xl8Var.C2;
                hn hnVar22 = this.h;
                hnVar = this.n;
                if (z3) {
                }
                if (wl8Var.f) {
                }
                hnVar22.e(false, (xl8Var.o1 || D || wl8Var.b != null) ? 0.0f : 1.0f);
                hnVar.e(false, hnVar22.c == 1.0f ? 1.0f : 0.0f);
                if (hnVar.c > 0.0f) {
                }
                xl8Var.C2 = false;
            } else {
                if (!imVar.A()) {
                    vl8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    vl8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                imVar.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                imVar.g(canvas2);
                canvas2.restore();
                z3 = xl8Var.C2;
                hn hnVar222 = this.h;
                hnVar = this.n;
                if (z3) {
                }
                if (wl8Var.f) {
                }
                hnVar222.e(false, (xl8Var.o1 || D || wl8Var.b != null) ? 0.0f : 1.0f);
                hnVar.e(false, hnVar222.c == 1.0f ? 1.0f : 0.0f);
                if (hnVar.c > 0.0f) {
                }
                xl8Var.C2 = false;
            }
        }
        if (il8Var.getAlpha() > 0.0f) {
            if (il8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                vl8Var = vl8Var2;
            } else {
                vl8Var = vl8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, il8Var.getMeasuredWidth(), il8Var.getMeasuredHeight(), (int) (il8Var.getAlpha() * 255.0f), 31);
            }
            cl8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            vl8Var = vl8Var2;
        }
        if (!xl8Var.D0 && imVar.D()) {
            xl8Var.D0 = true;
            xl8Var.invalidate();
        }
        hideInterfaceAlpha = xl8Var.getHideInterfaceAlpha();
        Drawable drawable = vl8Var.d;
        Paint paint = vl8Var.c;
        Drawable drawable2 = vl8Var.e;
        drawable.setAlpha(v18.d4);
        vl8Var.d.draw(canvas2);
        if (xl8Var.g1 || !xl8Var.b2 || il8Var.getVisibility() == 0) {
            if (il8Var.getVisibility() == 0) {
                int M = cm.M(72.0f);
                int top = il8Var.getTop() + ((int) (il8Var.getTextTop() - cm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / cm.M(60.0f) > 0.0f && il8Var.z0 && il8Var.u0.getBottom() - il8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (il8Var.getTop() + ((int) (il8Var.getMaxTop() - cm.M(24.0f))))) / cm.M(60.0f) > 0.0f) {
                        xl8Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (xl8Var.L2) {
                    xl8Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (il8Var.getTop() + ((int) (il8Var.getMaxTop() - cm.M(24.0f))))) / cm.M(60.0f) > 0.0f) {
                        xl8Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (il8Var.getProgressToBlackout() == 0.0f) {
                        xl8Var.K2 = r15;
                    }
                }
                float e = this.e.e(r15, xl8Var.K2 ? f : f2);
                if (e > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(lq2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < f && !wl8Var.f) {
                    canvas2.save();
                    float f13 = f - e;
                    paint.setColor(lq2.o(-16777216, (int) (129.03f * f13 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f13 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f2 || il8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (il8Var.w0) {
                        il8Var.w0 = r15;
                        il8Var.invalidate();
                    }
                    if (il8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (il8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(il8Var.getX(), il8Var.getY() - il8Var.getScrollY());
                    il8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f2 ? true : r15;
                if (il8Var.w0 != z7) {
                    il8Var.w0 = z7;
                    il8Var.invalidate();
                }
                if (e > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = e;
                f4 = xl8Var.Q0;
                if (f4 != 0.0f || (akaVar = xl8Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f14 = xl8Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    bka bkaVar = akaVar.f;
                    ImageReceiver imageReceiver = akaVar.a;
                    imageReceiver.h0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (akaVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        akaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = bkaVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (cm.M(24.0f) * f14)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f14, f14, imageReceiver.q(), imageReceiver.w() - (cm.M(8.0f) * f14));
                        canvas2.translate(imageReceiver.q() - (bkaVar.N / 2.0f), (imageReceiver.w() - (cm.M(8.0f) * f14)) - akaVar.c.getHeight());
                        akaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!xl8Var.k2) {
                    f5 = 0.0f;
                }
                this.d.e(r15, f5);
                if (xl8Var.o1) {
                    boolean z8 = (il8Var.getVisibility() == 0 && (xl8Var.K2 || il8Var.z0)) ? z : r15;
                    xl8Var.N2 = (il8Var.getVisibility() != 0 || il8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    kub kubVar2 = ((bub) xl8Var.u1).d;
                    kubVar2.O0 = z8;
                    kubVar2.U();
                    ((bub) xl8Var.u1).d.p1 = xl8Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                q14Var = xl8Var.O0;
                if (q14Var == null) {
                    q14Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!wl8Var.f) {
                int M2 = cm.M(xl8Var.b2 ? 56.0f : 110.0f);
                if ((xl8Var.g1 || !xl8Var.b2) && il8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, el8Var.getMeasuredHeight() - M2, getMeasuredWidth(), el8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = xl8Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!xl8Var.k2) {
        }
        this.d.e(r15, f5);
        if (xl8Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        q14Var = xl8Var.O0;
        if (q14Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wl6 wl6Var;
        xl8 xl8Var = this.y;
        u40 u40Var = xl8Var.q2;
        if (!xl8Var.o1 || xl8Var.G2 || ((iy) u40Var.e) == null || (wl6Var = (wl6) u40Var.b) == null || !wl6Var.p() || !((iy) u40Var.e).dispatchTouchEvent(motionEvent)) {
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
        w41 w41Var = w41.x;
        if (w41Var == null || view != w41Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new iz(this, (byte) 15));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xl8 xl8Var = this.y;
        xl8Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        tl8 tl8Var = xl8Var.u1;
        if (tl8Var != null) {
            kub kubVar = ((bub) tl8Var).d;
            kubVar.b1 = false;
            kubVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = cm.M(42.0f);
        layoutParams.topMargin = cm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
