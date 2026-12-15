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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ulb extends jwa {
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
    public final /* synthetic */ gmb j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ulb(gmb gmbVar, Context context, e eVar) {
        super(context, null);
        this.j0 = gmbVar;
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
        ye8 ye8Var;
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
        lgb lgbVar;
        float f12;
        Paint paint;
        View view;
        lgb lgbVar2;
        bmb bmbVar;
        amb ambVar;
        bf8 currentPeerView;
        he8 he8Var;
        lgb lgbVar3;
        byte b;
        bf8 w;
        fb9 fb9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        gmb gmbVar = this.j0;
        RectF rectF4 = gmbVar.U;
        dmb dmbVar = gmbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(hp2.o(-16777216, (int) ((((1.0f - gmbVar.W) * 0.5f) + 0.5f) * gmbVar.V * 255.0f)));
        int i3 = 0;
        if (gmbVar.b) {
            boolean z3 = (1.0f - gmbVar.W) * gmbVar.V == 1.0f;
            if (gmbVar.K0 != z3) {
                gmbVar.K0 = z3;
                e eVar = this.i0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        bf8 currentPeerView2 = gmbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.g0;
        RectF rectF6 = this.f0;
        if (currentPeerView2 != null) {
            ye8 ye8Var2 = currentPeerView2.P0;
            if (gmbVar.V0) {
                ye8Var2.a.getImageReceiver().v0(gmbVar.V == 1.0f, true);
            } else {
                ye8Var2.a.getImageReceiver().v0(true, false);
            }
            if (gmbVar.h1) {
                gmbVar.h1 = false;
                View view2 = ye8Var2.a;
                vc0 vc0Var = ye8Var2.a;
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
                        if (view2.getParent() != gmbVar.o0) {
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
                rectF5.set(0.0f, currentPeerView2.D0.getTop() + currentPeerView2.getTop(), gmbVar.w.getMeasuredWidth(), gmbVar.w.getMeasuredHeight());
                gmbVar.w.getMatrix().mapRect(rectF6);
                gmbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            ye8Var = ye8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            ye8Var = null;
        }
        gmbVar.d1.setAlpha(f - gmbVar.W);
        if (gmbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(gmbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        gmbVar.o0.setHorizontalProgressToDismiss((gmbVar.Y / gmbVar.w.getMeasuredWidth()) * gmbVar.V);
        if (gmbVar.O != 0.0f || gmbVar.P != 0.0f) {
            float f18 = gmbVar.V;
            if (f18 != 1.0f) {
                if (gmbVar.H0 && gmbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(a37.z(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    gmbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    gmbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!gmbVar.H0 || dmbVar == null || dmbVar.c == null) {
                    rectF = rectF6;
                } else {
                    vlb vlbVar = gmbVar.w;
                    rectF = rectF6;
                    vlbVar.setAlpha(vlbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                vlb vlbVar2 = gmbVar.w;
                float left = (gmbVar.O - vlbVar2.getLeft()) - (gmbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = gmbVar.V;
                vlbVar2.setTranslationX((gmbVar.Y * f19) + ((1.0f - f19) * left));
                vlb vlbVar3 = gmbVar.w;
                float top = (gmbVar.P - vlbVar3.getTop()) - (gmbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = gmbVar.V;
                vlbVar3.setTranslationY((gmbVar.X * f20) + ((1.0f - f20) * top));
                float U1 = bm.U1(gmbVar.S / gmbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                gmbVar.w.setScaleX(U1);
                gmbVar.w.setScaleY(U1);
                this.b0.rewind();
                float f21 = gmbVar.O;
                float f22 = gmbVar.S / 2.0f;
                float f23 = gmbVar.P;
                float f24 = gmbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.c0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = gmbVar.H0;
                RectF rectF8 = this.d0;
                if (z4 && gmbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.D0.getTop() + gmbVar.c0, getMeasuredWidth(), getMeasuredHeight() + gmbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (gmbVar.H0 && gmbVar.V0) {
                    rectF7.inset(bm.M(12.0f), bm.M(12.0f));
                }
                float U12 = bm.U1(rectF7.centerX(), rectF8.centerX(), gmbVar.V);
                float U13 = bm.U1(rectF7.centerY(), rectF8.centerY(), gmbVar.V);
                float U14 = bm.U1(rectF7.height(), rectF8.height(), f5);
                float U15 = bm.U1(rectF7.width(), rectF8.width(), f5);
                if (gmbVar.H0 && gmbVar.V0) {
                    rectF7.inset(-bm.M(12.0f), -bm.M(12.0f));
                }
                RectF rectF9 = bm.P;
                float f26 = U15 / 2.0f;
                float f27 = U14 / 2.0f;
                rectF9.set(U12 - f26, U13 - f27, U12 + f26, U13 + f27);
                boolean z5 = gmbVar.V0;
                float[] fArr2 = this.a0;
                if (z5) {
                    float U16 = bm.U1(gmbVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = gmbVar.W0;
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
                        f7 = gmbVar.Q;
                        if (f7 != f6 && gmbVar.R != f6) {
                            canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - gmbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), gmbVar.R, 1.0f - gmbVar.V));
                        }
                        if (dmbVar == null && (lgbVar3 = dmbVar.m) != null && lgbVar3.w && gmbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.b0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.e0;
                        if (dmbVar != null || dmbVar.c == null || (currentPeerView = gmbVar.o0.getCurrentPeerView()) == null || (he8Var = currentPeerView.D0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = dmbVar.c.R0;
                            rectF8.set(he8Var.getX() + currentPeerView.getX() + gmbVar.Y + gmbVar.w.getLeft(), he8Var.getY() + currentPeerView.getY() + gmbVar.X + gmbVar.w.getTop(), ((gmbVar.Y + gmbVar.w.getRight()) - (gmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - he8Var.getRight()), ((gmbVar.X + gmbVar.w.getBottom()) - (gmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - he8Var.getBottom()));
                            bm.Y1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = dmbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            dmbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            dmbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            amb ambVar2 = dmbVar.f;
                            if (ambVar2 != null) {
                                ambVar2.g(f32, canvas2, rectF10, gmbVar.F);
                            }
                            dmbVar.c.h(canvas2, null);
                            bmb bmbVar2 = dmbVar.e;
                            if (bmbVar2 != null) {
                                bmbVar2.m(canvas2, rectF10, f32);
                            }
                            dmbVar.c.v0(z6, false);
                            dmbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (ye8Var == null) {
                            vc0 vc0Var2 = ye8Var.a;
                            float f33 = gmbVar.Y;
                            float f34 = gmbVar.X;
                            if (gmbVar.H0 && gmbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = vc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != gmbVar.o0) {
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
                            bm.Y1(gmbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (dmbVar != null && (ambVar = dmbVar.f) != null) {
                                ambVar.g(1.0f - f8, canvas2, rectF10, gmbVar.F);
                            }
                            if (gmbVar.V0) {
                                boolean z7 = (dmbVar == null || dmbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (gmbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (gmbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = dmbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), dmbVar.l.x());
                                            ImageReceiver imageReceiver3 = dmbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            dmbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            dmbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - gmbVar.V) * f2), 31);
                                            dmbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            dmbVar.l.v0(z8, false);
                                            dmbVar.l.k0(rectF11);
                                            dmbVar.l.q0(i6);
                                        }
                                        if (dmbVar != null && (bmbVar = dmbVar.e) != null) {
                                            bmbVar.m(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (dmbVar != null && (lgbVar2 = dmbVar.m) != null && lgbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - bm.M(4.0f), rectF10.top - bm.M(4.0f), rectF10.right + bm.M(4.0f), rectF10.bottom + bm.M(4.0f), ov7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                vc0Var2.getImageReceiver().k0(rectF10);
                                vc0Var2.getImageReceiver().q0((int) bm.U1(rectF10.width() / 2.0f, ((dmbVar == null || dmbVar.b == null) ? null : Integer.valueOf((int) (dmbVar.b.X0[0] * ((!dmbVar.n || (view = dmbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) dmbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - gmbVar.V));
                                vc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? gmbVar.V : 1.0f;
                                if (dmbVar == null || dmbVar.k >= 1.0f || (paint = dmbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, dmbVar.j);
                                    f10 = f8;
                                    f11 = bm.U1(dmbVar.k, f35, f10);
                                }
                                vc0Var2.getImageReceiver().setAlpha(f11);
                                ye8Var.a(gmbVar.V, canvas2, rectF10, !gmb.A1);
                                vc0Var2.getImageReceiver().h(canvas2, null);
                                vc0Var2.getImageReceiver().setAlpha(f35);
                                vc0Var2.getImageReceiver().v0(false, false);
                                if (dmbVar != null && (lgbVar = dmbVar.m) != null && lgbVar.w) {
                                    RectF rectF12 = bm.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    ogb.k(1.0f - gmbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (gmbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = dmbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), dmbVar.l.x());
                                        ImageReceiver imageReceiver32 = dmbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        dmbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        dmbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - gmbVar.V) * f2), 31);
                                        dmbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        dmbVar.l.v0(z82, false);
                                        dmbVar.l.k0(rectF112);
                                        dmbVar.l.q0(i62);
                                    }
                                    if (dmbVar != null) {
                                        bmbVar.m(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (gmbVar.V != f12) {
                                }
                                if (dmbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (gmbVar.N != null) {
                            float i7 = Utilities.i(gmbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = bm.P;
                                float f36 = gmbVar.O;
                                float f37 = gmbVar.P;
                                rectF13.set(f36, f37, gmbVar.S + f36, gmbVar.T + f37);
                                rectF13.inset(-bm.M(16.0f), -bm.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(gmbVar.L, gmbVar.M);
                                ((ji3) gmbVar.N).I(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (gmb.A1) {
                            ArrayList arrayList = gmbVar.y0;
                            gmbVar.W();
                            gmbVar.V = f9;
                            gmbVar.Q(true);
                            gmbVar.d = false;
                            gmb.x1 = true;
                            gmbVar.c0 = gmbVar.X;
                            if (dmbVar.d != null && (w = gmbVar.w()) != null && (fb9Var = w.P0.d) != null) {
                                fb9 fb9Var2 = dmbVar.d;
                                fb9Var.c = fb9Var2.c;
                                fb9Var.f = fb9Var2.f;
                                fb9Var.b = fb9Var2.b;
                                fb9Var.a = System.currentTimeMillis();
                                fb9Var.c();
                            }
                            gmbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            gmbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new olb(gmbVar, (byte) 1));
                            gmbVar.J0.d();
                            vlb vlbVar4 = gmbVar.w;
                            if (vlbVar4 != null) {
                                zo5.c = true;
                                b = 2;
                                vlbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            gmbVar.G.addListener(new plb(gmbVar, b));
                            gmbVar.G.setStartDelay(40L);
                            gmbVar.G.setDuration(250L);
                            gmbVar.G.setInterpolator(f73.f);
                            gmbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            gmb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float X1 = bm.X1(f18, iArr[i], i9);
                    fArr[z] = X1;
                    fArr[i9] = X1;
                    float X12 = bm.X1(f18, gmbVar.W0[z], i9);
                    fArr[3] = X12;
                    fArr[i2] = X12;
                    float X13 = bm.X1(f18, gmbVar.W0[i2], i9);
                    fArr[5] = X13;
                    fArr[4] = X13;
                    float X14 = bm.X1(f18, gmbVar.W0[3], i9);
                    fArr[7] = X14;
                    fArr[6] = X14;
                }
                f6 = 0.0f;
                this.b0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = gmbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - gmbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), gmbVar.R, 1.0f - gmbVar.V));
                }
                if (dmbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.b0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.e0;
                if (dmbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (ye8Var == null) {
                }
                if (gmbVar.N != null) {
                }
                canvas2.restore();
                if (gmb.A1) {
                }
            }
        }
        gmbVar.w.setAlpha(gmbVar.V);
        float f38 = (f3 * 0.15f) + (gmbVar.V * 0.1f) + 0.75f;
        gmbVar.w.setScaleX(f38);
        gmbVar.w.setScaleY(f38);
        gmbVar.w.setTranslationY(gmbVar.X);
        gmbVar.w.setTranslationX(gmbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (gmb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        gmb gmbVar = this.j0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            gmbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        gmbVar.p();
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
        wlb wlbVar;
        int i;
        gd9 gd9Var;
        gmb gmbVar = this.j0;
        float[] fArr = gmbVar.p0;
        bf8 currentPeerView = gmbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            le8 le8Var = currentPeerView.l0;
            if (le8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!le8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (gmbVar.p1 && currentPeerView != null && (gd9Var = currentPeerView.S2) != null) {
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
            gd9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            gd9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gmbVar.k0 = false;
            bm.r(gmbVar.b1);
            float f3 = gmbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                gmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new rlb(this, b));
                gmbVar.H.addListener(new slb(this, b));
                gmbVar.H.setDuration(250L);
                gmbVar.H.setInterpolator(f73.f);
                gmbVar.H.start();
            }
            if (gmbVar.W >= 0.3f) {
                gmbVar.o(true);
            }
            gmbVar.O(false);
            gmbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            gmbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                sjb sjbVar = currentPeerView.d0;
                he8 he8Var = currentPeerView.D0;
                sm5 sm5Var = currentPeerView.g0;
                if (sm5Var != null && sm5Var.W && sjbVar != null && !sm5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (he8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (he8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(sjbVar, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
                sm5 sm5Var2 = currentPeerView.h0;
                if (sm5Var2 != null && sm5Var2.W && b6Var != null && !sm5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (he8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (he8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            gmbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (gmbVar.y || gmbVar.H0 || gmbVar.I0) ? false : true;
        float f4 = gmbVar.f0;
        SparseArray sparseArray = this.h0;
        if (f4 == 0.0f && !gmbVar.k0 && gmbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (wlbVar = gmbVar.o0).J0) == 0 && wlbVar.L0 == 0.0f && floatValue < 0.0f) || (i == wlbVar.getAdapter().b() - 1 && wlbVar.L0 == 0.0f && floatValue > 0.0f))) || gmbVar.Y != 0.0f) {
                float f5 = gmbVar.Y;
                if (f5 == 0.0f) {
                    gmbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && gmbVar.Z > 0.0f) || (floatValue > 0.0f && gmbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                gmbVar.Y = f5 - floatValue;
                gmbVar.V();
                float f6 = gmbVar.Y;
                if ((f6 > 0.0f && gmbVar.Z < 0.0f) || (f6 < 0.0f && gmbVar.Z > 0.0f)) {
                    gmbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && gmbVar.f0 == 0.0f && !gmbVar.k0 && !gmbVar.L0 && !gmbVar.I0 && gmbVar.o0.G0 != 1) {
                    bm.s1(currentPeerView.D0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    bf8 currentPeerView2 = gmbVar.o0.getCurrentPeerView();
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
                        if (gmbVar.f0 != 0.0f && !gmbVar.g1 && gmbVar.q0 < bm.M(20.0f)) {
                            gmbVar.k(gmbVar.x.f > 0.5f);
                        }
                        bf8 w = gmbVar.w();
                        if (w != null) {
                            w.l0.w0 = false;
                        }
                    }
                    if (z && !gmbVar.b0) {
                        gmbVar.i();
                    }
                    if (!dispatchTouchEvent && (!gmb.x1 || !gmbVar.r0)) {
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
            bf8 currentPeerView22 = gmbVar.o0.getCurrentPeerView();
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

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gmb gmbVar = this.j0;
        if (gmbVar.b && !gmbVar.c) {
            e eVar = this.i0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new tlb(this));
        ov7.f(gmbVar.h).b(gmbVar, ov7.C5);
        ov7.f(gmbVar.h).b(gmbVar, ov7.A5);
        ov7.f(gmbVar.h).b(gmbVar, ov7.f1);
        ov7.f(gmbVar.h).b(gmbVar, ov7.e1);
        ov7.f(gmbVar.h).b(gmbVar, ov7.B5);
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        gmb gmbVar = this.j0;
        ov7.f(gmbVar.h).n(gmbVar, ov7.C5);
        ov7.f(gmbVar.h).n(gmbVar, ov7.A5);
        ov7.f(gmbVar.h).n(gmbVar, ov7.f1);
        ov7.f(gmbVar.h).n(gmbVar, ov7.e1);
        ov7.f(gmbVar.h).n(gmbVar, ov7.B5);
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
        pd8 pd8Var;
        fmb fmbVar;
        bf8 currentPeerView;
        boolean z;
        boolean z2;
        u8b u8bVar;
        k40 k40Var;
        bf8 currentPeerView2;
        af8 af8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        pd8 pd8Var2;
        gmb gmbVar = this.j0;
        ke8 ke8Var = gmbVar.b1;
        if (motionEvent.getAction() == 0 && gmbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.W = x;
            this.U = x;
            this.V = motionEvent.getY();
            gmbVar.h0 = false;
            gmbVar.g0 = (gmbVar.I0 || gmbVar.v(gmbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            gmbVar.i0 = (gmbVar.I0 || gmbVar.v(gmbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            gmbVar.O(gmbVar.g0 && !gmbVar.m1);
            bf8 w = gmbVar.w();
            if (gmbVar.g0 && w != null && (pd8Var2 = w.m0) != null) {
                pd8Var2.setAllowTouches(false);
            }
            if (gmbVar.g0 && !gmbVar.I0 && gmbVar.m1) {
                u8b u8bVar2 = new u8b((Object) this, (byte) 25);
                gmbVar.n1 = u8bVar2;
                bm.g3(u8bVar2, 150L);
            }
            if (gmbVar.g0 && !gmbVar.y && !gmbVar.I0 && !gmbVar.j1) {
                bm.g3(ke8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.V - motionEvent.getY());
            float abs2 = Math.abs(this.U - motionEvent.getX());
            if (gmbVar.a1 && gmbVar.l0 && !gmbVar.f1 && !gmbVar.k0 && (k40Var = gmbVar.G0) != null && ((fmb) k40Var.c) != null && (currentPeerView2 = gmbVar.o0.getCurrentPeerView()) != null && (af8Var = currentPeerView2.p1) != null && af8Var.b == null && af8Var.e) {
                long j = currentPeerView2.s2;
                if (j <= 0 && (storyItem = af8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (xa7.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    fmb fmbVar2 = (fmb) gmbVar.G0.c;
                    f = 1.0f;
                    if (((int) (fmbVar2.seek((x2 - this.W) / bm.M(220.0f), j) * 10.0f)) != ((int) (fmbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.D0.invalidate();
                    this.W = x2;
                    if (abs > abs2 && !gmbVar.l0 && !gmbVar.h0 && abs > bm.e * 2.0f) {
                        gmbVar.h0 = true;
                    }
                    if (!gmbVar.k0 && !gmbVar.l0 && !gmbVar.y && gmbVar.i0) {
                        if (abs > abs2 && abs > bm.e * 2.0f) {
                            gmbVar.k0 = true;
                            currentPeerView = gmbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.p1.f && (currentPeerView.d1 || (currentPeerView.e1 && currentPeerView.c3))) {
                                    z = true;
                                    gmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || gmbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.D2 || currentPeerView.p1.a == null || gmbVar.u1 != null) ? false : true;
                                    gmbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        gmbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        gmbVar.m();
                                    }
                                    gmbVar.a0 = 0.0f;
                                    u8bVar = gmbVar.n1;
                                    if (u8bVar != null) {
                                        bm.r(u8bVar);
                                        gmbVar.n1.run();
                                        gmbVar.n1 = null;
                                    }
                                    bm.r(ke8Var);
                                }
                            }
                            z = false;
                            gmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || gmbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            gmbVar.d0 = z2;
                            if (z2) {
                                gmbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            gmbVar.a0 = 0.0f;
                            u8bVar = gmbVar.n1;
                            if (u8bVar != null) {
                            }
                            bm.r(ke8Var);
                        }
                        gmbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                gmbVar.h0 = true;
            }
            if (!gmbVar.k0) {
                if (abs > abs2) {
                    gmbVar.k0 = true;
                    currentPeerView = gmbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    gmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || gmbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    gmbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    gmbVar.a0 = 0.0f;
                    u8bVar = gmbVar.n1;
                    if (u8bVar != null) {
                    }
                    bm.r(ke8Var);
                }
                gmbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                bm.r(ke8Var);
                u8b u8bVar3 = gmbVar.n1;
                if (u8bVar3 != null) {
                    bm.r(u8bVar3);
                    gmbVar.n1 = null;
                }
                gmbVar.O(false);
                gmbVar.h0 = false;
                gmbVar.l0 = false;
                k40 k40Var2 = gmbVar.G0;
                if (k40Var2 != null && (fmbVar = (fmb) k40Var2.c) != null) {
                    fmbVar.setSeeking(false);
                }
                bf8 w2 = gmbVar.w();
                if (w2 != null && (pd8Var = w2.m0) != null) {
                    pd8Var.setAllowTouches(true);
                }
            }
        }
        bda bdaVar = gmbVar.x;
        boolean z3 = bdaVar != null && bdaVar.f == f;
        if (!gmbVar.k0 && !z3) {
            gmbVar.j0.onTouchEvent(motionEvent);
        }
        return gmbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gmb gmbVar = this.j0;
        ((FrameLayout.LayoutParams) gmbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        gmbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pd8 pd8Var;
        int action = motionEvent.getAction();
        gmb gmbVar = this.j0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            gmbVar.k0 = false;
            gmbVar.O(false);
            if (gmbVar.W >= 1.0f) {
                gmbVar.o(true);
            } else if (!gmbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gmbVar.X, 0.0f);
                gmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new rlb(this, b));
                gmbVar.H.addListener(new slb(this, b));
                gmbVar.H.setDuration(150L);
                gmbVar.H.setInterpolator(f73.f);
                gmbVar.H.start();
            }
            bf8 w = gmbVar.w();
            if (w != null && (pd8Var = w.m0) != null) {
                pd8Var.setAllowTouches(true);
            }
        }
        if (!gmbVar.k0 && !gmbVar.y && gmbVar.a0 == 0.0f && ((gmbVar.f0 == 0.0f || (!gmbVar.g0 && !gmbVar.h0)) && !gmbVar.j1)) {
            return false;
        }
        gmbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
