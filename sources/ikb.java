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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ikb extends bva {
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
    public final /* synthetic */ ukb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ikb(ukb ukbVar, Context context, e eVar) {
        super(context, null);
        this.i0 = ukbVar;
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
        wd8 wd8Var;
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
        zeb zebVar;
        float f12;
        Paint paint;
        View view;
        zeb zebVar2;
        pkb pkbVar;
        okb okbVar;
        zd8 currentPeerView;
        fd8 fd8Var;
        zeb zebVar3;
        byte b;
        zd8 w;
        ea9 ea9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        ukb ukbVar = this.i0;
        RectF rectF4 = ukbVar.U;
        rkb rkbVar = ukbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(vo2.o(-16777216, (int) ((((1.0f - ukbVar.W) * 0.5f) + 0.5f) * ukbVar.V * 255.0f)));
        int i3 = 0;
        if (ukbVar.b) {
            boolean z3 = (1.0f - ukbVar.W) * ukbVar.V == 1.0f;
            if (ukbVar.K0 != z3) {
                ukbVar.K0 = z3;
                e eVar = this.h0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        zd8 currentPeerView2 = ukbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.f0;
        RectF rectF6 = this.e0;
        if (currentPeerView2 != null) {
            wd8 wd8Var2 = currentPeerView2.O0;
            if (ukbVar.V0) {
                wd8Var2.a.getImageReceiver().v0(ukbVar.V == 1.0f, true);
            } else {
                wd8Var2.a.getImageReceiver().v0(true, false);
            }
            if (ukbVar.h1) {
                ukbVar.h1 = false;
                View view2 = wd8Var2.a;
                uc0 uc0Var = wd8Var2.a;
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
                        if (view2.getParent() != ukbVar.o0) {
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
                rectF5.set(0.0f, currentPeerView2.C0.getTop() + currentPeerView2.getTop(), ukbVar.w.getMeasuredWidth(), ukbVar.w.getMeasuredHeight());
                ukbVar.w.getMatrix().mapRect(rectF6);
                ukbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            wd8Var = wd8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            wd8Var = null;
        }
        ukbVar.d1.setAlpha(f - ukbVar.W);
        if (ukbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(ukbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        ukbVar.o0.setHorizontalProgressToDismiss((ukbVar.Y / ukbVar.w.getMeasuredWidth()) * ukbVar.V);
        if (ukbVar.O != 0.0f || ukbVar.P != 0.0f) {
            float f18 = ukbVar.V;
            if (f18 != 1.0f) {
                if (ukbVar.H0 && ukbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(xz6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    ukbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    ukbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!ukbVar.H0 || rkbVar == null || rkbVar.c == null) {
                    rectF = rectF6;
                } else {
                    jkb jkbVar = ukbVar.w;
                    rectF = rectF6;
                    jkbVar.setAlpha(jkbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                jkb jkbVar2 = ukbVar.w;
                float left = (ukbVar.O - jkbVar2.getLeft()) - (ukbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = ukbVar.V;
                jkbVar2.setTranslationX((ukbVar.Y * f19) + ((1.0f - f19) * left));
                jkb jkbVar3 = ukbVar.w;
                float top = (ukbVar.P - jkbVar3.getTop()) - (ukbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = ukbVar.V;
                jkbVar3.setTranslationY((ukbVar.X * f20) + ((1.0f - f20) * top));
                float U1 = am.U1(ukbVar.S / ukbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                ukbVar.w.setScaleX(U1);
                ukbVar.w.setScaleY(U1);
                this.a0.rewind();
                float f21 = ukbVar.O;
                float f22 = ukbVar.S / 2.0f;
                float f23 = ukbVar.P;
                float f24 = ukbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.b0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = ukbVar.H0;
                RectF rectF8 = this.c0;
                if (z4 && ukbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.C0.getTop() + ukbVar.c0, getMeasuredWidth(), getMeasuredHeight() + ukbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (ukbVar.H0 && ukbVar.V0) {
                    rectF7.inset(am.M(12.0f), am.M(12.0f));
                }
                float U12 = am.U1(rectF7.centerX(), rectF8.centerX(), ukbVar.V);
                float U13 = am.U1(rectF7.centerY(), rectF8.centerY(), ukbVar.V);
                float U14 = am.U1(rectF7.height(), rectF8.height(), f5);
                float U15 = am.U1(rectF7.width(), rectF8.width(), f5);
                if (ukbVar.H0 && ukbVar.V0) {
                    rectF7.inset(-am.M(12.0f), -am.M(12.0f));
                }
                RectF rectF9 = am.P;
                float f26 = U15 / 2.0f;
                float f27 = U14 / 2.0f;
                rectF9.set(U12 - f26, U13 - f27, U12 + f26, U13 + f27);
                boolean z5 = ukbVar.V0;
                float[] fArr2 = this.W;
                if (z5) {
                    float U16 = am.U1(ukbVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = ukbVar.W0;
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
                        f7 = ukbVar.Q;
                        if (f7 != f6 && ukbVar.R != f6) {
                            canvas2.clipRect(f6, am.U1(f6, f7, (float) Math.pow(1.0f - ukbVar.V, 0.4000000059604645d)), getMeasuredWidth(), am.U1(getMeasuredHeight(), ukbVar.R, 1.0f - ukbVar.V));
                        }
                        if (rkbVar == null && (zebVar3 = rkbVar.m) != null && zebVar3.w && ukbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.a0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.d0;
                        if (rkbVar != null || rkbVar.c == null || (currentPeerView = ukbVar.o0.getCurrentPeerView()) == null || (fd8Var = currentPeerView.C0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = rkbVar.c.R0;
                            rectF8.set(fd8Var.getX() + currentPeerView.getX() + ukbVar.Y + ukbVar.w.getLeft(), fd8Var.getY() + currentPeerView.getY() + ukbVar.X + ukbVar.w.getTop(), ((ukbVar.Y + ukbVar.w.getRight()) - (ukbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - fd8Var.getRight()), ((ukbVar.X + ukbVar.w.getBottom()) - (ukbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - fd8Var.getBottom()));
                            am.Y1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = rkbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            rkbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            rkbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            okb okbVar2 = rkbVar.f;
                            if (okbVar2 != null) {
                                okbVar2.c(f32, canvas2, rectF10, ukbVar.F);
                            }
                            rkbVar.c.h(canvas2, null);
                            pkb pkbVar2 = rkbVar.e;
                            if (pkbVar2 != null) {
                                pkbVar2.l(canvas2, rectF10, f32);
                            }
                            rkbVar.c.v0(z6, false);
                            rkbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (wd8Var == null) {
                            uc0 uc0Var2 = wd8Var.a;
                            float f33 = ukbVar.Y;
                            float f34 = ukbVar.X;
                            if (ukbVar.H0 && ukbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = uc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != ukbVar.o0) {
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
                            am.Y1(ukbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (rkbVar != null && (okbVar = rkbVar.f) != null) {
                                okbVar.c(1.0f - f8, canvas2, rectF10, ukbVar.F);
                            }
                            if (ukbVar.V0) {
                                boolean z7 = (rkbVar == null || rkbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (ukbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (ukbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = rkbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), rkbVar.l.x());
                                            ImageReceiver imageReceiver3 = rkbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            rkbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            rkbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - ukbVar.V) * f2), 31);
                                            rkbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            rkbVar.l.v0(z8, false);
                                            rkbVar.l.k0(rectF11);
                                            rkbVar.l.q0(i6);
                                        }
                                        if (rkbVar != null && (pkbVar = rkbVar.e) != null) {
                                            pkbVar.l(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (rkbVar != null && (zebVar2 = rkbVar.m) != null && zebVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - am.M(4.0f), rectF10.top - am.M(4.0f), rectF10.right + am.M(4.0f), rectF10.bottom + am.M(4.0f), ru7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                uc0Var2.getImageReceiver().k0(rectF10);
                                uc0Var2.getImageReceiver().q0((int) am.U1(rectF10.width() / 2.0f, ((rkbVar == null || rkbVar.b == null) ? null : Integer.valueOf((int) (rkbVar.b.X0[0] * ((!rkbVar.n || (view = rkbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) rkbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - ukbVar.V));
                                uc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? ukbVar.V : 1.0f;
                                if (rkbVar == null || rkbVar.k >= 1.0f || (paint = rkbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, rkbVar.j);
                                    f10 = f8;
                                    f11 = am.U1(rkbVar.k, f35, f10);
                                }
                                uc0Var2.getImageReceiver().setAlpha(f11);
                                wd8Var.a(ukbVar.V, canvas2, rectF10, !ukb.A1);
                                uc0Var2.getImageReceiver().h(canvas2, null);
                                uc0Var2.getImageReceiver().setAlpha(f35);
                                uc0Var2.getImageReceiver().v0(false, false);
                                if (rkbVar != null && (zebVar = rkbVar.m) != null && zebVar.w) {
                                    RectF rectF12 = am.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    cfb.k(1.0f - ukbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (ukbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = rkbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), rkbVar.l.x());
                                        ImageReceiver imageReceiver32 = rkbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        rkbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        rkbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - ukbVar.V) * f2), 31);
                                        rkbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        rkbVar.l.v0(z82, false);
                                        rkbVar.l.k0(rectF112);
                                        rkbVar.l.q0(i62);
                                    }
                                    if (rkbVar != null) {
                                        pkbVar.l(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (ukbVar.V != f12) {
                                }
                                if (rkbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (ukbVar.N != null) {
                            float i7 = Utilities.i(ukbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = am.P;
                                float f36 = ukbVar.O;
                                float f37 = ukbVar.P;
                                rectF13.set(f36, f37, ukbVar.S + f36, ukbVar.T + f37);
                                rectF13.inset(-am.M(16.0f), -am.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(ukbVar.L, ukbVar.M);
                                ((xh3) ukbVar.N).F(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (ukb.A1) {
                            ArrayList arrayList = ukbVar.y0;
                            ukbVar.W();
                            ukbVar.V = f9;
                            ukbVar.Q(true);
                            ukbVar.d = false;
                            ukb.x1 = true;
                            ukbVar.c0 = ukbVar.X;
                            if (rkbVar.d != null && (w = ukbVar.w()) != null && (ea9Var = w.O0.d) != null) {
                                ea9 ea9Var2 = rkbVar.d;
                                ea9Var.c = ea9Var2.c;
                                ea9Var.f = ea9Var2.f;
                                ea9Var.b = ea9Var2.b;
                                ea9Var.a = System.currentTimeMillis();
                                ea9Var.c();
                            }
                            ukbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            ukbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new ckb(ukbVar, (byte) 1));
                            ukbVar.J0.d();
                            jkb jkbVar4 = ukbVar.w;
                            if (jkbVar4 != null) {
                                eo5.c = true;
                                b = 2;
                                jkbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            ukbVar.G.addListener(new dkb(ukbVar, b));
                            ukbVar.G.setStartDelay(40L);
                            ukbVar.G.setDuration(250L);
                            ukbVar.G.setInterpolator(r63.f);
                            ukbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            ukb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float X1 = am.X1(f18, iArr[i], i9);
                    fArr[z] = X1;
                    fArr[i9] = X1;
                    float X12 = am.X1(f18, ukbVar.W0[z], i9);
                    fArr[3] = X12;
                    fArr[i2] = X12;
                    float X13 = am.X1(f18, ukbVar.W0[i2], i9);
                    fArr[5] = X13;
                    fArr[4] = X13;
                    float X14 = am.X1(f18, ukbVar.W0[3], i9);
                    fArr[7] = X14;
                    fArr[6] = X14;
                }
                f6 = 0.0f;
                this.a0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = ukbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, am.U1(f6, f7, (float) Math.pow(1.0f - ukbVar.V, 0.4000000059604645d)), getMeasuredWidth(), am.U1(getMeasuredHeight(), ukbVar.R, 1.0f - ukbVar.V));
                }
                if (rkbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.a0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.d0;
                if (rkbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (wd8Var == null) {
                }
                if (ukbVar.N != null) {
                }
                canvas2.restore();
                if (ukb.A1) {
                }
            }
        }
        ukbVar.w.setAlpha(ukbVar.V);
        float f38 = (f3 * 0.15f) + (ukbVar.V * 0.1f) + 0.75f;
        ukbVar.w.setScaleX(f38);
        ukbVar.w.setScaleY(f38);
        ukbVar.w.setTranslationY(ukbVar.X);
        ukbVar.w.setTranslationX(ukbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (ukb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ukb ukbVar = this.i0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            ukbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        ukbVar.p();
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
        kkb kkbVar;
        int i;
        ec9 ec9Var;
        ukb ukbVar = this.i0;
        float[] fArr = ukbVar.p0;
        zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            jd8 jd8Var = currentPeerView.k0;
            if (jd8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!jd8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (ukbVar.p1 && currentPeerView != null && (ec9Var = currentPeerView.R2) != null) {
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
            Rect rect = am.Q;
            ec9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            ec9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ukbVar.k0 = false;
            am.r(ukbVar.b1);
            float f3 = ukbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                ukbVar.H = ofFloat;
                ofFloat.addUpdateListener(new fkb(this, b));
                ukbVar.H.addListener(new gkb(this, b));
                ukbVar.H.setDuration(250L);
                ukbVar.H.setInterpolator(r63.f);
                ukbVar.H.start();
            }
            if (ukbVar.W >= 0.3f) {
                ukbVar.o(true);
            }
            ukbVar.O(false);
            ukbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            ukbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.V;
                fib fibVar = currentPeerView.c0;
                fd8 fd8Var = currentPeerView.C0;
                xl5 xl5Var = currentPeerView.f0;
                if (xl5Var != null && xl5Var.W && fibVar != null && !xl5Var.D0.contains(motionEvent.getX() - (currentPeerView.f0.getX() + (fd8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.f0.getY() + (fd8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(fibVar, motionEvent)) {
                    currentPeerView.f0.f(true);
                }
                xl5 xl5Var2 = currentPeerView.g0;
                if (xl5Var2 != null && xl5Var2.W && b6Var != null && !xl5Var2.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (fd8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (fd8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
            }
            ukbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (ukbVar.y || ukbVar.H0 || ukbVar.I0) ? false : true;
        float f4 = ukbVar.f0;
        SparseArray sparseArray = this.g0;
        if (f4 == 0.0f && !ukbVar.k0 && ukbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (kkbVar = ukbVar.o0).J0) == 0 && kkbVar.L0 == 0.0f && floatValue < 0.0f) || (i == kkbVar.getAdapter().b() - 1 && kkbVar.L0 == 0.0f && floatValue > 0.0f))) || ukbVar.Y != 0.0f) {
                float f5 = ukbVar.Y;
                if (f5 == 0.0f) {
                    ukbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && ukbVar.Z > 0.0f) || (floatValue > 0.0f && ukbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                ukbVar.Y = f5 - floatValue;
                ukbVar.V();
                float f6 = ukbVar.Y;
                if ((f6 > 0.0f && ukbVar.Z < 0.0f) || (f6 < 0.0f && ukbVar.Z > 0.0f)) {
                    ukbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && ukbVar.f0 == 0.0f && !ukbVar.k0 && !ukbVar.L0 && !ukbVar.I0 && ukbVar.o0.G0 != 1) {
                    am.s1(currentPeerView.C0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    zd8 currentPeerView2 = ukbVar.o0.getCurrentPeerView();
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
                        if (ukbVar.f0 != 0.0f && !ukbVar.g1 && ukbVar.q0 < am.M(20.0f)) {
                            ukbVar.k(ukbVar.x.f > 0.5f);
                        }
                        zd8 w = ukbVar.w();
                        if (w != null) {
                            w.k0.w0 = false;
                        }
                    }
                    if (z && !ukbVar.b0) {
                        ukbVar.h();
                    }
                    if (!dispatchTouchEvent && (!ukb.x1 || !ukbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            am.s1(currentPeerView.C0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            zd8 currentPeerView22 = ukbVar.o0.getCurrentPeerView();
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

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ukb ukbVar = this.i0;
        if (ukbVar.b && !ukbVar.c) {
            e eVar = this.h0;
            am.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new hkb(this));
        ru7.f(ukbVar.h).b(ukbVar, ru7.C5);
        ru7.f(ukbVar.h).b(ukbVar, ru7.A5);
        ru7.f(ukbVar.h).b(ukbVar, ru7.f1);
        ru7.f(ukbVar.h).b(ukbVar, ru7.e1);
        ru7.f(ukbVar.h).b(ukbVar, ru7.B5);
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        ukb ukbVar = this.i0;
        ru7.f(ukbVar.h).n(ukbVar, ru7.C5);
        ru7.f(ukbVar.h).n(ukbVar, ru7.A5);
        ru7.f(ukbVar.h).n(ukbVar, ru7.f1);
        ru7.f(ukbVar.h).n(ukbVar, ru7.e1);
        ru7.f(ukbVar.h).n(ukbVar, ru7.B5);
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
        nc8 nc8Var;
        tkb tkbVar;
        zd8 currentPeerView;
        boolean z;
        boolean z2;
        lab labVar;
        k40 k40Var;
        zd8 currentPeerView2;
        yd8 yd8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        nc8 nc8Var2;
        ukb ukbVar = this.i0;
        id8 id8Var = ukbVar.b1;
        if (motionEvent.getAction() == 0 && ukbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.V = x;
            this.T = x;
            this.U = motionEvent.getY();
            ukbVar.h0 = false;
            ukbVar.g0 = (ukbVar.I0 || ukbVar.v(ukbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            ukbVar.i0 = (ukbVar.I0 || ukbVar.v(ukbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            ukbVar.O(ukbVar.g0 && !ukbVar.m1);
            zd8 w = ukbVar.w();
            if (ukbVar.g0 && w != null && (nc8Var2 = w.l0) != null) {
                nc8Var2.setAllowTouches(false);
            }
            if (ukbVar.g0 && !ukbVar.I0 && ukbVar.m1) {
                lab labVar2 = new lab((Object) this, (byte) 22);
                ukbVar.n1 = labVar2;
                am.g3(labVar2, 150L);
            }
            if (ukbVar.g0 && !ukbVar.y && !ukbVar.I0 && !ukbVar.j1) {
                am.g3(id8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.U - motionEvent.getY());
            float abs2 = Math.abs(this.T - motionEvent.getX());
            if (ukbVar.a1 && ukbVar.l0 && !ukbVar.f1 && !ukbVar.k0 && (k40Var = ukbVar.G0) != null && ((tkb) k40Var.c) != null && (currentPeerView2 = ukbVar.o0.getCurrentPeerView()) != null && (yd8Var = currentPeerView2.o1) != null && yd8Var.b == null && yd8Var.e) {
                long j = currentPeerView2.r2;
                if (j <= 0 && (storyItem = yd8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (ca7.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    tkb tkbVar2 = (tkb) ukbVar.G0.c;
                    f = 1.0f;
                    if (((int) (tkbVar2.seek((x2 - this.V) / am.M(220.0f), j) * 10.0f)) != ((int) (tkbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.C0.invalidate();
                    this.V = x2;
                    if (abs > abs2 && !ukbVar.l0 && !ukbVar.h0 && abs > am.e * 2.0f) {
                        ukbVar.h0 = true;
                    }
                    if (!ukbVar.k0 && !ukbVar.l0 && !ukbVar.y && ukbVar.i0) {
                        if (abs > abs2 && abs > am.e * 2.0f) {
                            ukbVar.k0 = true;
                            currentPeerView = ukbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.o1.f && (currentPeerView.c1 || (currentPeerView.d1 && currentPeerView.b3))) {
                                    z = true;
                                    ukbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || ukbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.C2 || currentPeerView.o1.a == null || ukbVar.u1 != null) ? false : true;
                                    ukbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        ukbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        ukbVar.m();
                                    }
                                    ukbVar.a0 = 0.0f;
                                    labVar = ukbVar.n1;
                                    if (labVar != null) {
                                        am.r(labVar);
                                        ukbVar.n1.run();
                                        ukbVar.n1 = null;
                                    }
                                    am.r(id8Var);
                                }
                            }
                            z = false;
                            ukbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || ukbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            ukbVar.d0 = z2;
                            if (z2) {
                                ukbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            ukbVar.a0 = 0.0f;
                            labVar = ukbVar.n1;
                            if (labVar != null) {
                            }
                            am.r(id8Var);
                        }
                        ukbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                ukbVar.h0 = true;
            }
            if (!ukbVar.k0) {
                if (abs > abs2) {
                    ukbVar.k0 = true;
                    currentPeerView = ukbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    ukbVar.m0 = (!z || currentPeerView == null || currentPeerView.d1 || currentPeerView.f1 || ukbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    ukbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    ukbVar.a0 = 0.0f;
                    labVar = ukbVar.n1;
                    if (labVar != null) {
                    }
                    am.r(id8Var);
                }
                ukbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                am.r(id8Var);
                lab labVar3 = ukbVar.n1;
                if (labVar3 != null) {
                    am.r(labVar3);
                    ukbVar.n1 = null;
                }
                ukbVar.O(false);
                ukbVar.h0 = false;
                ukbVar.l0 = false;
                k40 k40Var2 = ukbVar.G0;
                if (k40Var2 != null && (tkbVar = (tkb) k40Var2.c) != null) {
                    tkbVar.setSeeking(false);
                }
                zd8 w2 = ukbVar.w();
                if (w2 != null && (nc8Var = w2.l0) != null) {
                    nc8Var.setAllowTouches(true);
                }
            }
        }
        xba xbaVar = ukbVar.x;
        boolean z3 = xbaVar != null && xbaVar.f == f;
        if (!ukbVar.k0 && !z3) {
            ukbVar.j0.onTouchEvent(motionEvent);
        }
        return ukbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ukb ukbVar = this.i0;
        ((FrameLayout.LayoutParams) ukbVar.d1.getLayoutParams()).topMargin = am.m - am.M(2.0f);
        ukbVar.d1.getLayoutParams().height = am.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nc8 nc8Var;
        int action = motionEvent.getAction();
        ukb ukbVar = this.i0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            ukbVar.k0 = false;
            ukbVar.O(false);
            if (ukbVar.W >= 1.0f) {
                ukbVar.o(true);
            } else if (!ukbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ukbVar.X, 0.0f);
                ukbVar.H = ofFloat;
                ofFloat.addUpdateListener(new fkb(this, b));
                ukbVar.H.addListener(new gkb(this, b));
                ukbVar.H.setDuration(150L);
                ukbVar.H.setInterpolator(r63.f);
                ukbVar.H.start();
            }
            zd8 w = ukbVar.w();
            if (w != null && (nc8Var = w.l0) != null) {
                nc8Var.setAllowTouches(true);
            }
        }
        if (!ukbVar.k0 && !ukbVar.y && ukbVar.a0 == 0.0f && ((ukbVar.f0 == 0.0f || (!ukbVar.g0 && !ukbVar.h0)) && !ukbVar.j1)) {
            return false;
        }
        ukbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.i0.g0 = false;
    }
}
