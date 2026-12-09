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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class od8 extends fo5 {
    public final gn d;
    public final gn e;
    public final qf1 f;
    public final gn h;
    public final gn n;
    public boolean r;
    public boolean s;
    public final /* synthetic */ ge8 w;
    public final /* synthetic */ zkb x;
    public final /* synthetic */ ie8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od8(ie8 ie8Var, Context context, ge8 ge8Var, zkb zkbVar) {
        super(context);
        this.y = ie8Var;
        this.w = ge8Var;
        this.x = zkbVar;
        t63 t63Var = t63.f;
        this.d = new gn(150L, this, t63Var);
        this.e = new gn(150L, this, t63Var);
        this.f = new qf1(32, dv7.m1, dv7.O3);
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
        keb kebVar;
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
        ykb ykbVar;
        ykb ykbVar2;
        ie8 ie8Var = this.y;
        float f13 = ie8Var.i1;
        md8 md8Var = ie8Var.J0;
        k40 k40Var = ie8Var.m2;
        he8 he8Var = ie8Var.o1;
        hm hmVar = ie8Var.E0;
        if (hmVar.E() || ((he8Var.e && k40Var.a) || (he8Var.f && k40Var.a))) {
            ie8 ie8Var2 = he8Var.k;
            TL_stories.PeerStories peerStories = ie8Var2.U0;
            zkb zkbVar = ie8Var2.j0;
            if (peerStories == null && (peerStories = ie8Var2.s1.x(ie8Var2.b1)) == null && (Y1 = xi7.s1(ie8Var2.c2).Y1(ie8Var2.b1)) != null) {
                peerStories = Y1.stories;
            }
            if (ie8Var2.k1 && (storyItem2 = he8Var.a) != null && peerStories != null && ((!hfb.v(storyItem2) && ((i = he8Var.a.id) > peerStories.max_read_id || i > ie8Var2.s1.f.get(ie8Var2.b1, 0))) || ie8Var2.c1)) {
                TL_stories.PeerStories peerStories2 = zkbVar.Q0;
                reb rebVar = ie8Var2.s1;
                if (peerStories2 == null) {
                    long j = ie8Var2.b1;
                    TL_stories.StoryItem storyItem3 = he8Var.a;
                    TL_stories.PeerStories x = rebVar.x(j);
                    if (x == null) {
                        x = rebVar.y(j);
                    }
                    if (rebVar.X(x, storyItem3, false)) {
                        zkbVar.c1 = true;
                    }
                } else if (rebVar.X(peerStories2, he8Var.a, true)) {
                    zkbVar.c1 = true;
                }
            } else if (ie8Var2.k1 && (storyItem = he8Var.a) != null && (kebVar = zkbVar.O0) != null && kebVar.r(storyItem.id)) {
                zkbVar.c1 = true;
            }
        }
        hideInterfaceAlpha = ie8Var.getHideInterfaceAlpha();
        if (he8Var.e) {
            ykb ykbVar3 = (ykb) k40Var.c;
            if (ykbVar3 != null) {
                i2 = Utilities.i(ykbVar3.getPlaybackProgress(ie8Var.r2), 1.0f, 0.0f);
                if (k40Var.a && md8Var != null) {
                    md8Var.e();
                }
            } else {
                i2 = 0.0f;
            }
            invalidate();
            f = hideInterfaceAlpha;
        } else if (ie8Var.r1 || !ie8Var.k1 || ie8Var.t1 || ie8Var.u1 || ie8Var.v1 || !hmVar.E()) {
            f = hideInterfaceAlpha;
            i2 = Utilities.i(ie8Var.w0 / 10000.0f, 1.0f, 0.0f);
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = ie8Var.x0;
            if (j2 == 0 || ie8Var.J2) {
                f = hideInterfaceAlpha;
            } else {
                f = hideInterfaceAlpha;
                if (ie8Var.w0 <= 0 && currentTimeMillis - j2 > 0 && md8Var != null) {
                    md8Var.e();
                }
                ie8Var.w0 = (currentTimeMillis - ie8Var.x0) + ie8Var.w0;
            }
            ie8Var.x0 = currentTimeMillis;
            i2 = Utilities.i(ie8Var.w0 / 10000.0f, 1.0f, 0.0f);
            invalidate();
        }
        if (k40Var != null && (ykbVar2 = (ykb) k40Var.c) != null) {
            f2 = ykbVar2.currentSeek;
        }
        f2 = i2;
        if (!ie8Var.y0 && i2 == 1.0f && ((!he8Var.e || !ie8Var.J2) && !ie8Var.l2)) {
            ie8Var.y0 = true;
            post(new o28(this, (byte) 16));
        }
        zkb zkbVar2 = this.x;
        keb kebVar2 = zkbVar2.O0;
        if (kebVar2 == null || kebVar2.e == 3) {
            f3 = 1.0f;
            f4 = 4.0f;
            f5 = 2.0f;
            f6 = 8.0f;
        } else {
            duf dufVar = ie8Var.Q0;
            if (dufVar == null) {
                dufVar = new duf((byte) 3);
                ie8Var.Q0 = dufVar;
            }
            f4 = 4.0f;
            float f14 = (1.0f - ie8Var.D3) * f * f13;
            int i7 = ie8Var.l1;
            f3 = 1.0f;
            int g = zkbVar2.O0.g();
            f5 = 2.0f;
            fe8 fe8Var = ie8Var.O0;
            f6 = 8.0f;
            ho hoVar = (ho) dufVar.d;
            int i8 = (g << 12) + i7;
            if (dufVar.a != i8) {
                dufVar.a = i8;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) String.valueOf(i7 + 1)).append((CharSequence) dufVar.b).append((CharSequence) "/").append((CharSequence) dufVar.c).append((CharSequence) String.valueOf(g));
                hoVar.t(spannableStringBuilder, false, true);
            }
            canvas.save();
            float y = fe8Var.getY();
            ng0 ng0Var = fe8Var.b;
            float top = ((hoVar.e / 2.0f) + (y + ng0Var.getTop())) - 1.0f;
            ng0Var.setRightPadding((int) hoVar.c());
            canvas.translate((ng0Var.getRightDrawableWidth() + (ng0Var.getTextWidth() + (ng0Var.getLeft() + (fe8Var.getLeft() + bm.M(4.0f))))) - Utilities.j(((ng0Var.getRightDrawableWidth() + ng0Var.getTextWidth()) + r0) - ng0Var.getWidth(), r0, 0), top);
            float M = bm.M(8.0f);
            float M2 = bm.M(2.0f);
            bm.P.set(-M, -M2, hoVar.c() + M, hoVar.e + M2);
            hoVar.C = (int) (f14 * 160.0f);
            hoVar.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, bm.M(f6) - (bm.M(f6) * ie8Var.D3));
        boolean z = he8Var.e && (ykbVar = (ykb) k40Var.c) != null && ykbVar.isBuffering();
        boolean z2 = ie8Var.l2;
        boolean z3 = z2 && he8Var != null && he8Var.e && zkbVar2.l0;
        float d = ie8Var.p2.d(!z2 || z3);
        rgb rgbVar = ie8Var.P0;
        int measuredWidth = getMeasuredWidth();
        int i9 = ie8Var.m1;
        int i10 = ie8Var.n1;
        float f15 = (f3 - ie8Var.D3) * f13;
        TextPaint textPaint = rgbVar.c;
        if (i10 > 0) {
            boolean z4 = z && !z3;
            if (rgbVar.i != i9) {
                rgbVar.g = 0.0f;
                rgbVar.h = true;
            }
            rgbVar.i = i9;
            ge8 ge8Var = rgbVar.a;
            Paint paint2 = ge8Var.a;
            Paint paint3 = ge8Var.b;
            int M3 = i10 > 100 ? 1 : i10 >= 50 ? bm.M(f3) : bm.M(f5);
            boolean z5 = z4;
            float M4 = ((measuredWidth - bm.M(10.0f)) - ((i10 - 1) * M3)) / i10;
            float min = Math.min(M4 / f5, bm.M(f3));
            float d2 = rgbVar.b.d(z3);
            if (d2 > 0.0f) {
                float U1 = bm.U1(i2, f2, d2);
                canvas.save();
                textPaint.setAlpha((int) (d2 * 255.0f));
                i3 = M3;
                textPaint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(f3), nwb.r1(d2, 805306368));
                canvas.translate(((measuredWidth - rgbVar.f) / f5) - rgbVar.e, bm.X1(d2, bm.M(f4), bm.M(16.0f)));
                rgbVar.d.draw(canvas);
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
                                boolean z6 = rgbVar.h;
                                float f17 = rgbVar.g;
                                if (z6) {
                                    f12 = f17 + 0.026666667f;
                                    rgbVar.g = f12;
                                    if (f12 > 0.5f) {
                                        rgbVar.h = false;
                                    }
                                } else {
                                    f12 = f17 - 0.026666667f;
                                    rgbVar.g = f12;
                                    if (f12 < -0.5f) {
                                        rgbVar.h = true;
                                    }
                                }
                                f10 = f16;
                                i6 = (int) kwb.C(f15, 51.0f, d, f12);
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
    
        if (((ykb) r2.c).paused != false) goto L95;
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
        ge8 ge8Var;
        ?? r15;
        float hideInterfaceAlpha;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        hy3 hy3Var;
        eba ebaVar;
        boolean z2;
        float f5;
        boolean z3;
        gn gnVar;
        boolean E;
        v45 v45Var;
        ykb ykbVar;
        fhb fhbVar;
        Canvas canvas2 = canvas;
        ie8 ie8Var = this.y;
        od8 od8Var = ie8Var.C0;
        md8 md8Var = ie8Var.J0;
        he8 he8Var = ie8Var.o1;
        hm hmVar = ie8Var.E0;
        k40 k40Var = ie8Var.m2;
        sd8 sd8Var = ie8Var.k0;
        if (!ie8Var.k1) {
            ie8Var.O0.a.getImageReceiver().v0(true, true);
        }
        boolean z4 = ie8Var.C2;
        ge8 ge8Var2 = this.w;
        if (z4) {
            canvas2.drawColor(vo2.f(0.2f, -16777216, -1));
        } else {
            if (((gy) k40Var.e) != null || (md8Var != null && (((fhbVar = md8Var.b) != null && (fhbVar.x || fhbVar.s)) || md8Var.E.i))) {
                invalidate();
            }
            canvas2.save();
            em8 em8Var = ie8Var.x2;
            if (em8Var.n) {
                canvas2.save();
                float f6 = em8Var.O;
                float f7 = em8Var.A;
                float f8 = ((f6 * f7) + 1.0f) - f7;
                canvas2.scale(f8, f8, em8Var.o + em8Var.s, em8Var.p + em8Var.t);
                float f9 = em8Var.o;
                float f10 = em8Var.J;
                float f11 = em8Var.A;
                canvas2.translate((f10 * f11) + f9, (em8Var.K * f11) + em8Var.p);
            }
            if (((gy) k40Var.e) != null) {
                if (k40Var.a || ((sf6) k40Var.b) != null) {
                    if (!hmVar.B()) {
                        ge8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                        ge8Var2.f.draw(canvas2);
                    }
                    hmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                    hmVar.h(canvas2, null);
                    if (ie8Var.k1) {
                        zkb zkbVar = this.x;
                        boolean z5 = zkbVar.a;
                        if (z5 && (ykbVar = (ykb) k40Var.c) != null && ykbVar.paused && ykbVar.playerStubBitmap != null && ykbVar.stubAvailable) {
                            canvas2.save();
                            canvas2.scale(getMeasuredWidth() / ((ykb) k40Var.c).playerStubBitmap.getWidth(), getMeasuredHeight() / ((ykb) k40Var.c).playerStubBitmap.getHeight());
                            ykb ykbVar2 = (ykb) k40Var.c;
                            canvas2.drawBitmap(ykbVar2.playerStubBitmap, 0.0f, 0.0f, ykbVar2.playerStubPaint);
                            canvas2.restore();
                        } else {
                            boolean z6 = Build.VERSION.SDK_INT >= 29 && (v45Var = ie8Var.g3) != null && canvas2 == v45Var.s;
                            if (!z5 || (ie8Var.B0 && !zkbVar.H0 && !z6)) {
                                ((gy) k40Var.e).draw(canvas2);
                            }
                        }
                    }
                    f5 = 0.0f;
                    canvas2.restore();
                    z3 = ie8Var.y2;
                    gn gnVar2 = this.h;
                    gnVar = this.n;
                    if (z3) {
                        gnVar2.e(true, f5);
                        gnVar.e(true, f5);
                    }
                    if (he8Var.f) {
                        sf6 sf6Var = (sf6) k40Var.b;
                        if (sf6Var != null) {
                            if (!k40Var.a) {
                            }
                            E = true;
                        }
                        E = false;
                    } else if (he8Var.e) {
                        if (((gy) k40Var.e) != null) {
                            ykb ykbVar3 = (ykb) k40Var.c;
                            if (ykbVar3 != null) {
                                if (k40Var.a) {
                                    if (ykbVar3.progress == 0.0f) {
                                        if (ykbVar3 != null) {
                                            if (ykbVar3.isBuffering()) {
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
                    gnVar2.e(false, (ie8Var.k1 || E || he8Var.b != null) ? 0.0f : 1.0f);
                    gnVar.e(false, gnVar2.c == 1.0f ? 1.0f : 0.0f);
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
                    ie8Var.y2 = false;
                } else {
                    invalidate();
                }
            }
            if (he8Var.d) {
                canvas2.drawColor(vo2.f(0.2f, -16777216, -1));
                f5 = 0.0f;
                canvas2.restore();
                z3 = ie8Var.y2;
                gn gnVar22 = this.h;
                gnVar = this.n;
                if (z3) {
                }
                if (he8Var.f) {
                }
                gnVar22.e(false, (ie8Var.k1 || E || he8Var.b != null) ? 0.0f : 1.0f);
                gnVar.e(false, gnVar22.c == 1.0f ? 1.0f : 0.0f);
                if (gnVar.c > 0.0f) {
                }
                ie8Var.y2 = false;
            } else {
                if (!hmVar.B()) {
                    ge8Var2.f.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight() + 1);
                    ge8Var2.f.draw(canvas2);
                }
                f5 = 0.0f;
                hmVar.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() + 1);
                hmVar.h(canvas2, null);
                canvas2.restore();
                z3 = ie8Var.y2;
                gn gnVar222 = this.h;
                gnVar = this.n;
                if (z3) {
                }
                if (he8Var.f) {
                }
                gnVar222.e(false, (ie8Var.k1 || E || he8Var.b != null) ? 0.0f : 1.0f);
                gnVar.e(false, gnVar222.c == 1.0f ? 1.0f : 0.0f);
                if (gnVar.c > 0.0f) {
                }
                ie8Var.y2 = false;
            }
        }
        if (sd8Var.getAlpha() > 0.0f) {
            if (sd8Var.getAlpha() == 1.0f) {
                canvas2.save();
                ge8Var = ge8Var2;
                z2 = false;
            } else {
                z2 = false;
                ge8Var = ge8Var2;
                canvas2.saveLayerAlpha(0.0f, 0.0f, sd8Var.getMeasuredWidth(), sd8Var.getMeasuredHeight(), (int) (sd8Var.getAlpha() * 255.0f), 31);
            }
            md8Var.draw(canvas2);
            canvas2.restore();
            r15 = z2;
        } else {
            ge8Var = ge8Var2;
            r15 = 0;
        }
        if (!ie8Var.z0 && hmVar.E()) {
            ie8Var.z0 = true;
            ie8Var.invalidate();
        }
        hideInterfaceAlpha = ie8Var.getHideInterfaceAlpha();
        Drawable drawable = ge8Var.d;
        Paint paint = ge8Var.c;
        Drawable drawable2 = ge8Var.e;
        drawable.setAlpha(dv7.d4);
        ge8Var.d.draw(canvas2);
        if (ie8Var.c1 || !ie8Var.X1 || sd8Var.getVisibility() == 0) {
            if (sd8Var.getVisibility() == 0) {
                int M = bm.M(72.0f);
                int top = sd8Var.getTop() + ((int) (sd8Var.getTextTop() - bm.M(24.0f)));
                int i2 = M + top;
                float measuredHeight = getMeasuredHeight() * 0.65f;
                if ((measuredHeight - top) / bm.M(60.0f) > 0.0f && sd8Var.w0 && sd8Var.r0.getBottom() - sd8Var.getMeasuredHeight() > 0) {
                    if ((measuredHeight - (sd8Var.getTop() + ((int) (sd8Var.getMaxTop() - bm.M(24.0f))))) / bm.M(60.0f) > 0.0f) {
                        ie8Var.G2 = true;
                    }
                    f = 0.0f;
                } else if (ie8Var.H2) {
                    ie8Var.H2 = r15;
                    f = 0.0f;
                    if ((measuredHeight - (sd8Var.getTop() + ((int) (sd8Var.getMaxTop() - bm.M(24.0f))))) / bm.M(60.0f) > 0.0f) {
                        ie8Var.G2 = true;
                    }
                } else {
                    f = 0.0f;
                    if (sd8Var.getProgressToBlackout() == 0.0f) {
                        ie8Var.G2 = r15;
                    }
                }
                float e = this.e.e(r15, ie8Var.G2 ? 1.0f : f);
                if (e > f) {
                    this.r = true;
                    this.s = r15;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                    b(canvas);
                    paint.setColor(vo2.o(-16777216, (int) (153.0f * e * hideInterfaceAlpha)));
                    canvas2.drawPaint(paint);
                }
                if (e < 1.0f && !he8Var.f) {
                    canvas2.save();
                    float f12 = 1.0f - e;
                    paint.setColor(vo2.o(-16777216, (int) (129.03f * f12 * hideInterfaceAlpha)));
                    drawable2.setAlpha((int) (f12 * 255.0f * hideInterfaceAlpha));
                    drawable2.setBounds(r15, top, getMeasuredWidth(), i2);
                    drawable2.draw(canvas2);
                    canvas2.drawRect(0.0f, i2, getMeasuredWidth(), getMeasuredHeight(), paint);
                    canvas.restore();
                }
                if (e <= f || sd8Var.getAlpha() <= 0.0f) {
                    canvas2 = canvas;
                } else {
                    if (sd8Var.t0) {
                        sd8Var.t0 = r15;
                        sd8Var.invalidate();
                    }
                    if (sd8Var.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (sd8Var.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                        canvas2.save();
                    }
                    canvas2.translate(sd8Var.getX(), sd8Var.getY() - sd8Var.getScrollY());
                    sd8Var.draw(canvas2);
                    canvas2.restore();
                }
                boolean z7 = e > f ? true : r15;
                if (sd8Var.t0 != z7) {
                    sd8Var.t0 = z7;
                    sd8Var.invalidate();
                }
                if (e > f) {
                    this.r = true;
                    this.s = true;
                    super.dispatchDraw(canvas);
                    this.r = r15;
                }
                f2 = e;
                f3 = ie8Var.M0;
                if (f3 != 0.0f || (ebaVar = ie8Var.L0) == null) {
                    f4 = 1.0f;
                    z = true;
                } else {
                    float f13 = ie8Var.a3;
                    int measuredWidth = getMeasuredWidth();
                    z = true;
                    int measuredHeight2 = getMeasuredHeight() + 1;
                    fba fbaVar = ebaVar.f;
                    ImageReceiver imageReceiver = ebaVar.a;
                    imageReceiver.i0(0.0f, 0.0f, measuredWidth, measuredHeight2);
                    imageReceiver.setAlpha(f3);
                    imageReceiver.h(canvas2, null);
                    f4 = 1.0f;
                    imageReceiver.setAlpha(1.0f);
                    if (ebaVar.c != null) {
                        int i3 = (int) (f3 * 255.0f);
                        ebaVar.d.setAlpha(i3);
                        GradientDrawable gradientDrawable = fbaVar.I;
                        gradientDrawable.setAlpha(i3);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.x() - (bm.M(24.0f) * f13)), (int) imageReceiver.w(), ((int) imageReceiver.x()) + 2);
                        gradientDrawable.draw(canvas2);
                        canvas2.save();
                        canvas2.scale(f13, f13, imageReceiver.r(), imageReceiver.x() - (bm.M(8.0f) * f13));
                        canvas2.translate(imageReceiver.r() - (fbaVar.K / 2.0f), (imageReceiver.x() - (bm.M(8.0f) * f13)) - ebaVar.c.getHeight());
                        ebaVar.c.draw(canvas2);
                        canvas2.restore();
                    }
                }
                this.d.e(r15, !ie8Var.g2 ? f4 : 0.0f);
                if (ie8Var.k1) {
                    boolean z8 = (sd8Var.getVisibility() == 0 && (ie8Var.G2 || sd8Var.w0)) ? z : r15;
                    ie8Var.J2 = (sd8Var.getVisibility() != 0 || sd8Var.getProgressToBlackout() <= 0.0f) ? r15 : z;
                    zkb zkbVar2 = ((qkb) ie8Var.q1).d;
                    zkbVar2.L0 = z8;
                    zkbVar2.U();
                    ((qkb) ie8Var.q1).d.m1 = ie8Var.J2;
                }
                if (f2 <= 0.0f) {
                    super.dispatchDraw(canvas);
                    b(canvas);
                }
                hy3Var = ie8Var.K0;
                if (hy3Var == null) {
                    hy3Var.e(canvas2);
                    return;
                }
                return;
            }
            if (!he8Var.f) {
                int M2 = bm.M(ie8Var.X1 ? 56.0f : 110.0f);
                if ((ie8Var.c1 || !ie8Var.X1) && sd8Var.getVisibility() == 0) {
                    M2 = (int) (M2 * 2.5f);
                }
                drawable2.setBounds(r15, od8Var.getMeasuredHeight() - M2, getMeasuredWidth(), od8Var.getMeasuredHeight());
                drawable2.setAlpha((int) (hideInterfaceAlpha * 255.0f));
                drawable2.draw(canvas2);
            }
        }
        f2 = 0.0f;
        f3 = ie8Var.M0;
        if (f3 != 0.0f) {
        }
        f4 = 1.0f;
        z = true;
        this.d.e(r15, !ie8Var.g2 ? f4 : 0.0f);
        if (ie8Var.k1) {
        }
        if (f2 <= 0.0f) {
        }
        hy3Var = ie8Var.K0;
        if (hy3Var == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sf6 sf6Var;
        ie8 ie8Var = this.y;
        k40 k40Var = ie8Var.m2;
        if (!ie8Var.k1 || ie8Var.C2 || ((gy) k40Var.e) == null || (sf6Var = (sf6) k40Var.b) == null || !sf6Var.p() || !((gy) k40Var.e).dispatchTouchEvent(motionEvent)) {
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
        setTag(R.id.bulletin_delegate_tag, new ez(this, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ie8 ie8Var = this.y;
        ie8Var.K0.j();
        setTag(R.id.bulletin_delegate_tag, null);
        ee8 ee8Var = ie8Var.q1;
        if (ee8Var != null) {
            zkb zkbVar = ((qkb) ee8Var).d;
            zkbVar.Y0 = false;
            zkbVar.U();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.V.getLayoutParams();
        layoutParams.rightMargin = bm.M(42.0f);
        layoutParams.topMargin = bm.M(15.0f);
        super.onMeasure(i, i2);
    }
}
