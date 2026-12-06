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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kc8 extends bn5 {
    public final zm d;
    public final zm e;
    public final mf1 f;
    public final zm h;
    public final zm n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ bd8 w;
    public final /* synthetic */ dkb x;
    public final /* synthetic */ dd8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc8(dd8 dd8Var, Context context, bd8 bd8Var, dkb dkbVar) {
        super(context);
        this.y = dd8Var;
        this.w = bd8Var;
        this.x = dkbVar;
        n63 n63Var = n63.f;
        this.d = new zm(150L, this, n63Var);
        this.e = new zm(150L, this, n63Var);
        this.f = new mf1(32, yt7.m1, yt7.O3);
        zm zmVar = new zm(this);
        this.h = zmVar;
        zm zmVar2 = new zm(this);
        this.n = zmVar2;
        zmVar.g = 500L;
        zmVar2.g = 100L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0155, code lost:
    
        if (r4 < 0.0f) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        TL_stories.StoryItem storyItem;
        odb odbVar;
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
        ckb ckbVar;
        ckb ckbVar2;
        dd8 dd8Var = this.y;
        float f13 = dd8Var.i1;
        hc8 hc8Var = dd8Var.J0;
        f40 f40Var = dd8Var.m2;
        cd8 cd8Var = dd8Var.o1;
        am amVar = dd8Var.E0;
        if (amVar.E() || ((cd8Var.e && f40Var.a) || (cd8Var.f && f40Var.a))) {
            dd8 dd8Var2 = cd8Var.k;
            TL_stories.PeerStories peerStories = dd8Var2.U0;
            dkb dkbVar = dd8Var2.j0;
            if (peerStories == null && (peerStories = dd8Var2.s1.x(dd8Var2.b1)) == null && (Y1 = qh7.s1(dd8Var2.c2).Y1(dd8Var2.b1)) != null) {
                peerStories = Y1.stories;
            }
            if (dd8Var2.k1 && (storyItem2 = cd8Var.a) != null && peerStories != null && ((!meb.v(storyItem2) && ((i = cd8Var.a.id) > peerStories.max_read_id || i > dd8Var2.s1.f.get(dd8Var2.b1, 0))) || dd8Var2.c1)) {
                TL_stories.PeerStories peerStories2 = dkbVar.Q0;
                vdb vdbVar = dd8Var2.s1;
                if (peerStories2 == null) {
                    long j = dd8Var2.b1;
                    TL_stories.StoryItem storyItem3 = cd8Var.a;
                    TL_stories.PeerStories x = vdbVar.x(j);
                    if (x == null) {
                        x = vdbVar.y(j);
                    }
                    if (vdbVar.X(x, storyItem3, false)) {
                        dkbVar.c1 = true;
                    }
                } else if (vdbVar.X(peerStories2, cd8Var.a, true)) {
                    dkbVar.c1 = true;
                }
            } else if (dd8Var2.k1 && (storyItem = cd8Var.a) != null && (odbVar = dkbVar.O0) != null && odbVar.r(storyItem.id)) {
                dkbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = dd8Var.getHideInterfaceAlpha();
        if (cd8Var.e) {
            ckb ckbVar3 = (ckb) f40Var.c;
            if (ckbVar3 != null) {
                i2 = Utilities.i(ckbVar3.getPlaybackProgress(dd8Var.r2), 1.0f, 0.0f);
                if (f40Var.a && hc8Var != null) {
                    hc8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (dd8Var.r1 || !dd8Var.k1 || dd8Var.t1 || dd8Var.u1 || dd8Var.v1 || !amVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(dd8Var.w0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = dd8Var.x0;
            if (j2 == 0 || dd8Var.J2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (dd8Var.w0 <= 0 && currentTimeMillis - j2 > 0 && hc8Var != null) {
                    hc8Var.e();
                }
                dd8Var.w0 = (currentTimeMillis - dd8Var.x0) + dd8Var.w0;
            }
            dd8Var.x0 = currentTimeMillis;
            i2 = Utilities.i(dd8Var.w0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (f40Var != null && (ckbVar2 = (ckb) f40Var.c) != null) {
            f2 = ckbVar2.currentSeek;
        }
        f2 = i2;
        if (!dd8Var.y0 && i2 == 1.0f && ((!cd8Var.e || !dd8Var.J2) && !dd8Var.l2)) {
            dd8Var.y0 = true;
            post(new k58(this, (byte) 12));
        }
        dkb dkbVar2 = this.x;
        odb odbVar2 = dkbVar2.O0;
        if (odbVar2 == null || odbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            ktf ktfVar = dd8Var.Q0;
            if (ktfVar == null) {
                ktfVar = new ktf((byte) 3);
                dd8Var.Q0 = ktfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - dd8Var.D3) * f * f13;
            int i7 = dd8Var.l1;
            f3 = 1.0f;
            int g = dkbVar2.O0.g();
            f5 = 2.0f;
            ad8 ad8Var = dd8Var.O0;
            f6 = 8.0f;
            zn znVar = (zn) ktfVar.d;
            int i8 = (g << 12) + i7;
            if (ktfVar.a != i8) {
                ktfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) ktfVar.b).append((CharSequence) "/").append((CharSequence) ktfVar.c).append((CharSequence) String.valueOf(g));
                znVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = ad8Var.getY();
            ig0 ig0Var = ad8Var.b;
            float top = ((znVar.e / 2.0f) + (y + ig0Var.getTop())) - 1.0f;
            ig0Var.setRightPadding((int) znVar.c());
            canvas.translate((ig0Var.getRightDrawableWidth() + (ig0Var.getTextWidth() + (ig0Var.getLeft() + (ad8Var.getLeft() + ul.M(4.0f))))) - Utilities.j(((ig0Var.getRightDrawableWidth() + ig0Var.getTextWidth()) + r0) - ig0Var.getWidth(), r0, 0), top);
            float M = ul.M(8.0f);
            float M2 = ul.M(2.0f);
            ul.P.set(-M, -M2, znVar.c() + M, znVar.e + M2);
            znVar.C = (int) (f14 * 160.0f);
            znVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, ul.M(f6) - (ul.M(f6) * dd8Var.D3));
        boolean z = cd8Var.e && (ckbVar = (ckb) f40Var.c) != null && ckbVar.isBuffering();
        boolean z2 = dd8Var.l2;
        boolean z3 = z2 && cd8Var != null && cd8Var.e && dkbVar2.l0;
        float d = dd8Var.p2.d(!z2 || z3);
        wfb wfbVar = dd8Var.P0;
        int measuredWidth = getMeasuredWidth();
        int i9 = dd8Var.m1;
        int i10 = dd8Var.n1;
        float f15 = (f3 - dd8Var.D3) * f13;
        TextPaint textPaint = wfbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (wfbVar.i != i9) {
                wfbVar.g = 0.0f;
                wfbVar.h = true;
            }
            wfbVar.i = i9;
            bd8 bd8Var = wfbVar.a;
            Paint paint2 = bd8Var.a;
            Paint paint3 = bd8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? ul.M(f3) : ul.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - ul.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, ul.M(f3));
            float d2 = wfbVar.b.d(z3);
            if (d2 > 0.0f) {
                float T1 = ul.T1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(ul.M(3.0f), 0.0f, ul.M(f3), svb.r1(d2, 805306368));
                canvas.translate(((measuredWidth - wfbVar.f) / f5) - wfbVar.e, ul.W1(d2, ul.M(f4), ul.M(16.0f)));
                wfbVar.d.draw(canvas);
                canvas.restore();
                i2 = T1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + ul.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float T12 = ul.T1(min, ul.O(f5), d2);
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
                            RectF rectF = ul.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, ul.T1(ul.O(f5), ul.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                            if (z5) {
                                boolean z6 = wfbVar.h;
                                float f17 = wfbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    wfbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        wfbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    wfbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        wfbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) pvb.C(f15, 51.0f, d, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * d)) + i6);
                            if (d2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = d;
                                rectF.left = Utilities.i(ul.T1(rectF.left, ul.M(5.0f) + (i12 * i4), d2), i4 - ul.M(5.0f), ul.M(5.0f));
                                rectF.right = Utilities.i(ul.T1(rectF.right, ((i12 + 1) * i4) - ul.M(5.0f), d2), i4 - ul.M(5.0f), ul.M(5.0f));
                            } else {
                                f7 = d;
                            }
                            canvas.drawRoundRect(rectF, T12, T12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = ul.P;
                        rectF2.set(M5, 0.0f, f10, ul.T1(ul.O(f5), ul.O(5.0f), (i9 == i11 ? 1 : 0) * d2));
                        if (d2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(ul.T1(rectF2.left, ul.M(5.0f) + (i13 * i4), d2), i4 - ul.M(5.0f), ul.M(5.0f));
                            rectF2.right = Utilities.i(ul.T1(rectF2.right, ((i13 + 1) * i4) - ul.M(5.0f), d2), i4 - ul.M(5.0f), ul.M(5.0f));
                        }
                        rectF2.right = ul.T1(rectF2.left, rectF2.right, f11);
                        if (i11 <= i9) {
                            paint3.setAlpha((int) (f15 * 255.0f * f7));
                            paint = paint3;
                        } else {
                            paint2.setAlpha((int) (85.0f * f15 * f7));
                            paint = paint2;
                        }
                        canvas.drawRoundRect(rectF2, T12, T12, paint);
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
    
        if (((ckb) r2.c).paused != false) goto L95;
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
        bd8 bd8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        cy3 cy3Var;
        jaa jaaVar;
        boolean z2;
        float f5;
        boolean z3;
        zm zmVar;
        boolean E;
        q35 q35Var;
        ckb ckbVar;
        kgb kgbVar;
        Canvas canvas2 = canvas;
        dd8 dd8Var = this.y;
        kc8 kc8Var = dd8Var.C0;
        hc8 hc8Var = dd8Var.J0;
        cd8 cd8Var = dd8Var.o1;
        am amVar = dd8Var.E0;
        f40 f40Var = dd8Var.m2;
        oc8 oc8Var = dd8Var.k0;
        if (!dd8Var.k1) {
            dd8Var.O0.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = dd8Var.C2;
        bd8 bd8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(qo2.f(0.2f, -16777216, -1));
        } else {
            if (((ay) f40Var.e) != null || (hc8Var != null && (((kgbVar = hc8Var.b) != null && (kgbVar.x || kgbVar.s)) || hc8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            xk8 xk8Var = dd8Var.x2;
            if (xk8Var.n) {
                canvas2.save();
                float f6 = xk8Var.O;
                float f7 = xk8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, xk8Var.o + xk8Var.s, xk8Var.p + xk8Var.t);
                float f9 = xk8Var.o;
                float f10 = xk8Var.J;
                float f11 = xk8Var.A;
                canvas2.translate((f10 * f11) + f9, (xk8Var.K * f11) + xk8Var.p);
            }
            if (((ay) f40Var.e) != null) {
                if (f40Var.a || ((ne6) f40Var.b) != null) {
                    if (!amVar.B()) {
                        bd8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        bd8Var2.f.draw(canvas2);
                    }
                    amVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    amVar.h(canvas2, null);
                    if (dd8Var.k1) {
                        dkb dkbVar = this.x;
                        boolean z5 = dkbVar.a;
                        if (z5 && (ckbVar = (ckb) f40Var.c) != null && ckbVar.paused && ckbVar.playerStubBitmap != null && ckbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((ckb) f40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((ckb) f40Var.c).playerStubBitmap.getHeight());
                            ckb ckbVar2 = (ckb) f40Var.c;
                            canvas2.drawBitmap(ckbVar2.playerStubBitmap, 0.0f, 0.0f, ckbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (q35Var = dd8Var.g3) != null && canvas2 == q35Var.s;
                            if (!z5 || (dd8Var.B0 && !dkbVar.H0 && !z6)) {
                                ((ay) f40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = dd8Var.y2;
                    zm zmVar2 = this.h;
                    zmVar = this.n;
                    if (z3) {
                        zmVar2.e(true, f5);
                        zmVar.e(true, f5);
                    }
                    if (cd8Var.f) {
                        ne6 ne6Var = (ne6) f40Var.b;
                        if (ne6Var != null) {
                            if (!f40Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (cd8Var.e) {
                        if (((ay) f40Var.e) != null) {
                            ckb ckbVar3 = (ckb) f40Var.c;
                            if (ckbVar3 != null) {
                                if (f40Var.a) {
                                    if (ckbVar3.progress == 0.0f) {
                                        if (ckbVar3 != null) {
                                            if (ckbVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    E = true;
                                }
                            }
                        }
                        E = false;
                    } else {
                        E = amVar.E();
                    }
                    zmVar2.e(false, (dd8Var.k1 || E || cd8Var.b != null) ? 0.0f : 1.0f);
                    zmVar.e(false, zmVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (zmVar.c > 0.0f) {
                        RectF rectF = ul.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (zmVar.c * 255.0f);
                        mf1 mf1Var = this.f;
                        mf1Var.a.setAlpha(i);
                        mf1Var.c.setAlpha(i);
                        mf1Var.f = getMeasuredWidth() << 1;
                        mf1Var.n = 1.3f;
                        mf1Var.a(ul.M(10.0f), canvas2, rectF, this);
                    }
                    dd8Var.y2 = false;
                } else {
                    invalidate();
                }
            }
            if (cd8Var.d) {
                canvas2.drawColor(qo2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = dd8Var.y2;
                zm zmVar22 = this.h;
                zmVar = this.n;
                if (z3) {
                }
                if (cd8Var.f) {
                }
                zmVar22.e(false, (dd8Var.k1 || E || cd8Var.b != null) ? 0.0f : 1.0f);
                zmVar.e(false, zmVar22.c == 1.0f ? 1.0f : 0.0f);
                if (zmVar.c > 0.0f) {
                }
                dd8Var.y2 = false;
            } else {
                if (!amVar.B()) {
                    bd8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    bd8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                amVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                amVar.h(canvas2, null);
                canvas2.restore();
                z3 = dd8Var.y2;
                zm zmVar222 = this.h;
                zmVar = this.n;
                if (z3) {
                }
                if (cd8Var.f) {
                }
                zmVar222.e(false, (dd8Var.k1 || E || cd8Var.b != null) ? 0.0f : 1.0f);
                zmVar.e(false, zmVar222.c == 1.0f ? 1.0f : 0.0f);
                if (zmVar.c > 0.0f) {
                }
                dd8Var.y2 = false;
            }
        }
        if (oc8Var.getAlpha() > 0.0f) {
            if (oc8Var.getAlpha() == 1.0f) {
                canvas2.save();
                bd8Var = bd8Var2;
                z2 = false;
            } else {
                z2 = false;
                bd8Var = bd8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, oc8Var.getMeasuredWidth(), oc8Var.getMeasuredHeight(), (int) (oc8Var.getAlpha() * 255.0f), 31);
            }
            hc8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            bd8Var = bd8Var2;
            r15 = 0;
        }
        if (!dd8Var.z0 && amVar.E()) {
            dd8Var.z0 = true;
            dd8Var.invalidate();
        }
        hideInterfaceAlpha = dd8Var.getHideInterfaceAlpha();
        Drawable drawable = bd8Var.d;
        Paint paint = bd8Var.c;
        Drawable drawable2 = bd8Var.e;
        drawable.setAlpha(yt7.d4);
        bd8Var.d.draw(canvas2);
        if (dd8Var.c1 || !dd8Var.X1 || oc8Var.getVisibility() == 0) {
            if (oc8Var.getVisibility() == 0) {
                int M = ul.M(72.0f);
                int top = oc8Var.getTop() + ((int) (oc8Var.getTextTop() - ul.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / ul.M(60.0f) > 0.0f && oc8Var.w0 && oc8Var.r0.getBottom() - oc8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (oc8Var.getTop() + ((int) (oc8Var.getMaxTop() - ul.M(24.0f))))) / ul.M(60.0f) > 0.0f) {
                        dd8Var.G2 = true;
                    }
                    f = 0.0f;
                } else if (dd8Var.H2) {
                    dd8Var.H2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (oc8Var.getTop() + ((int) (oc8Var.getMaxTop() - ul.M(24.0f))))) / ul.M(60.0f) > 0.0f) {
                        dd8Var.G2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (oc8Var.getProgressToBlackout() == 0.0f) {
                        dd8Var.G2 = r15;
                    }
                }
                float e = this.e.e(r15, dd8Var.G2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(qo2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !cd8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(qo2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || oc8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (oc8Var.t0) {
                        oc8Var.t0 = r15;
                        oc8Var.invalidate();
                    }
                    if (oc8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (oc8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(oc8Var.getX(), oc8Var.getY() - oc8Var.getScrollY());
                    oc8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (oc8Var.t0 != z7) {
                    oc8Var.t0 = z7;
                    oc8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = dd8Var.M0;
                if (f3 != 0.0f || (jaaVar = dd8Var.L0) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = dd8Var.a3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    kaa kaaVar = jaaVar.f;
                    ImageReceiver imageReceiver = jaaVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (jaaVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        jaaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = kaaVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (ul.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (ul.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (kaaVar.K / 2.0f), (imageReceiver.x() - (ul.M(8.0f) * f13)) - jaaVar.c.getHeight());
                        jaaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !dd8Var.g2 ? f4 : 0.0f);
                if (dd8Var.k1) {
                    boolean z8 = (oc8Var.getVisibility() == 0 && (dd8Var.G2 || oc8Var.w0)) ? z : r15;
                    dd8Var.J2 = (oc8Var.getVisibility() != 0 || oc8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    dkb dkbVar2 = ((ujb) dd8Var.q1).d;
                    dkbVar2.L0 = z8;
                    dkbVar2.U();
                    ((ujb) dd8Var.q1).d.m1 = dd8Var.J2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                cy3Var = dd8Var.K0;
                if (cy3Var == null) {
                    cy3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!cd8Var.f) {
                int M2 = ul.M(dd8Var.X1 ? 56.0f : 110.0f);
                if ((dd8Var.c1 || !dd8Var.X1) && oc8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, kc8Var.getMeasuredHeight() - M2, getMeasuredWidth(), kc8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = dd8Var.M0;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !dd8Var.g2 ? f4 : 0.0f);
        if (dd8Var.k1) {
        }
        if (f2 <= 0.0f) {
        }
        cy3Var = dd8Var.K0;
        if (cy3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ne6 ne6Var;
        dd8 dd8Var = this.y;
        f40 f40Var = dd8Var.m2;
        if (!dd8Var.k1 || dd8Var.C2 || ((ay) f40Var.e) == null || (ne6Var = (ne6) f40Var.b) == null || !ne6Var.p() || !((ay) f40Var.e).dispatchTouchEvent(motionEvent)) {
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
        z31 z31Var = z31.x;
        if (z31Var == null || view != z31Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new yy(this, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dd8 dd8Var = this.y;
        dd8Var.K0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        zc8 zc8Var = dd8Var.q1;
        if (zc8Var != null) {
            dkb dkbVar = ((ujb) zc8Var).d;
            dkbVar.Y0 = false;
            dkbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.V.getLayoutParams();
        layoutParams.rightMargin = ul.M(42.0f);
        layoutParams.topMargin = ul.M(15.0f);
        super.onMeasure(i, i2);
    }
}
