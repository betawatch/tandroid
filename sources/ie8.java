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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ie8 extends fp5 {
    public final sn d;
    public final sn e;
    public final uf1 f;
    public final sn h;
    public final sn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ ze8 w;
    public final /* synthetic */ qkb x;
    public final /* synthetic */ bf8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie8(bf8 bf8Var, Context context, ze8 ze8Var, qkb qkbVar) {
        super(context);
        this.y = bf8Var;
        this.w = ze8Var;
        this.x = qkbVar;
        h63 h63Var = h63.f;
        this.d = new sn(150L, this, h63Var);
        this.e = new sn(150L, this, h63Var);
        this.f = new uf1(32, yv7.m1, yv7.P3);
        sn snVar = new sn(this);
        this.h = snVar;
        sn snVar2 = new sn(this);
        this.n = snVar2;
        snVar.g = 500L;
        snVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        wdb wdbVar;
        TL_stories.StoryItem storyItem2;
        int i;
        rzc c2;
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
        pkb pkbVar;
        pkb pkbVar2;
        bf8 bf8Var = this.y;
        float f13 = bf8Var.m1;
        ge8 ge8Var = bf8Var.N0;
        d50 d50Var = bf8Var.q2;
        af8 af8Var = bf8Var.s1;
        tm tmVar = bf8Var.I0;
        if (tmVar.D() || ((af8Var.e && d50Var.a) || (af8Var.f && d50Var.a))) {
            bf8 bf8Var2 = af8Var.k;
            nic nicVar = bf8Var2.Y0;
            qkb qkbVar = bf8Var2.n0;
            if (nicVar == null && (nicVar = bf8Var2.w1.x(bf8Var2.f1)) == null && (c2 = gj7.w1(bf8Var2.g2).c2(bf8Var2.f1)) != null) {
                nicVar = c2.stories;
            }
            if (bf8Var2.o1 && (storyItem2 = af8Var.a) != null && nicVar != null && ((!teb.v(storyItem2) && ((i = af8Var.a.id) > nicVar.max_read_id || i > bf8Var2.w1.f.get(bf8Var2.f1, 0))) || bf8Var2.g1)) {
                nic nicVar2 = qkbVar.T0;
                deb debVar = bf8Var2.w1;
                if (nicVar2 == null) {
                    long j = bf8Var2.f1;
                    TL_stories.StoryItem storyItem3 = af8Var.a;
                    nic x = debVar.x(j);
                    if (x == null) {
                        x = debVar.y(j);
                    }
                    if (debVar.X(x, storyItem3, false)) {
                        qkbVar.f1 = true;
                    }
                } else if (debVar.X(nicVar2, af8Var.a, true)) {
                    qkbVar.f1 = true;
                }
            } else if (bf8Var2.o1 && (storyItem = af8Var.a) != null && (wdbVar = qkbVar.R0) != null && wdbVar.r(storyItem.id)) {
                qkbVar.f1 = true;
            }
        }
        hideInterfaceAlpha = bf8Var.getHideInterfaceAlpha();
        if (af8Var.e) {
            pkb pkbVar3 = (pkb) d50Var.c;
            if (pkbVar3 != null) {
                i2 = Utilities.i(pkbVar3.getPlaybackProgress(bf8Var.v2), 1.0f, 0.0f);
                if (d50Var.a && ge8Var != null) {
                    ge8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (bf8Var.v1 || !bf8Var.o1 || bf8Var.x1 || bf8Var.y1 || bf8Var.z1 || !tmVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(bf8Var.A0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = bf8Var.B0;
            if (j2 == 0 || bf8Var.N2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (bf8Var.A0 <= 0 && currentTimeMillis - j2 > 0 && ge8Var != null) {
                    ge8Var.e();
                }
                bf8Var.A0 = (currentTimeMillis - bf8Var.B0) + bf8Var.A0;
            }
            bf8Var.B0 = currentTimeMillis;
            i2 = Utilities.i(bf8Var.A0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (d50Var != null && (pkbVar2 = (pkb) d50Var.c) != null) {
            f2 = pkbVar2.currentSeek;
        }
        f2 = i2;
        if (!bf8Var.C0 && i2 == 1.0f && ((!af8Var.e || !bf8Var.N2) && !bf8Var.p2)) {
            bf8Var.C0 = true;
            post(new su7(this, (byte) 26));
        }
        qkb qkbVar2 = this.x;
        wdb wdbVar2 = qkbVar2.R0;
        if (wdbVar2 == null || wdbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            iii iiiVar = bf8Var.U0;
            if (iiiVar == null) {
                iiiVar = new iii((byte) 5);
                bf8Var.U0 = iiiVar;
            }
            iii iiiVar2 = iiiVar;
            f4 = 4.0f;
            float f14 = (1.0f - bf8Var.H3) * f * f13;
            int i7 = bf8Var.p1;
            f3 = 1.0f;
            int g = qkbVar2.R0.g();
            f5 = 2.0f;
            ye8 ye8Var = bf8Var.S0;
            f6 = 8.0f;
            uo uoVar = (uo) iiiVar2.d;
            int i8 = (g << 12) + i7;
            if (iiiVar2.a != i8) {
                iiiVar2.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) iiiVar2.b).append((CharSequence) "/").append((CharSequence) iiiVar2.c).append((CharSequence) String.valueOf(g));
                uoVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = ye8Var.getY();
            eh0 eh0Var = ye8Var.b;
            float top = ((uoVar.e / 2.0f) + (y + eh0Var.getTop())) - 1.0f;
            eh0Var.setRightPadding((int) uoVar.c());
            canvas.translate((eh0Var.getRightDrawableWidth() + (eh0Var.getTextWidth() + (eh0Var.getLeft() + (ye8Var.getLeft() + nm.M(4.0f))))) - Utilities.j(((eh0Var.getRightDrawableWidth() + eh0Var.getTextWidth()) + r0) - eh0Var.getWidth(), r0, 0), top);
            float M = nm.M(8.0f);
            float M2 = nm.M(2.0f);
            nm.P.set(-M, -M2, uoVar.c() + M, uoVar.e + M2);
            uoVar.C = (int) (f14 * 160.0f);
            uoVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, nm.M(f6) - (nm.M(f6) * bf8Var.H3));
        boolean z = af8Var.e && (pkbVar = (pkb) d50Var.c) != null && pkbVar.isBuffering();
        boolean z2 = bf8Var.p2;
        boolean z3 = z2 && af8Var != null && af8Var.e && qkbVar2.o0;
        float e = bf8Var.t2.e(!z2 || z3);
        mgb mgbVar = bf8Var.T0;
        int measuredWidth = getMeasuredWidth();
        int i9 = bf8Var.q1;
        int i10 = bf8Var.r1;
        float f15 = (f3 - bf8Var.H3) * f13;
        TextPaint textPaint = mgbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (mgbVar.i != i9) {
                mgbVar.g = 0.0f;
                mgbVar.h = true;
            }
            mgbVar.i = i9;
            ze8 ze8Var = mgbVar.a;
            Paint paint2 = ze8Var.a;
            Paint paint3 = ze8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? nm.M(f3) : nm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - nm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, nm.M(f3));
            float e2 = mgbVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = nm.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(nm.M(3.0f), 0.0f, nm.M(f3), aje.q1(e2, 805306368));
                canvas.translate(((measuredWidth - mgbVar.f) / f5) - mgbVar.e, nm.Y1(e2, nm.M(f4), nm.M(16.0f)));
                mgbVar.d.draw(canvas);
                canvas.restore();
                i2 = V1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + nm.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float V12 = nm.V1(min, nm.O(f5), e2);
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
                            RectF rectF = nm.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, nm.V1(nm.O(f5), nm.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                            if (z5) {
                                boolean z6 = mgbVar.h;
                                float f17 = mgbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    mgbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        mgbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    mgbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        mgbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) emb.C(f15, 51.0f, e, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * e)) + i6);
                            if (e2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = e;
                                rectF.left = Utilities.i(nm.V1(rectF.left, nm.M(5.0f) + (i12 * i4), e2), i4 - nm.M(5.0f), nm.M(5.0f));
                                rectF.right = Utilities.i(nm.V1(rectF.right, ((i12 + 1) * i4) - nm.M(5.0f), e2), i4 - nm.M(5.0f), nm.M(5.0f));
                            } else {
                                f7 = e;
                            }
                            canvas.drawRoundRect(rectF, V12, V12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = nm.P;
                        rectF2.set(M5, 0.0f, f10, nm.V1(nm.O(f5), nm.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                        if (e2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(nm.V1(rectF2.left, nm.M(5.0f) + (i13 * i4), e2), i4 - nm.M(5.0f), nm.M(5.0f));
                            rectF2.right = Utilities.i(nm.V1(rectF2.right, ((i13 + 1) * i4) - nm.M(5.0f), e2), i4 - nm.M(5.0f), nm.M(5.0f));
                        }
                        rectF2.right = nm.V1(rectF2.left, rectF2.right, f11);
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
    
        if (((pkb) r2.c).paused != false) goto L95;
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
        ze8 ze8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        rz3 rz3Var;
        jba jbaVar;
        boolean z2;
        float f6;
        boolean z3;
        sn snVar;
        boolean D;
        d75 d75Var;
        pkb pkbVar;
        ahb ahbVar;
        Canvas canvas2 = canvas;
        bf8 bf8Var = this.y;
        ie8 ie8Var = bf8Var.G0;
        ge8 ge8Var = bf8Var.N0;
        af8 af8Var = bf8Var.s1;
        tm tmVar = bf8Var.I0;
        d50 d50Var = bf8Var.q2;
        me8 me8Var = bf8Var.o0;
        if (!bf8Var.o1) {
            bf8Var.S0.a.getImageReceiver().t0(true, true);
        }
        boolean z4 = bf8Var.G2;
        ze8 ze8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(ro2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((ry) d50Var.e) != null || (ge8Var != null && (((ahbVar = ge8Var.b) != null && (ahbVar.x || ahbVar.s)) || ge8Var.H.i))) {
                invalidate();
            }
            canvas2.save();
            om8 om8Var = bf8Var.B2;
            if (om8Var.n) {
                canvas2.save();
                float f7 = om8Var.O;
                float f8 = om8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, om8Var.o + om8Var.s, om8Var.p + om8Var.t);
                float f10 = om8Var.o;
                float f11 = om8Var.J;
                float f12 = om8Var.A;
                canvas2.translate((f11 * f12) + f10, (om8Var.K * f12) + om8Var.p);
            }
            if (((ry) d50Var.e) != null) {
                if (d50Var.a || ((sg6) d50Var.b) != null) {
                    if (!tmVar.A()) {
                        ze8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        ze8Var2.f.draw(canvas2);
                    }
                    tmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    tmVar.g(canvas2);
                    if (bf8Var.o1) {
                        qkb qkbVar = this.x;
                        boolean z5 = qkbVar.a;
                        if (z5 && (pkbVar = (pkb) d50Var.c) != null && pkbVar.paused && pkbVar.playerStubBitmap != null && pkbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((pkb) d50Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((pkb) d50Var.c).playerStubBitmap.getHeight());
                            pkb pkbVar2 = (pkb) d50Var.c;
                            canvas2.drawBitmap(pkbVar2.playerStubBitmap, 0.0f, 0.0f, pkbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (d75Var = bf8Var.k3) != null && canvas2 == d75Var.s;
                            if (!z5 || (bf8Var.F0 && !qkbVar.K0 && !z6)) {
                                ((ry) d50Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = bf8Var.C2;
                    sn snVar2 = this.h;
                    snVar = this.n;
                    if (z3) {
                        snVar2.f(true, f6);
                        snVar.f(true, f6);
                    }
                    if (af8Var.f) {
                        sg6 sg6Var = (sg6) d50Var.b;
                        if (sg6Var != null) {
                            if (!d50Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (af8Var.e) {
                        if (((ry) d50Var.e) != null) {
                            pkb pkbVar3 = (pkb) d50Var.c;
                            if (pkbVar3 != null) {
                                if (d50Var.a) {
                                    if (pkbVar3.progress == 0.0f) {
                                        if (pkbVar3 != null) {
                                            if (pkbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    D = true;
                                }
                            }
                        }
                        D = false;
                    } else {
                        D = tmVar.D();
                    }
                    snVar2.f(false, (bf8Var.o1 || D || af8Var.b != null) ? 0.0f : 1.0f);
                    snVar.f(false, snVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (snVar.c > 0.0f) {
                        RectF rectF = nm.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (snVar.c * 255.0f);
                        uf1 uf1Var = this.f;
                        uf1Var.a.setAlpha(i);
                        uf1Var.c.setAlpha(i);
                        uf1Var.f = getMeasuredWidth() << 1;
                        uf1Var.n = 1.3f;
                        uf1Var.a(nm.M(10.0f), canvas2, rectF, this);
                    }
                    bf8Var.C2 = false;
                } else {
                    invalidate();
                }
            }
            if (af8Var.d) {
                canvas2.drawColor(ro2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = bf8Var.C2;
                sn snVar22 = this.h;
                snVar = this.n;
                if (z3) {
                }
                if (af8Var.f) {
                }
                snVar22.f(false, (bf8Var.o1 || D || af8Var.b != null) ? 0.0f : 1.0f);
                snVar.f(false, snVar22.c == 1.0f ? 1.0f : 0.0f);
                if (snVar.c > 0.0f) {
                }
                bf8Var.C2 = false;
            } else {
                if (!tmVar.A()) {
                    ze8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    ze8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                tmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                tmVar.g(canvas2);
                canvas2.restore();
                z3 = bf8Var.C2;
                sn snVar222 = this.h;
                snVar = this.n;
                if (z3) {
                }
                if (af8Var.f) {
                }
                snVar222.f(false, (bf8Var.o1 || D || af8Var.b != null) ? 0.0f : 1.0f);
                snVar.f(false, snVar222.c == 1.0f ? 1.0f : 0.0f);
                if (snVar.c > 0.0f) {
                }
                bf8Var.C2 = false;
            }
        }
        if (me8Var.getAlpha() > 0.0f) {
            if (me8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                ze8Var = ze8Var2;
            } else {
                ze8Var = ze8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, me8Var.getMeasuredWidth(), me8Var.getMeasuredHeight(), (int) (me8Var.getAlpha() * 255.0f), 31);
            }
            ge8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            ze8Var = ze8Var2;
        }
        if (!bf8Var.D0 && tmVar.D()) {
            bf8Var.D0 = true;
            bf8Var.invalidate();
        }
        hideInterfaceAlpha = bf8Var.getHideInterfaceAlpha();
        Drawable drawable = ze8Var.d;
        Paint paint = ze8Var.c;
        Drawable drawable2 = ze8Var.e;
        drawable.setAlpha(yv7.d4);
        ze8Var.d.draw(canvas2);
        if (bf8Var.g1 || !bf8Var.b2 || me8Var.getVisibility() == 0) {
            if (me8Var.getVisibility() == 0) {
                int M = nm.M(72.0f);
                int top = me8Var.getTop() + ((int) (me8Var.getTextTop() - nm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / nm.M(60.0f) > 0.0f && me8Var.z0 && me8Var.u0.getBottom() - me8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (me8Var.getTop() + ((int) (me8Var.getMaxTop() - nm.M(24.0f))))) / nm.M(60.0f) > 0.0f) {
                        bf8Var.K2 = true;
                    }
                    f2 = 0.0f;
                } else if (bf8Var.L2) {
                    bf8Var.L2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (me8Var.getTop() + ((int) (me8Var.getMaxTop() - nm.M(24.0f))))) / nm.M(60.0f) > 0.0f) {
                        bf8Var.K2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (me8Var.getProgressToBlackout() == 0.0f) {
                        bf8Var.K2 = r15;
                    }
                }
                float f13 = this.e.f(r15, bf8Var.K2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(ro2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !af8Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(ro2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || me8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (me8Var.w0) {
                        me8Var.w0 = r15;
                        me8Var.invalidate();
                    }
                    if (me8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (me8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(me8Var.getX(), me8Var.getY() - me8Var.getScrollY());
                    me8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (me8Var.w0 != z7) {
                    me8Var.w0 = z7;
                    me8Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = bf8Var.Q0;
                if (f4 != 0.0f || (jbaVar = bf8Var.P0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = bf8Var.e3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    kba kbaVar = jbaVar.f;
                    ImageReceiver imageReceiver = jbaVar.a;
                    imageReceiver.g0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (jbaVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        jbaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = kbaVar.L;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - (nm.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (nm.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (kbaVar.N / 2.0f), (imageReceiver.w() - (nm.M(8.0f) * f15)) - jbaVar.c.getHeight());
                        jbaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!bf8Var.k2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (bf8Var.o1) {
                    boolean z8 = (me8Var.getVisibility() == 0 && (bf8Var.K2 || me8Var.z0)) ? z : r15;
                    bf8Var.N2 = (me8Var.getVisibility() != 0 || me8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    qkb qkbVar2 = ((hkb) bf8Var.u1).d;
                    qkbVar2.O0 = z8;
                    qkbVar2.U();
                    ((hkb) bf8Var.u1).d.p1 = bf8Var.N2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                rz3Var = bf8Var.O0;
                if (rz3Var == null) {
                    rz3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!af8Var.f) {
                int M2 = nm.M(bf8Var.b2 ? 56.0f : 110.0f);
                if ((bf8Var.g1 || !bf8Var.b2) && me8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, ie8Var.getMeasuredHeight() - M2, getMeasuredWidth(), ie8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = bf8Var.Q0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!bf8Var.k2) {
        }
        this.d.f(r15, f5);
        if (bf8Var.o1) {
        }
        if (f3 <= 0.0f) {
        }
        rz3Var = bf8Var.O0;
        if (rz3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sg6 sg6Var;
        bf8 bf8Var = this.y;
        d50 d50Var = bf8Var.q2;
        if (!bf8Var.o1 || bf8Var.G2 || ((ry) d50Var.e) == null || (sg6Var = (sg6) d50Var.b) == null || !sg6Var.p() || !((ry) d50Var.e).dispatchTouchEvent(motionEvent)) {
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
        n41 n41Var = n41.x;
        if (n41Var == null || view != n41Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new tz(this, (byte) 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bf8 bf8Var = this.y;
        bf8Var.O0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        xe8 xe8Var = bf8Var.u1;
        if (xe8Var != null) {
            qkb qkbVar = ((hkb) xe8Var).d;
            qkbVar.b1 = false;
            qkbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.c0.getLayoutParams();
        layoutParams.rightMargin = nm.M(42.0f);
        layoutParams.topMargin = nm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
