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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class chb extends wra {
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
    public final /* synthetic */ ohb y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chb(ohb ohbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = ohbVar;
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
    @Override // wra, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        va8 va8Var;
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
        sbb sbbVar;
        float f12;
        Paint paint;
        View view;
        sbb sbbVar2;
        jhb jhbVar;
        ihb ihbVar;
        ya8 currentPeerView;
        da8 da8Var;
        sbb sbbVar3;
        byte b;
        ya8 w;
        y69 y69Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        ohb ohbVar = this.y0;
        RectF rectF4 = ohbVar.U;
        lhb lhbVar = ohbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(yn2.o(-16777216, (int) ((((1.0f - ohbVar.W) * 0.5f) + 0.5f) * ohbVar.V * 255.0f)));
        int i3 = 0;
        if (ohbVar.b) {
            boolean z3 = (1.0f - ohbVar.W) * ohbVar.V == 1.0f;
            if (ohbVar.K0 != z3) {
                ohbVar.K0 = z3;
                e eVar = this.x0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        ya8 currentPeerView2 = ohbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.v0;
        RectF rectF6 = this.u0;
        if (currentPeerView2 != null) {
            va8 va8Var2 = currentPeerView2.e1;
            if (ohbVar.V0) {
                va8Var2.a.getImageReceiver().v0(ohbVar.V == 1.0f, true);
            } else {
                va8Var2.a.getImageReceiver().v0(true, false);
            }
            if (ohbVar.h1) {
                ohbVar.h1 = false;
                View view2 = va8Var2.a;
                wb0 wb0Var = va8Var2.a;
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
                        if (view2.getParent() != ohbVar.o0) {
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
                rectF5.set(0.0f, currentPeerView2.S0.getTop() + currentPeerView2.getTop(), ohbVar.w.getMeasuredWidth(), ohbVar.w.getMeasuredHeight());
                ohbVar.w.getMatrix().mapRect(rectF6);
                ohbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            va8Var = va8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            va8Var = null;
        }
        ohbVar.d1.setAlpha(f - ohbVar.W);
        if (ohbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(ohbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        ohbVar.o0.setHorizontalProgressToDismiss((ohbVar.Y / ohbVar.w.getMeasuredWidth()) * ohbVar.V);
        if (ohbVar.O != 0.0f || ohbVar.P != 0.0f) {
            float f18 = ohbVar.V;
            if (f18 != 1.0f) {
                if (ohbVar.H0 && ohbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(rw6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    ohbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    ohbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!ohbVar.H0 || lhbVar == null || lhbVar.c == null) {
                    rectF = rectF6;
                } else {
                    dhb dhbVar = ohbVar.w;
                    rectF = rectF6;
                    dhbVar.setAlpha(dhbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                dhb dhbVar2 = ohbVar.w;
                float left = (ohbVar.O - dhbVar2.getLeft()) - (ohbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = ohbVar.V;
                dhbVar2.setTranslationX((ohbVar.Y * f19) + ((1.0f - f19) * left));
                dhb dhbVar3 = ohbVar.w;
                float top = (ohbVar.P - dhbVar3.getTop()) - (ohbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = ohbVar.V;
                dhbVar3.setTranslationY((ohbVar.X * f20) + ((1.0f - f20) * top));
                float S1 = gl.S1(ohbVar.S / ohbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                ohbVar.w.setScaleX(S1);
                ohbVar.w.setScaleY(S1);
                this.q0.rewind();
                float f21 = ohbVar.O;
                float f22 = ohbVar.S / 2.0f;
                float f23 = ohbVar.P;
                float f24 = ohbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.r0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = ohbVar.H0;
                RectF rectF8 = this.s0;
                if (z4 && ohbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.S0.getTop() + ohbVar.c0, getMeasuredWidth(), getMeasuredHeight() + ohbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (ohbVar.H0 && ohbVar.V0) {
                    rectF7.inset(gl.M(12.0f), gl.M(12.0f));
                }
                float S12 = gl.S1(rectF7.centerX(), rectF8.centerX(), ohbVar.V);
                float S13 = gl.S1(rectF7.centerY(), rectF8.centerY(), ohbVar.V);
                float S14 = gl.S1(rectF7.height(), rectF8.height(), f5);
                float S15 = gl.S1(rectF7.width(), rectF8.width(), f5);
                if (ohbVar.H0 && ohbVar.V0) {
                    rectF7.inset(-gl.M(12.0f), -gl.M(12.0f));
                }
                RectF rectF9 = gl.P;
                float f26 = S15 / 2.0f;
                float f27 = S14 / 2.0f;
                rectF9.set(S12 - f26, S13 - f27, S12 + f26, S13 + f27);
                boolean z5 = ohbVar.V0;
                float[] fArr2 = this.p0;
                if (z5) {
                    float S16 = gl.S1(ohbVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = ohbVar.W0;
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
                        f7 = ohbVar.Q;
                        if (f7 != f6 && ohbVar.R != f6) {
                            canvas2.clipRect(f6, gl.S1(f6, f7, (float) Math.pow(1.0f - ohbVar.V, 0.4000000059604645d)), getMeasuredWidth(), gl.S1(getMeasuredHeight(), ohbVar.R, 1.0f - ohbVar.V));
                        }
                        if (lhbVar == null && (sbbVar3 = lhbVar.m) != null && sbbVar3.w && ohbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.q0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.t0;
                        if (lhbVar != null || lhbVar.c == null || (currentPeerView = ohbVar.o0.getCurrentPeerView()) == null || (da8Var = currentPeerView.S0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = lhbVar.c.R0;
                            rectF8.set(da8Var.getX() + currentPeerView.getX() + ohbVar.Y + ohbVar.w.getLeft(), da8Var.getY() + currentPeerView.getY() + ohbVar.X + ohbVar.w.getTop(), ((ohbVar.Y + ohbVar.w.getRight()) - (ohbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - da8Var.getRight()), ((ohbVar.X + ohbVar.w.getBottom()) - (ohbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - da8Var.getBottom()));
                            gl.W1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = lhbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            lhbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            lhbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            ihb ihbVar2 = lhbVar.f;
                            if (ihbVar2 != null) {
                                ihbVar2.h(f32, canvas2, rectF10, ohbVar.F);
                            }
                            lhbVar.c.h(canvas2, null);
                            jhb jhbVar2 = lhbVar.e;
                            if (jhbVar2 != null) {
                                jhbVar2.d(canvas2, rectF10, f32);
                            }
                            lhbVar.c.v0(z6, false);
                            lhbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (va8Var == null) {
                            wb0 wb0Var2 = va8Var.a;
                            float f33 = ohbVar.Y;
                            float f34 = ohbVar.X;
                            if (ohbVar.H0 && ohbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = wb0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != ohbVar.o0) {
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
                            gl.W1(ohbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (lhbVar != null && (ihbVar = lhbVar.f) != null) {
                                ihbVar.h(1.0f - f8, canvas2, rectF10, ohbVar.F);
                            }
                            if (ohbVar.V0) {
                                boolean z7 = (lhbVar == null || lhbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (ohbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (ohbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = lhbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), lhbVar.l.x());
                                            ImageReceiver imageReceiver3 = lhbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            lhbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            lhbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - ohbVar.V) * f2), 31);
                                            lhbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            lhbVar.l.v0(z8, false);
                                            lhbVar.l.k0(rectF11);
                                            lhbVar.l.q0(i6);
                                        }
                                        if (lhbVar != null && (jhbVar = lhbVar.e) != null) {
                                            jhbVar.d(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (lhbVar != null && (sbbVar2 = lhbVar.m) != null && sbbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - gl.M(4.0f), rectF10.top - gl.M(4.0f), rectF10.right + gl.M(4.0f), rectF10.bottom + gl.M(4.0f), or7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                wb0Var2.getImageReceiver().k0(rectF10);
                                wb0Var2.getImageReceiver().q0((int) gl.S1(rectF10.width() / 2.0f, ((lhbVar == null || lhbVar.b == null) ? null : Integer.valueOf((int) (lhbVar.b.X0[0] * ((!lhbVar.n || (view = lhbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) lhbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - ohbVar.V));
                                wb0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? ohbVar.V : 1.0f;
                                if (lhbVar == null || lhbVar.k >= 1.0f || (paint = lhbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, lhbVar.j);
                                    f10 = f8;
                                    f11 = gl.S1(lhbVar.k, f35, f10);
                                }
                                wb0Var2.getImageReceiver().setAlpha(f11);
                                va8Var.a(ohbVar.V, canvas2, rectF10, !ohb.A1);
                                wb0Var2.getImageReceiver().h(canvas2, null);
                                wb0Var2.getImageReceiver().setAlpha(f35);
                                wb0Var2.getImageReceiver().v0(false, false);
                                if (lhbVar != null && (sbbVar = lhbVar.m) != null && sbbVar.w) {
                                    RectF rectF12 = gl.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    vbb.k(1.0f - ohbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (ohbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = lhbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), lhbVar.l.x());
                                        ImageReceiver imageReceiver32 = lhbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        lhbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        lhbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - ohbVar.V) * f2), 31);
                                        lhbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        lhbVar.l.v0(z82, false);
                                        lhbVar.l.k0(rectF112);
                                        lhbVar.l.q0(i62);
                                    }
                                    if (lhbVar != null) {
                                        jhbVar.d(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (ohbVar.V != f12) {
                                }
                                if (lhbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (ohbVar.N != null) {
                            float i7 = Utilities.i(ohbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = gl.P;
                                float f36 = ohbVar.O;
                                float f37 = ohbVar.P;
                                rectF13.set(f36, f37, ohbVar.S + f36, ohbVar.T + f37);
                                rectF13.inset(-gl.M(16.0f), -gl.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(ohbVar.L, ohbVar.M);
                                ((tg3) ohbVar.N).H(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (ohb.A1) {
                            ArrayList arrayList = ohbVar.y0;
                            ohbVar.W();
                            ohbVar.V = f9;
                            ohbVar.Q(true);
                            ohbVar.d = false;
                            ohb.x1 = true;
                            ohbVar.c0 = ohbVar.X;
                            if (lhbVar.d != null && (w = ohbVar.w()) != null && (y69Var = w.e1.d) != null) {
                                y69 y69Var2 = lhbVar.d;
                                y69Var.c = y69Var2.c;
                                y69Var.f = y69Var2.f;
                                y69Var.b = y69Var2.b;
                                y69Var.a = System.currentTimeMillis();
                                y69Var.c();
                            }
                            ohbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            ohbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new wgb(ohbVar, (byte) 1));
                            ohbVar.J0.d();
                            dhb dhbVar4 = ohbVar.w;
                            if (dhbVar4 != null) {
                                sl5.c = true;
                                b = 2;
                                dhbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            ohbVar.G.addListener(new xgb(ohbVar, b));
                            ohbVar.G.setStartDelay(40L);
                            ohbVar.G.setDuration(250L);
                            ohbVar.G.setInterpolator(q53.f);
                            ohbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            ohb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float V1 = gl.V1(f18, iArr[i], i9);
                    fArr[z] = V1;
                    fArr[i9] = V1;
                    float V12 = gl.V1(f18, ohbVar.W0[z], i9);
                    fArr[3] = V12;
                    fArr[i2] = V12;
                    float V13 = gl.V1(f18, ohbVar.W0[i2], i9);
                    fArr[5] = V13;
                    fArr[4] = V13;
                    float V14 = gl.V1(f18, ohbVar.W0[3], i9);
                    fArr[7] = V14;
                    fArr[6] = V14;
                }
                f6 = 0.0f;
                this.q0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = ohbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, gl.S1(f6, f7, (float) Math.pow(1.0f - ohbVar.V, 0.4000000059604645d)), getMeasuredWidth(), gl.S1(getMeasuredHeight(), ohbVar.R, 1.0f - ohbVar.V));
                }
                if (lhbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.q0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.t0;
                if (lhbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (va8Var == null) {
                }
                if (ohbVar.N != null) {
                }
                canvas2.restore();
                if (ohb.A1) {
                }
            }
        }
        ohbVar.w.setAlpha(ohbVar.V);
        float f38 = (f3 * 0.15f) + (ohbVar.V * 0.1f) + 0.75f;
        ohbVar.w.setScaleX(f38);
        ohbVar.w.setScaleY(f38);
        ohbVar.w.setTranslationY(ohbVar.X);
        ohbVar.w.setTranslationX(ohbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (ohb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ohb ohbVar = this.y0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            ohbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        ohbVar.p();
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
        ehb ehbVar;
        int i;
        a99 a99Var;
        ohb ohbVar = this.y0;
        float[] fArr = ohbVar.p0;
        ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            ha8 ha8Var = currentPeerView.A0;
            if (ha8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ha8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (ohbVar.p1 && currentPeerView != null && (a99Var = currentPeerView.h3) != null) {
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
            a99Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            a99Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ohbVar.k0 = false;
            gl.r(ohbVar.b1);
            float f3 = ohbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                ohbVar.H = ofFloat;
                ofFloat.addUpdateListener(new zgb(this, b));
                ohbVar.H.addListener(new ahb(this, b));
                ohbVar.H.setDuration(250L);
                ohbVar.H.setInterpolator(q53.f);
                ohbVar.H.start();
            }
            if (ohbVar.W >= 0.3f) {
                ohbVar.o(true);
            }
            ohbVar.O(false);
            ohbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            ohbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                afb afbVar = currentPeerView.s0;
                da8 da8Var = currentPeerView.S0;
                kj5 kj5Var = currentPeerView.v0;
                if (kj5Var != null && kj5Var.W && afbVar != null && !kj5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (da8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (da8Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(afbVar, motionEvent)) {
                    currentPeerView.v0.f(true);
                }
                kj5 kj5Var2 = currentPeerView.w0;
                if (kj5Var2 != null && kj5Var2.W && b6Var != null && !kj5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (da8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (da8Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            ohbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (ohbVar.y || ohbVar.H0 || ohbVar.I0) ? false : true;
        float f4 = ohbVar.f0;
        SparseArray sparseArray = this.w0;
        if (f4 == 0.0f && !ohbVar.k0 && ohbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (ehbVar = ohbVar.o0).J0) == 0 && ehbVar.L0 == 0.0f && floatValue < 0.0f) || (i == ehbVar.getAdapter().b() - 1 && ehbVar.L0 == 0.0f && floatValue > 0.0f))) || ohbVar.Y != 0.0f) {
                float f5 = ohbVar.Y;
                if (f5 == 0.0f) {
                    ohbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && ohbVar.Z > 0.0f) || (floatValue > 0.0f && ohbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                ohbVar.Y = f5 - floatValue;
                ohbVar.V();
                float f6 = ohbVar.Y;
                if ((f6 > 0.0f && ohbVar.Z < 0.0f) || (f6 < 0.0f && ohbVar.Z > 0.0f)) {
                    ohbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && ohbVar.f0 == 0.0f && !ohbVar.k0 && !ohbVar.L0 && !ohbVar.I0 && ohbVar.o0.G0 != 1) {
                    gl.q1(currentPeerView.S0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    ya8 currentPeerView2 = ohbVar.o0.getCurrentPeerView();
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
                        if (ohbVar.f0 != 0.0f && !ohbVar.g1 && ohbVar.q0 < gl.M(20.0f)) {
                            ohbVar.k(ohbVar.x.f > 0.5f);
                        }
                        ya8 w = ohbVar.w();
                        if (w != null) {
                            w.A0.w0 = false;
                        }
                    }
                    if (z && !ohbVar.b0) {
                        ohbVar.h();
                    }
                    if (!dispatchTouchEvent && (!ohb.x1 || !ohbVar.r0)) {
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
            ya8 currentPeerView22 = ohbVar.o0.getCurrentPeerView();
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

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ohb ohbVar = this.y0;
        if (ohbVar.b && !ohbVar.c) {
            e eVar = this.x0;
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new bhb(this));
        or7.f(ohbVar.h).b(ohbVar, or7.A5);
        or7.f(ohbVar.h).b(ohbVar, or7.y5);
        or7.f(ohbVar.h).b(ohbVar, or7.d1);
        or7.f(ohbVar.h).b(ohbVar, or7.c1);
        or7.f(ohbVar.h).b(ohbVar, or7.z5);
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        ohb ohbVar = this.y0;
        or7.f(ohbVar.h).n(ohbVar, or7.A5);
        or7.f(ohbVar.h).n(ohbVar, or7.y5);
        or7.f(ohbVar.h).n(ohbVar, or7.d1);
        or7.f(ohbVar.h).n(ohbVar, or7.c1);
        or7.f(ohbVar.h).n(ohbVar, or7.z5);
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
        l98 l98Var;
        nhb nhbVar;
        ya8 currentPeerView;
        boolean z;
        boolean z2;
        pbb pbbVar;
        m30 m30Var;
        ya8 currentPeerView2;
        xa8 xa8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        l98 l98Var2;
        ohb ohbVar = this.y0;
        ga8 ga8Var = ohbVar.b1;
        if (motionEvent.getAction() == 0 && ohbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.o0 = x;
            this.m0 = x;
            this.n0 = motionEvent.getY();
            ohbVar.h0 = false;
            ohbVar.g0 = (ohbVar.I0 || ohbVar.v(ohbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            ohbVar.i0 = (ohbVar.I0 || ohbVar.v(ohbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            ohbVar.O(ohbVar.g0 && !ohbVar.m1);
            ya8 w = ohbVar.w();
            if (ohbVar.g0 && w != null && (l98Var2 = w.B0) != null) {
                l98Var2.setAllowTouches(false);
            }
            if (ohbVar.g0 && !ohbVar.I0 && ohbVar.m1) {
                pbb pbbVar2 = new pbb(this, (byte) 14);
                ohbVar.n1 = pbbVar2;
                gl.e3(pbbVar2, 150L);
            }
            if (ohbVar.g0 && !ohbVar.y && !ohbVar.I0 && !ohbVar.j1) {
                gl.e3(ga8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.n0 - motionEvent.getY());
            float abs2 = Math.abs(this.m0 - motionEvent.getX());
            if (ohbVar.a1 && ohbVar.l0 && !ohbVar.f1 && !ohbVar.k0 && (m30Var = ohbVar.G0) != null && ((nhb) m30Var.c) != null && (currentPeerView2 = ohbVar.o0.getCurrentPeerView()) != null && (xa8Var = currentPeerView2.E1) != null && xa8Var.b == null && xa8Var.e) {
                long j = currentPeerView2.H2;
                if (j <= 0 && (storyItem = xa8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (z77.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    nhb nhbVar2 = (nhb) ohbVar.G0.c;
                    f = 1.0f;
                    if (((int) (nhbVar2.seek((x2 - this.o0) / gl.M(220.0f), j) * 10.0f)) != ((int) (nhbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.S0.invalidate();
                    this.o0 = x2;
                    if (abs > abs2 && !ohbVar.l0 && !ohbVar.h0 && abs > gl.e * 2.0f) {
                        ohbVar.h0 = true;
                    }
                    if (!ohbVar.k0 && !ohbVar.l0 && !ohbVar.y && ohbVar.i0) {
                        if (abs > abs2 && abs > gl.e * 2.0f) {
                            ohbVar.k0 = true;
                            currentPeerView = ohbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.f0();
                                if (!currentPeerView.E1.f && (currentPeerView.s1 || (currentPeerView.t1 && currentPeerView.r3))) {
                                    z = true;
                                    ohbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || ohbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.S2 || currentPeerView.E1.a == null || ohbVar.u1 != null) ? false : true;
                                    ohbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        ohbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        ohbVar.m();
                                    }
                                    ohbVar.a0 = 0.0f;
                                    pbbVar = ohbVar.n1;
                                    if (pbbVar != null) {
                                        gl.r(pbbVar);
                                        ohbVar.n1.run();
                                        ohbVar.n1 = null;
                                    }
                                    gl.r(ga8Var);
                                }
                            }
                            z = false;
                            ohbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || ohbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            ohbVar.d0 = z2;
                            if (z2) {
                                ohbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            ohbVar.a0 = 0.0f;
                            pbbVar = ohbVar.n1;
                            if (pbbVar != null) {
                            }
                            gl.r(ga8Var);
                        }
                        ohbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                ohbVar.h0 = true;
            }
            if (!ohbVar.k0) {
                if (abs > abs2) {
                    ohbVar.k0 = true;
                    currentPeerView = ohbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    ohbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || ohbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    ohbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    ohbVar.a0 = 0.0f;
                    pbbVar = ohbVar.n1;
                    if (pbbVar != null) {
                    }
                    gl.r(ga8Var);
                }
                ohbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                gl.r(ga8Var);
                pbb pbbVar3 = ohbVar.n1;
                if (pbbVar3 != null) {
                    gl.r(pbbVar3);
                    ohbVar.n1 = null;
                }
                ohbVar.O(false);
                ohbVar.h0 = false;
                ohbVar.l0 = false;
                m30 m30Var2 = ohbVar.G0;
                if (m30Var2 != null && (nhbVar = (nhb) m30Var2.c) != null) {
                    nhbVar.setSeeking(false);
                }
                ya8 w2 = ohbVar.w();
                if (w2 != null && (l98Var = w2.B0) != null) {
                    l98Var.setAllowTouches(true);
                }
            }
        }
        c9a c9aVar = ohbVar.x;
        boolean z3 = c9aVar != null && c9aVar.f == f;
        if (!ohbVar.k0 && !z3) {
            ohbVar.j0.onTouchEvent(motionEvent);
        }
        return ohbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ohb ohbVar = this.y0;
        ((FrameLayout.LayoutParams) ohbVar.d1.getLayoutParams()).topMargin = gl.m - gl.M(2.0f);
        ohbVar.d1.getLayoutParams().height = gl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l98 l98Var;
        int action = motionEvent.getAction();
        ohb ohbVar = this.y0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            ohbVar.k0 = false;
            ohbVar.O(false);
            if (ohbVar.W >= 1.0f) {
                ohbVar.o(true);
            } else if (!ohbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ohbVar.X, 0.0f);
                ohbVar.H = ofFloat;
                ofFloat.addUpdateListener(new zgb(this, b));
                ohbVar.H.addListener(new ahb(this, b));
                ohbVar.H.setDuration(150L);
                ohbVar.H.setInterpolator(q53.f);
                ohbVar.H.start();
            }
            ya8 w = ohbVar.w();
            if (w != null && (l98Var = w.B0) != null) {
                l98Var.setAllowTouches(true);
            }
        }
        if (!ohbVar.k0 && !ohbVar.y && ohbVar.a0 == 0.0f && ((ohbVar.f0 == 0.0f || (!ohbVar.g0 && !ohbVar.h0)) && !ohbVar.j1)) {
            return false;
        }
        ohbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
