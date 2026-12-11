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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class fd8 extends eo5 {
    public final fn d;
    public final fn e;
    public final pf1 f;
    public final fn h;
    public final fn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ xd8 w;
    public final /* synthetic */ ukb x;
    public final /* synthetic */ zd8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd8(zd8 zd8Var, Context context, xd8 xd8Var, ukb ukbVar) {
        super(context);
        this.y = zd8Var;
        this.w = xd8Var;
        this.x = ukbVar;
        r63 r63Var = r63.f;
        this.d = new fn(150L, this, r63Var);
        this.e = new fn(150L, this, r63Var);
        this.f = new pf1(32, ru7.m1, ru7.O3);
        fn fnVar = new fn(this);
        this.h = fnVar;
        fn fnVar2 = new fn(this);
        this.n = fnVar2;
        fnVar.g = 500L;
        fnVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        feb febVar;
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
        tkb tkbVar;
        tkb tkbVar2;
        zd8 zd8Var = this.y;
        float f13 = zd8Var.i1;
        dd8 dd8Var = zd8Var.J0;
        k40 k40Var = zd8Var.m2;
        yd8 yd8Var = zd8Var.o1;
        gm gmVar = zd8Var.E0;
        if (gmVar.E() || ((yd8Var.e && k40Var.a) || (yd8Var.f && k40Var.a))) {
            zd8 zd8Var2 = yd8Var.k;
            TL_stories.PeerStories peerStories = zd8Var2.U0;
            ukb ukbVar = zd8Var2.j0;
            if (peerStories == null && (peerStories = zd8Var2.s1.x(zd8Var2.b1)) == null && (Y1 = li7.s1(zd8Var2.c2).Y1(zd8Var2.b1)) != null) {
                peerStories = Y1.stories;
            }
            if (zd8Var2.k1 && (storyItem2 = yd8Var.a) != null && peerStories != null && ((!cfb.v(storyItem2) && ((i = yd8Var.a.id) > peerStories.max_read_id || i > zd8Var2.s1.f.get(zd8Var2.b1, 0))) || zd8Var2.c1)) {
                TL_stories.PeerStories peerStories2 = ukbVar.Q0;
                meb mebVar = zd8Var2.s1;
                if (peerStories2 == null) {
                    long j = zd8Var2.b1;
                    TL_stories.StoryItem storyItem3 = yd8Var.a;
                    TL_stories.PeerStories x = mebVar.x(j);
                    if (x == null) {
                        x = mebVar.y(j);
                    }
                    if (mebVar.X(x, storyItem3, false)) {
                        ukbVar.c1 = true;
                    }
                } else if (mebVar.X(peerStories2, yd8Var.a, true)) {
                    ukbVar.c1 = true;
                }
            } else if (zd8Var2.k1 && (storyItem = yd8Var.a) != null && (febVar = ukbVar.O0) != null && febVar.r(storyItem.id)) {
                ukbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = zd8Var.getHideInterfaceAlpha();
        if (yd8Var.e) {
            tkb tkbVar3 = (tkb) k40Var.c;
            if (tkbVar3 != null) {
                i2 = Utilities.i(tkbVar3.getPlaybackProgress(zd8Var.r2), 1.0f, 0.0f);
                if (k40Var.a && dd8Var != null) {
                    dd8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (zd8Var.r1 || !zd8Var.k1 || zd8Var.t1 || zd8Var.u1 || zd8Var.v1 || !gmVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(zd8Var.w0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = zd8Var.x0;
            if (j2 == 0 || zd8Var.J2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (zd8Var.w0 <= 0 && currentTimeMillis - j2 > 0 && dd8Var != null) {
                    dd8Var.e();
                }
                zd8Var.w0 = (currentTimeMillis - zd8Var.x0) + zd8Var.w0;
            }
            zd8Var.x0 = currentTimeMillis;
            i2 = Utilities.i(zd8Var.w0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (k40Var != null && (tkbVar2 = (tkb) k40Var.c) != null) {
            f2 = tkbVar2.currentSeek;
        }
        f2 = i2;
        if (!zd8Var.y0 && i2 == 1.0f && ((!yd8Var.e || !zd8Var.J2) && !zd8Var.l2)) {
            zd8Var.y0 = true;
            post(new w48(this, (byte) 14));
        }
        ukb ukbVar2 = this.x;
        feb febVar2 = ukbVar2.O0;
        if (febVar2 == null || febVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            vtf vtfVar = zd8Var.Q0;
            if (vtfVar == null) {
                vtfVar = new vtf((byte) 3);
                zd8Var.Q0 = vtfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - zd8Var.D3) * f * f13;
            int i7 = zd8Var.l1;
            f3 = 1.0f;
            int g = ukbVar2.O0.g();
            f5 = 2.0f;
            wd8 wd8Var = zd8Var.O0;
            f6 = 8.0f;
            ho hoVar = (ho) vtfVar.d;
            int i8 = (g << 12) + i7;
            if (vtfVar.a != i8) {
                vtfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) vtfVar.b).append((CharSequence) "/").append((CharSequence) vtfVar.c).append((CharSequence) String.valueOf(g));
                hoVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = wd8Var.getY();
            ng0 ng0Var = wd8Var.b;
            float top = ((hoVar.e / 2.0f) + (y + ng0Var.getTop())) - 1.0f;
            ng0Var.setRightPadding((int) hoVar.c());
            canvas.translate((ng0Var.getRightDrawableWidth() + (ng0Var.getTextWidth() + (ng0Var.getLeft() + (wd8Var.getLeft() + am.M(4.0f))))) - Utilities.j(((ng0Var.getRightDrawableWidth() + ng0Var.getTextWidth()) + r0) - ng0Var.getWidth(), r0, 0), top);
            float M = am.M(8.0f);
            float M2 = am.M(2.0f);
            am.P.set(-M, -M2, hoVar.c() + M, hoVar.e + M2);
            hoVar.C = (int) (f14 * 160.0f);
            hoVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, am.M(f6) - (am.M(f6) * zd8Var.D3));
        boolean z = yd8Var.e && (tkbVar = (tkb) k40Var.c) != null && tkbVar.isBuffering();
        boolean z2 = zd8Var.l2;
        boolean z3 = z2 && yd8Var != null && yd8Var.e && ukbVar2.l0;
        float d = zd8Var.p2.d(!z2 || z3);
        mgb mgbVar = zd8Var.P0;
        int measuredWidth = getMeasuredWidth();
        int i9 = zd8Var.m1;
        int i10 = zd8Var.n1;
        float f15 = (f3 - zd8Var.D3) * f13;
        TextPaint textPaint = mgbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (mgbVar.i != i9) {
                mgbVar.g = 0.0f;
                mgbVar.h = true;
            }
            mgbVar.i = i9;
            xd8 xd8Var = mgbVar.a;
            Paint paint2 = xd8Var.a;
            Paint paint3 = xd8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? am.M(f3) : am.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - am.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, am.M(f3));
            float d2 = mgbVar.b.d(z3);
            if (d2 > 0.0f) {
                float U1 = am.U1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(am.M(3.0f), 0.0f, am.M(f3), jwb.r1(d2, 805306368));
                canvas.translate(((measuredWidth - mgbVar.f) / f5) - mgbVar.e, am.X1(d2, am.M(f4), am.M(16.0f)));
                mgbVar.d.draw(canvas);
                canvas.restore();
                i2 = U1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + am.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float U12 = am.U1(min, am.O(f5), d2);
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
                            RectF rectF = am.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, am.U1(am.O(f5), am.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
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
                                i6 = (int) gwb.C(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(am.U1(rectF.left, am.M(5.0f) + (i12 * i4), d2), i4 - am.M(5.0f), am.M(5.0f));
                                rectF.right = Utilities.i(am.U1(rectF.right, ((i12 + 1) * i4) - am.M(5.0f), d2), i4 - am.M(5.0f), am.M(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, U12, U12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = am.P;
                        rectF2.set(M5, 0.0f, f10, am.U1(am.O(f5), am.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(am.U1(rectF2.left, am.M(5.0f) + (i13 * i4), d2), i4 - am.M(5.0f), am.M(5.0f));
                            rectF2.right = Utilities.i(am.U1(rectF2.right, ((i13 + 1) * i4) - am.M(5.0f), d2), i4 - am.M(5.0f), am.M(5.0f));
                        }
                        rectF2.right = am.U1(rectF2.left, rectF2.right, f11);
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
    
        if (((tkb) r2.c).paused != false) goto L95;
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
        xd8 xd8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        ey3 ey3Var;
        xaa xaaVar;
        boolean z2;
        float f5;
        boolean z3;
        fn fnVar;
        boolean E;
        v45 v45Var;
        tkb tkbVar;
        ahb ahbVar;
        Canvas canvas2 = canvas;
        zd8 zd8Var = this.y;
        fd8 fd8Var = zd8Var.C0;
        dd8 dd8Var = zd8Var.J0;
        yd8 yd8Var = zd8Var.o1;
        gm gmVar = zd8Var.E0;
        k40 k40Var = zd8Var.m2;
        jd8 jd8Var = zd8Var.k0;
        if (!zd8Var.k1) {
            zd8Var.O0.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = zd8Var.C2;
        xd8 xd8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(vo2.f(0.2f, -16777216, -1));
        } else {
            if (((fy) k40Var.e) != null || (dd8Var != null && (((ahbVar = dd8Var.b) != null && (ahbVar.x || ahbVar.s)) || dd8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            ul8 ul8Var = zd8Var.x2;
            if (ul8Var.n) {
                canvas2.save();
                float f6 = ul8Var.O;
                float f7 = ul8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, ul8Var.o + ul8Var.s, ul8Var.p + ul8Var.t);
                float f9 = ul8Var.o;
                float f10 = ul8Var.J;
                float f11 = ul8Var.A;
                canvas2.translate((f10 * f11) + f9, (ul8Var.K * f11) + ul8Var.p);
            }
            if (((fy) k40Var.e) != null) {
                if (k40Var.a || ((rf6) k40Var.b) != null) {
                    if (!gmVar.B()) {
                        xd8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        xd8Var2.f.draw(canvas2);
                    }
                    gmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    gmVar.h(canvas2, null);
                    if (zd8Var.k1) {
                        ukb ukbVar = this.x;
                        boolean z5 = ukbVar.a;
                        if (z5 && (tkbVar = (tkb) k40Var.c) != null && tkbVar.paused && tkbVar.playerStubBitmap != null && tkbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((tkb) k40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((tkb) k40Var.c).playerStubBitmap.getHeight());
                            tkb tkbVar2 = (tkb) k40Var.c;
                            canvas2.drawBitmap(tkbVar2.playerStubBitmap, 0.0f, 0.0f, tkbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (v45Var = zd8Var.g3) != null && canvas2 == v45Var.s;
                            if (!z5 || (zd8Var.B0 && !ukbVar.H0 && !z6)) {
                                ((fy) k40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = zd8Var.y2;
                    fn fnVar2 = this.h;
                    fnVar = this.n;
                    if (z3) {
                        fnVar2.e(true, f5);
                        fnVar.e(true, f5);
                    }
                    if (yd8Var.f) {
                        rf6 rf6Var = (rf6) k40Var.b;
                        if (rf6Var != null) {
                            if (!k40Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (yd8Var.e) {
                        if (((fy) k40Var.e) != null) {
                            tkb tkbVar3 = (tkb) k40Var.c;
                            if (tkbVar3 != null) {
                                if (k40Var.a) {
                                    if (tkbVar3.progress == 0.0f) {
                                        if (tkbVar3 != null) {
                                            if (tkbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    E = true;
                                }
                            }
                        }
                        E = false;
                    } else {
                        E = gmVar.E();
                    }
                    fnVar2.e(false, (zd8Var.k1 || E || yd8Var.b != null) ? 0.0f : 1.0f);
                    fnVar.e(false, fnVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (fnVar.c > 0.0f) {
                        RectF rectF = am.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (fnVar.c * 255.0f);
                        pf1 pf1Var = this.f;
                        pf1Var.a.setAlpha(i);
                        pf1Var.c.setAlpha(i);
                        pf1Var.f = getMeasuredWidth() << 1;
                        pf1Var.n = 1.3f;
                        pf1Var.a(am.M(10.0f), canvas2, rectF, this);
                    }
                    zd8Var.y2 = false;
                } else {
                    invalidate();
                }
            }
            if (yd8Var.d) {
                canvas2.drawColor(vo2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = zd8Var.y2;
                fn fnVar22 = this.h;
                fnVar = this.n;
                if (z3) {
                }
                if (yd8Var.f) {
                }
                fnVar22.e(false, (zd8Var.k1 || E || yd8Var.b != null) ? 0.0f : 1.0f);
                fnVar.e(false, fnVar22.c == 1.0f ? 1.0f : 0.0f);
                if (fnVar.c > 0.0f) {
                }
                zd8Var.y2 = false;
            } else {
                if (!gmVar.B()) {
                    xd8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    xd8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                gmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                gmVar.h(canvas2, null);
                canvas2.restore();
                z3 = zd8Var.y2;
                fn fnVar222 = this.h;
                fnVar = this.n;
                if (z3) {
                }
                if (yd8Var.f) {
                }
                fnVar222.e(false, (zd8Var.k1 || E || yd8Var.b != null) ? 0.0f : 1.0f);
                fnVar.e(false, fnVar222.c == 1.0f ? 1.0f : 0.0f);
                if (fnVar.c > 0.0f) {
                }
                zd8Var.y2 = false;
            }
        }
        if (jd8Var.getAlpha() > 0.0f) {
            if (jd8Var.getAlpha() == 1.0f) {
                canvas2.save();
                xd8Var = xd8Var2;
                z2 = false;
            } else {
                z2 = false;
                xd8Var = xd8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, jd8Var.getMeasuredWidth(), jd8Var.getMeasuredHeight(), (int) (jd8Var.getAlpha() * 255.0f), 31);
            }
            dd8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            xd8Var = xd8Var2;
            r15 = 0;
        }
        if (!zd8Var.z0 && gmVar.E()) {
            zd8Var.z0 = true;
            zd8Var.invalidate();
        }
        hideInterfaceAlpha = zd8Var.getHideInterfaceAlpha();
        Drawable drawable = xd8Var.d;
        Paint paint = xd8Var.c;
        Drawable drawable2 = xd8Var.e;
        drawable.setAlpha(ru7.d4);
        xd8Var.d.draw(canvas2);
        if (zd8Var.c1 || !zd8Var.X1 || jd8Var.getVisibility() == 0) {
            if (jd8Var.getVisibility() == 0) {
                int M = am.M(72.0f);
                int top = jd8Var.getTop() + ((int) (jd8Var.getTextTop() - am.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / am.M(60.0f) > 0.0f && jd8Var.w0 && jd8Var.r0.getBottom() - jd8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (jd8Var.getTop() + ((int) (jd8Var.getMaxTop() - am.M(24.0f))))) / am.M(60.0f) > 0.0f) {
                        zd8Var.G2 = true;
                    }
                    f = 0.0f;
                } else if (zd8Var.H2) {
                    zd8Var.H2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (jd8Var.getTop() + ((int) (jd8Var.getMaxTop() - am.M(24.0f))))) / am.M(60.0f) > 0.0f) {
                        zd8Var.G2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (jd8Var.getProgressToBlackout() == 0.0f) {
                        zd8Var.G2 = r15;
                    }
                }
                float e = this.e.e(r15, zd8Var.G2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(vo2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !yd8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(vo2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || jd8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (jd8Var.t0) {
                        jd8Var.t0 = r15;
                        jd8Var.invalidate();
                    }
                    if (jd8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (jd8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(jd8Var.getX(), jd8Var.getY() - jd8Var.getScrollY());
                    jd8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (jd8Var.t0 != z7) {
                    jd8Var.t0 = z7;
                    jd8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = zd8Var.M0;
                if (f3 != 0.0f || (xaaVar = zd8Var.L0) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = zd8Var.a3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    yaa yaaVar = xaaVar.f;
                    ImageReceiver imageReceiver = xaaVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (xaaVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        xaaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = yaaVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (am.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (am.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (yaaVar.K / 2.0f), (imageReceiver.x() - (am.M(8.0f) * f13)) - xaaVar.c.getHeight());
                        xaaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !zd8Var.g2 ? f4 : 0.0f);
                if (zd8Var.k1) {
                    boolean z8 = (jd8Var.getVisibility() == 0 && (zd8Var.G2 || jd8Var.w0)) ? z : r15;
                    zd8Var.J2 = (jd8Var.getVisibility() != 0 || jd8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    ukb ukbVar2 = ((lkb) zd8Var.q1).d;
                    ukbVar2.L0 = z8;
                    ukbVar2.U();
                    ((lkb) zd8Var.q1).d.m1 = zd8Var.J2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                ey3Var = zd8Var.K0;
                if (ey3Var == null) {
                    ey3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!yd8Var.f) {
                int M2 = am.M(zd8Var.X1 ? 56.0f : 110.0f);
                if ((zd8Var.c1 || !zd8Var.X1) && jd8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, fd8Var.getMeasuredHeight() - M2, getMeasuredWidth(), fd8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = zd8Var.M0;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !zd8Var.g2 ? f4 : 0.0f);
        if (zd8Var.k1) {
        }
        if (f2 <= 0.0f) {
        }
        ey3Var = zd8Var.K0;
        if (ey3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rf6 rf6Var;
        zd8 zd8Var = this.y;
        k40 k40Var = zd8Var.m2;
        if (!zd8Var.k1 || zd8Var.C2 || ((fy) k40Var.e) == null || (rf6Var = (rf6) k40Var.b) == null || !rf6Var.p() || !((fy) k40Var.e).dispatchTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y.J0) {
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
        this.y.K0.i();
        setTag(R.id.bulletin_delegate_tag, new cz(this, (byte) 15));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zd8 zd8Var = this.y;
        zd8Var.K0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        vd8 vd8Var = zd8Var.q1;
        if (vd8Var != null) {
            ukb ukbVar = ((lkb) vd8Var).d;
            ukbVar.Y0 = false;
            ukbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.V.getLayoutParams();
        layoutParams.rightMargin = am.M(42.0f);
        layoutParams.topMargin = am.M(15.0f);
        super.onMeasure(i, i2);
    }
}
