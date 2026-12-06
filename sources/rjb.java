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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class rjb extends kua {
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
    public final /* synthetic */ dkb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rjb(dkb dkbVar, Context context, e eVar) {
        super(context, null);
        this.i0 = dkbVar;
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
        ad8 ad8Var;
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
        jeb jebVar;
        float f12;
        Paint paint;
        View view;
        jeb jebVar2;
        yjb yjbVar;
        xjb xjbVar;
        dd8 currentPeerView;
        kc8 kc8Var;
        jeb jebVar3;
        byte b;
        dd8 w;
        i99 i99Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        dkb dkbVar = this.i0;
        RectF rectF4 = dkbVar.U;
        akb akbVar = dkbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(qo2.o(-16777216, (int) ((((1.0f - dkbVar.W) * 0.5f) + 0.5f) * dkbVar.V * 255.0f)));
        int i3 = 0;
        if (dkbVar.b) {
            boolean z3 = (1.0f - dkbVar.W) * dkbVar.V == 1.0f;
            if (dkbVar.K0 != z3) {
                dkbVar.K0 = z3;
                e eVar = this.h0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        dd8 currentPeerView2 = dkbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.f0;
        RectF rectF6 = this.e0;
        if (currentPeerView2 != null) {
            ad8 ad8Var2 = currentPeerView2.O0;
            if (dkbVar.V0) {
                ad8Var2.a.getImageReceiver().v0(dkbVar.V == 1.0f, true);
            } else {
                ad8Var2.a.getImageReceiver().v0(true, false);
            }
            if (dkbVar.h1) {
                dkbVar.h1 = false;
                View view2 = ad8Var2.a;
                pc0 pc0Var = ad8Var2.a;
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
                        if (view2.getParent() != dkbVar.o0) {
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
                rectF6.set(f15, f16, pc0Var.getMeasuredWidth() + f15, pc0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.C0.getTop() + currentPeerView2.getTop(), dkbVar.w.getMeasuredWidth(), dkbVar.w.getMeasuredHeight());
                dkbVar.w.getMatrix().mapRect(rectF6);
                dkbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            ad8Var = ad8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            ad8Var = null;
        }
        dkbVar.d1.setAlpha(f - dkbVar.W);
        if (dkbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(dkbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        dkbVar.o0.setHorizontalProgressToDismiss((dkbVar.Y / dkbVar.w.getMeasuredWidth()) * dkbVar.V);
        if (dkbVar.O != 0.0f || dkbVar.P != 0.0f) {
            float f18 = dkbVar.V;
            if (f18 != 1.0f) {
                if (dkbVar.H0 && dkbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(ez6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    dkbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    dkbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!dkbVar.H0 || akbVar == null || akbVar.c == null) {
                    rectF = rectF6;
                } else {
                    sjb sjbVar = dkbVar.w;
                    rectF = rectF6;
                    sjbVar.setAlpha(sjbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                sjb sjbVar2 = dkbVar.w;
                float left = (dkbVar.O - sjbVar2.getLeft()) - (dkbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = dkbVar.V;
                sjbVar2.setTranslationX((dkbVar.Y * f19) + ((1.0f - f19) * left));
                sjb sjbVar3 = dkbVar.w;
                float top = (dkbVar.P - sjbVar3.getTop()) - (dkbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = dkbVar.V;
                sjbVar3.setTranslationY((dkbVar.X * f20) + ((1.0f - f20) * top));
                float T1 = ul.T1(dkbVar.S / dkbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                dkbVar.w.setScaleX(T1);
                dkbVar.w.setScaleY(T1);
                this.a0.rewind();
                float f21 = dkbVar.O;
                float f22 = dkbVar.S / 2.0f;
                float f23 = dkbVar.P;
                float f24 = dkbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.b0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = dkbVar.H0;
                RectF rectF8 = this.c0;
                if (z4 && dkbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.C0.getTop() + dkbVar.c0, getMeasuredWidth(), getMeasuredHeight() + dkbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (dkbVar.H0 && dkbVar.V0) {
                    rectF7.inset(ul.M(12.0f), ul.M(12.0f));
                }
                float T12 = ul.T1(rectF7.centerX(), rectF8.centerX(), dkbVar.V);
                float T13 = ul.T1(rectF7.centerY(), rectF8.centerY(), dkbVar.V);
                float T14 = ul.T1(rectF7.height(), rectF8.height(), f5);
                float T15 = ul.T1(rectF7.width(), rectF8.width(), f5);
                if (dkbVar.H0 && dkbVar.V0) {
                    rectF7.inset(-ul.M(12.0f), -ul.M(12.0f));
                }
                RectF rectF9 = ul.P;
                float f26 = T15 / 2.0f;
                float f27 = T14 / 2.0f;
                rectF9.set(T12 - f26, T13 - f27, T12 + f26, T13 + f27);
                boolean z5 = dkbVar.V0;
                float[] fArr2 = this.W;
                if (z5) {
                    float T16 = ul.T1(dkbVar.S / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = T16;
                    fArr[6] = T16;
                    fArr[5] = T16;
                    fArr[4] = T16;
                    fArr[3] = T16;
                    fArr[i2] = T16;
                    fArr[z] = T16;
                    fArr[i] = T16;
                } else {
                    fArr = fArr2;
                    int[] iArr = dkbVar.W0;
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
                        f7 = dkbVar.Q;
                        if (f7 != f6 && dkbVar.R != f6) {
                            canvas2.clipRect(f6, ul.T1(f6, f7, (float) Math.pow(1.0f - dkbVar.V, 0.4000000059604645d)), getMeasuredWidth(), ul.T1(getMeasuredHeight(), dkbVar.R, 1.0f - dkbVar.V));
                        }
                        if (akbVar == null && (jebVar3 = akbVar.m) != null && jebVar3.w && dkbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.a0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.d0;
                        if (akbVar != null || akbVar.c == null || (currentPeerView = dkbVar.o0.getCurrentPeerView()) == null || (kc8Var = currentPeerView.C0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = akbVar.c.R0;
                            rectF8.set(kc8Var.getX() + currentPeerView.getX() + dkbVar.Y + dkbVar.w.getLeft(), kc8Var.getY() + currentPeerView.getY() + dkbVar.X + dkbVar.w.getTop(), ((dkbVar.Y + dkbVar.w.getRight()) - (dkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - kc8Var.getRight()), ((dkbVar.X + dkbVar.w.getBottom()) - (dkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - kc8Var.getBottom()));
                            ul.X1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = akbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            akbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            akbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            xjb xjbVar2 = akbVar.f;
                            if (xjbVar2 != null) {
                                xjbVar2.c(f32, canvas2, rectF10, dkbVar.F);
                            }
                            akbVar.c.h(canvas2, null);
                            yjb yjbVar2 = akbVar.e;
                            if (yjbVar2 != null) {
                                yjbVar2.l(canvas2, rectF10, f32);
                            }
                            akbVar.c.v0(z6, false);
                            akbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (ad8Var == null) {
                            pc0 pc0Var2 = ad8Var.a;
                            float f33 = dkbVar.Y;
                            float f34 = dkbVar.X;
                            if (dkbVar.H0 && dkbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = pc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != dkbVar.o0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, pc0Var2.getMeasuredWidth() + f33, pc0Var2.getMeasuredHeight() + f34);
                            }
                            ul.X1(dkbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (akbVar != null && (xjbVar = akbVar.f) != null) {
                                xjbVar.c(1.0f - f8, canvas2, rectF10, dkbVar.F);
                            }
                            if (dkbVar.V0) {
                                boolean z7 = (akbVar == null || akbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (dkbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (dkbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = akbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), akbVar.l.x());
                                            ImageReceiver imageReceiver3 = akbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            akbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            akbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - dkbVar.V) * f2), 31);
                                            akbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            akbVar.l.v0(z8, false);
                                            akbVar.l.k0(rectF11);
                                            akbVar.l.q0(i6);
                                        }
                                        if (akbVar != null && (yjbVar = akbVar.e) != null) {
                                            yjbVar.l(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (akbVar != null && (jebVar2 = akbVar.m) != null && jebVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - ul.M(4.0f), rectF10.top - ul.M(4.0f), rectF10.right + ul.M(4.0f), rectF10.bottom + ul.M(4.0f), yt7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                pc0Var2.getImageReceiver().k0(rectF10);
                                pc0Var2.getImageReceiver().q0((int) ul.T1(rectF10.width() / 2.0f, ((akbVar == null || akbVar.b == null) ? null : Integer.valueOf((int) (akbVar.b.X0[0] * ((!akbVar.n || (view = akbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) akbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - dkbVar.V));
                                pc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? dkbVar.V : 1.0f;
                                if (akbVar == null || akbVar.k >= 1.0f || (paint = akbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, akbVar.j);
                                    f10 = f8;
                                    f11 = ul.T1(akbVar.k, f35, f10);
                                }
                                pc0Var2.getImageReceiver().setAlpha(f11);
                                ad8Var.a(dkbVar.V, canvas2, rectF10, !dkb.A1);
                                pc0Var2.getImageReceiver().h(canvas2, null);
                                pc0Var2.getImageReceiver().setAlpha(f35);
                                pc0Var2.getImageReceiver().v0(false, false);
                                if (akbVar != null && (jebVar = akbVar.m) != null && jebVar.w) {
                                    RectF rectF12 = ul.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    meb.k(1.0f - dkbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (dkbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = akbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), akbVar.l.x());
                                        ImageReceiver imageReceiver32 = akbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        akbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        akbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - dkbVar.V) * f2), 31);
                                        akbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        akbVar.l.v0(z82, false);
                                        akbVar.l.k0(rectF112);
                                        akbVar.l.q0(i62);
                                    }
                                    if (akbVar != null) {
                                        yjbVar.l(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (dkbVar.V != f12) {
                                }
                                if (akbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (dkbVar.N != null) {
                            float i7 = Utilities.i(dkbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = ul.P;
                                float f36 = dkbVar.O;
                                float f37 = dkbVar.P;
                                rectF13.set(f36, f37, dkbVar.S + f36, dkbVar.T + f37);
                                rectF13.inset(-ul.M(16.0f), -ul.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(dkbVar.L, dkbVar.M);
                                ((sh3) dkbVar.N).I(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (dkb.A1) {
                            ArrayList arrayList = dkbVar.y0;
                            dkbVar.W();
                            dkbVar.V = f9;
                            dkbVar.Q(true);
                            dkbVar.d = false;
                            dkb.x1 = true;
                            dkbVar.c0 = dkbVar.X;
                            if (akbVar.d != null && (w = dkbVar.w()) != null && (i99Var = w.O0.d) != null) {
                                i99 i99Var2 = akbVar.d;
                                i99Var.c = i99Var2.c;
                                i99Var.f = i99Var2.f;
                                i99Var.b = i99Var2.b;
                                i99Var.a = System.currentTimeMillis();
                                i99Var.c();
                            }
                            dkbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            dkbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new ljb(dkbVar, (byte) 1));
                            dkbVar.J0.d();
                            sjb sjbVar4 = dkbVar.w;
                            if (sjbVar4 != null) {
                                bn5.c = true;
                                b = 2;
                                sjbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            dkbVar.G.addListener(new mjb(dkbVar, b));
                            dkbVar.G.setStartDelay(40L);
                            dkbVar.G.setDuration(250L);
                            dkbVar.G.setInterpolator(n63.f);
                            dkbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            dkb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float W1 = ul.W1(f18, iArr[i], i9);
                    fArr[z] = W1;
                    fArr[i9] = W1;
                    float W12 = ul.W1(f18, dkbVar.W0[z], i9);
                    fArr[3] = W12;
                    fArr[i2] = W12;
                    float W13 = ul.W1(f18, dkbVar.W0[i2], i9);
                    fArr[5] = W13;
                    fArr[4] = W13;
                    float W14 = ul.W1(f18, dkbVar.W0[3], i9);
                    fArr[7] = W14;
                    fArr[6] = W14;
                }
                f6 = 0.0f;
                this.a0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = dkbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, ul.T1(f6, f7, (float) Math.pow(1.0f - dkbVar.V, 0.4000000059604645d)), getMeasuredWidth(), ul.T1(getMeasuredHeight(), dkbVar.R, 1.0f - dkbVar.V));
                }
                if (akbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.a0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.d0;
                if (akbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (ad8Var == null) {
                }
                if (dkbVar.N != null) {
                }
                canvas2.restore();
                if (dkb.A1) {
                }
            }
        }
        dkbVar.w.setAlpha(dkbVar.V);
        float f38 = (f3 * 0.15f) + (dkbVar.V * 0.1f) + 0.75f;
        dkbVar.w.setScaleX(f38);
        dkbVar.w.setScaleY(f38);
        dkbVar.w.setTranslationY(dkbVar.X);
        dkbVar.w.setTranslationX(dkbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (dkb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        dkb dkbVar = this.i0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            dkbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        dkbVar.p();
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
        tjb tjbVar;
        int i;
        ib9 ib9Var;
        dkb dkbVar = this.i0;
        float[] fArr = dkbVar.p0;
        dd8 currentPeerView = dkbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            oc8 oc8Var = currentPeerView.k0;
            if (oc8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!oc8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (dkbVar.p1 && currentPeerView != null && (ib9Var = currentPeerView.R2) != null) {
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
            Rect rect = ul.Q;
            ib9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            ib9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            dkbVar.k0 = false;
            ul.r(dkbVar.b1);
            float f3 = dkbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                dkbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ojb(this, b));
                dkbVar.H.addListener(new pjb(this, b));
                dkbVar.H.setDuration(250L);
                dkbVar.H.setInterpolator(n63.f);
                dkbVar.H.start();
            }
            if (dkbVar.W >= 0.3f) {
                dkbVar.o(true);
            }
            dkbVar.O(false);
            dkbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            dkbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.V;
                phb phbVar = currentPeerView.c0;
                kc8 kc8Var = currentPeerView.C0;
                uk5 uk5Var = currentPeerView.f0;
                if (uk5Var != null && uk5Var.W && phbVar != null && !uk5Var.D0.contains(motionEvent.getX() - (currentPeerView.f0.getX() + (kc8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.f0.getY() + (kc8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(phbVar, motionEvent)) {
                    currentPeerView.f0.f(true);
                }
                uk5 uk5Var2 = currentPeerView.g0;
                if (uk5Var2 != null && uk5Var2.W && b6Var != null && !uk5Var2.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (kc8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (kc8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
            }
            dkbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (dkbVar.y || dkbVar.H0 || dkbVar.I0) ? false : true;
        float f4 = dkbVar.f0;
        SparseArray sparseArray = this.g0;
        if (f4 == 0.0f && !dkbVar.k0 && dkbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (tjbVar = dkbVar.o0).J0) == 0 && tjbVar.L0 == 0.0f && floatValue < 0.0f) || (i == tjbVar.getAdapter().b() - 1 && tjbVar.L0 == 0.0f && floatValue > 0.0f))) || dkbVar.Y != 0.0f) {
                float f5 = dkbVar.Y;
                if (f5 == 0.0f) {
                    dkbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && dkbVar.Z > 0.0f) || (floatValue > 0.0f && dkbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                dkbVar.Y = f5 - floatValue;
                dkbVar.V();
                float f6 = dkbVar.Y;
                if ((f6 > 0.0f && dkbVar.Z < 0.0f) || (f6 < 0.0f && dkbVar.Z > 0.0f)) {
                    dkbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && dkbVar.f0 == 0.0f && !dkbVar.k0 && !dkbVar.L0 && !dkbVar.I0 && dkbVar.o0.G0 != 1) {
                    ul.r1(currentPeerView.C0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    dd8 currentPeerView2 = dkbVar.o0.getCurrentPeerView();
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
                        if (dkbVar.f0 != 0.0f && !dkbVar.g1 && dkbVar.q0 < ul.M(20.0f)) {
                            dkbVar.k(dkbVar.x.f > 0.5f);
                        }
                        dd8 w = dkbVar.w();
                        if (w != null) {
                            w.k0.w0 = false;
                        }
                    }
                    if (z && !dkbVar.b0) {
                        dkbVar.h();
                    }
                    if (!dispatchTouchEvent && (!dkb.x1 || !dkbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            ul.r1(currentPeerView.C0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            dd8 currentPeerView22 = dkbVar.o0.getCurrentPeerView();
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

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dkb dkbVar = this.i0;
        if (dkbVar.b && !dkbVar.c) {
            e eVar = this.h0;
            ul.X2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new qjb(this));
        yt7.f(dkbVar.h).b(dkbVar, yt7.C5);
        yt7.f(dkbVar.h).b(dkbVar, yt7.A5);
        yt7.f(dkbVar.h).b(dkbVar, yt7.f1);
        yt7.f(dkbVar.h).b(dkbVar, yt7.e1);
        yt7.f(dkbVar.h).b(dkbVar, yt7.B5);
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        dkb dkbVar = this.i0;
        yt7.f(dkbVar.h).n(dkbVar, yt7.C5);
        yt7.f(dkbVar.h).n(dkbVar, yt7.A5);
        yt7.f(dkbVar.h).n(dkbVar, yt7.f1);
        yt7.f(dkbVar.h).n(dkbVar, yt7.e1);
        yt7.f(dkbVar.h).n(dkbVar, yt7.B5);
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
        rb8 rb8Var;
        ckb ckbVar;
        dd8 currentPeerView;
        boolean z;
        boolean z2;
        rcb rcbVar;
        f40 f40Var;
        dd8 currentPeerView2;
        cd8 cd8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        rb8 rb8Var2;
        dkb dkbVar = this.i0;
        nc8 nc8Var = dkbVar.b1;
        if (motionEvent.getAction() == 0 && dkbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.V = x;
            this.T = x;
            this.U = motionEvent.getY();
            dkbVar.h0 = false;
            dkbVar.g0 = (dkbVar.I0 || dkbVar.v(dkbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            dkbVar.i0 = (dkbVar.I0 || dkbVar.v(dkbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            dkbVar.O(dkbVar.g0 && !dkbVar.m1);
            dd8 w = dkbVar.w();
            if (dkbVar.g0 && w != null && (rb8Var2 = w.l0) != null) {
                rb8Var2.setAllowTouches(false);
            }
            if (dkbVar.g0 && !dkbVar.I0 && dkbVar.m1) {
                rcb rcbVar2 = new rcb(this, (byte) 18);
                dkbVar.n1 = rcbVar2;
                ul.f3(rcbVar2, 150L);
            }
            if (dkbVar.g0 && !dkbVar.y && !dkbVar.I0 && !dkbVar.j1) {
                ul.f3(nc8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.U - motionEvent.getY());
            float abs2 = Math.abs(this.T - motionEvent.getX());
            if (dkbVar.a1 && dkbVar.l0 && !dkbVar.f1 && !dkbVar.k0 && (f40Var = dkbVar.G0) != null && ((ckb) f40Var.c) != null && (currentPeerView2 = dkbVar.o0.getCurrentPeerView()) != null && (cd8Var = currentPeerView2.o1) != null && cd8Var.b == null && cd8Var.e) {
                long j = currentPeerView2.r2;
                if (j <= 0 && (storyItem = cd8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (k97.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    ckb ckbVar2 = (ckb) dkbVar.G0.c;
                    f = 1.0f;
                    if (((int) (ckbVar2.seek((x2 - this.V) / ul.M(220.0f), j) * 10.0f)) != ((int) (ckbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.C0.invalidate();
                    this.V = x2;
                    if (abs > abs2 && !dkbVar.l0 && !dkbVar.h0 && abs > ul.e * 2.0f) {
                        dkbVar.h0 = true;
                    }
                    if (!dkbVar.k0 && !dkbVar.l0 && !dkbVar.y && dkbVar.i0) {
                        if (abs > abs2 && abs > ul.e * 2.0f) {
                            dkbVar.k0 = true;
                            currentPeerView = dkbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.o1.f && (currentPeerView.c1 || (currentPeerView.d1 && currentPeerView.b3))) {
                                    z = true;
                                    dkbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || dkbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.C2 || currentPeerView.o1.a == null || dkbVar.u1 != null) ? false : true;
                                    dkbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        dkbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        dkbVar.m();
                                    }
                                    dkbVar.a0 = 0.0f;
                                    rcbVar = dkbVar.n1;
                                    if (rcbVar != null) {
                                        ul.r(rcbVar);
                                        dkbVar.n1.run();
                                        dkbVar.n1 = null;
                                    }
                                    ul.r(nc8Var);
                                }
                            }
                            z = false;
                            dkbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || dkbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            dkbVar.d0 = z2;
                            if (z2) {
                                dkbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            dkbVar.a0 = 0.0f;
                            rcbVar = dkbVar.n1;
                            if (rcbVar != null) {
                            }
                            ul.r(nc8Var);
                        }
                        dkbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                dkbVar.h0 = true;
            }
            if (!dkbVar.k0) {
                if (abs > abs2) {
                    dkbVar.k0 = true;
                    currentPeerView = dkbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    dkbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || dkbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    dkbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    dkbVar.a0 = 0.0f;
                    rcbVar = dkbVar.n1;
                    if (rcbVar != null) {
                    }
                    ul.r(nc8Var);
                }
                dkbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                ul.r(nc8Var);
                rcb rcbVar3 = dkbVar.n1;
                if (rcbVar3 != null) {
                    ul.r(rcbVar3);
                    dkbVar.n1 = null;
                }
                dkbVar.O(false);
                dkbVar.h0 = false;
                dkbVar.l0 = false;
                f40 f40Var2 = dkbVar.G0;
                if (f40Var2 != null && (ckbVar = (ckb) f40Var2.c) != null) {
                    ckbVar.setSeeking(false);
                }
                dd8 w2 = dkbVar.w();
                if (w2 != null && (rb8Var = w2.l0) != null) {
                    rb8Var.setAllowTouches(true);
                }
            }
        }
        kba kbaVar = dkbVar.x;
        boolean z3 = kbaVar != null && kbaVar.f == f;
        if (!dkbVar.k0 && !z3) {
            dkbVar.j0.onTouchEvent(motionEvent);
        }
        return dkbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        dkb dkbVar = this.i0;
        ((FrameLayout.LayoutParams) dkbVar.d1.getLayoutParams()).topMargin = ul.m - ul.M(2.0f);
        dkbVar.d1.getLayoutParams().height = ul.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rb8 rb8Var;
        int action = motionEvent.getAction();
        dkb dkbVar = this.i0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            dkbVar.k0 = false;
            dkbVar.O(false);
            if (dkbVar.W >= 1.0f) {
                dkbVar.o(true);
            } else if (!dkbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(dkbVar.X, 0.0f);
                dkbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ojb(this, b));
                dkbVar.H.addListener(new pjb(this, b));
                dkbVar.H.setDuration(150L);
                dkbVar.H.setInterpolator(n63.f);
                dkbVar.H.start();
            }
            dd8 w = dkbVar.w();
            if (w != null && (rb8Var = w.l0) != null) {
                rb8Var.setAllowTouches(true);
            }
        }
        if (!dkbVar.k0 && !dkbVar.y && dkbVar.a0 == 0.0f && ((dkbVar.f0 == 0.0f || (!dkbVar.g0 && !dkbVar.h0)) && !dkbVar.j1)) {
            return false;
        }
        dkbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.i0.g0 = false;
    }
}
