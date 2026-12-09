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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class nkb extends hva {
    public float T;
    public float U;
    public float V;
    public final float[] W;
    final Path a0;
    public final RectF b0;
    public final RectF c0;
    public final RectF d0;
    public final RectF e0;
    public final RectF f0;
    public final SparseArray g0;
    public final /* synthetic */ e h0;
    public final /* synthetic */ zkb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nkb(zkb zkbVar, Context context, e eVar) {
        super(context, null);
        this.i0 = zkbVar;
        this.h0 = eVar;
        this.W = new float[8];
        this.a0 = new Path();
        this.b0 = new RectF();
        this.c0 = new RectF();
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new SparseArray();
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
        fe8 fe8Var;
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
        efb efbVar;
        float f12;
        Paint paint;
        View view;
        efb efbVar2;
        ukb ukbVar;
        tkb tkbVar;
        ie8 currentPeerView;
        od8 od8Var;
        efb efbVar3;
        byte b;
        ie8 w;
        na9 na9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        zkb zkbVar = this.i0;
        RectF rectF4 = zkbVar.U;
        wkb wkbVar = zkbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(vo2.o(-16777216, (int) ((((1.0f - zkbVar.W) * 0.5f) + 0.5f) * zkbVar.V * 255.0f)));
        int i3 = 0;
        if (zkbVar.b) {
            boolean z3 = (1.0f - zkbVar.W) * zkbVar.V == 1.0f;
            if (zkbVar.K0 != z3) {
                zkbVar.K0 = z3;
                e eVar = this.h0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        ie8 currentPeerView2 = zkbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.f0;
        RectF rectF6 = this.e0;
        if (currentPeerView2 != null) {
            fe8 fe8Var2 = currentPeerView2.O0;
            if (zkbVar.V0) {
                fe8Var2.a.getImageReceiver().v0(zkbVar.V == 1.0f, true);
            } else {
                fe8Var2.a.getImageReceiver().v0(true, false);
            }
            if (zkbVar.h1) {
                zkbVar.h1 = false;
                View view2 = fe8Var2.a;
                uc0 uc0Var = fe8Var2.a;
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
                        if (view2.getParent() != zkbVar.o0) {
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
                rectF6.set(f15, f16, uc0Var.getMeasuredWidth() + f15, uc0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.C0.getTop() + currentPeerView2.getTop(), zkbVar.w.getMeasuredWidth(), zkbVar.w.getMeasuredHeight());
                zkbVar.w.getMatrix().mapRect(rectF6);
                zkbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            fe8Var = fe8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            fe8Var = null;
        }
        zkbVar.d1.setAlpha(f - zkbVar.W);
        if (zkbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(zkbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        zkbVar.o0.setHorizontalProgressToDismiss((zkbVar.Y / zkbVar.w.getMeasuredWidth()) * zkbVar.V);
        if (zkbVar.O != 0.0f || zkbVar.P != 0.0f) {
            float f18 = zkbVar.V;
            if (f18 != 1.0f) {
                if (zkbVar.H0 && zkbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(j07.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    zkbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    zkbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!zkbVar.H0 || wkbVar == null || wkbVar.c == null) {
                    rectF = rectF6;
                } else {
                    okb okbVar = zkbVar.w;
                    rectF = rectF6;
                    okbVar.setAlpha(okbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                okb okbVar2 = zkbVar.w;
                float left = (zkbVar.O - okbVar2.getLeft()) - (zkbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = zkbVar.V;
                okbVar2.setTranslationX((zkbVar.Y * f19) + ((1.0f - f19) * left));
                okb okbVar3 = zkbVar.w;
                float top = (zkbVar.P - okbVar3.getTop()) - (zkbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = zkbVar.V;
                okbVar3.setTranslationY((zkbVar.X * f20) + ((1.0f - f20) * top));
                float U1 = bm.U1(zkbVar.S / zkbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                zkbVar.w.setScaleX(U1);
                zkbVar.w.setScaleY(U1);
                this.a0.rewind();
                float f21 = zkbVar.O;
                float f22 = zkbVar.S / 2.0f;
                float f23 = zkbVar.P;
                float f24 = zkbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.b0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = zkbVar.H0;
                RectF rectF8 = this.c0;
                if (z4 && zkbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.C0.getTop() + zkbVar.c0, getMeasuredWidth(), getMeasuredHeight() + zkbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (zkbVar.H0 && zkbVar.V0) {
                    rectF7.inset(bm.M(12.0f), bm.M(12.0f));
                }
                float U12 = bm.U1(rectF7.centerX(), rectF8.centerX(), zkbVar.V);
                float U13 = bm.U1(rectF7.centerY(), rectF8.centerY(), zkbVar.V);
                float U14 = bm.U1(rectF7.height(), rectF8.height(), f5);
                float U15 = bm.U1(rectF7.width(), rectF8.width(), f5);
                if (zkbVar.H0 && zkbVar.V0) {
                    rectF7.inset(-bm.M(12.0f), -bm.M(12.0f));
                }
                RectF rectF9 = bm.P;
                float f26 = U15 / 2.0f;
                float f27 = U14 / 2.0f;
                rectF9.set(U12 - f26, U13 - f27, U12 + f26, U13 + f27);
                boolean z5 = zkbVar.V0;
                float[] fArr2 = this.W;
                if (z5) {
                    float U16 = bm.U1(zkbVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = zkbVar.W0;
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
                        this.a0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = zkbVar.Q;
                        if (f7 != f6 && zkbVar.R != f6) {
                            canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - zkbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), zkbVar.R, 1.0f - zkbVar.V));
                        }
                        if (wkbVar == null && (efbVar3 = wkbVar.m) != null && efbVar3.w && zkbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.a0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.d0;
                        if (wkbVar != null || wkbVar.c == null || (currentPeerView = zkbVar.o0.getCurrentPeerView()) == null || (od8Var = currentPeerView.C0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = wkbVar.c.R0;
                            rectF8.set(od8Var.getX() + currentPeerView.getX() + zkbVar.Y + zkbVar.w.getLeft(), od8Var.getY() + currentPeerView.getY() + zkbVar.X + zkbVar.w.getTop(), ((zkbVar.Y + zkbVar.w.getRight()) - (zkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - od8Var.getRight()), ((zkbVar.X + zkbVar.w.getBottom()) - (zkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - od8Var.getBottom()));
                            bm.Y1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = wkbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            wkbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            wkbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            tkb tkbVar2 = wkbVar.f;
                            if (tkbVar2 != null) {
                                tkbVar2.c(f32, canvas2, rectF10, zkbVar.F);
                            }
                            wkbVar.c.h(canvas2, null);
                            ukb ukbVar2 = wkbVar.e;
                            if (ukbVar2 != null) {
                                ukbVar2.l(canvas2, rectF10, f32);
                            }
                            wkbVar.c.v0(z6, false);
                            wkbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (fe8Var == null) {
                            uc0 uc0Var2 = fe8Var.a;
                            float f33 = zkbVar.Y;
                            float f34 = zkbVar.X;
                            if (zkbVar.H0 && zkbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = uc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != zkbVar.o0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, uc0Var2.getMeasuredWidth() + f33, uc0Var2.getMeasuredHeight() + f34);
                            }
                            bm.Y1(zkbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (wkbVar != null && (tkbVar = wkbVar.f) != null) {
                                tkbVar.c(1.0f - f8, canvas2, rectF10, zkbVar.F);
                            }
                            if (zkbVar.V0) {
                                boolean z7 = (wkbVar == null || wkbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (zkbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (zkbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = wkbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), wkbVar.l.x());
                                            ImageReceiver imageReceiver3 = wkbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            wkbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            wkbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - zkbVar.V) * f2), 31);
                                            wkbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            wkbVar.l.v0(z8, false);
                                            wkbVar.l.k0(rectF11);
                                            wkbVar.l.q0(i6);
                                        }
                                        if (wkbVar != null && (ukbVar = wkbVar.e) != null) {
                                            ukbVar.l(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (wkbVar != null && (efbVar2 = wkbVar.m) != null && efbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - bm.M(4.0f), rectF10.top - bm.M(4.0f), rectF10.right + bm.M(4.0f), rectF10.bottom + bm.M(4.0f), dv7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                uc0Var2.getImageReceiver().k0(rectF10);
                                uc0Var2.getImageReceiver().q0((int) bm.U1(rectF10.width() / 2.0f, ((wkbVar == null || wkbVar.b == null) ? null : Integer.valueOf((int) (wkbVar.b.X0[0] * ((!wkbVar.n || (view = wkbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) wkbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - zkbVar.V));
                                uc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? zkbVar.V : 1.0f;
                                if (wkbVar == null || wkbVar.k >= 1.0f || (paint = wkbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, wkbVar.j);
                                    f10 = f8;
                                    f11 = bm.U1(wkbVar.k, f35, f10);
                                }
                                uc0Var2.getImageReceiver().setAlpha(f11);
                                fe8Var.a(zkbVar.V, canvas2, rectF10, !zkb.A1);
                                uc0Var2.getImageReceiver().h(canvas2, null);
                                uc0Var2.getImageReceiver().setAlpha(f35);
                                uc0Var2.getImageReceiver().v0(false, false);
                                if (wkbVar != null && (efbVar = wkbVar.m) != null && efbVar.w) {
                                    RectF rectF12 = bm.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    hfb.k(1.0f - zkbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (zkbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = wkbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), wkbVar.l.x());
                                        ImageReceiver imageReceiver32 = wkbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        wkbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        wkbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - zkbVar.V) * f2), 31);
                                        wkbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        wkbVar.l.v0(z82, false);
                                        wkbVar.l.k0(rectF112);
                                        wkbVar.l.q0(i62);
                                    }
                                    if (wkbVar != null) {
                                        ukbVar.l(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (zkbVar.V != f12) {
                                }
                                if (wkbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (zkbVar.N != null) {
                            float i7 = Utilities.i(zkbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = bm.P;
                                float f36 = zkbVar.O;
                                float f37 = zkbVar.P;
                                rectF13.set(f36, f37, zkbVar.S + f36, zkbVar.T + f37);
                                rectF13.inset(-bm.M(16.0f), -bm.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(zkbVar.L, zkbVar.M);
                                ((yh3) zkbVar.N).G(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (zkb.A1) {
                            ArrayList arrayList = zkbVar.y0;
                            zkbVar.W();
                            zkbVar.V = f9;
                            zkbVar.Q(true);
                            zkbVar.d = false;
                            zkb.x1 = true;
                            zkbVar.c0 = zkbVar.X;
                            if (wkbVar.d != null && (w = zkbVar.w()) != null && (na9Var = w.O0.d) != null) {
                                na9 na9Var2 = wkbVar.d;
                                na9Var.c = na9Var2.c;
                                na9Var.f = na9Var2.f;
                                na9Var.b = na9Var2.b;
                                na9Var.a = System.currentTimeMillis();
                                na9Var.c();
                            }
                            zkbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            zkbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new hkb(zkbVar, (byte) 1));
                            zkbVar.J0.d();
                            okb okbVar4 = zkbVar.w;
                            if (okbVar4 != null) {
                                fo5.c = true;
                                b = 2;
                                okbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            zkbVar.G.addListener(new ikb(zkbVar, b));
                            zkbVar.G.setStartDelay(40L);
                            zkbVar.G.setDuration(250L);
                            zkbVar.G.setInterpolator(t63.f);
                            zkbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            zkb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float X1 = bm.X1(f18, iArr[i], i9);
                    fArr[z] = X1;
                    fArr[i9] = X1;
                    float X12 = bm.X1(f18, zkbVar.W0[z], i9);
                    fArr[3] = X12;
                    fArr[i2] = X12;
                    float X13 = bm.X1(f18, zkbVar.W0[i2], i9);
                    fArr[5] = X13;
                    fArr[4] = X13;
                    float X14 = bm.X1(f18, zkbVar.W0[3], i9);
                    fArr[7] = X14;
                    fArr[6] = X14;
                }
                f6 = 0.0f;
                this.a0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = zkbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - zkbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), zkbVar.R, 1.0f - zkbVar.V));
                }
                if (wkbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.a0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.d0;
                if (wkbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (fe8Var == null) {
                }
                if (zkbVar.N != null) {
                }
                canvas2.restore();
                if (zkb.A1) {
                }
            }
        }
        zkbVar.w.setAlpha(zkbVar.V);
        float f38 = (f3 * 0.15f) + (zkbVar.V * 0.1f) + 0.75f;
        zkbVar.w.setScaleX(f38);
        zkbVar.w.setScaleY(f38);
        zkbVar.w.setTranslationY(zkbVar.X);
        zkbVar.w.setTranslationX(zkbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (zkb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        zkb zkbVar = this.i0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            zkbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        zkbVar.p();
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
        pkb pkbVar;
        int i;
        nc9 nc9Var;
        zkb zkbVar = this.i0;
        float[] fArr = zkbVar.p0;
        ie8 currentPeerView = zkbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            sd8 sd8Var = currentPeerView.k0;
            if (sd8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!sd8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (zkbVar.p1 && currentPeerView != null && (nc9Var = currentPeerView.R2) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.R2.getReactionsWindow() != null && currentPeerView.R2.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.R2.getReactionsWindow().c.getTranslationY());
                currentPeerView.R2.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = bm.Q;
            nc9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            nc9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zkbVar.k0 = false;
            bm.r(zkbVar.b1);
            float f3 = zkbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                zkbVar.H = ofFloat;
                ofFloat.addUpdateListener(new kkb(this, b));
                zkbVar.H.addListener(new lkb(this, b));
                zkbVar.H.setDuration(250L);
                zkbVar.H.setInterpolator(t63.f);
                zkbVar.H.start();
            }
            if (zkbVar.W >= 0.3f) {
                zkbVar.o(true);
            }
            zkbVar.O(false);
            zkbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            zkbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.V;
                lib libVar = currentPeerView.c0;
                od8 od8Var = currentPeerView.C0;
                yl5 yl5Var = currentPeerView.f0;
                if (yl5Var != null && yl5Var.W && libVar != null && !yl5Var.D0.contains(motionEvent.getX() - (currentPeerView.f0.getX() + (od8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.f0.getY() + (od8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(libVar, motionEvent)) {
                    currentPeerView.f0.f(true);
                }
                yl5 yl5Var2 = currentPeerView.g0;
                if (yl5Var2 != null && yl5Var2.W && b6Var != null && !yl5Var2.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (od8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (od8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
            }
            zkbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (zkbVar.y || zkbVar.H0 || zkbVar.I0) ? false : true;
        float f4 = zkbVar.f0;
        SparseArray sparseArray = this.g0;
        if (f4 == 0.0f && !zkbVar.k0 && zkbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (pkbVar = zkbVar.o0).J0) == 0 && pkbVar.L0 == 0.0f && floatValue < 0.0f) || (i == pkbVar.getAdapter().b() - 1 && pkbVar.L0 == 0.0f && floatValue > 0.0f))) || zkbVar.Y != 0.0f) {
                float f5 = zkbVar.Y;
                if (f5 == 0.0f) {
                    zkbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && zkbVar.Z > 0.0f) || (floatValue > 0.0f && zkbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                zkbVar.Y = f5 - floatValue;
                zkbVar.V();
                float f6 = zkbVar.Y;
                if ((f6 > 0.0f && zkbVar.Z < 0.0f) || (f6 < 0.0f && zkbVar.Z > 0.0f)) {
                    zkbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && zkbVar.f0 == 0.0f && !zkbVar.k0 && !zkbVar.L0 && !zkbVar.I0 && zkbVar.o0.G0 != 1) {
                    bm.s1(currentPeerView.C0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    ie8 currentPeerView2 = zkbVar.o0.getCurrentPeerView();
                    currentPeerView2.x2.b(motionEvent, currentPeerView2.C0, null, null, 0);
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
                        if (zkbVar.f0 != 0.0f && !zkbVar.g1 && zkbVar.q0 < bm.M(20.0f)) {
                            zkbVar.k(zkbVar.x.f > 0.5f);
                        }
                        ie8 w = zkbVar.w();
                        if (w != null) {
                            w.k0.w0 = false;
                        }
                    }
                    if (z && !zkbVar.b0) {
                        zkbVar.h();
                    }
                    if (!dispatchTouchEvent && (!zkb.x1 || !zkbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            bm.s1(currentPeerView.C0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ie8 currentPeerView22 = zkbVar.o0.getCurrentPeerView();
            currentPeerView22.x2.b(motionEvent, currentPeerView22.C0, null, null, 0);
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
        if (view == this.i0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zkb zkbVar = this.i0;
        if (zkbVar.b && !zkbVar.c) {
            e eVar = this.h0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new mkb(this));
        dv7.f(zkbVar.h).b(zkbVar, dv7.C5);
        dv7.f(zkbVar.h).b(zkbVar, dv7.A5);
        dv7.f(zkbVar.h).b(zkbVar, dv7.f1);
        dv7.f(zkbVar.h).b(zkbVar, dv7.e1);
        dv7.f(zkbVar.h).b(zkbVar, dv7.B5);
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        zkb zkbVar = this.i0;
        dv7.f(zkbVar.h).n(zkbVar, dv7.C5);
        dv7.f(zkbVar.h).n(zkbVar, dv7.A5);
        dv7.f(zkbVar.h).n(zkbVar, dv7.f1);
        dv7.f(zkbVar.h).n(zkbVar, dv7.e1);
        dv7.f(zkbVar.h).n(zkbVar, dv7.B5);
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
        wc8 wc8Var;
        ykb ykbVar;
        ie8 currentPeerView;
        boolean z;
        boolean z2;
        n7b n7bVar;
        k40 k40Var;
        ie8 currentPeerView2;
        he8 he8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        wc8 wc8Var2;
        zkb zkbVar = this.i0;
        rd8 rd8Var = zkbVar.b1;
        if (motionEvent.getAction() == 0 && zkbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.V = x;
            this.T = x;
            this.U = motionEvent.getY();
            zkbVar.h0 = false;
            zkbVar.g0 = (zkbVar.I0 || zkbVar.v(zkbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            zkbVar.i0 = (zkbVar.I0 || zkbVar.v(zkbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            zkbVar.O(zkbVar.g0 && !zkbVar.m1);
            ie8 w = zkbVar.w();
            if (zkbVar.g0 && w != null && (wc8Var2 = w.l0) != null) {
                wc8Var2.setAllowTouches(false);
            }
            if (zkbVar.g0 && !zkbVar.I0 && zkbVar.m1) {
                n7b n7bVar2 = new n7b((Object) this, (byte) 24);
                zkbVar.n1 = n7bVar2;
                bm.g3(n7bVar2, 150L);
            }
            if (zkbVar.g0 && !zkbVar.y && !zkbVar.I0 && !zkbVar.j1) {
                bm.g3(rd8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.U - motionEvent.getY());
            float abs2 = Math.abs(this.T - motionEvent.getX());
            if (zkbVar.a1 && zkbVar.l0 && !zkbVar.f1 && !zkbVar.k0 && (k40Var = zkbVar.G0) != null && ((ykb) k40Var.c) != null && (currentPeerView2 = zkbVar.o0.getCurrentPeerView()) != null && (he8Var = currentPeerView2.o1) != null && he8Var.b == null && he8Var.e) {
                long j = currentPeerView2.r2;
                if (j <= 0 && (storyItem = he8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (pa7.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    ykb ykbVar2 = (ykb) zkbVar.G0.c;
                    f = 1.0f;
                    if (((int) (ykbVar2.seek((x2 - this.V) / bm.M(220.0f), j) * 10.0f)) != ((int) (ykbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.C0.invalidate();
                    this.V = x2;
                    if (abs > abs2 && !zkbVar.l0 && !zkbVar.h0 && abs > bm.e * 2.0f) {
                        zkbVar.h0 = true;
                    }
                    if (!zkbVar.k0 && !zkbVar.l0 && !zkbVar.y && zkbVar.i0) {
                        if (abs > abs2 && abs > bm.e * 2.0f) {
                            zkbVar.k0 = true;
                            currentPeerView = zkbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.o1.f && (currentPeerView.c1 || (currentPeerView.d1 && currentPeerView.b3))) {
                                    z = true;
                                    zkbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || zkbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.C2 || currentPeerView.o1.a == null || zkbVar.u1 != null) ? false : true;
                                    zkbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        zkbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        zkbVar.m();
                                    }
                                    zkbVar.a0 = 0.0f;
                                    n7bVar = zkbVar.n1;
                                    if (n7bVar != null) {
                                        bm.r(n7bVar);
                                        zkbVar.n1.run();
                                        zkbVar.n1 = null;
                                    }
                                    bm.r(rd8Var);
                                }
                            }
                            z = false;
                            zkbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || zkbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            zkbVar.d0 = z2;
                            if (z2) {
                                zkbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            zkbVar.a0 = 0.0f;
                            n7bVar = zkbVar.n1;
                            if (n7bVar != null) {
                            }
                            bm.r(rd8Var);
                        }
                        zkbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                zkbVar.h0 = true;
            }
            if (!zkbVar.k0) {
                if (abs > abs2) {
                    zkbVar.k0 = true;
                    currentPeerView = zkbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    zkbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || zkbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    zkbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    zkbVar.a0 = 0.0f;
                    n7bVar = zkbVar.n1;
                    if (n7bVar != null) {
                    }
                    bm.r(rd8Var);
                }
                zkbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                bm.r(rd8Var);
                n7b n7bVar3 = zkbVar.n1;
                if (n7bVar3 != null) {
                    bm.r(n7bVar3);
                    zkbVar.n1 = null;
                }
                zkbVar.O(false);
                zkbVar.h0 = false;
                zkbVar.l0 = false;
                k40 k40Var2 = zkbVar.G0;
                if (k40Var2 != null && (ykbVar = (ykb) k40Var2.c) != null) {
                    ykbVar.setSeeking(false);
                }
                ie8 w2 = zkbVar.w();
                if (w2 != null && (wc8Var = w2.l0) != null) {
                    wc8Var.setAllowTouches(true);
                }
            }
        }
        eca ecaVar = zkbVar.x;
        boolean z3 = ecaVar != null && ecaVar.f == f;
        if (!zkbVar.k0 && !z3) {
            zkbVar.j0.onTouchEvent(motionEvent);
        }
        return zkbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zkb zkbVar = this.i0;
        ((FrameLayout.LayoutParams) zkbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        zkbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wc8 wc8Var;
        int action = motionEvent.getAction();
        zkb zkbVar = this.i0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            zkbVar.k0 = false;
            zkbVar.O(false);
            if (zkbVar.W >= 1.0f) {
                zkbVar.o(true);
            } else if (!zkbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(zkbVar.X, 0.0f);
                zkbVar.H = ofFloat;
                ofFloat.addUpdateListener(new kkb(this, b));
                zkbVar.H.addListener(new lkb(this, b));
                zkbVar.H.setDuration(150L);
                zkbVar.H.setInterpolator(t63.f);
                zkbVar.H.start();
            }
            ie8 w = zkbVar.w();
            if (w != null && (wc8Var = w.l0) != null) {
                wc8Var.setAllowTouches(true);
            }
        }
        if (!zkbVar.k0 && !zkbVar.y && zkbVar.a0 == 0.0f && ((zkbVar.f0 == 0.0f || (!zkbVar.g0 && !zkbVar.h0)) && !zkbVar.j1)) {
            return false;
        }
        zkbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.i0.g0 = false;
    }
}
