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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class bhb extends vra {
    public float m0;
    public float n0;
    public float o0;
    public final float[] p0;
    final Path q0;
    public final RectF r0;
    public final RectF s0;
    public final RectF t0;
    public final RectF u0;
    public final RectF v0;
    public final SparseArray w0;
    public final /* synthetic */ e x0;
    public final /* synthetic */ nhb y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhb(nhb nhbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = nhbVar;
        this.x0 = eVar;
        this.p0 = new float[8];
        this.q0 = new Path();
        this.r0 = new RectF();
        this.s0 = new RectF();
        this.t0 = new RectF();
        this.u0 = new RectF();
        this.v0 = new RectF();
        this.w0 = new SparseArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x06cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v6 */
    @Override // vra, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        ua8 ua8Var;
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
        qbb qbbVar;
        float f12;
        Paint paint;
        View view;
        qbb qbbVar2;
        ihb ihbVar;
        hhb hhbVar;
        xa8 currentPeerView;
        ca8 ca8Var;
        qbb qbbVar3;
        byte b;
        xa8 w;
        w69 w69Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        nhb nhbVar = this.y0;
        RectF rectF4 = nhbVar.U;
        khb khbVar = nhbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(yn2.o(-16777216, (int) ((((1.0f - nhbVar.W) * 0.5f) + 0.5f) * nhbVar.V * 255.0f)));
        int i3 = 0;
        if (nhbVar.b) {
            boolean z3 = (1.0f - nhbVar.W) * nhbVar.V == 1.0f;
            if (nhbVar.K0 != z3) {
                nhbVar.K0 = z3;
                e eVar = this.x0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        xa8 currentPeerView2 = nhbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.v0;
        RectF rectF6 = this.u0;
        if (currentPeerView2 != null) {
            ua8 ua8Var2 = currentPeerView2.e1;
            if (nhbVar.V0) {
                ua8Var2.a.getImageReceiver().v0(nhbVar.V == 1.0f, true);
            } else {
                ua8Var2.a.getImageReceiver().v0(true, false);
            }
            if (nhbVar.h1) {
                nhbVar.h1 = false;
                View view2 = ua8Var2.a;
                wb0 wb0Var = ua8Var2.a;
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
                        if (view2.getParent() != nhbVar.o0) {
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
                rectF6.set(f15, f16, wb0Var.getMeasuredWidth() + f15, wb0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.S0.getTop() + currentPeerView2.getTop(), nhbVar.w.getMeasuredWidth(), nhbVar.w.getMeasuredHeight());
                nhbVar.w.getMatrix().mapRect(rectF6);
                nhbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            ua8Var = ua8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            ua8Var = null;
        }
        nhbVar.d1.setAlpha(f - nhbVar.W);
        if (nhbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(nhbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        nhbVar.o0.setHorizontalProgressToDismiss((nhbVar.Y / nhbVar.w.getMeasuredWidth()) * nhbVar.V);
        if (nhbVar.O != 0.0f || nhbVar.P != 0.0f) {
            float f18 = nhbVar.V;
            if (f18 != 1.0f) {
                if (nhbVar.H0 && nhbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(sw6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    nhbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    nhbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!nhbVar.H0 || khbVar == null || khbVar.c == null) {
                    rectF = rectF6;
                } else {
                    chb chbVar = nhbVar.w;
                    rectF = rectF6;
                    chbVar.setAlpha(chbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                chb chbVar2 = nhbVar.w;
                float left = (nhbVar.O - chbVar2.getLeft()) - (nhbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = nhbVar.V;
                chbVar2.setTranslationX((nhbVar.Y * f19) + ((1.0f - f19) * left));
                chb chbVar3 = nhbVar.w;
                float top = (nhbVar.P - chbVar3.getTop()) - (nhbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = nhbVar.V;
                chbVar3.setTranslationY((nhbVar.X * f20) + ((1.0f - f20) * top));
                float S1 = gl.S1(nhbVar.S / nhbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                nhbVar.w.setScaleX(S1);
                nhbVar.w.setScaleY(S1);
                this.q0.rewind();
                float f21 = nhbVar.O;
                float f22 = nhbVar.S / 2.0f;
                float f23 = nhbVar.P;
                float f24 = nhbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.r0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = nhbVar.H0;
                RectF rectF8 = this.s0;
                if (z4 && nhbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.S0.getTop() + nhbVar.c0, getMeasuredWidth(), getMeasuredHeight() + nhbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (nhbVar.H0 && nhbVar.V0) {
                    rectF7.inset(gl.M(12.0f), gl.M(12.0f));
                }
                float S12 = gl.S1(rectF7.centerX(), rectF8.centerX(), nhbVar.V);
                float S13 = gl.S1(rectF7.centerY(), rectF8.centerY(), nhbVar.V);
                float S14 = gl.S1(rectF7.height(), rectF8.height(), f5);
                float S15 = gl.S1(rectF7.width(), rectF8.width(), f5);
                if (nhbVar.H0 && nhbVar.V0) {
                    rectF7.inset(-gl.M(12.0f), -gl.M(12.0f));
                }
                RectF rectF9 = gl.P;
                float f26 = S15 / 2.0f;
                float f27 = S14 / 2.0f;
                rectF9.set(S12 - f26, S13 - f27, S12 + f26, S13 + f27);
                boolean z5 = nhbVar.V0;
                float[] fArr2 = this.p0;
                if (z5) {
                    float S16 = gl.S1(nhbVar.S / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = S16;
                    fArr[6] = S16;
                    fArr[5] = S16;
                    fArr[4] = S16;
                    fArr[3] = S16;
                    fArr[i2] = S16;
                    fArr[z] = S16;
                    fArr[i] = S16;
                } else {
                    fArr = fArr2;
                    int[] iArr = nhbVar.W0;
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
                        this.q0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = nhbVar.Q;
                        if (f7 != f6 && nhbVar.R != f6) {
                            canvas2.clipRect(f6, gl.S1(f6, f7, (float) Math.pow(1.0f - nhbVar.V, 0.4000000059604645d)), getMeasuredWidth(), gl.S1(getMeasuredHeight(), nhbVar.R, 1.0f - nhbVar.V));
                        }
                        if (khbVar == null && (qbbVar3 = khbVar.m) != null && qbbVar3.w && nhbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.q0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.t0;
                        if (khbVar != null || khbVar.c == null || (currentPeerView = nhbVar.o0.getCurrentPeerView()) == null || (ca8Var = currentPeerView.S0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = khbVar.c.R0;
                            rectF8.set(ca8Var.getX() + currentPeerView.getX() + nhbVar.Y + nhbVar.w.getLeft(), ca8Var.getY() + currentPeerView.getY() + nhbVar.X + nhbVar.w.getTop(), ((nhbVar.Y + nhbVar.w.getRight()) - (nhbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ca8Var.getRight()), ((nhbVar.X + nhbVar.w.getBottom()) - (nhbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ca8Var.getBottom()));
                            gl.W1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = khbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            khbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            khbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            hhb hhbVar2 = khbVar.f;
                            if (hhbVar2 != null) {
                                hhbVar2.h(f32, canvas2, rectF10, nhbVar.F);
                            }
                            khbVar.c.h(canvas2, null);
                            ihb ihbVar2 = khbVar.e;
                            if (ihbVar2 != null) {
                                ihbVar2.l(canvas2, rectF10, f32);
                            }
                            khbVar.c.v0(z6, false);
                            khbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (ua8Var == null) {
                            wb0 wb0Var2 = ua8Var.a;
                            float f33 = nhbVar.Y;
                            float f34 = nhbVar.X;
                            if (nhbVar.H0 && nhbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = wb0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != nhbVar.o0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, wb0Var2.getMeasuredWidth() + f33, wb0Var2.getMeasuredHeight() + f34);
                            }
                            gl.W1(nhbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (khbVar != null && (hhbVar = khbVar.f) != null) {
                                hhbVar.h(1.0f - f8, canvas2, rectF10, nhbVar.F);
                            }
                            if (nhbVar.V0) {
                                boolean z7 = (khbVar == null || khbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (nhbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (nhbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = khbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), khbVar.l.x());
                                            ImageReceiver imageReceiver3 = khbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            khbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            khbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - nhbVar.V) * f2), 31);
                                            khbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            khbVar.l.v0(z8, false);
                                            khbVar.l.k0(rectF11);
                                            khbVar.l.q0(i6);
                                        }
                                        if (khbVar != null && (ihbVar = khbVar.e) != null) {
                                            ihbVar.l(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (khbVar != null && (qbbVar2 = khbVar.m) != null && qbbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - gl.M(4.0f), rectF10.top - gl.M(4.0f), rectF10.right + gl.M(4.0f), rectF10.bottom + gl.M(4.0f), nr7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                wb0Var2.getImageReceiver().k0(rectF10);
                                wb0Var2.getImageReceiver().q0((int) gl.S1(rectF10.width() / 2.0f, ((khbVar == null || khbVar.b == null) ? null : Integer.valueOf((int) (khbVar.b.X0[0] * ((!khbVar.n || (view = khbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) khbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - nhbVar.V));
                                wb0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? nhbVar.V : 1.0f;
                                if (khbVar == null || khbVar.k >= 1.0f || (paint = khbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, khbVar.j);
                                    f10 = f8;
                                    f11 = gl.S1(khbVar.k, f35, f10);
                                }
                                wb0Var2.getImageReceiver().setAlpha(f11);
                                ua8Var.a(nhbVar.V, canvas2, rectF10, !nhb.A1);
                                wb0Var2.getImageReceiver().h(canvas2, null);
                                wb0Var2.getImageReceiver().setAlpha(f35);
                                wb0Var2.getImageReceiver().v0(false, false);
                                if (khbVar != null && (qbbVar = khbVar.m) != null && qbbVar.w) {
                                    RectF rectF12 = gl.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    tbb.k(1.0f - nhbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (nhbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = khbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), khbVar.l.x());
                                        ImageReceiver imageReceiver32 = khbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        khbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        khbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - nhbVar.V) * f2), 31);
                                        khbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        khbVar.l.v0(z82, false);
                                        khbVar.l.k0(rectF112);
                                        khbVar.l.q0(i62);
                                    }
                                    if (khbVar != null) {
                                        ihbVar.l(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (nhbVar.V != f12) {
                                }
                                if (khbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (nhbVar.N != null) {
                            float i7 = Utilities.i(nhbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = gl.P;
                                float f36 = nhbVar.O;
                                float f37 = nhbVar.P;
                                rectF13.set(f36, f37, nhbVar.S + f36, nhbVar.T + f37);
                                rectF13.inset(-gl.M(16.0f), -gl.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(nhbVar.L, nhbVar.M);
                                ((tg3) nhbVar.N).H(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (nhb.A1) {
                            ArrayList arrayList = nhbVar.y0;
                            nhbVar.W();
                            nhbVar.V = f9;
                            nhbVar.Q(true);
                            nhbVar.d = false;
                            nhb.x1 = true;
                            nhbVar.c0 = nhbVar.X;
                            if (khbVar.d != null && (w = nhbVar.w()) != null && (w69Var = w.e1.d) != null) {
                                w69 w69Var2 = khbVar.d;
                                w69Var.c = w69Var2.c;
                                w69Var.f = w69Var2.f;
                                w69Var.b = w69Var2.b;
                                w69Var.a = System.currentTimeMillis();
                                w69Var.c();
                            }
                            nhbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            nhbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new vgb(nhbVar, (byte) 1));
                            nhbVar.J0.d();
                            chb chbVar4 = nhbVar.w;
                            if (chbVar4 != null) {
                                tl5.c = true;
                                b = 2;
                                chbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            nhbVar.G.addListener(new wgb(nhbVar, b));
                            nhbVar.G.setStartDelay(40L);
                            nhbVar.G.setDuration(250L);
                            nhbVar.G.setInterpolator(q53.f);
                            nhbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            nhb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float V1 = gl.V1(f18, iArr[i], i9);
                    fArr[z] = V1;
                    fArr[i9] = V1;
                    float V12 = gl.V1(f18, nhbVar.W0[z], i9);
                    fArr[3] = V12;
                    fArr[i2] = V12;
                    float V13 = gl.V1(f18, nhbVar.W0[i2], i9);
                    fArr[5] = V13;
                    fArr[4] = V13;
                    float V14 = gl.V1(f18, nhbVar.W0[3], i9);
                    fArr[7] = V14;
                    fArr[6] = V14;
                }
                f6 = 0.0f;
                this.q0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = nhbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, gl.S1(f6, f7, (float) Math.pow(1.0f - nhbVar.V, 0.4000000059604645d)), getMeasuredWidth(), gl.S1(getMeasuredHeight(), nhbVar.R, 1.0f - nhbVar.V));
                }
                if (khbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.q0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.t0;
                if (khbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (ua8Var == null) {
                }
                if (nhbVar.N != null) {
                }
                canvas2.restore();
                if (nhb.A1) {
                }
            }
        }
        nhbVar.w.setAlpha(nhbVar.V);
        float f38 = (f3 * 0.15f) + (nhbVar.V * 0.1f) + 0.75f;
        nhbVar.w.setScaleX(f38);
        nhbVar.w.setScaleY(f38);
        nhbVar.w.setTranslationY(nhbVar.X);
        nhbVar.w.setTranslationX(nhbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (nhb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        nhb nhbVar = this.y0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            nhbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        nhbVar.p();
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
        dhb dhbVar;
        int i;
        y89 y89Var;
        nhb nhbVar = this.y0;
        float[] fArr = nhbVar.p0;
        xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            ga8 ga8Var = currentPeerView.A0;
            if (ga8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ga8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (nhbVar.p1 && currentPeerView != null && (y89Var = currentPeerView.h3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.h3.getReactionsWindow() != null && currentPeerView.h3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.h3.getReactionsWindow().c.getTranslationY());
                currentPeerView.h3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = gl.Q;
            y89Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            y89Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nhbVar.k0 = false;
            gl.r(nhbVar.b1);
            float f3 = nhbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                nhbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ygb(this, b));
                nhbVar.H.addListener(new zgb(this, b));
                nhbVar.H.setDuration(250L);
                nhbVar.H.setInterpolator(q53.f);
                nhbVar.H.start();
            }
            if (nhbVar.W >= 0.3f) {
                nhbVar.o(true);
            }
            nhbVar.O(false);
            nhbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            nhbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                zeb zebVar = currentPeerView.s0;
                ca8 ca8Var = currentPeerView.S0;
                lj5 lj5Var = currentPeerView.v0;
                if (lj5Var != null && lj5Var.W && zebVar != null && !lj5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (ca8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (ca8Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(zebVar, motionEvent)) {
                    currentPeerView.v0.f(true);
                }
                lj5 lj5Var2 = currentPeerView.w0;
                if (lj5Var2 != null && lj5Var2.W && b6Var != null && !lj5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (ca8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (ca8Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            nhbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (nhbVar.y || nhbVar.H0 || nhbVar.I0) ? false : true;
        float f4 = nhbVar.f0;
        SparseArray sparseArray = this.w0;
        if (f4 == 0.0f && !nhbVar.k0 && nhbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (dhbVar = nhbVar.o0).J0) == 0 && dhbVar.L0 == 0.0f && floatValue < 0.0f) || (i == dhbVar.getAdapter().b() - 1 && dhbVar.L0 == 0.0f && floatValue > 0.0f))) || nhbVar.Y != 0.0f) {
                float f5 = nhbVar.Y;
                if (f5 == 0.0f) {
                    nhbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && nhbVar.Z > 0.0f) || (floatValue > 0.0f && nhbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                nhbVar.Y = f5 - floatValue;
                nhbVar.V();
                float f6 = nhbVar.Y;
                if ((f6 > 0.0f && nhbVar.Z < 0.0f) || (f6 < 0.0f && nhbVar.Z > 0.0f)) {
                    nhbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && nhbVar.f0 == 0.0f && !nhbVar.k0 && !nhbVar.L0 && !nhbVar.I0 && nhbVar.o0.G0 != 1) {
                    gl.q1(currentPeerView.S0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    xa8 currentPeerView2 = nhbVar.o0.getCurrentPeerView();
                    currentPeerView2.N2.b(motionEvent, currentPeerView2.S0, null, null, 0);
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
                        if (nhbVar.f0 != 0.0f && !nhbVar.g1 && nhbVar.q0 < gl.M(20.0f)) {
                            nhbVar.k(nhbVar.x.f > 0.5f);
                        }
                        xa8 w = nhbVar.w();
                        if (w != null) {
                            w.A0.w0 = false;
                        }
                    }
                    if (z && !nhbVar.b0) {
                        nhbVar.h();
                    }
                    if (!dispatchTouchEvent && (!nhb.x1 || !nhbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            gl.q1(currentPeerView.S0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            xa8 currentPeerView22 = nhbVar.o0.getCurrentPeerView();
            currentPeerView22.N2.b(motionEvent, currentPeerView22.S0, null, null, 0);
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
        if (view == this.y0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nhb nhbVar = this.y0;
        if (nhbVar.b && !nhbVar.c) {
            e eVar = this.x0;
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new ahb(this));
        nr7.f(nhbVar.h).b(nhbVar, nr7.A5);
        nr7.f(nhbVar.h).b(nhbVar, nr7.y5);
        nr7.f(nhbVar.h).b(nhbVar, nr7.d1);
        nr7.f(nhbVar.h).b(nhbVar, nr7.c1);
        nr7.f(nhbVar.h).b(nhbVar, nr7.z5);
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        nhb nhbVar = this.y0;
        nr7.f(nhbVar.h).n(nhbVar, nr7.A5);
        nr7.f(nhbVar.h).n(nhbVar, nr7.y5);
        nr7.f(nhbVar.h).n(nhbVar, nr7.d1);
        nr7.f(nhbVar.h).n(nhbVar, nr7.c1);
        nr7.f(nhbVar.h).n(nhbVar, nr7.z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01df  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        k98 k98Var;
        mhb mhbVar;
        xa8 currentPeerView;
        boolean z;
        boolean z2;
        ubb ubbVar;
        m30 m30Var;
        xa8 currentPeerView2;
        wa8 wa8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        k98 k98Var2;
        nhb nhbVar = this.y0;
        fa8 fa8Var = nhbVar.b1;
        if (motionEvent.getAction() == 0 && nhbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.o0 = x;
            this.m0 = x;
            this.n0 = motionEvent.getY();
            nhbVar.h0 = false;
            nhbVar.g0 = (nhbVar.I0 || nhbVar.v(nhbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            nhbVar.i0 = (nhbVar.I0 || nhbVar.v(nhbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            nhbVar.O(nhbVar.g0 && !nhbVar.m1);
            xa8 w = nhbVar.w();
            if (nhbVar.g0 && w != null && (k98Var2 = w.B0) != null) {
                k98Var2.setAllowTouches(false);
            }
            if (nhbVar.g0 && !nhbVar.I0 && nhbVar.m1) {
                ubb ubbVar2 = new ubb(this, (byte) 12);
                nhbVar.n1 = ubbVar2;
                gl.e3(ubbVar2, 150L);
            }
            if (nhbVar.g0 && !nhbVar.y && !nhbVar.I0 && !nhbVar.j1) {
                gl.e3(fa8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.n0 - motionEvent.getY());
            float abs2 = Math.abs(this.m0 - motionEvent.getX());
            if (nhbVar.a1 && nhbVar.l0 && !nhbVar.f1 && !nhbVar.k0 && (m30Var = nhbVar.G0) != null && ((mhb) m30Var.c) != null && (currentPeerView2 = nhbVar.o0.getCurrentPeerView()) != null && (wa8Var = currentPeerView2.E1) != null && wa8Var.b == null && wa8Var.e) {
                long j = currentPeerView2.H2;
                if (j <= 0 && (storyItem = wa8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (a87.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    mhb mhbVar2 = (mhb) nhbVar.G0.c;
                    f = 1.0f;
                    if (((int) (mhbVar2.seek((x2 - this.o0) / gl.M(220.0f), j) * 10.0f)) != ((int) (mhbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.S0.invalidate();
                    this.o0 = x2;
                    if (abs > abs2 && !nhbVar.l0 && !nhbVar.h0 && abs > gl.e * 2.0f) {
                        nhbVar.h0 = true;
                    }
                    if (!nhbVar.k0 && !nhbVar.l0 && !nhbVar.y && nhbVar.i0) {
                        if (abs > abs2 && abs > gl.e * 2.0f) {
                            nhbVar.k0 = true;
                            currentPeerView = nhbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.f0();
                                if (!currentPeerView.E1.f && (currentPeerView.s1 || (currentPeerView.t1 && currentPeerView.r3))) {
                                    z = true;
                                    nhbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || nhbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.S2 || currentPeerView.E1.a == null || nhbVar.u1 != null) ? false : true;
                                    nhbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        nhbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        nhbVar.m();
                                    }
                                    nhbVar.a0 = 0.0f;
                                    ubbVar = nhbVar.n1;
                                    if (ubbVar != null) {
                                        gl.r(ubbVar);
                                        nhbVar.n1.run();
                                        nhbVar.n1 = null;
                                    }
                                    gl.r(fa8Var);
                                }
                            }
                            z = false;
                            nhbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || nhbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            nhbVar.d0 = z2;
                            if (z2) {
                                nhbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            nhbVar.a0 = 0.0f;
                            ubbVar = nhbVar.n1;
                            if (ubbVar != null) {
                            }
                            gl.r(fa8Var);
                        }
                        nhbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                nhbVar.h0 = true;
            }
            if (!nhbVar.k0) {
                if (abs > abs2) {
                    nhbVar.k0 = true;
                    currentPeerView = nhbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    nhbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || nhbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    nhbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    nhbVar.a0 = 0.0f;
                    ubbVar = nhbVar.n1;
                    if (ubbVar != null) {
                    }
                    gl.r(fa8Var);
                }
                nhbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                gl.r(fa8Var);
                ubb ubbVar3 = nhbVar.n1;
                if (ubbVar3 != null) {
                    gl.r(ubbVar3);
                    nhbVar.n1 = null;
                }
                nhbVar.O(false);
                nhbVar.h0 = false;
                nhbVar.l0 = false;
                m30 m30Var2 = nhbVar.G0;
                if (m30Var2 != null && (mhbVar = (mhb) m30Var2.c) != null) {
                    mhbVar.setSeeking(false);
                }
                xa8 w2 = nhbVar.w();
                if (w2 != null && (k98Var = w2.B0) != null) {
                    k98Var.setAllowTouches(true);
                }
            }
        }
        b9a b9aVar = nhbVar.x;
        boolean z3 = b9aVar != null && b9aVar.f == f;
        if (!nhbVar.k0 && !z3) {
            nhbVar.j0.onTouchEvent(motionEvent);
        }
        return nhbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        nhb nhbVar = this.y0;
        ((FrameLayout.LayoutParams) nhbVar.d1.getLayoutParams()).topMargin = gl.m - gl.M(2.0f);
        nhbVar.d1.getLayoutParams().height = gl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k98 k98Var;
        int action = motionEvent.getAction();
        nhb nhbVar = this.y0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            nhbVar.k0 = false;
            nhbVar.O(false);
            if (nhbVar.W >= 1.0f) {
                nhbVar.o(true);
            } else if (!nhbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nhbVar.X, 0.0f);
                nhbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ygb(this, b));
                nhbVar.H.addListener(new zgb(this, b));
                nhbVar.H.setDuration(150L);
                nhbVar.H.setInterpolator(q53.f);
                nhbVar.H.start();
            }
            xa8 w = nhbVar.w();
            if (w != null && (k98Var = w.B0) != null) {
                k98Var.setAllowTouches(true);
            }
        }
        if (!nhbVar.k0 && !nhbVar.y && nhbVar.a0 == 0.0f && ((nhbVar.f0 == 0.0f || (!nhbVar.g0 && !nhbVar.h0)) && !nhbVar.j1)) {
            return false;
        }
        nhbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
