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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class bmb extends mwa {
    public float U;
    public float V;
    public float W;
    public final float[] a0;
    final Path b0;
    public final RectF c0;
    public final RectF d0;
    public final RectF e0;
    public final RectF f0;
    public final RectF g0;
    public final SparseArray h0;
    public final /* synthetic */ e i0;
    public final /* synthetic */ nmb j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmb(nmb nmbVar, Context context, e eVar) {
        super(context, null);
        this.j0 = nmbVar;
        this.i0 = eVar;
        this.a0 = new float[8];
        this.b0 = new Path();
        this.c0 = new RectF();
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new SparseArray();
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
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        bf8 bf8Var;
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
        ogb ogbVar;
        float f12;
        Paint paint;
        View view;
        ogb ogbVar2;
        imb imbVar;
        hmb hmbVar;
        ef8 currentPeerView;
        ke8 ke8Var;
        ogb ogbVar3;
        byte b;
        ef8 w;
        ib9 ib9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        nmb nmbVar = this.j0;
        RectF rectF4 = nmbVar.U;
        kmb kmbVar = nmbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(hp2.o(-16777216, (int) ((((1.0f - nmbVar.W) * 0.5f) + 0.5f) * nmbVar.V * 255.0f)));
        int i3 = 0;
        if (nmbVar.b) {
            boolean z3 = (1.0f - nmbVar.W) * nmbVar.V == 1.0f;
            if (nmbVar.K0 != z3) {
                nmbVar.K0 = z3;
                e eVar = this.i0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        ef8 currentPeerView2 = nmbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.g0;
        RectF rectF6 = this.f0;
        if (currentPeerView2 != null) {
            bf8 bf8Var2 = currentPeerView2.P0;
            if (nmbVar.V0) {
                bf8Var2.a.getImageReceiver().v0(nmbVar.V == 1.0f, true);
            } else {
                bf8Var2.a.getImageReceiver().v0(true, false);
            }
            if (nmbVar.h1) {
                nmbVar.h1 = false;
                View view2 = bf8Var2.a;
                vc0 vc0Var = bf8Var2.a;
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
                        if (view2.getParent() != nmbVar.o0) {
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
                rectF6.set(f15, f16, vc0Var.getMeasuredWidth() + f15, vc0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.D0.getTop() + currentPeerView2.getTop(), nmbVar.w.getMeasuredWidth(), nmbVar.w.getMeasuredHeight());
                nmbVar.w.getMatrix().mapRect(rectF6);
                nmbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            bf8Var = bf8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            bf8Var = null;
        }
        nmbVar.d1.setAlpha(f - nmbVar.W);
        if (nmbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(nmbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        nmbVar.o0.setHorizontalProgressToDismiss((nmbVar.Y / nmbVar.w.getMeasuredWidth()) * nmbVar.V);
        if (nmbVar.O != 0.0f || nmbVar.P != 0.0f) {
            float f18 = nmbVar.V;
            if (f18 != 1.0f) {
                if (nmbVar.H0 && nmbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(d37.z(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    nmbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    nmbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!nmbVar.H0 || kmbVar == null || kmbVar.c == null) {
                    rectF = rectF6;
                } else {
                    cmb cmbVar = nmbVar.w;
                    rectF = rectF6;
                    cmbVar.setAlpha(cmbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                cmb cmbVar2 = nmbVar.w;
                float left = (nmbVar.O - cmbVar2.getLeft()) - (nmbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = nmbVar.V;
                cmbVar2.setTranslationX((nmbVar.Y * f19) + ((1.0f - f19) * left));
                cmb cmbVar3 = nmbVar.w;
                float top = (nmbVar.P - cmbVar3.getTop()) - (nmbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = nmbVar.V;
                cmbVar3.setTranslationY((nmbVar.X * f20) + ((1.0f - f20) * top));
                float U1 = bm.U1(nmbVar.S / nmbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                nmbVar.w.setScaleX(U1);
                nmbVar.w.setScaleY(U1);
                this.b0.rewind();
                float f21 = nmbVar.O;
                float f22 = nmbVar.S / 2.0f;
                float f23 = nmbVar.P;
                float f24 = nmbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.c0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = nmbVar.H0;
                RectF rectF8 = this.d0;
                if (z4 && nmbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.D0.getTop() + nmbVar.c0, getMeasuredWidth(), getMeasuredHeight() + nmbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (nmbVar.H0 && nmbVar.V0) {
                    rectF7.inset(bm.M(12.0f), bm.M(12.0f));
                }
                float U12 = bm.U1(rectF7.centerX(), rectF8.centerX(), nmbVar.V);
                float U13 = bm.U1(rectF7.centerY(), rectF8.centerY(), nmbVar.V);
                float U14 = bm.U1(rectF7.height(), rectF8.height(), f5);
                float U15 = bm.U1(rectF7.width(), rectF8.width(), f5);
                if (nmbVar.H0 && nmbVar.V0) {
                    rectF7.inset(-bm.M(12.0f), -bm.M(12.0f));
                }
                RectF rectF9 = bm.P;
                float f26 = U15 / 2.0f;
                float f27 = U14 / 2.0f;
                rectF9.set(U12 - f26, U13 - f27, U12 + f26, U13 + f27);
                boolean z5 = nmbVar.V0;
                float[] fArr2 = this.a0;
                if (z5) {
                    float U16 = bm.U1(nmbVar.S / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = U16;
                    fArr[6] = U16;
                    fArr[5] = U16;
                    fArr[4] = U16;
                    fArr[3] = U16;
                    fArr[i2] = U16;
                    fArr[z] = U16;
                    fArr[i] = U16;
                } else {
                    fArr = fArr2;
                    int[] iArr = nmbVar.W0;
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
                        this.b0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = nmbVar.Q;
                        if (f7 != f6 && nmbVar.R != f6) {
                            canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - nmbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), nmbVar.R, 1.0f - nmbVar.V));
                        }
                        if (kmbVar == null && (ogbVar3 = kmbVar.m) != null && ogbVar3.w && nmbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.b0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.e0;
                        if (kmbVar != null || kmbVar.c == null || (currentPeerView = nmbVar.o0.getCurrentPeerView()) == null || (ke8Var = currentPeerView.D0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = kmbVar.c.R0;
                            rectF8.set(ke8Var.getX() + currentPeerView.getX() + nmbVar.Y + nmbVar.w.getLeft(), ke8Var.getY() + currentPeerView.getY() + nmbVar.X + nmbVar.w.getTop(), ((nmbVar.Y + nmbVar.w.getRight()) - (nmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ke8Var.getRight()), ((nmbVar.X + nmbVar.w.getBottom()) - (nmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ke8Var.getBottom()));
                            bm.Y1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = kmbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            kmbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            kmbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            hmb hmbVar2 = kmbVar.f;
                            if (hmbVar2 != null) {
                                hmbVar2.g(f32, canvas2, rectF10, nmbVar.F);
                            }
                            kmbVar.c.h(canvas2, null);
                            imb imbVar2 = kmbVar.e;
                            if (imbVar2 != null) {
                                imbVar2.m(canvas2, rectF10, f32);
                            }
                            kmbVar.c.v0(z6, false);
                            kmbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (bf8Var == null) {
                            vc0 vc0Var2 = bf8Var.a;
                            float f33 = nmbVar.Y;
                            float f34 = nmbVar.X;
                            if (nmbVar.H0 && nmbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = vc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != nmbVar.o0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, vc0Var2.getMeasuredWidth() + f33, vc0Var2.getMeasuredHeight() + f34);
                            }
                            bm.Y1(nmbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (kmbVar != null && (hmbVar = kmbVar.f) != null) {
                                hmbVar.g(1.0f - f8, canvas2, rectF10, nmbVar.F);
                            }
                            if (nmbVar.V0) {
                                boolean z7 = (kmbVar == null || kmbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (nmbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (nmbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = kmbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), kmbVar.l.x());
                                            ImageReceiver imageReceiver3 = kmbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            kmbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            kmbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - nmbVar.V) * f2), 31);
                                            kmbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            kmbVar.l.v0(z8, false);
                                            kmbVar.l.k0(rectF11);
                                            kmbVar.l.q0(i6);
                                        }
                                        if (kmbVar != null && (imbVar = kmbVar.e) != null) {
                                            imbVar.m(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (kmbVar != null && (ogbVar2 = kmbVar.m) != null && ogbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - bm.M(4.0f), rectF10.top - bm.M(4.0f), rectF10.right + bm.M(4.0f), rectF10.bottom + bm.M(4.0f), rv7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                vc0Var2.getImageReceiver().k0(rectF10);
                                vc0Var2.getImageReceiver().q0((int) bm.U1(rectF10.width() / 2.0f, ((kmbVar == null || kmbVar.b == null) ? null : Integer.valueOf((int) (kmbVar.b.X0[0] * ((!kmbVar.n || (view = kmbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) kmbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - nmbVar.V));
                                vc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? nmbVar.V : 1.0f;
                                if (kmbVar == null || kmbVar.k >= 1.0f || (paint = kmbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, kmbVar.j);
                                    f10 = f8;
                                    f11 = bm.U1(kmbVar.k, f35, f10);
                                }
                                vc0Var2.getImageReceiver().setAlpha(f11);
                                bf8Var.a(nmbVar.V, canvas2, rectF10, !nmb.A1);
                                vc0Var2.getImageReceiver().h(canvas2, null);
                                vc0Var2.getImageReceiver().setAlpha(f35);
                                vc0Var2.getImageReceiver().v0(false, false);
                                if (kmbVar != null && (ogbVar = kmbVar.m) != null && ogbVar.w) {
                                    RectF rectF12 = bm.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    rgb.k(1.0f - nmbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (nmbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = kmbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), kmbVar.l.x());
                                        ImageReceiver imageReceiver32 = kmbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        kmbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        kmbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - nmbVar.V) * f2), 31);
                                        kmbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        kmbVar.l.v0(z82, false);
                                        kmbVar.l.k0(rectF112);
                                        kmbVar.l.q0(i62);
                                    }
                                    if (kmbVar != null) {
                                        imbVar.m(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (nmbVar.V != f12) {
                                }
                                if (kmbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (nmbVar.N != null) {
                            float i7 = Utilities.i(nmbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = bm.P;
                                float f36 = nmbVar.O;
                                float f37 = nmbVar.P;
                                rectF13.set(f36, f37, nmbVar.S + f36, nmbVar.T + f37);
                                rectF13.inset(-bm.M(16.0f), -bm.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(nmbVar.L, nmbVar.M);
                                ((ki3) nmbVar.N).I(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (nmb.A1) {
                            ArrayList arrayList = nmbVar.y0;
                            nmbVar.W();
                            nmbVar.V = f9;
                            nmbVar.Q(true);
                            nmbVar.d = false;
                            nmb.x1 = true;
                            nmbVar.c0 = nmbVar.X;
                            if (kmbVar.d != null && (w = nmbVar.w()) != null && (ib9Var = w.P0.d) != null) {
                                ib9 ib9Var2 = kmbVar.d;
                                ib9Var.c = ib9Var2.c;
                                ib9Var.f = ib9Var2.f;
                                ib9Var.b = ib9Var2.b;
                                ib9Var.a = System.currentTimeMillis();
                                ib9Var.c();
                            }
                            nmbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            nmbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new vlb(nmbVar, (byte) 1));
                            nmbVar.J0.d();
                            cmb cmbVar4 = nmbVar.w;
                            if (cmbVar4 != null) {
                                bp5.c = true;
                                b = 2;
                                cmbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            nmbVar.G.addListener(new wlb(nmbVar, b));
                            nmbVar.G.setStartDelay(40L);
                            nmbVar.G.setDuration(250L);
                            nmbVar.G.setInterpolator(f73.f);
                            nmbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            nmb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float X1 = bm.X1(f18, iArr[i], i9);
                    fArr[z] = X1;
                    fArr[i9] = X1;
                    float X12 = bm.X1(f18, nmbVar.W0[z], i9);
                    fArr[3] = X12;
                    fArr[i2] = X12;
                    float X13 = bm.X1(f18, nmbVar.W0[i2], i9);
                    fArr[5] = X13;
                    fArr[4] = X13;
                    float X14 = bm.X1(f18, nmbVar.W0[3], i9);
                    fArr[7] = X14;
                    fArr[6] = X14;
                }
                f6 = 0.0f;
                this.b0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = nmbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - nmbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), nmbVar.R, 1.0f - nmbVar.V));
                }
                if (kmbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.b0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.e0;
                if (kmbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (bf8Var == null) {
                }
                if (nmbVar.N != null) {
                }
                canvas2.restore();
                if (nmb.A1) {
                }
            }
        }
        nmbVar.w.setAlpha(nmbVar.V);
        float f38 = (f3 * 0.15f) + (nmbVar.V * 0.1f) + 0.75f;
        nmbVar.w.setScaleX(f38);
        nmbVar.w.setScaleY(f38);
        nmbVar.w.setTranslationY(nmbVar.X);
        nmbVar.w.setTranslationX(nmbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (nmb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        nmb nmbVar = this.j0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            nmbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        nmbVar.p();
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
        dmb dmbVar;
        int i;
        jd9 jd9Var;
        nmb nmbVar = this.j0;
        float[] fArr = nmbVar.p0;
        ef8 currentPeerView = nmbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            oe8 oe8Var = currentPeerView.l0;
            if (oe8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!oe8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (nmbVar.p1 && currentPeerView != null && (jd9Var = currentPeerView.S2) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.S2.getReactionsWindow() != null && currentPeerView.S2.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.S2.getReactionsWindow().c.getTranslationY());
                currentPeerView.S2.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = bm.Q;
            jd9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            jd9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nmbVar.k0 = false;
            bm.r(nmbVar.b1);
            float f3 = nmbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                nmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ylb(this, b));
                nmbVar.H.addListener(new zlb(this, b));
                nmbVar.H.setDuration(250L);
                nmbVar.H.setInterpolator(f73.f);
                nmbVar.H.start();
            }
            if (nmbVar.W >= 0.3f) {
                nmbVar.o(true);
            }
            nmbVar.O(false);
            nmbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            nmbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                zjb zjbVar = currentPeerView.d0;
                ke8 ke8Var = currentPeerView.D0;
                um5 um5Var = currentPeerView.g0;
                if (um5Var != null && um5Var.W && zjbVar != null && !um5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (ke8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (ke8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(zjbVar, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
                um5 um5Var2 = currentPeerView.h0;
                if (um5Var2 != null && um5Var2.W && b6Var != null && !um5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (ke8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (ke8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            nmbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (nmbVar.y || nmbVar.H0 || nmbVar.I0) ? false : true;
        float f4 = nmbVar.f0;
        SparseArray sparseArray = this.h0;
        if (f4 == 0.0f && !nmbVar.k0 && nmbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (dmbVar = nmbVar.o0).J0) == 0 && dmbVar.L0 == 0.0f && floatValue < 0.0f) || (i == dmbVar.getAdapter().b() - 1 && dmbVar.L0 == 0.0f && floatValue > 0.0f))) || nmbVar.Y != 0.0f) {
                float f5 = nmbVar.Y;
                if (f5 == 0.0f) {
                    nmbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && nmbVar.Z > 0.0f) || (floatValue > 0.0f && nmbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                nmbVar.Y = f5 - floatValue;
                nmbVar.V();
                float f6 = nmbVar.Y;
                if ((f6 > 0.0f && nmbVar.Z < 0.0f) || (f6 < 0.0f && nmbVar.Z > 0.0f)) {
                    nmbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && nmbVar.f0 == 0.0f && !nmbVar.k0 && !nmbVar.L0 && !nmbVar.I0 && nmbVar.o0.G0 != 1) {
                    bm.s1(currentPeerView.D0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    ef8 currentPeerView2 = nmbVar.o0.getCurrentPeerView();
                    currentPeerView2.y2.b(motionEvent, currentPeerView2.D0, null, null, 0);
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
                        if (nmbVar.f0 != 0.0f && !nmbVar.g1 && nmbVar.q0 < bm.M(20.0f)) {
                            nmbVar.k(nmbVar.x.f > 0.5f);
                        }
                        ef8 w = nmbVar.w();
                        if (w != null) {
                            w.l0.w0 = false;
                        }
                    }
                    if (z && !nmbVar.b0) {
                        nmbVar.i();
                    }
                    if (!dispatchTouchEvent && (!nmb.x1 || !nmbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            bm.s1(currentPeerView.D0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ef8 currentPeerView22 = nmbVar.o0.getCurrentPeerView();
            currentPeerView22.y2.b(motionEvent, currentPeerView22.D0, null, null, 0);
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
        if (view == this.j0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // mwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nmb nmbVar = this.j0;
        if (nmbVar.b && !nmbVar.c) {
            e eVar = this.i0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new amb(this));
        rv7.f(nmbVar.h).b(nmbVar, rv7.C5);
        rv7.f(nmbVar.h).b(nmbVar, rv7.A5);
        rv7.f(nmbVar.h).b(nmbVar, rv7.f1);
        rv7.f(nmbVar.h).b(nmbVar, rv7.e1);
        rv7.f(nmbVar.h).b(nmbVar, rv7.B5);
    }

    @Override // mwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        nmb nmbVar = this.j0;
        rv7.f(nmbVar.h).n(nmbVar, rv7.C5);
        rv7.f(nmbVar.h).n(nmbVar, rv7.A5);
        rv7.f(nmbVar.h).n(nmbVar, rv7.f1);
        rv7.f(nmbVar.h).n(nmbVar, rv7.e1);
        rv7.f(nmbVar.h).n(nmbVar, rv7.B5);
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
        sd8 sd8Var;
        mmb mmbVar;
        ef8 currentPeerView;
        boolean z;
        boolean z2;
        x8b x8bVar;
        k40 k40Var;
        ef8 currentPeerView2;
        df8 df8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        sd8 sd8Var2;
        nmb nmbVar = this.j0;
        ne8 ne8Var = nmbVar.b1;
        if (motionEvent.getAction() == 0 && nmbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.W = x;
            this.U = x;
            this.V = motionEvent.getY();
            nmbVar.h0 = false;
            nmbVar.g0 = (nmbVar.I0 || nmbVar.v(nmbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            nmbVar.i0 = (nmbVar.I0 || nmbVar.v(nmbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            nmbVar.O(nmbVar.g0 && !nmbVar.m1);
            ef8 w = nmbVar.w();
            if (nmbVar.g0 && w != null && (sd8Var2 = w.m0) != null) {
                sd8Var2.setAllowTouches(false);
            }
            if (nmbVar.g0 && !nmbVar.I0 && nmbVar.m1) {
                x8b x8bVar2 = new x8b((Object) this, (byte) 25);
                nmbVar.n1 = x8bVar2;
                bm.g3(x8bVar2, 150L);
            }
            if (nmbVar.g0 && !nmbVar.y && !nmbVar.I0 && !nmbVar.j1) {
                bm.g3(ne8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.V - motionEvent.getY());
            float abs2 = Math.abs(this.U - motionEvent.getX());
            if (nmbVar.a1 && nmbVar.l0 && !nmbVar.f1 && !nmbVar.k0 && (k40Var = nmbVar.G0) != null && ((mmb) k40Var.c) != null && (currentPeerView2 = nmbVar.o0.getCurrentPeerView()) != null && (df8Var = currentPeerView2.p1) != null && df8Var.b == null && df8Var.e) {
                long j = currentPeerView2.s2;
                if (j <= 0 && (storyItem = df8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (ab7.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    mmb mmbVar2 = (mmb) nmbVar.G0.c;
                    f = 1.0f;
                    if (((int) (mmbVar2.seek((x2 - this.W) / bm.M(220.0f), j) * 10.0f)) != ((int) (mmbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.D0.invalidate();
                    this.W = x2;
                    if (abs > abs2 && !nmbVar.l0 && !nmbVar.h0 && abs > bm.e * 2.0f) {
                        nmbVar.h0 = true;
                    }
                    if (!nmbVar.k0 && !nmbVar.l0 && !nmbVar.y && nmbVar.i0) {
                        if (abs > abs2 && abs > bm.e * 2.0f) {
                            nmbVar.k0 = true;
                            currentPeerView = nmbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.p1.f && (currentPeerView.d1 || (currentPeerView.e1 && currentPeerView.c3))) {
                                    z = true;
                                    nmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || nmbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.D2 || currentPeerView.p1.a == null || nmbVar.u1 != null) ? false : true;
                                    nmbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        nmbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        nmbVar.m();
                                    }
                                    nmbVar.a0 = 0.0f;
                                    x8bVar = nmbVar.n1;
                                    if (x8bVar != null) {
                                        bm.r(x8bVar);
                                        nmbVar.n1.run();
                                        nmbVar.n1 = null;
                                    }
                                    bm.r(ne8Var);
                                }
                            }
                            z = false;
                            nmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || nmbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            nmbVar.d0 = z2;
                            if (z2) {
                                nmbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            nmbVar.a0 = 0.0f;
                            x8bVar = nmbVar.n1;
                            if (x8bVar != null) {
                            }
                            bm.r(ne8Var);
                        }
                        nmbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                nmbVar.h0 = true;
            }
            if (!nmbVar.k0) {
                if (abs > abs2) {
                    nmbVar.k0 = true;
                    currentPeerView = nmbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    nmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || nmbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    nmbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    nmbVar.a0 = 0.0f;
                    x8bVar = nmbVar.n1;
                    if (x8bVar != null) {
                    }
                    bm.r(ne8Var);
                }
                nmbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                bm.r(ne8Var);
                x8b x8bVar3 = nmbVar.n1;
                if (x8bVar3 != null) {
                    bm.r(x8bVar3);
                    nmbVar.n1 = null;
                }
                nmbVar.O(false);
                nmbVar.h0 = false;
                nmbVar.l0 = false;
                k40 k40Var2 = nmbVar.G0;
                if (k40Var2 != null && (mmbVar = (mmb) k40Var2.c) != null) {
                    mmbVar.setSeeking(false);
                }
                ef8 w2 = nmbVar.w();
                if (w2 != null && (sd8Var = w2.m0) != null) {
                    sd8Var.setAllowTouches(true);
                }
            }
        }
        eda edaVar = nmbVar.x;
        boolean z3 = edaVar != null && edaVar.f == f;
        if (!nmbVar.k0 && !z3) {
            nmbVar.j0.onTouchEvent(motionEvent);
        }
        return nmbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        nmb nmbVar = this.j0;
        ((FrameLayout.LayoutParams) nmbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        nmbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sd8 sd8Var;
        int action = motionEvent.getAction();
        nmb nmbVar = this.j0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            nmbVar.k0 = false;
            nmbVar.O(false);
            if (nmbVar.W >= 1.0f) {
                nmbVar.o(true);
            } else if (!nmbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nmbVar.X, 0.0f);
                nmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ylb(this, b));
                nmbVar.H.addListener(new zlb(this, b));
                nmbVar.H.setDuration(150L);
                nmbVar.H.setInterpolator(f73.f);
                nmbVar.H.start();
            }
            ef8 w = nmbVar.w();
            if (w != null && (sd8Var = w.m0) != null) {
                sd8Var.setAllowTouches(true);
            }
        }
        if (!nmbVar.k0 && !nmbVar.y && nmbVar.a0 == 0.0f && ((nmbVar.f0 == 0.0f || (!nmbVar.g0 && !nmbVar.h0)) && !nmbVar.j1)) {
            return false;
        }
        nmbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
