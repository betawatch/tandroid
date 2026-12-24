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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class cg8 extends pp5 {
    public final gn d;
    public final gn e;
    public final qf1 f;
    public final gn h;
    public final gn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ tg8 w;
    public final /* synthetic */ qob x;
    public final /* synthetic */ vg8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg8(vg8 vg8Var, Context context, tg8 tg8Var, qob qobVar) {
        super(context);
        this.y = vg8Var;
        this.w = tg8Var;
        this.x = qobVar;
        a73 a73Var = a73.f;
        this.d = new gn(150L, this, a73Var);
        this.e = new gn(150L, this, a73Var);
        this.f = new qf1(32, xw7.m1, xw7.P3);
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
        rhb rhbVar;
        TL_stories.StoryItem storyItem2;
        int i;
        TLRPC.UserFull a2;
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
        pob pobVar;
        pob pobVar2;
        vg8 vg8Var = this.y;
        float f13 = vg8Var.j1;
        ag8 ag8Var = vg8Var.K0;
        k40 k40Var = vg8Var.n2;
        ug8 ug8Var = vg8Var.p1;
        hm hmVar = vg8Var.F0;
        if (hmVar.D() || ((ug8Var.e && k40Var.a) || (ug8Var.f && k40Var.a))) {
            vg8 vg8Var2 = ug8Var.k;
            TL_stories.PeerStories peerStories = vg8Var2.V0;
            qob qobVar = vg8Var2.k0;
            if (peerStories == null && (peerStories = vg8Var2.t1.x(vg8Var2.c1)) == null && (a2 = pk7.u1(vg8Var2.d2).a2(vg8Var2.c1)) != null) {
                peerStories = a2.stories;
            }
            if (vg8Var2.l1 && (storyItem2 = ug8Var.a) != null && peerStories != null && ((!oib.v(storyItem2) && ((i = ug8Var.a.id) > peerStories.max_read_id || i > vg8Var2.t1.f.get(vg8Var2.c1, 0))) || vg8Var2.d1)) {
                TL_stories.PeerStories peerStories2 = qobVar.Q0;
                yhb yhbVar = vg8Var2.t1;
                if (peerStories2 == null) {
                    long j = vg8Var2.c1;
                    TL_stories.StoryItem storyItem3 = ug8Var.a;
                    TL_stories.PeerStories x = yhbVar.x(j);
                    if (x == null) {
                        x = yhbVar.y(j);
                    }
                    if (yhbVar.X(x, storyItem3, false)) {
                        qobVar.c1 = true;
                    }
                } else if (yhbVar.X(peerStories2, ug8Var.a, true)) {
                    qobVar.c1 = true;
                }
            } else if (vg8Var2.l1 && (storyItem = ug8Var.a) != null && (rhbVar = qobVar.O0) != null && rhbVar.r(storyItem.id)) {
                qobVar.c1 = true;
            }
        }
        hideInterfaceAlpha = vg8Var.getHideInterfaceAlpha();
        if (ug8Var.e) {
            pob pobVar3 = (pob) k40Var.c;
            if (pobVar3 != null) {
                i2 = Utilities.i(pobVar3.getPlaybackProgress(vg8Var.s2), 1.0f, 0.0f);
                if (k40Var.a && ag8Var != null) {
                    ag8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (vg8Var.s1 || !vg8Var.l1 || vg8Var.u1 || vg8Var.v1 || vg8Var.w1 || !hmVar.D()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(vg8Var.x0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = vg8Var.y0;
            if (j2 == 0 || vg8Var.K2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (vg8Var.x0 <= 0 && currentTimeMillis - j2 > 0 && ag8Var != null) {
                    ag8Var.e();
                }
                vg8Var.x0 = (currentTimeMillis - vg8Var.y0) + vg8Var.x0;
            }
            vg8Var.y0 = currentTimeMillis;
            i2 = Utilities.i(vg8Var.x0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (k40Var != null && (pobVar2 = (pob) k40Var.c) != null) {
            f2 = pobVar2.currentSeek;
        }
        f2 = i2;
        if (!vg8Var.z0 && i2 == 1.0f && ((!ug8Var.e || !vg8Var.K2) && !vg8Var.m2)) {
            vg8Var.z0 = true;
            post(new a58(this, (byte) 16));
        }
        qob qobVar2 = this.x;
        rhb rhbVar2 = qobVar2.O0;
        if (rhbVar2 == null || rhbVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            kzf kzfVar = vg8Var.R0;
            if (kzfVar == null) {
                kzfVar = new kzf((byte) 3);
                vg8Var.R0 = kzfVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - vg8Var.E3) * f * f13;
            int i7 = vg8Var.m1;
            f3 = 1.0f;
            int g = qobVar2.O0.g();
            f5 = 2.0f;
            sg8 sg8Var = vg8Var.P0;
            f6 = 8.0f;
            io ioVar = (io) kzfVar.d;
            int i8 = (g << 12) + i7;
            if (kzfVar.a != i8) {
                kzfVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) kzfVar.b).append((CharSequence) "/").append((CharSequence) kzfVar.c).append((CharSequence) String.valueOf(g));
                ioVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = sg8Var.getY();
            og0 og0Var = sg8Var.b;
            float top = ((ioVar.e / 2.0f) + (y + og0Var.getTop())) - 1.0f;
            og0Var.setRightPadding((int) ioVar.c());
            canvas.translate((og0Var.getRightDrawableWidth() + (og0Var.getTextWidth() + (og0Var.getLeft() + (sg8Var.getLeft() + bm.M(4.0f))))) - Utilities.j(((og0Var.getRightDrawableWidth() + og0Var.getTextWidth()) + r0) - og0Var.getWidth(), r0, 0), top);
            float M = bm.M(8.0f);
            float M2 = bm.M(2.0f);
            bm.P.set(-M, -M2, ioVar.c() + M, ioVar.e + M2);
            ioVar.C = (int) (f14 * 160.0f);
            ioVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, bm.M(f6) - (bm.M(f6) * vg8Var.E3));
        boolean z = ug8Var.e && (pobVar = (pob) k40Var.c) != null && pobVar.isBuffering();
        boolean z2 = vg8Var.m2;
        boolean z3 = z2 && ug8Var != null && ug8Var.e && qobVar2.l0;
        float e = vg8Var.q2.e(!z2 || z3);
        jkb jkbVar = vg8Var.Q0;
        int measuredWidth = getMeasuredWidth();
        int i9 = vg8Var.n1;
        int i10 = vg8Var.o1;
        float f15 = (f3 - vg8Var.E3) * f13;
        TextPaint textPaint = jkbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (jkbVar.i != i9) {
                jkbVar.g = 0.0f;
                jkbVar.h = true;
            }
            jkbVar.i = i9;
            tg8 tg8Var = jkbVar.a;
            Paint paint2 = tg8Var.a;
            Paint paint3 = tg8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? bm.M(f3) : bm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - bm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, bm.M(f3));
            float e2 = jkbVar.b.e(z3);
            if (e2 > 0.0f) {
                float V1 = bm.V1(i2, f2, e2);
                canvas.save();
                textPaint.setAlpha((int) (e2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(f3), p0c.p1(e2, 805306368));
                canvas.translate(((measuredWidth - jkbVar.f) / f5) - jkbVar.e, bm.Y1(e2, bm.M(f4), bm.M(16.0f)));
                jkbVar.d.draw(canvas);
                canvas.restore();
                i2 = V1;
            } else {
                i3 = M3;
            }
            int i11 = 0;
            while (i11 < i10) {
                float M5 = (i11 * M4) + bm.M(5.0f) + (-0.0f) + (i3 * i11);
                if (M5 <= measuredWidth) {
                    float f16 = M5 + M4;
                    if (f16 >= 0.0f && f15 > 0.0f) {
                        float V12 = bm.V1(min, bm.O(f5), e2);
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
                            RectF rectF = bm.P;
                            f9 = i2;
                            i4 = measuredWidth;
                            i5 = i10;
                            rectF.set(M5, 0.0f, f16, bm.V1(bm.O(f5), bm.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                            if (z5) {
                                boolean z6 = jkbVar.h;
                                float f17 = jkbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    jkbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        jkbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    jkbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        jkbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) m0c.C(f15, 51.0f, e, f12);
                            } else {
                                f10 = f16;
                                i6 = 0;
                            }
                            paint2.setAlpha(((int) (f15 * 85.0f * e)) + i6);
                            if (e2 > 0.0f) {
                                int i12 = i11 - i9;
                                f7 = e;
                                rectF.left = Utilities.i(bm.V1(rectF.left, bm.M(5.0f) + (i12 * i4), e2), i4 - bm.M(5.0f), bm.M(5.0f));
                                rectF.right = Utilities.i(bm.V1(rectF.right, ((i12 + 1) * i4) - bm.M(5.0f), e2), i4 - bm.M(5.0f), bm.M(5.0f));
                            } else {
                                f7 = e;
                            }
                            canvas.drawRoundRect(rectF, V12, V12, paint2);
                            f11 = f9;
                        }
                        RectF rectF2 = bm.P;
                        rectF2.set(M5, 0.0f, f10, bm.V1(bm.O(f5), bm.O(5.0f), (i9 == i11 ? 1 : 0) * e2));
                        if (e2 > 0.0f) {
                            int i13 = i11 - i9;
                            rectF2.left = Utilities.i(bm.V1(rectF2.left, bm.M(5.0f) + (i13 * i4), e2), i4 - bm.M(5.0f), bm.M(5.0f));
                            rectF2.right = Utilities.i(bm.V1(rectF2.right, ((i13 + 1) * i4) - bm.M(5.0f), e2), i4 - bm.M(5.0f), bm.M(5.0f));
                        }
                        rectF2.right = bm.V1(rectF2.left, rectF2.right, f11);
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
    
        if (((pob) r2.c).paused != false) goto L95;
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
        tg8 tg8Var;
        float hideInterfaceAlpha;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        wy3 wy3Var;
        cea ceaVar;
        boolean z2;
        float f6;
        boolean z3;
        gn gnVar;
        boolean D;
        y55 y55Var;
        pob pobVar;
        wkb wkbVar;
        Canvas canvas2 = canvas;
        vg8 vg8Var = this.y;
        cg8 cg8Var = vg8Var.D0;
        ag8 ag8Var = vg8Var.K0;
        ug8 ug8Var = vg8Var.p1;
        hm hmVar = vg8Var.F0;
        k40 k40Var = vg8Var.n2;
        gg8 gg8Var = vg8Var.l0;
        if (!vg8Var.l1) {
            vg8Var.P0.a.getImageReceiver().t0(true, true);
        }
        boolean z4 = vg8Var.D2;
        tg8 tg8Var2 = this.w;
        if (z4) {
            f = 1.0f;
            canvas2.drawColor(fp2.f(0.2f, -16777216, -1));
        } else {
            f = 1.0f;
            if (((gy) k40Var.e) != null || (ag8Var != null && (((wkbVar = ag8Var.b) != null && (wkbVar.x || wkbVar.s)) || ag8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            qo8 qo8Var = vg8Var.y2;
            if (qo8Var.n) {
                canvas2.save();
                float f7 = qo8Var.O;
                float f8 = qo8Var.A;
                float f9 = ((f7 * f8) + 1.0f) - f8;
                canvas2.scale(f9, f9, qo8Var.o + qo8Var.s, qo8Var.p + qo8Var.t);
                float f10 = qo8Var.o;
                float f11 = qo8Var.J;
                float f12 = qo8Var.A;
                canvas2.translate((f11 * f12) + f10, (qo8Var.K * f12) + qo8Var.p);
            }
            if (((gy) k40Var.e) != null) {
                if (k40Var.a || ((eh6) k40Var.b) != null) {
                    if (!hmVar.A()) {
                        tg8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        tg8Var2.f.draw(canvas2);
                    }
                    hmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    hmVar.g(canvas2);
                    if (vg8Var.l1) {
                        qob qobVar = this.x;
                        boolean z5 = qobVar.a;
                        if (z5 && (pobVar = (pob) k40Var.c) != null && pobVar.paused && pobVar.playerStubBitmap != null && pobVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((pob) k40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((pob) k40Var.c).playerStubBitmap.getHeight());
                            pob pobVar2 = (pob) k40Var.c;
                            canvas2.drawBitmap(pobVar2.playerStubBitmap, 0.0f, 0.0f, pobVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (y55Var = vg8Var.h3) != null && canvas2 == y55Var.s;
                            if (!z5 || (vg8Var.C0 && !qobVar.H0 && !z6)) {
                                ((gy) k40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f6 = 0.0f;
                    canvas2.restore();
                    z3 = vg8Var.z2;
                    gn gnVar2 = this.h;
                    gnVar = this.n;
                    if (z3) {
                        gnVar2.f(true, f6);
                        gnVar.f(true, f6);
                    }
                    if (ug8Var.f) {
                        eh6 eh6Var = (eh6) k40Var.b;
                        if (eh6Var != null) {
                            if (!k40Var.a) {
                            }
                            D = true;
                        }
                        D = false;
                    } else if (ug8Var.e) {
                        if (((gy) k40Var.e) != null) {
                            pob pobVar3 = (pob) k40Var.c;
                            if (pobVar3 != null) {
                                if (k40Var.a) {
                                    if (pobVar3.progress == 0.0f) {
                                        if (pobVar3 != null) {
                                            if (pobVar3.isBuffering()) {
                                            }
                                        }
                                    }
                                    D = true;
                                }
                            }
                        }
                        D = false;
                    } else {
                        D = hmVar.D();
                    }
                    gnVar2.f(false, (vg8Var.l1 || D || ug8Var.b != null) ? 0.0f : 1.0f);
                    gnVar.f(false, gnVar2.c == 1.0f ? 1.0f : 0.0f);
                    if (gnVar.c > 0.0f) {
                        RectF rectF = bm.P;
                        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        int i = (int) (gnVar.c * 255.0f);
                        qf1 qf1Var = this.f;
                        qf1Var.a.setAlpha(i);
                        qf1Var.c.setAlpha(i);
                        qf1Var.f = getMeasuredWidth() << 1;
                        qf1Var.n = 1.3f;
                        qf1Var.a(bm.M(10.0f), canvas2, rectF, this);
                    }
                    vg8Var.z2 = false;
                } else {
                    invalidate();
                }
            }
            if (ug8Var.d) {
                canvas2.drawColor(fp2.f(0.2f, -16777216, -1));
                f6 = 0.0f;
                canvas2.restore();
                z3 = vg8Var.z2;
                gn gnVar22 = this.h;
                gnVar = this.n;
                if (z3) {
                }
                if (ug8Var.f) {
                }
                gnVar22.f(false, (vg8Var.l1 || D || ug8Var.b != null) ? 0.0f : 1.0f);
                gnVar.f(false, gnVar22.c == 1.0f ? 1.0f : 0.0f);
                if (gnVar.c > 0.0f) {
                }
                vg8Var.z2 = false;
            } else {
                if (!hmVar.A()) {
                    tg8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    tg8Var2.f.draw(canvas2);
                }
                f6 = 0.0f;
                hmVar.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                hmVar.g(canvas2);
                canvas2.restore();
                z3 = vg8Var.z2;
                gn gnVar222 = this.h;
                gnVar = this.n;
                if (z3) {
                }
                if (ug8Var.f) {
                }
                gnVar222.f(false, (vg8Var.l1 || D || ug8Var.b != null) ? 0.0f : 1.0f);
                gnVar.f(false, gnVar222.c == 1.0f ? 1.0f : 0.0f);
                if (gnVar.c > 0.0f) {
                }
                vg8Var.z2 = false;
            }
        }
        if (gg8Var.getAlpha() > 0.0f) {
            if (gg8Var.getAlpha() == f) {
                canvas2.save();
                z2 = false;
                tg8Var = tg8Var2;
            } else {
                tg8Var = tg8Var2;
                z2 = false;
                canvas2.saveLayerAlpha(0.0f, 0.0f, gg8Var.getMeasuredWidth(), gg8Var.getMeasuredHeight(), (int) (gg8Var.getAlpha() * 255.0f), 31);
            }
            ag8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            r15 = 0;
            tg8Var = tg8Var2;
        }
        if (!vg8Var.A0 && hmVar.D()) {
            vg8Var.A0 = true;
            vg8Var.invalidate();
        }
        hideInterfaceAlpha = vg8Var.getHideInterfaceAlpha();
        Drawable drawable = tg8Var.d;
        Paint paint = tg8Var.c;
        Drawable drawable2 = tg8Var.e;
        drawable.setAlpha(xw7.d4);
        tg8Var.d.draw(canvas2);
        if (vg8Var.d1 || !vg8Var.Y1 || gg8Var.getVisibility() == 0) {
            if (gg8Var.getVisibility() == 0) {
                int M = bm.M(72.0f);
                int top = gg8Var.getTop() + ((int) (gg8Var.getTextTop() - bm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / bm.M(60.0f) > 0.0f && gg8Var.w0 && gg8Var.r0.getBottom() - gg8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (gg8Var.getTop() + ((int) (gg8Var.getMaxTop() - bm.M(24.0f))))) / bm.M(60.0f) > 0.0f) {
                        vg8Var.H2 = true;
                    }
                    f2 = 0.0f;
                } else if (vg8Var.I2) {
                    vg8Var.I2 = r15;
                    f2 = 0.0f;
                    if ((measuredHeight - (gg8Var.getTop() + ((int) (gg8Var.getMaxTop() - bm.M(24.0f))))) / bm.M(60.0f) > 0.0f) {
                        vg8Var.H2 = true;
                    }
                } else {
                    f2 = 0.0f;
                    if (gg8Var.getProgressToBlackout() == 0.0f) {
                        vg8Var.H2 = r15;
                    }
                }
                float f13 = this.e.f(r15, vg8Var.H2 ? f : f2);
                if (f13 > f2) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(fp2.p(-16777216, (int) (153.0f * f13 * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (f13 < f && !ug8Var.f) {
                    canvas2.save();
                    float f14 = f - f13;
                    paint.setColor(fp2.p(-16777216, (int) (129.03f * f14 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f14 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (f13 <= f2 || gg8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (gg8Var.t0) {
                        gg8Var.t0 = r15;
                        gg8Var.invalidate();
                    }
                    if (gg8Var.getAlpha() != f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (gg8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(gg8Var.getX(), gg8Var.getY() - gg8Var.getScrollY());
                    gg8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = f13 > f2 ? true : r15;
                if (gg8Var.t0 != z7) {
                    gg8Var.t0 = z7;
                    gg8Var.invalidate();
                }
                if (f13 > f2) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f3 = f13;
                f4 = vg8Var.N0;
                if (f4 != 0.0f || (ceaVar = vg8Var.M0) == null) {
                    f5 = f;
                    z = true;
                } else {
                    float f15 = vg8Var.b3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    dea deaVar = ceaVar.f;
                    ImageReceiver imageReceiver = ceaVar.a;
                    imageReceiver.g0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas2);
                    f5 = f;
                    imageReceiver.setAlpha(f5);
                    if (ceaVar.c != null) {
                        int i3 = (int) (f4 * 255.0f);
                        ceaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = deaVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.w() - (bm.M(24.0f) * f15)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.w() - (bm.M(8.0f) * f15));
                        canvas2.translate(imageReceiver.q() - (deaVar.K / 2.0f), (imageReceiver.w() - (bm.M(8.0f) * f15)) - ceaVar.c.getHeight());
                        ceaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!vg8Var.h2) {
                    f5 = 0.0f;
                }
                this.d.f(r15, f5);
                if (vg8Var.l1) {
                    boolean z8 = (gg8Var.getVisibility() == 0 && (vg8Var.H2 || gg8Var.w0)) ? z : r15;
                    vg8Var.K2 = (gg8Var.getVisibility() != 0 || gg8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    qob qobVar2 = ((hob) vg8Var.r1).d;
                    qobVar2.L0 = z8;
                    qobVar2.U();
                    ((hob) vg8Var.r1).d.m1 = vg8Var.K2;
                }
                if (f3 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                wy3Var = vg8Var.L0;
                if (wy3Var == null) {
                    wy3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!ug8Var.f) {
                int M2 = bm.M(vg8Var.Y1 ? 56.0f : 110.0f);
                if ((vg8Var.d1 || !vg8Var.Y1) && gg8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, cg8Var.getMeasuredHeight() - M2, getMeasuredWidth(), cg8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f3 = 0.0f;
        f4 = vg8Var.N0;
        if (f4 != 0.0f) {
        }
        f5 = f;
        z = true;
        if (!vg8Var.h2) {
        }
        this.d.f(r15, f5);
        if (vg8Var.l1) {
        }
        if (f3 <= 0.0f) {
        }
        wy3Var = vg8Var.L0;
        if (wy3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eh6 eh6Var;
        vg8 vg8Var = this.y;
        k40 k40Var = vg8Var.n2;
        if (!vg8Var.l1 || vg8Var.D2 || ((gy) k40Var.e) == null || (eh6Var = (eh6) k40Var.b) == null || !eh6Var.p() || !((gy) k40Var.e).dispatchTouchEvent(motionEvent)) {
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
        b41 b41Var = b41.x;
        if (b41Var == null || view != b41Var.e) {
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
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vg8 vg8Var = this.y;
        vg8Var.L0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        rg8 rg8Var = vg8Var.r1;
        if (rg8Var != null) {
            qob qobVar = ((hob) rg8Var).d;
            qobVar.Y0 = false;
            qobVar.U();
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
