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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ijb extends bua {
    public final SparseArray A0;
    public final /* synthetic */ e B0;
    public final /* synthetic */ ujb C0;
    public float q0;
    public float r0;
    public float s0;
    public final float[] t0;
    final Path u0;
    public final RectF v0;
    public final RectF w0;
    public final RectF x0;
    public final RectF y0;
    public final RectF z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijb(ujb ujbVar, Context context, e eVar) {
        super(context, null);
        this.C0 = ujbVar;
        this.B0 = eVar;
        this.t0 = new float[8];
        this.u0 = new Path();
        this.v0 = new RectF();
        this.w0 = new RectF();
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new RectF();
        this.A0 = new SparseArray();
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
    @Override // bua, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        tc8 tc8Var;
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
        aeb aebVar;
        float f12;
        Paint paint;
        View view;
        aeb aebVar2;
        pjb pjbVar;
        ojb ojbVar;
        wc8 currentPeerView;
        dc8 dc8Var;
        aeb aebVar3;
        byte b;
        wc8 x;
        z89 z89Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        ujb ujbVar = this.C0;
        RectF rectF4 = ujbVar.U;
        rjb rjbVar = ujbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(mo2.o(-16777216, (int) ((((1.0f - ujbVar.W) * 0.5f) + 0.5f) * ujbVar.V * 255.0f)));
        int i3 = 0;
        if (ujbVar.b) {
            boolean z3 = (1.0f - ujbVar.W) * ujbVar.V == 1.0f;
            if (ujbVar.K0 != z3) {
                ujbVar.K0 = z3;
                e eVar = this.B0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        wc8 currentPeerView2 = ujbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.z0;
        RectF rectF6 = this.y0;
        if (currentPeerView2 != null) {
            tc8 tc8Var2 = currentPeerView2.i1;
            if (ujbVar.V0) {
                tc8Var2.a.getImageReceiver().v0(ujbVar.V == 1.0f, true);
            } else {
                tc8Var2.a.getImageReceiver().v0(true, false);
            }
            if (ujbVar.h1) {
                ujbVar.h1 = false;
                View view2 = tc8Var2.a;
                kc0 kc0Var = tc8Var2.a;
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
                        if (view2.getParent() != ujbVar.o0) {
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
                rectF6.set(f15, f16, kc0Var.getMeasuredWidth() + f15, kc0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.W0.getTop() + currentPeerView2.getTop(), ujbVar.w.getMeasuredWidth(), ujbVar.w.getMeasuredHeight());
                ujbVar.w.getMatrix().mapRect(rectF6);
                ujbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            tc8Var = tc8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            tc8Var = null;
        }
        ujbVar.d1.setAlpha(f - ujbVar.W);
        if (ujbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(ujbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        ujbVar.o0.setHorizontalProgressToDismiss((ujbVar.Y / ujbVar.w.getMeasuredWidth()) * ujbVar.V);
        if (ujbVar.O != 0.0f || ujbVar.P != 0.0f) {
            float f18 = ujbVar.V;
            if (f18 != 1.0f) {
                if (ujbVar.H0 && ujbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(wx6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    ujbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    ujbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!ujbVar.H0 || rjbVar == null || rjbVar.c == null) {
                    rectF = rectF6;
                } else {
                    jjb jjbVar = ujbVar.w;
                    rectF = rectF6;
                    jjbVar.setAlpha(jjbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                jjb jjbVar2 = ujbVar.w;
                float left = (ujbVar.O - jjbVar2.getLeft()) - (ujbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = ujbVar.V;
                jjbVar2.setTranslationX((ujbVar.Y * f19) + ((1.0f - f19) * left));
                jjb jjbVar3 = ujbVar.w;
                float top = (ujbVar.P - jjbVar3.getTop()) - (ujbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = ujbVar.V;
                jjbVar3.setTranslationY((ujbVar.X * f20) + ((1.0f - f20) * top));
                float T1 = pl.T1(ujbVar.S / ujbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                ujbVar.w.setScaleX(T1);
                ujbVar.w.setScaleY(T1);
                this.u0.rewind();
                float f21 = ujbVar.O;
                float f22 = ujbVar.S / 2.0f;
                float f23 = ujbVar.P;
                float f24 = ujbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.v0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = ujbVar.H0;
                RectF rectF8 = this.w0;
                if (z4 && ujbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.W0.getTop() + ujbVar.c0, getMeasuredWidth(), getMeasuredHeight() + ujbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (ujbVar.H0 && ujbVar.V0) {
                    rectF7.inset(pl.M(12.0f), pl.M(12.0f));
                }
                float T12 = pl.T1(rectF7.centerX(), rectF8.centerX(), ujbVar.V);
                float T13 = pl.T1(rectF7.centerY(), rectF8.centerY(), ujbVar.V);
                float T14 = pl.T1(rectF7.height(), rectF8.height(), f5);
                float T15 = pl.T1(rectF7.width(), rectF8.width(), f5);
                if (ujbVar.H0 && ujbVar.V0) {
                    rectF7.inset(-pl.M(12.0f), -pl.M(12.0f));
                }
                RectF rectF9 = pl.P;
                float f26 = T15 / 2.0f;
                float f27 = T14 / 2.0f;
                rectF9.set(T12 - f26, T13 - f27, T12 + f26, T13 + f27);
                boolean z5 = ujbVar.V0;
                float[] fArr2 = this.t0;
                if (z5) {
                    float T16 = pl.T1(ujbVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = ujbVar.W0;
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
                        this.u0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = ujbVar.Q;
                        if (f7 != f6 && ujbVar.R != f6) {
                            canvas2.clipRect(f6, pl.T1(f6, f7, (float) Math.pow(1.0f - ujbVar.V, 0.4000000059604645d)), getMeasuredWidth(), pl.T1(getMeasuredHeight(), ujbVar.R, 1.0f - ujbVar.V));
                        }
                        if (rjbVar == null && (aebVar3 = rjbVar.m) != null && aebVar3.w && ujbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.u0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.x0;
                        if (rjbVar != null || rjbVar.c == null || (currentPeerView = ujbVar.o0.getCurrentPeerView()) == null || (dc8Var = currentPeerView.W0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = rjbVar.c.R0;
                            rectF8.set(dc8Var.getX() + currentPeerView.getX() + ujbVar.Y + ujbVar.w.getLeft(), dc8Var.getY() + currentPeerView.getY() + ujbVar.X + ujbVar.w.getTop(), ((ujbVar.Y + ujbVar.w.getRight()) - (ujbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - dc8Var.getRight()), ((ujbVar.X + ujbVar.w.getBottom()) - (ujbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - dc8Var.getBottom()));
                            pl.X1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = rjbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            rjbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            rjbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            ojb ojbVar2 = rjbVar.f;
                            if (ojbVar2 != null) {
                                ojbVar2.f(f32, canvas2, rectF10, ujbVar.F);
                            }
                            rjbVar.c.h(canvas2, null);
                            pjb pjbVar2 = rjbVar.e;
                            if (pjbVar2 != null) {
                                pjbVar2.d(canvas2, rectF10, f32);
                            }
                            rjbVar.c.v0(z6, false);
                            rjbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (tc8Var == null) {
                            kc0 kc0Var2 = tc8Var.a;
                            float f33 = ujbVar.Y;
                            float f34 = ujbVar.X;
                            if (ujbVar.H0 && ujbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = kc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != ujbVar.o0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, kc0Var2.getMeasuredWidth() + f33, kc0Var2.getMeasuredHeight() + f34);
                            }
                            pl.X1(ujbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (rjbVar != null && (ojbVar = rjbVar.f) != null) {
                                ojbVar.f(1.0f - f8, canvas2, rectF10, ujbVar.F);
                            }
                            if (ujbVar.V0) {
                                boolean z7 = (rjbVar == null || rjbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (ujbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (ujbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = rjbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), rjbVar.l.x());
                                            ImageReceiver imageReceiver3 = rjbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            rjbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            rjbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - ujbVar.V) * f2), 31);
                                            rjbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            rjbVar.l.v0(z8, false);
                                            rjbVar.l.k0(rectF11);
                                            rjbVar.l.q0(i6);
                                        }
                                        if (rjbVar != null && (pjbVar = rjbVar.e) != null) {
                                            pjbVar.d(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (rjbVar != null && (aebVar2 = rjbVar.m) != null && aebVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - pl.M(4.0f), rectF10.top - pl.M(4.0f), rectF10.right + pl.M(4.0f), rectF10.bottom + pl.M(4.0f), rt7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                kc0Var2.getImageReceiver().k0(rectF10);
                                kc0Var2.getImageReceiver().q0((int) pl.T1(rectF10.width() / 2.0f, ((rjbVar == null || rjbVar.b == null) ? null : Integer.valueOf((int) (rjbVar.b.X0[0] * ((!rjbVar.n || (view = rjbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) rjbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - ujbVar.V));
                                kc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? ujbVar.V : 1.0f;
                                if (rjbVar == null || rjbVar.k >= 1.0f || (paint = rjbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, rjbVar.j);
                                    f10 = f8;
                                    f11 = pl.T1(rjbVar.k, f35, f10);
                                }
                                kc0Var2.getImageReceiver().setAlpha(f11);
                                tc8Var.a(ujbVar.V, canvas2, rectF10, !ujb.A1);
                                kc0Var2.getImageReceiver().h(canvas2, null);
                                kc0Var2.getImageReceiver().setAlpha(f35);
                                kc0Var2.getImageReceiver().v0(false, false);
                                if (rjbVar != null && (aebVar = rjbVar.m) != null && aebVar.w) {
                                    RectF rectF12 = pl.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    deb.k(1.0f - ujbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (ujbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = rjbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), rjbVar.l.x());
                                        ImageReceiver imageReceiver32 = rjbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        rjbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        rjbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - ujbVar.V) * f2), 31);
                                        rjbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        rjbVar.l.v0(z82, false);
                                        rjbVar.l.k0(rectF112);
                                        rjbVar.l.q0(i62);
                                    }
                                    if (rjbVar != null) {
                                        pjbVar.d(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (ujbVar.V != f12) {
                                }
                                if (rjbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (ujbVar.N != null) {
                            float i7 = Utilities.i(ujbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = pl.P;
                                float f36 = ujbVar.O;
                                float f37 = ujbVar.P;
                                rectF13.set(f36, f37, ujbVar.S + f36, ujbVar.T + f37);
                                rectF13.inset(-pl.M(16.0f), -pl.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(ujbVar.L, ujbVar.M);
                                ((mh3) ujbVar.N).G(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (ujb.A1) {
                            ArrayList arrayList = ujbVar.y0;
                            ujbVar.W();
                            ujbVar.V = f9;
                            ujbVar.Q(true);
                            ujbVar.d = false;
                            ujb.x1 = true;
                            ujbVar.c0 = ujbVar.X;
                            if (rjbVar.d != null && (x = ujbVar.x()) != null && (z89Var = x.i1.d) != null) {
                                z89 z89Var2 = rjbVar.d;
                                z89Var.c = z89Var2.c;
                                z89Var.f = z89Var2.f;
                                z89Var.b = z89Var2.b;
                                z89Var.a = System.currentTimeMillis();
                                z89Var.c();
                            }
                            ujbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            ujbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new cjb(ujbVar, (byte) 1));
                            ujbVar.J0.d();
                            jjb jjbVar4 = ujbVar.w;
                            if (jjbVar4 != null) {
                                vm5.c = true;
                                b = 2;
                                jjbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            ujbVar.G.addListener(new djb(ujbVar, b));
                            ujbVar.G.setStartDelay(40L);
                            ujbVar.G.setDuration(250L);
                            ujbVar.G.setInterpolator(j63.f);
                            ujbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            ujb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float W1 = pl.W1(f18, iArr[i], i9);
                    fArr[z] = W1;
                    fArr[i9] = W1;
                    float W12 = pl.W1(f18, ujbVar.W0[z], i9);
                    fArr[3] = W12;
                    fArr[i2] = W12;
                    float W13 = pl.W1(f18, ujbVar.W0[i2], i9);
                    fArr[5] = W13;
                    fArr[4] = W13;
                    float W14 = pl.W1(f18, ujbVar.W0[3], i9);
                    fArr[7] = W14;
                    fArr[6] = W14;
                }
                f6 = 0.0f;
                this.u0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = ujbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, pl.T1(f6, f7, (float) Math.pow(1.0f - ujbVar.V, 0.4000000059604645d)), getMeasuredWidth(), pl.T1(getMeasuredHeight(), ujbVar.R, 1.0f - ujbVar.V));
                }
                if (rjbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.u0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.x0;
                if (rjbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (tc8Var == null) {
                }
                if (ujbVar.N != null) {
                }
                canvas2.restore();
                if (ujb.A1) {
                }
            }
        }
        ujbVar.w.setAlpha(ujbVar.V);
        float f38 = (f3 * 0.15f) + (ujbVar.V * 0.1f) + 0.75f;
        ujbVar.w.setScaleX(f38);
        ujbVar.w.setScaleY(f38);
        ujbVar.w.setTranslationY(ujbVar.X);
        ujbVar.w.setTranslationX(ujbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (ujb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ujb ujbVar = this.C0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            ujbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        ujbVar.p();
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
        kjb kjbVar;
        int i;
        za9 za9Var;
        ujb ujbVar = this.C0;
        float[] fArr = ujbVar.p0;
        wc8 currentPeerView = ujbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            hc8 hc8Var = currentPeerView.E0;
            if (hc8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!hc8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (ujbVar.p1 && currentPeerView != null && (za9Var = currentPeerView.l3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.l3.getReactionsWindow() != null && currentPeerView.l3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.l3.getReactionsWindow().c.getTranslationY());
                currentPeerView.l3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = pl.Q;
            za9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Y0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            za9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ujbVar.k0 = false;
            pl.r(ujbVar.b1);
            float f3 = ujbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                ujbVar.H = ofFloat;
                ofFloat.addUpdateListener(new fjb(this, b));
                ujbVar.H.addListener(new gjb(this, b));
                ujbVar.H.setDuration(250L);
                ujbVar.H.setInterpolator(j63.f);
                ujbVar.H.start();
            }
            if (ujbVar.W >= 0.3f) {
                ujbVar.o(true);
            }
            ujbVar.O(false);
            ujbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            ujbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.s0;
                ghb ghbVar = currentPeerView.w0;
                dc8 dc8Var = currentPeerView.W0;
                ok5 ok5Var = currentPeerView.z0;
                if (ok5Var != null && ok5Var.W && ghbVar != null && !ok5Var.D0.contains(motionEvent.getX() - (currentPeerView.z0.getX() + (dc8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.z0.getY() + (dc8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(ghbVar, motionEvent)) {
                    currentPeerView.z0.f(true);
                }
                ok5 ok5Var2 = currentPeerView.A0;
                if (ok5Var2 != null && ok5Var2.W && b6Var != null && !ok5Var2.D0.contains(motionEvent.getX() - (currentPeerView.A0.getX() + (dc8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.A0.getY() + (dc8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(b6Var, motionEvent)) {
                    currentPeerView.A0.f(true);
                }
            }
            ujbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (ujbVar.y || ujbVar.H0 || ujbVar.I0) ? false : true;
        float f4 = ujbVar.f0;
        SparseArray sparseArray = this.A0;
        if (f4 == 0.0f && !ujbVar.k0 && ujbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (kjbVar = ujbVar.o0).J0) == 0 && kjbVar.L0 == 0.0f && floatValue < 0.0f) || (i == kjbVar.getAdapter().b() - 1 && kjbVar.L0 == 0.0f && floatValue > 0.0f))) || ujbVar.Y != 0.0f) {
                float f5 = ujbVar.Y;
                if (f5 == 0.0f) {
                    ujbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && ujbVar.Z > 0.0f) || (floatValue > 0.0f && ujbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                ujbVar.Y = f5 - floatValue;
                ujbVar.V();
                float f6 = ujbVar.Y;
                if ((f6 > 0.0f && ujbVar.Z < 0.0f) || (f6 < 0.0f && ujbVar.Z > 0.0f)) {
                    ujbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && ujbVar.f0 == 0.0f && !ujbVar.k0 && !ujbVar.L0 && !ujbVar.I0 && ujbVar.o0.G0 != 1) {
                    pl.r1(currentPeerView.W0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    wc8 currentPeerView2 = ujbVar.o0.getCurrentPeerView();
                    currentPeerView2.R2.b(motionEvent, currentPeerView2.W0, null, null, 0);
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
                        if (ujbVar.f0 != 0.0f && !ujbVar.g1 && ujbVar.q0 < pl.M(20.0f)) {
                            ujbVar.k(ujbVar.x.f > 0.5f);
                        }
                        wc8 x2 = ujbVar.x();
                        if (x2 != null) {
                            x2.E0.w0 = false;
                        }
                    }
                    if (z && !ujbVar.b0) {
                        ujbVar.i();
                    }
                    if (!dispatchTouchEvent && (!ujb.x1 || !ujbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            pl.r1(currentPeerView.W0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            wc8 currentPeerView22 = ujbVar.o0.getCurrentPeerView();
            currentPeerView22.R2.b(motionEvent, currentPeerView22.W0, null, null, 0);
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
        if (view == this.C0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ujb ujbVar = this.C0;
        if (ujbVar.b && !ujbVar.c) {
            e eVar = this.B0;
            pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new hjb(this));
        rt7.f(ujbVar.h).b(ujbVar, rt7.C5);
        rt7.f(ujbVar.h).b(ujbVar, rt7.A5);
        rt7.f(ujbVar.h).b(ujbVar, rt7.f1);
        rt7.f(ujbVar.h).b(ujbVar, rt7.e1);
        rt7.f(ujbVar.h).b(ujbVar, rt7.B5);
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        ujb ujbVar = this.C0;
        rt7.f(ujbVar.h).n(ujbVar, rt7.C5);
        rt7.f(ujbVar.h).n(ujbVar, rt7.A5);
        rt7.f(ujbVar.h).n(ujbVar, rt7.f1);
        rt7.f(ujbVar.h).n(ujbVar, rt7.e1);
        rt7.f(ujbVar.h).n(ujbVar, rt7.B5);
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
        kb8 kb8Var;
        tjb tjbVar;
        wc8 currentPeerView;
        boolean z;
        boolean z2;
        icb icbVar;
        a40 a40Var;
        wc8 currentPeerView2;
        vc8 vc8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        kb8 kb8Var2;
        ujb ujbVar = this.C0;
        gc8 gc8Var = ujbVar.b1;
        if (motionEvent.getAction() == 0 && ujbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.s0 = x;
            this.q0 = x;
            this.r0 = motionEvent.getY();
            ujbVar.h0 = false;
            ujbVar.g0 = (ujbVar.I0 || ujbVar.v(ujbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            ujbVar.i0 = (ujbVar.I0 || ujbVar.v(ujbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            ujbVar.O(ujbVar.g0 && !ujbVar.m1);
            wc8 x2 = ujbVar.x();
            if (ujbVar.g0 && x2 != null && (kb8Var2 = x2.F0) != null) {
                kb8Var2.setAllowTouches(false);
            }
            if (ujbVar.g0 && !ujbVar.I0 && ujbVar.m1) {
                icb icbVar2 = new icb(this, (byte) 18);
                ujbVar.n1 = icbVar2;
                pl.f3(icbVar2, 150L);
            }
            if (ujbVar.g0 && !ujbVar.y && !ujbVar.I0 && !ujbVar.j1) {
                pl.f3(gc8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.r0 - motionEvent.getY());
            float abs2 = Math.abs(this.q0 - motionEvent.getX());
            if (ujbVar.a1 && ujbVar.l0 && !ujbVar.f1 && !ujbVar.k0 && (a40Var = ujbVar.G0) != null && ((tjb) a40Var.c) != null && (currentPeerView2 = ujbVar.o0.getCurrentPeerView()) != null && (vc8Var = currentPeerView2.I1) != null && vc8Var.b == null && vc8Var.e) {
                long j = currentPeerView2.L2;
                if (j <= 0 && (storyItem = vc8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (e97.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    tjb tjbVar2 = (tjb) ujbVar.G0.c;
                    f = 1.0f;
                    if (((int) (tjbVar2.seek((x3 - this.s0) / pl.M(220.0f), j) * 10.0f)) != ((int) (tjbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.W0.invalidate();
                    this.s0 = x3;
                    if (abs > abs2 && !ujbVar.l0 && !ujbVar.h0 && abs > pl.e * 2.0f) {
                        ujbVar.h0 = true;
                    }
                    if (!ujbVar.k0 && !ujbVar.l0 && !ujbVar.y && ujbVar.i0) {
                        if (abs > abs2 && abs > pl.e * 2.0f) {
                            ujbVar.k0 = true;
                            currentPeerView = ujbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.h0();
                                if (!currentPeerView.I1.f && (currentPeerView.w1 || (currentPeerView.x1 && currentPeerView.v3))) {
                                    z = true;
                                    ujbVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || ujbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.W2 || currentPeerView.I1.a == null || ujbVar.u1 != null) ? false : true;
                                    ujbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        ujbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        ujbVar.m();
                                    }
                                    ujbVar.a0 = 0.0f;
                                    icbVar = ujbVar.n1;
                                    if (icbVar != null) {
                                        pl.r(icbVar);
                                        ujbVar.n1.run();
                                        ujbVar.n1 = null;
                                    }
                                    pl.r(gc8Var);
                                }
                            }
                            z = false;
                            ujbVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || ujbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            ujbVar.d0 = z2;
                            if (z2) {
                                ujbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            ujbVar.a0 = 0.0f;
                            icbVar = ujbVar.n1;
                            if (icbVar != null) {
                            }
                            pl.r(gc8Var);
                        }
                        ujbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                ujbVar.h0 = true;
            }
            if (!ujbVar.k0) {
                if (abs > abs2) {
                    ujbVar.k0 = true;
                    currentPeerView = ujbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    ujbVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || ujbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    ujbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    ujbVar.a0 = 0.0f;
                    icbVar = ujbVar.n1;
                    if (icbVar != null) {
                    }
                    pl.r(gc8Var);
                }
                ujbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                pl.r(gc8Var);
                icb icbVar3 = ujbVar.n1;
                if (icbVar3 != null) {
                    pl.r(icbVar3);
                    ujbVar.n1 = null;
                }
                ujbVar.O(false);
                ujbVar.h0 = false;
                ujbVar.l0 = false;
                a40 a40Var2 = ujbVar.G0;
                if (a40Var2 != null && (tjbVar = (tjb) a40Var2.c) != null) {
                    tjbVar.setSeeking(false);
                }
                wc8 x4 = ujbVar.x();
                if (x4 != null && (kb8Var = x4.F0) != null) {
                    kb8Var.setAllowTouches(true);
                }
            }
        }
        zaa zaaVar = ujbVar.x;
        boolean z3 = zaaVar != null && zaaVar.f == f;
        if (!ujbVar.k0 && !z3) {
            ujbVar.j0.onTouchEvent(motionEvent);
        }
        return ujbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ujb ujbVar = this.C0;
        ((FrameLayout.LayoutParams) ujbVar.d1.getLayoutParams()).topMargin = pl.m - pl.M(2.0f);
        ujbVar.d1.getLayoutParams().height = pl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kb8 kb8Var;
        int action = motionEvent.getAction();
        ujb ujbVar = this.C0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            ujbVar.k0 = false;
            ujbVar.O(false);
            if (ujbVar.W >= 1.0f) {
                ujbVar.o(true);
            } else if (!ujbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ujbVar.X, 0.0f);
                ujbVar.H = ofFloat;
                ofFloat.addUpdateListener(new fjb(this, b));
                ujbVar.H.addListener(new gjb(this, b));
                ujbVar.H.setDuration(150L);
                ujbVar.H.setInterpolator(j63.f);
                ujbVar.H.start();
            }
            wc8 x = ujbVar.x();
            if (x != null && (kb8Var = x.F0) != null) {
                kb8Var.setAllowTouches(true);
            }
        }
        if (!ujbVar.k0 && !ujbVar.y && ujbVar.a0 == 0.0f && ((ujbVar.f0 == 0.0f || (!ujbVar.g0 && !ujbVar.h0)) && !ujbVar.j1)) {
            return false;
        }
        ujbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.C0.g0 = false;
    }
}
