// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class bvb extends j5b {
    public float a0;
    public float b0;
    public float c0;
    public final float[] d0;
    final Path e0;
    public final RectF f0;
    public final RectF g0;
    public final RectF h0;
    public final RectF i0;
    public final RectF j0;
    public final SparseArray k0;
    public final /* synthetic */ e l0;
    public final /* synthetic */ nvb m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvb(nvb nvbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = nvbVar;
        this.l0 = eVar;
        this.d0 = new float[8];
        this.e0 = new Path();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new SparseArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v6 */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        gm8 gm8Var;
        float f3;
        float f4;
        int i2;
        float f5;
        RectF rectF;
        float[] fArr;
        float f6;
        float f7;
        RectF rectF2;
        RectF rectF3;
        float f8;
        float f9;
        float f10;
        float f11;
        ipb ipbVar;
        float f12;
        Paint paint;
        View view;
        ipb ipbVar2;
        ivb ivbVar;
        hvb hvbVar;
        jm8 currentPeerView;
        ql8 ql8Var;
        ipb ipbVar3;
        byte b;
        jm8 w;
        aj9 aj9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        nvb nvbVar = this.m0;
        RectF rectF4 = nvbVar.X;
        kvb kvbVar = nvbVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(mr2.p(-16777216, (int) ((((1.0f - nvbVar.Z) * 0.5f) + 0.5f) * nvbVar.Y * 255.0f)));
        int i3 = 0;
        if (nvbVar.b) {
            boolean z3 = (1.0f - nvbVar.Z) * nvbVar.Y == 1.0f;
            if (nvbVar.N0 != z3) {
                nvbVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        jm8 currentPeerView2 = nvbVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            gm8 gm8Var2 = currentPeerView2.S0;
            if (nvbVar.Y0) {
                gm8Var2.a.getImageReceiver().u0(nvbVar.Y == 1.0f, true);
            } else {
                gm8Var2.a.getImageReceiver().u0(true, false);
            }
            if (nvbVar.k1) {
                nvbVar.k1 = false;
                View view2 = gm8Var2.a;
                ge0 ge0Var = gm8Var2.a;
                f2 = 255.0f;
                z2 = true;
                float f15 = 0.0f;
                float f16 = 0.0f;
                while (view2 != this) {
                    int i4 = i3;
                    if (view2.getParent() == this) {
                        f15 += view2.getLeft();
                        f16 += view2.getTop();
                        f13 = f14;
                    } else {
                        f13 = f14;
                        if (view2.getParent() != nvbVar.r0) {
                            f15 += view2.getX();
                            f16 += view2.getY();
                        }
                    }
                    view2 = (View) view2.getParent();
                    i3 = i4;
                    f14 = f13;
                }
                f = f14;
                i = i3;
                rectF6.set(f15, f16, ge0Var.getMeasuredWidth() + f15, ge0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), nvbVar.w.getMeasuredWidth(), nvbVar.w.getMeasuredHeight());
                nvbVar.w.getMatrix().mapRect(rectF6);
                nvbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            gm8Var = gm8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            gm8Var = null;
        }
        nvbVar.g1.setAlpha(f - nvbVar.Z);
        if (nvbVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(nvbVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        nvbVar.r0.setHorizontalProgressToDismiss((nvbVar.b0 / nvbVar.w.getMeasuredWidth()) * nvbVar.Y);
        if (nvbVar.R != 0.0f || nvbVar.S != 0.0f) {
            float f18 = nvbVar.Y;
            if (f18 != 1.0f) {
                if (nvbVar.K0 && nvbVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(hd9.d(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    nvbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    nvbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!nvbVar.K0 || kvbVar == null || kvbVar.c == null) {
                    rectF = rectF6;
                } else {
                    cvb cvbVar = nvbVar.w;
                    rectF = rectF6;
                    cvbVar.setAlpha(cvbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                cvb cvbVar2 = nvbVar.w;
                float left = (nvbVar.R - cvbVar2.getLeft()) - (nvbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = nvbVar.Y;
                cvbVar2.setTranslationX((nvbVar.b0 * f19) + ((1.0f - f19) * left));
                cvb cvbVar3 = nvbVar.w;
                float top = (nvbVar.S - cvbVar3.getTop()) - (nvbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = nvbVar.Y;
                cvbVar3.setTranslationY((nvbVar.a0 * f20) + ((1.0f - f20) * top));
                float V1 = cn.V1(nvbVar.V / nvbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                nvbVar.w.setScaleX(V1);
                nvbVar.w.setScaleY(V1);
                this.e0.rewind();
                float f21 = nvbVar.R;
                float f22 = nvbVar.V / 2.0f;
                float f23 = nvbVar.S;
                float f24 = nvbVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = nvbVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && nvbVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + nvbVar.f0, getMeasuredWidth(), getMeasuredHeight() + nvbVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (nvbVar.K0 && nvbVar.Y0) {
                    rectF7.inset(cn.M(12.0f), cn.M(12.0f));
                }
                float V12 = cn.V1(rectF7.centerX(), rectF8.centerX(), nvbVar.Y);
                float V13 = cn.V1(rectF7.centerY(), rectF8.centerY(), nvbVar.Y);
                float V14 = cn.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = cn.V1(rectF7.width(), rectF8.width(), f5);
                if (nvbVar.K0 && nvbVar.Y0) {
                    rectF7.inset(-cn.M(12.0f), -cn.M(12.0f));
                }
                RectF rectF9 = cn.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = nvbVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float V16 = cn.V1(nvbVar.V / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = V16;
                    fArr[6] = V16;
                    fArr[5] = V16;
                    fArr[4] = V16;
                    fArr[3] = V16;
                    fArr[i2] = V16;
                    fArr[z] = V16;
                    fArr[i] = V16;
                } else {
                    fArr = fArr2;
                    int[] iArr = nvbVar.Z0;
                    if (iArr == null) {
                        f6 = 0.0f;
                        fArr[7] = 0.0f;
                        fArr[6] = 0.0f;
                        fArr[5] = 0.0f;
                        fArr[4] = 0.0f;
                        fArr[3] = 0.0f;
                        fArr[i2] = 0.0f;
                        fArr[z] = 0.0f;
                        fArr[0] = 0.0f;
                        this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = nvbVar.T;
                        if (f7 != f6 && nvbVar.U != f6) {
                            canvas2.clipRect(f6, cn.V1(f6, f7, (float) Math.pow(1.0f - nvbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), cn.V1(getMeasuredHeight(), nvbVar.U, 1.0f - nvbVar.Y));
                        }
                        if (kvbVar == null && (ipbVar3 = kvbVar.m) != null && ipbVar3.w && nvbVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (kvbVar != null || kvbVar.c == null || (currentPeerView = nvbVar.r0.getCurrentPeerView()) == null || (ql8Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = kvbVar.c.U0;
                            f9 = f6;
                            rectF8.set(ql8Var.getX() + currentPeerView.getX() + nvbVar.b0 + nvbVar.w.getLeft(), ql8Var.getY() + currentPeerView.getY() + nvbVar.a0 + nvbVar.w.getTop(), ((nvbVar.b0 + nvbVar.w.getRight()) - (nvbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ql8Var.getRight()), ((nvbVar.a0 + nvbVar.w.getBottom()) - (nvbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ql8Var.getBottom()));
                            cn.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = kvbVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.j0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            kvbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            kvbVar.c.u0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            hvb hvbVar2 = kvbVar.f;
                            if (hvbVar2 != null) {
                                hvbVar2.j(f32, canvas2, rectF10, nvbVar.I);
                            }
                            kvbVar.c.g(canvas2);
                            ivb ivbVar2 = kvbVar.e;
                            if (ivbVar2 != null) {
                                ivbVar2.k(canvas2, rectF10, f32);
                            }
                            kvbVar.c.u0(z6, false);
                            kvbVar.c.h0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (gm8Var != null) {
                            ge0 ge0Var2 = gm8Var.a;
                            float f33 = nvbVar.b0;
                            float f34 = nvbVar.a0;
                            if (nvbVar.K0 && nvbVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = ge0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != nvbVar.r0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, ge0Var2.getMeasuredWidth() + f33, ge0Var2.getMeasuredHeight() + f34);
                            }
                            cn.Z1(nvbVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (kvbVar != null && (hvbVar = kvbVar.f) != null) {
                                hvbVar.j(1.0f - f8, canvas2, rectF10, nvbVar.I);
                            }
                            if (nvbVar.Y0) {
                                boolean z7 = (kvbVar == null || kvbVar.l == null) ? false : true;
                                if (z7 && nvbVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (kvbVar != null && (ipbVar2 = kvbVar.m) != null && ipbVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - cn.M(4.0f), rectF10.top - cn.M(4.0f), rectF10.right + cn.M(4.0f), rectF10.bottom + cn.M(4.0f), v28.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    ge0Var2.getImageReceiver().j0(rectF10);
                                    ge0Var2.getImageReceiver().p0((int) cn.V1(rectF10.width() / 2.0f, ((kvbVar == null || kvbVar.b == null) ? null : Integer.valueOf((int) (kvbVar.b.a1[0] * ((!kvbVar.n || (view = kvbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) kvbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - nvbVar.Y));
                                    ge0Var2.getImageReceiver().u0(true, false);
                                    float f35 = z7 ? nvbVar.Y : 1.0f;
                                    if (kvbVar == null || kvbVar.k >= 1.0f || (paint = kvbVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, kvbVar.j);
                                        f10 = f8;
                                        f11 = cn.V1(kvbVar.k, f35, f10);
                                    }
                                    ge0Var2.getImageReceiver().setAlpha(f11);
                                    gm8Var.a(nvbVar.Y, canvas2, rectF10, !nvb.D1);
                                    ge0Var2.getImageReceiver().g(canvas2);
                                    ge0Var2.getImageReceiver().setAlpha(f35);
                                    ge0Var2.getImageReceiver().u0(false, false);
                                    if (kvbVar != null && (ipbVar = kvbVar.m) != null && ipbVar.w) {
                                        RectF rectF11 = cn.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        lpb.k(1.0f - nvbVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (nvbVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = kvbVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), kvbVar.l.w());
                                            ImageReceiver imageReceiver3 = kvbVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.j0(rectF10);
                                            kvbVar.l.p0((int) (rectF10.width() / 2.0f));
                                            kvbVar.l.u0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - nvbVar.Y) * f2), 31);
                                            kvbVar.l.g(canvas2);
                                            canvas2.restore();
                                            kvbVar.l.u0(z8, false);
                                            kvbVar.l.j0(rectF12);
                                            kvbVar.l.p0(i6);
                                        }
                                        if (kvbVar != null && (ivbVar = kvbVar.e) != null) {
                                            ivbVar.k(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (nvbVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = kvbVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), kvbVar.l.w());
                                    ImageReceiver imageReceiver32 = kvbVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.j0(rectF10);
                                    kvbVar.l.p0((int) (rectF10.width() / 2.0f));
                                    kvbVar.l.u0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - nvbVar.Y) * f2), 31);
                                    kvbVar.l.g(canvas2);
                                    canvas2.restore();
                                    kvbVar.l.u0(z82, false);
                                    kvbVar.l.j0(rectF122);
                                    kvbVar.l.p0(i62);
                                }
                                if (kvbVar != null) {
                                    ivbVar.k(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (nvbVar.Q != null) {
                            float i7 = Utilities.i(nvbVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = cn.P;
                                float f36 = nvbVar.R;
                                float f37 = nvbVar.S;
                                rectF13.set(f36, f37, nvbVar.V + f36, nvbVar.W + f37);
                                rectF13.inset(-cn.M(16.0f), -cn.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(nvbVar.O, nvbVar.P);
                                ((am3) nvbVar.Q).E(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (nvb.D1) {
                            ArrayList arrayList = nvbVar.B0;
                            nvbVar.W();
                            nvbVar.Y = 0.0f;
                            nvbVar.Q(true);
                            nvbVar.d = false;
                            nvb.A1 = true;
                            nvbVar.f0 = nvbVar.a0;
                            if (kvbVar.d != null && (w = nvbVar.w()) != null && (aj9Var = w.S0.d) != null) {
                                aj9 aj9Var2 = kvbVar.d;
                                aj9Var.c = aj9Var2.c;
                                aj9Var.f = aj9Var2.f;
                                aj9Var.b = aj9Var2.b;
                                aj9Var.a = System.currentTimeMillis();
                                aj9Var.c();
                            }
                            nvbVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            nvbVar.J = ofFloat;
                            ofFloat.addUpdateListener(new vub(nvbVar, (byte) 1));
                            nvbVar.M0.d();
                            cvb cvbVar4 = nvbVar.w;
                            if (cvbVar4 != null) {
                                zu5.c = true;
                                b = 2;
                                cvbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            nvbVar.J.addListener(new wub(nvbVar, b));
                            nvbVar.J.setStartDelay(40L);
                            nvbVar.J.setDuration(250L);
                            nvbVar.J.setInterpolator(k93.f);
                            nvbVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            nvb.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = cn.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = cn.Y1(f18, nvbVar.Z0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = cn.Y1(f18, nvbVar.Z0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = cn.Y1(f18, nvbVar.Z0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = nvbVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, cn.V1(f6, f7, (float) Math.pow(1.0f - nvbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), cn.V1(getMeasuredHeight(), nvbVar.U, 1.0f - nvbVar.Y));
                }
                if (kvbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (kvbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (gm8Var != null) {
                }
                if (nvbVar.Q != null) {
                }
                canvas2.restore();
                if (nvb.D1) {
                }
            }
        }
        nvbVar.w.setAlpha(nvbVar.Y);
        float f38 = (f3 * 0.15f) + (nvbVar.Y * 0.1f) + 0.75f;
        nvbVar.w.setScaleX(f38);
        nvbVar.w.setScaleY(f38);
        nvbVar.w.setTranslationY(nvbVar.a0);
        nvbVar.w.setTranslationX(nvbVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (nvb.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        nvb nvbVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            nvbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        nvbVar.p();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0308  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        dvb dvbVar;
        int i;
        bl9 bl9Var;
        nvb nvbVar = this.m0;
        float[] fArr = nvbVar.s0;
        jm8 currentPeerView = nvbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            ul8 ul8Var = currentPeerView.o0;
            if (ul8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ul8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (nvbVar.s1 && currentPeerView != null && (bl9Var = currentPeerView.V2) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.V2.getReactionsWindow() != null && currentPeerView.V2.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.V2.getReactionsWindow().c.getTranslationY());
                currentPeerView.V2.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = cn.Q;
            bl9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            bl9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nvbVar.n0 = false;
            cn.r(nvbVar.e1);
            float f3 = nvbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                nvbVar.K = ofFloat;
                ofFloat.addUpdateListener(new yub(this, b));
                nvbVar.K.addListener(new zub(this, b));
                nvbVar.K.setDuration(250L);
                nvbVar.K.setInterpolator(k93.f);
                nvbVar.K.start();
            }
            if (nvbVar.Z >= 0.3f) {
                nvbVar.o(true);
            }
            nvbVar.O(false);
            nvbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            nvbVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                zsb zsbVar = currentPeerView.g0;
                ql8 ql8Var = currentPeerView.G0;
                ss5 ss5Var = currentPeerView.j0;
                if (ss5Var != null && ss5Var.c0 && zsbVar != null && !ss5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (ql8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (ql8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(zsbVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                ss5 ss5Var2 = currentPeerView.k0;
                if (ss5Var2 != null && ss5Var2.c0 && b6Var != null && !ss5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (ql8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (ql8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            nvbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (nvbVar.y || nvbVar.K0 || nvbVar.L0) ? false : true;
        float f4 = nvbVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !nvbVar.n0 && nvbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (dvbVar = nvbVar.r0).M0) == 0 && dvbVar.O0 == 0.0f && floatValue < 0.0f) || (i == dvbVar.getAdapter().b() - 1 && dvbVar.O0 == 0.0f && floatValue > 0.0f))) || nvbVar.b0 != 0.0f) {
                float f5 = nvbVar.b0;
                if (f5 == 0.0f) {
                    nvbVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && nvbVar.c0 > 0.0f) || (floatValue > 0.0f && nvbVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                nvbVar.b0 = f5 - floatValue;
                nvbVar.V();
                float f6 = nvbVar.b0;
                if ((f6 > 0.0f && nvbVar.c0 < 0.0f) || (f6 < 0.0f && nvbVar.c0 > 0.0f)) {
                    nvbVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && nvbVar.i0 == 0.0f && !nvbVar.n0 && !nvbVar.O0 && !nvbVar.L0 && nvbVar.r0.J0 != 1) {
                    cn.t1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    jm8 currentPeerView2 = nvbVar.r0.getCurrentPeerView();
                    currentPeerView2.B2.b(motionEvent, currentPeerView2.G0, null, null, 0);
                    motionEvent.offsetLocation(fArr[0], fArr[1]);
                }
                if (motionEvent.getAction() != 1 || motionEvent.getAction() == 3) {
                    sparseArray.clear();
                } else {
                    for (int i2 = 0; i2 < motionEvent.getPointerCount(); i2++) {
                        sparseArray.put(motionEvent.getPointerId(i2), Float.valueOf(motionEvent.getX(i2)));
                    }
                }
                if (!z2) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (nvbVar.i0 != 0.0f && !nvbVar.j1 && nvbVar.t0 < cn.M(20.0f)) {
                            nvbVar.k(nvbVar.x.f > 0.5f);
                        }
                        jm8 w = nvbVar.w();
                        if (w != null) {
                            w.o0.z0 = false;
                        }
                    }
                    if (z && !nvbVar.e0) {
                        nvbVar.i();
                    }
                    if (!dispatchTouchEvent && (!nvb.A1 || !nvbVar.u0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            cn.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            jm8 currentPeerView22 = nvbVar.r0.getCurrentPeerView();
            currentPeerView22.B2.b(motionEvent, currentPeerView22.G0, null, null, 0);
            motionEvent.offsetLocation(fArr[0], fArr[1]);
        }
        if (motionEvent.getAction() != 1) {
        }
        sparseArray.clear();
        if (!z2) {
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.m0.C0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nvb nvbVar = this.m0;
        if (nvbVar.b && !nvbVar.c) {
            e eVar = this.l0;
            cn.Z2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new avb(this));
        v28.f(nvbVar.h).b(nvbVar, v28.G5);
        v28.f(nvbVar.h).b(nvbVar, v28.E5);
        v28.f(nvbVar.h).b(nvbVar, v28.f1);
        v28.f(nvbVar.h).b(nvbVar, v28.e1);
        v28.f(nvbVar.h).b(nvbVar, v28.F5);
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        nvb nvbVar = this.m0;
        v28.f(nvbVar.h).n(nvbVar, v28.G5);
        v28.f(nvbVar.h).n(nvbVar, v28.E5);
        v28.f(nvbVar.h).n(nvbVar, v28.f1);
        v28.f(nvbVar.h).n(nvbVar, v28.e1);
        v28.f(nvbVar.h).n(nvbVar, v28.F5);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01de  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        yk8 yk8Var;
        mvb mvbVar;
        jm8 currentPeerView;
        boolean z;
        boolean z2;
        tsb tsbVar;
        u50 u50Var;
        jm8 currentPeerView2;
        im8 im8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        yk8 yk8Var2;
        nvb nvbVar = this.m0;
        tl8 tl8Var = nvbVar.e1;
        if (motionEvent.getAction() == 0 && nvbVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            nvbVar.k0 = false;
            nvbVar.j0 = (nvbVar.L0 || nvbVar.v(nvbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            nvbVar.l0 = (nvbVar.L0 || nvbVar.v(nvbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            nvbVar.O(nvbVar.j0 && !nvbVar.p1);
            jm8 w = nvbVar.w();
            if (nvbVar.j0 && w != null && (yk8Var2 = w.p0) != null) {
                yk8Var2.setAllowTouches(false);
            }
            if (nvbVar.j0 && !nvbVar.L0 && nvbVar.p1) {
                tsb tsbVar2 = new tsb(this, (byte) 6);
                nvbVar.q1 = tsbVar2;
                cn.h3(tsbVar2, 150L);
            }
            if (nvbVar.j0 && !nvbVar.y && !nvbVar.L0 && !nvbVar.m1) {
                cn.h3(tl8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (nvbVar.d1 && nvbVar.o0 && !nvbVar.i1 && !nvbVar.n0 && (u50Var = nvbVar.J0) != null && ((mvb) u50Var.c) != null && (currentPeerView2 = nvbVar.r0.getCurrentPeerView()) != null && (im8Var = currentPeerView2.s1) != null && im8Var.b == null && im8Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (storyItem = im8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (qh7.K0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    mvb mvbVar2 = (mvb) nvbVar.J0.c;
                    f = 1.0f;
                    if (((int) (mvbVar2.seek((x2 - this.c0) / cn.M(220.0f), j) * 10.0f)) != ((int) (mvbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x2;
                    if (abs > abs2 && !nvbVar.o0 && !nvbVar.k0 && abs > cn.e * 2.0f) {
                        nvbVar.k0 = true;
                    }
                    if (!nvbVar.n0 && !nvbVar.o0 && !nvbVar.y && nvbVar.l0) {
                        if (abs > abs2 && abs > cn.e * 2.0f) {
                            nvbVar.n0 = true;
                            currentPeerView = nvbVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    nvbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || nvbVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || nvbVar.x1 != null) ? false : true;
                                    nvbVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        nvbVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        nvbVar.n();
                                    }
                                    nvbVar.d0 = 0.0f;
                                    tsbVar = nvbVar.q1;
                                    if (tsbVar != null) {
                                        cn.r(tsbVar);
                                        nvbVar.q1.run();
                                        nvbVar.q1 = null;
                                    }
                                    cn.r(tl8Var);
                                }
                            }
                            z = false;
                            nvbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || nvbVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            nvbVar.g0 = z2;
                            if (z2) {
                                nvbVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            nvbVar.d0 = 0.0f;
                            tsbVar = nvbVar.q1;
                            if (tsbVar != null) {
                            }
                            cn.r(tl8Var);
                        }
                        nvbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                nvbVar.k0 = true;
            }
            if (!nvbVar.n0) {
                if (abs > abs2) {
                    nvbVar.n0 = true;
                    currentPeerView = nvbVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    nvbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || nvbVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    nvbVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    nvbVar.d0 = 0.0f;
                    tsbVar = nvbVar.q1;
                    if (tsbVar != null) {
                    }
                    cn.r(tl8Var);
                }
                nvbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                cn.r(tl8Var);
                tsb tsbVar3 = nvbVar.q1;
                if (tsbVar3 != null) {
                    cn.r(tsbVar3);
                    nvbVar.q1 = null;
                }
                nvbVar.O(false);
                nvbVar.k0 = false;
                nvbVar.o0 = false;
                u50 u50Var2 = nvbVar.J0;
                if (u50Var2 != null && (mvbVar = (mvb) u50Var2.c) != null) {
                    mvbVar.setSeeking(false);
                }
                jm8 w2 = nvbVar.w();
                if (w2 != null && (yk8Var = w2.p0) != null) {
                    yk8Var.setAllowTouches(true);
                }
            }
        }
        tla tlaVar = nvbVar.x;
        boolean z3 = tlaVar != null && tlaVar.f == f;
        if (!nvbVar.n0 && !z3) {
            nvbVar.m0.onTouchEvent(motionEvent);
        }
        return nvbVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        nvb nvbVar = this.m0;
        ((FrameLayout.LayoutParams) nvbVar.g1.getLayoutParams()).topMargin = cn.m - cn.M(2.0f);
        nvbVar.g1.getLayoutParams().height = cn.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yk8 yk8Var;
        int action = motionEvent.getAction();
        nvb nvbVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            nvbVar.n0 = false;
            nvbVar.O(false);
            if (nvbVar.Z >= 1.0f) {
                nvbVar.o(true);
            } else if (!nvbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nvbVar.a0, 0.0f);
                nvbVar.K = ofFloat;
                ofFloat.addUpdateListener(new yub(this, b));
                nvbVar.K.addListener(new zub(this, b));
                nvbVar.K.setDuration(150L);
                nvbVar.K.setInterpolator(k93.f);
                nvbVar.K.start();
            }
            jm8 w = nvbVar.w();
            if (w != null && (yk8Var = w.p0) != null) {
                yk8Var.setAllowTouches(true);
            }
        }
        if (!nvbVar.n0 && !nvbVar.y && nvbVar.d0 == 0.0f && ((nvbVar.i0 == 0.0f || (!nvbVar.j0 && !nvbVar.k0)) && !nvbVar.m1)) {
            return false;
        }
        nvbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
