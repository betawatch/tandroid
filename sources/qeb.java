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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class qeb extends jpa {
    public float g0;
    public float h0;
    public float i0;
    public final float[] j0;
    final Path k0;
    public final RectF l0;
    public final RectF m0;
    public final RectF n0;
    public final RectF o0;
    public final RectF p0;
    public final SparseArray q0;
    public final /* synthetic */ e r0;
    public final /* synthetic */ cfb s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qeb(cfb cfbVar, Context context, e eVar) {
        super(context, null);
        this.s0 = cfbVar;
        this.r0 = eVar;
        this.j0 = new float[8];
        this.k0 = new Path();
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new RectF();
        this.o0 = new RectF();
        this.p0 = new RectF();
        this.q0 = new SparseArray();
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
    @Override // jpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        j88 j88Var;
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
        f9b f9bVar;
        float f12;
        Paint paint;
        View view;
        f9b f9bVar2;
        xeb xebVar;
        web webVar;
        m88 currentPeerView;
        s78 s78Var;
        f9b f9bVar3;
        byte b;
        m88 w;
        o49 o49Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        cfb cfbVar = this.s0;
        RectF rectF4 = cfbVar.U;
        zeb zebVar = cfbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(en2.o(-16777216, (int) ((((1.0f - cfbVar.W) * 0.5f) + 0.5f) * cfbVar.V * 255.0f)));
        int i3 = 0;
        if (cfbVar.b) {
            boolean z3 = (1.0f - cfbVar.W) * cfbVar.V == 1.0f;
            if (cfbVar.K0 != z3) {
                cfbVar.K0 = z3;
                e eVar = this.r0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        m88 currentPeerView2 = cfbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.p0;
        RectF rectF6 = this.o0;
        if (currentPeerView2 != null) {
            j88 j88Var2 = currentPeerView2.Y0;
            if (cfbVar.V0) {
                j88Var2.a.getImageReceiver().v0(cfbVar.V == 1.0f, true);
            } else {
                j88Var2.a.getImageReceiver().v0(true, false);
            }
            if (cfbVar.h1) {
                cfbVar.h1 = false;
                View view2 = j88Var2.a;
                mb0 mb0Var = j88Var2.a;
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
                        if (view2.getParent() != cfbVar.o0) {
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
                rectF6.set(f15, f16, mb0Var.getMeasuredWidth() + f15, mb0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.M0.getTop() + currentPeerView2.getTop(), cfbVar.w.getMeasuredWidth(), cfbVar.w.getMeasuredHeight());
                cfbVar.w.getMatrix().mapRect(rectF6);
                cfbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            j88Var = j88Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            j88Var = null;
        }
        cfbVar.d1.setAlpha(f - cfbVar.W);
        if (cfbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(cfbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        cfbVar.o0.setHorizontalProgressToDismiss((cfbVar.Y / cfbVar.w.getMeasuredWidth()) * cfbVar.V);
        if (cfbVar.O != 0.0f || cfbVar.P != 0.0f) {
            float f18 = cfbVar.V;
            if (f18 != 1.0f) {
                if (cfbVar.H0 && cfbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(uv6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    cfbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    cfbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!cfbVar.H0 || zebVar == null || zebVar.c == null) {
                    rectF = rectF6;
                } else {
                    reb rebVar = cfbVar.w;
                    rectF = rectF6;
                    rebVar.setAlpha(rebVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                reb rebVar2 = cfbVar.w;
                float left = (cfbVar.O - rebVar2.getLeft()) - (cfbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = cfbVar.V;
                rebVar2.setTranslationX((cfbVar.Y * f19) + ((1.0f - f19) * left));
                reb rebVar3 = cfbVar.w;
                float top = (cfbVar.P - rebVar3.getTop()) - (cfbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = cfbVar.V;
                rebVar3.setTranslationY((cfbVar.X * f20) + ((1.0f - f20) * top));
                float S1 = gl.S1(cfbVar.S / cfbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                cfbVar.w.setScaleX(S1);
                cfbVar.w.setScaleY(S1);
                this.k0.rewind();
                float f21 = cfbVar.O;
                float f22 = cfbVar.S / 2.0f;
                float f23 = cfbVar.P;
                float f24 = cfbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.l0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = cfbVar.H0;
                RectF rectF8 = this.m0;
                if (z4 && cfbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.M0.getTop() + cfbVar.c0, getMeasuredWidth(), getMeasuredHeight() + cfbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (cfbVar.H0 && cfbVar.V0) {
                    rectF7.inset(gl.M(12.0f), gl.M(12.0f));
                }
                float S12 = gl.S1(rectF7.centerX(), rectF8.centerX(), cfbVar.V);
                float S13 = gl.S1(rectF7.centerY(), rectF8.centerY(), cfbVar.V);
                float S14 = gl.S1(rectF7.height(), rectF8.height(), f5);
                float S15 = gl.S1(rectF7.width(), rectF8.width(), f5);
                if (cfbVar.H0 && cfbVar.V0) {
                    rectF7.inset(-gl.M(12.0f), -gl.M(12.0f));
                }
                RectF rectF9 = gl.P;
                float f26 = S15 / 2.0f;
                float f27 = S14 / 2.0f;
                rectF9.set(S12 - f26, S13 - f27, S12 + f26, S13 + f27);
                boolean z5 = cfbVar.V0;
                float[] fArr2 = this.j0;
                if (z5) {
                    float S16 = gl.S1(cfbVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = cfbVar.W0;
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
                        this.k0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = cfbVar.Q;
                        if (f7 != f6 && cfbVar.R != f6) {
                            canvas2.clipRect(f6, gl.S1(f6, f7, (float) Math.pow(1.0f - cfbVar.V, 0.4000000059604645d)), getMeasuredWidth(), gl.S1(getMeasuredHeight(), cfbVar.R, 1.0f - cfbVar.V));
                        }
                        if (zebVar == null && (f9bVar3 = zebVar.m) != null && f9bVar3.w && cfbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.k0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.n0;
                        if (zebVar != null || zebVar.c == null || (currentPeerView = cfbVar.o0.getCurrentPeerView()) == null || (s78Var = currentPeerView.M0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = zebVar.c.R0;
                            rectF8.set(s78Var.getX() + currentPeerView.getX() + cfbVar.Y + cfbVar.w.getLeft(), s78Var.getY() + currentPeerView.getY() + cfbVar.X + cfbVar.w.getTop(), ((cfbVar.Y + cfbVar.w.getRight()) - (cfbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - s78Var.getRight()), ((cfbVar.X + cfbVar.w.getBottom()) - (cfbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - s78Var.getBottom()));
                            gl.W1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = zebVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            zebVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            zebVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            web webVar2 = zebVar.f;
                            if (webVar2 != null) {
                                webVar2.d(f32, canvas2, rectF10, cfbVar.F);
                            }
                            zebVar.c.h(canvas2, null);
                            xeb xebVar2 = zebVar.e;
                            if (xebVar2 != null) {
                                xebVar2.m(canvas2, rectF10, f32);
                            }
                            zebVar.c.v0(z6, false);
                            zebVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (j88Var == null) {
                            mb0 mb0Var2 = j88Var.a;
                            float f33 = cfbVar.Y;
                            float f34 = cfbVar.X;
                            if (cfbVar.H0 && cfbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = mb0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != cfbVar.o0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, mb0Var2.getMeasuredWidth() + f33, mb0Var2.getMeasuredHeight() + f34);
                            }
                            gl.W1(cfbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (zebVar != null && (webVar = zebVar.f) != null) {
                                webVar.d(1.0f - f8, canvas2, rectF10, cfbVar.F);
                            }
                            if (cfbVar.V0) {
                                boolean z7 = (zebVar == null || zebVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (cfbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (cfbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = zebVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), zebVar.l.x());
                                            ImageReceiver imageReceiver3 = zebVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            zebVar.l.q0((int) (rectF10.width() / 2.0f));
                                            zebVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - cfbVar.V) * f2), 31);
                                            zebVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            zebVar.l.v0(z8, false);
                                            zebVar.l.k0(rectF11);
                                            zebVar.l.q0(i6);
                                        }
                                        if (zebVar != null && (xebVar = zebVar.e) != null) {
                                            xebVar.m(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (zebVar != null && (f9bVar2 = zebVar.m) != null && f9bVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - gl.M(4.0f), rectF10.top - gl.M(4.0f), rectF10.right + gl.M(4.0f), rectF10.bottom + gl.M(4.0f), ep7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                mb0Var2.getImageReceiver().k0(rectF10);
                                mb0Var2.getImageReceiver().q0((int) gl.S1(rectF10.width() / 2.0f, ((zebVar == null || zebVar.b == null) ? null : Integer.valueOf((int) (zebVar.b.X0[0] * ((!zebVar.n || (view = zebVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) zebVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - cfbVar.V));
                                mb0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? cfbVar.V : 1.0f;
                                if (zebVar == null || zebVar.k >= 1.0f || (paint = zebVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, zebVar.j);
                                    f10 = f8;
                                    f11 = gl.S1(zebVar.k, f35, f10);
                                }
                                mb0Var2.getImageReceiver().setAlpha(f11);
                                j88Var.a(cfbVar.V, canvas2, rectF10, !cfb.A1);
                                mb0Var2.getImageReceiver().h(canvas2, null);
                                mb0Var2.getImageReceiver().setAlpha(f35);
                                mb0Var2.getImageReceiver().v0(false, false);
                                if (zebVar != null && (f9bVar = zebVar.m) != null && f9bVar.w) {
                                    RectF rectF12 = gl.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    i9b.k(1.0f - cfbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (cfbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = zebVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), zebVar.l.x());
                                        ImageReceiver imageReceiver32 = zebVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        zebVar.l.q0((int) (rectF10.width() / 2.0f));
                                        zebVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - cfbVar.V) * f2), 31);
                                        zebVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        zebVar.l.v0(z82, false);
                                        zebVar.l.k0(rectF112);
                                        zebVar.l.q0(i62);
                                    }
                                    if (zebVar != null) {
                                        xebVar.m(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (cfbVar.V != f12) {
                                }
                                if (zebVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (cfbVar.N != null) {
                            float i7 = Utilities.i(cfbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = gl.P;
                                float f36 = cfbVar.O;
                                float f37 = cfbVar.P;
                                rectF13.set(f36, f37, cfbVar.S + f36, cfbVar.T + f37);
                                rectF13.inset(-gl.M(16.0f), -gl.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(cfbVar.L, cfbVar.M);
                                ((xf3) cfbVar.N).J(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (cfb.A1) {
                            ArrayList arrayList = cfbVar.y0;
                            cfbVar.W();
                            cfbVar.V = f9;
                            cfbVar.Q(true);
                            cfbVar.d = false;
                            cfb.x1 = true;
                            cfbVar.c0 = cfbVar.X;
                            if (zebVar.d != null && (w = cfbVar.w()) != null && (o49Var = w.Y0.d) != null) {
                                o49 o49Var2 = zebVar.d;
                                o49Var.c = o49Var2.c;
                                o49Var.f = o49Var2.f;
                                o49Var.b = o49Var2.b;
                                o49Var.a = System.currentTimeMillis();
                                o49Var.c();
                            }
                            cfbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            cfbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new keb(cfbVar, (byte) 1));
                            cfbVar.J0.d();
                            reb rebVar4 = cfbVar.w;
                            if (rebVar4 != null) {
                                rj5.c = true;
                                b = 2;
                                rebVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            cfbVar.G.addListener(new leb(cfbVar, b));
                            cfbVar.G.setStartDelay(40L);
                            cfbVar.G.setDuration(250L);
                            cfbVar.G.setInterpolator(t43.f);
                            cfbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            cfb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float V1 = gl.V1(f18, iArr[i], i9);
                    fArr[z] = V1;
                    fArr[i9] = V1;
                    float V12 = gl.V1(f18, cfbVar.W0[z], i9);
                    fArr[3] = V12;
                    fArr[i2] = V12;
                    float V13 = gl.V1(f18, cfbVar.W0[i2], i9);
                    fArr[5] = V13;
                    fArr[4] = V13;
                    float V14 = gl.V1(f18, cfbVar.W0[3], i9);
                    fArr[7] = V14;
                    fArr[6] = V14;
                }
                f6 = 0.0f;
                this.k0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = cfbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, gl.S1(f6, f7, (float) Math.pow(1.0f - cfbVar.V, 0.4000000059604645d)), getMeasuredWidth(), gl.S1(getMeasuredHeight(), cfbVar.R, 1.0f - cfbVar.V));
                }
                if (zebVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.k0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.n0;
                if (zebVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (j88Var == null) {
                }
                if (cfbVar.N != null) {
                }
                canvas2.restore();
                if (cfb.A1) {
                }
            }
        }
        cfbVar.w.setAlpha(cfbVar.V);
        float f38 = (f3 * 0.15f) + (cfbVar.V * 0.1f) + 0.75f;
        cfbVar.w.setScaleX(f38);
        cfbVar.w.setScaleY(f38);
        cfbVar.w.setTranslationY(cfbVar.X);
        cfbVar.w.setTranslationX(cfbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (cfb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        cfb cfbVar = this.s0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            cfbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        cfbVar.p();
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
        seb sebVar;
        int i;
        q69 q69Var;
        cfb cfbVar = this.s0;
        float[] fArr = cfbVar.p0;
        m88 currentPeerView = cfbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            w78 w78Var = currentPeerView.u0;
            if (w78Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!w78Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (cfbVar.p1 && currentPeerView != null && (q69Var = currentPeerView.b3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.b3.getReactionsWindow() != null && currentPeerView.b3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.b3.getReactionsWindow().c.getTranslationY());
                currentPeerView.b3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = gl.Q;
            q69Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            q69Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cfbVar.k0 = false;
            gl.r(cfbVar.b1);
            float f3 = cfbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                cfbVar.H = ofFloat;
                ofFloat.addUpdateListener(new neb(this, b));
                cfbVar.H.addListener(new oeb(this, b));
                cfbVar.H.setDuration(250L);
                cfbVar.H.setInterpolator(t43.f);
                cfbVar.H.start();
            }
            if (cfbVar.W >= 0.3f) {
                cfbVar.o(true);
            }
            cfbVar.O(false);
            cfbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            cfbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.i0;
                pcb pcbVar = currentPeerView.m0;
                s78 s78Var = currentPeerView.M0;
                jh5 jh5Var = currentPeerView.p0;
                if (jh5Var != null && jh5Var.W && pcbVar != null && !jh5Var.D0.contains(motionEvent.getX() - (currentPeerView.p0.getX() + (s78Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.p0.getY() + (s78Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(pcbVar, motionEvent)) {
                    currentPeerView.p0.f(true);
                }
                jh5 jh5Var2 = currentPeerView.q0;
                if (jh5Var2 != null && jh5Var2.W && b6Var != null && !jh5Var2.D0.contains(motionEvent.getX() - (currentPeerView.q0.getX() + (s78Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.q0.getY() + (s78Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.q0.f(true);
                }
            }
            cfbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (cfbVar.y || cfbVar.H0 || cfbVar.I0) ? false : true;
        float f4 = cfbVar.f0;
        SparseArray sparseArray = this.q0;
        if (f4 == 0.0f && !cfbVar.k0 && cfbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (sebVar = cfbVar.o0).J0) == 0 && sebVar.L0 == 0.0f && floatValue < 0.0f) || (i == sebVar.getAdapter().b() - 1 && sebVar.L0 == 0.0f && floatValue > 0.0f))) || cfbVar.Y != 0.0f) {
                float f5 = cfbVar.Y;
                if (f5 == 0.0f) {
                    cfbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && cfbVar.Z > 0.0f) || (floatValue > 0.0f && cfbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                cfbVar.Y = f5 - floatValue;
                cfbVar.V();
                float f6 = cfbVar.Y;
                if ((f6 > 0.0f && cfbVar.Z < 0.0f) || (f6 < 0.0f && cfbVar.Z > 0.0f)) {
                    cfbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && cfbVar.f0 == 0.0f && !cfbVar.k0 && !cfbVar.L0 && !cfbVar.I0 && cfbVar.o0.G0 != 1) {
                    gl.q1(currentPeerView.M0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    m88 currentPeerView2 = cfbVar.o0.getCurrentPeerView();
                    currentPeerView2.H2.b(motionEvent, currentPeerView2.M0, null, null, 0);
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
                        if (cfbVar.f0 != 0.0f && !cfbVar.g1 && cfbVar.q0 < gl.M(20.0f)) {
                            cfbVar.k(cfbVar.x.f > 0.5f);
                        }
                        m88 w = cfbVar.w();
                        if (w != null) {
                            w.u0.w0 = false;
                        }
                    }
                    if (z && !cfbVar.b0) {
                        cfbVar.i();
                    }
                    if (!dispatchTouchEvent && (!cfb.x1 || !cfbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            gl.q1(currentPeerView.M0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            m88 currentPeerView22 = cfbVar.o0.getCurrentPeerView();
            currentPeerView22.H2.b(motionEvent, currentPeerView22.M0, null, null, 0);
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
        if (view == this.s0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cfb cfbVar = this.s0;
        if (cfbVar.b && !cfbVar.c) {
            e eVar = this.r0;
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new peb(this));
        ep7.f(cfbVar.h).b(cfbVar, ep7.A5);
        ep7.f(cfbVar.h).b(cfbVar, ep7.y5);
        ep7.f(cfbVar.h).b(cfbVar, ep7.d1);
        ep7.f(cfbVar.h).b(cfbVar, ep7.c1);
        ep7.f(cfbVar.h).b(cfbVar, ep7.z5);
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        cfb cfbVar = this.s0;
        ep7.f(cfbVar.h).n(cfbVar, ep7.A5);
        ep7.f(cfbVar.h).n(cfbVar, ep7.y5);
        ep7.f(cfbVar.h).n(cfbVar, ep7.d1);
        ep7.f(cfbVar.h).n(cfbVar, ep7.c1);
        ep7.f(cfbVar.h).n(cfbVar, ep7.z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01dd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        a78 a78Var;
        bfb bfbVar;
        m88 currentPeerView;
        boolean z;
        boolean z2;
        ibb ibbVar;
        c30 c30Var;
        m88 currentPeerView2;
        l88 l88Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        a78 a78Var2;
        cfb cfbVar = this.s0;
        v78 v78Var = cfbVar.b1;
        byte b = 9;
        if (motionEvent.getAction() == 0 && cfbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.i0 = x;
            this.g0 = x;
            this.h0 = motionEvent.getY();
            cfbVar.h0 = false;
            cfbVar.g0 = (cfbVar.I0 || cfbVar.v(cfbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            cfbVar.i0 = (cfbVar.I0 || cfbVar.v(cfbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            cfbVar.O(cfbVar.g0 && !cfbVar.m1);
            m88 w = cfbVar.w();
            if (cfbVar.g0 && w != null && (a78Var2 = w.v0) != null) {
                a78Var2.setAllowTouches(false);
            }
            if (cfbVar.g0 && !cfbVar.I0 && cfbVar.m1) {
                ibb ibbVar2 = new ibb(this, b);
                cfbVar.n1 = ibbVar2;
                gl.e3(ibbVar2, 150L);
            }
            if (cfbVar.g0 && !cfbVar.y && !cfbVar.I0 && !cfbVar.j1) {
                gl.e3(v78Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.h0 - motionEvent.getY());
            float abs2 = Math.abs(this.g0 - motionEvent.getX());
            if (cfbVar.a1 && cfbVar.l0 && !cfbVar.f1 && !cfbVar.k0 && (c30Var = cfbVar.G0) != null && ((bfb) c30Var.c) != null && (currentPeerView2 = cfbVar.o0.getCurrentPeerView()) != null && (l88Var = currentPeerView2.y1) != null && l88Var.b == null && l88Var.e) {
                long j = currentPeerView2.B2;
                if (j <= 0 && (storyItem = l88Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (y57.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    bfb bfbVar2 = (bfb) cfbVar.G0.c;
                    f = 1.0f;
                    if (((int) (bfbVar2.seek((x2 - this.i0) / gl.M(220.0f), j) * 10.0f)) != ((int) (bfbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.M0.invalidate();
                    this.i0 = x2;
                    if (abs > abs2 && !cfbVar.l0 && !cfbVar.h0 && abs > gl.e * 2.0f) {
                        cfbVar.h0 = true;
                    }
                    if (!cfbVar.k0 && !cfbVar.l0 && !cfbVar.y && cfbVar.i0) {
                        if (abs > abs2 && abs > gl.e * 2.0f) {
                            cfbVar.k0 = true;
                            currentPeerView = cfbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.f0();
                                if (!currentPeerView.y1.f && (currentPeerView.m1 || (currentPeerView.n1 && currentPeerView.l3))) {
                                    z = true;
                                    cfbVar.m0 = (!z || currentPeerView == null || currentPeerView.n1 || currentPeerView.p1 || cfbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.M2 || currentPeerView.y1.a == null || cfbVar.u1 != null) ? false : true;
                                    cfbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        cfbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        cfbVar.m();
                                    }
                                    cfbVar.a0 = 0.0f;
                                    ibbVar = cfbVar.n1;
                                    if (ibbVar != null) {
                                        gl.r(ibbVar);
                                        cfbVar.n1.run();
                                        cfbVar.n1 = null;
                                    }
                                    gl.r(v78Var);
                                }
                            }
                            z = false;
                            cfbVar.m0 = (!z || currentPeerView == null || currentPeerView.n1 || currentPeerView.p1 || cfbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            cfbVar.d0 = z2;
                            if (z2) {
                                cfbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            cfbVar.a0 = 0.0f;
                            ibbVar = cfbVar.n1;
                            if (ibbVar != null) {
                            }
                            gl.r(v78Var);
                        }
                        cfbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                cfbVar.h0 = true;
            }
            if (!cfbVar.k0) {
                if (abs > abs2) {
                    cfbVar.k0 = true;
                    currentPeerView = cfbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    cfbVar.m0 = (!z || currentPeerView == null || currentPeerView.n1 || currentPeerView.p1 || cfbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    cfbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    cfbVar.a0 = 0.0f;
                    ibbVar = cfbVar.n1;
                    if (ibbVar != null) {
                    }
                    gl.r(v78Var);
                }
                cfbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                gl.r(v78Var);
                ibb ibbVar3 = cfbVar.n1;
                if (ibbVar3 != null) {
                    gl.r(ibbVar3);
                    cfbVar.n1 = null;
                }
                cfbVar.O(false);
                cfbVar.h0 = false;
                cfbVar.l0 = false;
                c30 c30Var2 = cfbVar.G0;
                if (c30Var2 != null && (bfbVar = (bfb) c30Var2.c) != null) {
                    bfbVar.setSeeking(false);
                }
                m88 w2 = cfbVar.w();
                if (w2 != null && (a78Var = w2.v0) != null) {
                    a78Var.setAllowTouches(true);
                }
            }
        }
        r6a r6aVar = cfbVar.x;
        boolean z3 = r6aVar != null && r6aVar.f == f;
        if (!cfbVar.k0 && !z3) {
            cfbVar.j0.onTouchEvent(motionEvent);
        }
        return cfbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cfb cfbVar = this.s0;
        ((FrameLayout.LayoutParams) cfbVar.d1.getLayoutParams()).topMargin = gl.m - gl.M(2.0f);
        cfbVar.d1.getLayoutParams().height = gl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a78 a78Var;
        int action = motionEvent.getAction();
        cfb cfbVar = this.s0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            cfbVar.k0 = false;
            cfbVar.O(false);
            if (cfbVar.W >= 1.0f) {
                cfbVar.o(true);
            } else if (!cfbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(cfbVar.X, 0.0f);
                cfbVar.H = ofFloat;
                ofFloat.addUpdateListener(new neb(this, b));
                cfbVar.H.addListener(new oeb(this, b));
                cfbVar.H.setDuration(150L);
                cfbVar.H.setInterpolator(t43.f);
                cfbVar.H.start();
            }
            m88 w = cfbVar.w();
            if (w != null && (a78Var = w.v0) != null) {
                a78Var.setAllowTouches(true);
            }
        }
        if (!cfbVar.k0 && !cfbVar.y && cfbVar.a0 == 0.0f && ((cfbVar.f0 == 0.0f || (!cfbVar.g0 && !cfbVar.h0)) && !cfbVar.j1)) {
            return false;
        }
        cfbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.s0.g0 = false;
    }
}
