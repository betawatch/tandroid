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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class teb extends cqa {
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
    public final /* synthetic */ efb m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public teb(efb efbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = efbVar;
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
        ub8 ub8Var;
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
        zeb zebVar;
        yeb yebVar;
        xb8 currentPeerView;
        eb8 eb8Var;
        f9b f9bVar3;
        byte b;
        xb8 x;
        f79 f79Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        efb efbVar = this.m0;
        RectF rectF4 = efbVar.X;
        bfb bfbVar = efbVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(en2.p(-16777216, (int) ((((1.0f - efbVar.Z) * 0.5f) + 0.5f) * efbVar.Y * 255.0f)));
        int i3 = 0;
        if (efbVar.b) {
            boolean z3 = (1.0f - efbVar.Z) * efbVar.Y == 1.0f;
            if (efbVar.N0 != z3) {
                efbVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        xb8 currentPeerView2 = efbVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            ub8 ub8Var2 = currentPeerView2.S0;
            if (efbVar.Y0) {
                ub8Var2.a.getImageReceiver().t0(efbVar.Y == 1.0f, true);
            } else {
                ub8Var2.a.getImageReceiver().t0(true, false);
            }
            if (efbVar.k1) {
                efbVar.k1 = false;
                View view2 = ub8Var2.a;
                jd0 jd0Var = ub8Var2.a;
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
                        if (view2.getParent() != efbVar.r0) {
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
                rectF6.set(f15, f16, jd0Var.getMeasuredWidth() + f15, jd0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), efbVar.w.getMeasuredWidth(), efbVar.w.getMeasuredHeight());
                efbVar.w.getMatrix().mapRect(rectF6);
                efbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            ub8Var = ub8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            ub8Var = null;
        }
        efbVar.g1.setAlpha(f - efbVar.Z);
        if (efbVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(efbVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        efbVar.r0.setHorizontalProgressToDismiss((efbVar.b0 / efbVar.w.getMeasuredWidth()) * efbVar.Y);
        if (efbVar.R != 0.0f || efbVar.S != 0.0f) {
            float f18 = efbVar.Y;
            if (f18 != 1.0f) {
                if (efbVar.K0 && efbVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(dd8.u(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    efbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    efbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!efbVar.K0 || bfbVar == null || bfbVar.c == null) {
                    rectF = rectF6;
                } else {
                    ueb uebVar = efbVar.w;
                    rectF = rectF6;
                    uebVar.setAlpha(uebVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                ueb uebVar2 = efbVar.w;
                float left = (efbVar.R - uebVar2.getLeft()) - (efbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = efbVar.Y;
                uebVar2.setTranslationX((efbVar.b0 * f19) + ((1.0f - f19) * left));
                ueb uebVar3 = efbVar.w;
                float top = (efbVar.S - uebVar3.getTop()) - (efbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = efbVar.Y;
                uebVar3.setTranslationY((efbVar.a0 * f20) + ((1.0f - f20) * top));
                float V1 = pm.V1(efbVar.V / efbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                efbVar.w.setScaleX(V1);
                efbVar.w.setScaleY(V1);
                this.e0.rewind();
                float f21 = efbVar.R;
                float f22 = efbVar.V / 2.0f;
                float f23 = efbVar.S;
                float f24 = efbVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = efbVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && efbVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + efbVar.f0, getMeasuredWidth(), getMeasuredHeight() + efbVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (efbVar.K0 && efbVar.Y0) {
                    rectF7.inset(pm.M(12.0f), pm.M(12.0f));
                }
                float V12 = pm.V1(rectF7.centerX(), rectF8.centerX(), efbVar.Y);
                float V13 = pm.V1(rectF7.centerY(), rectF8.centerY(), efbVar.Y);
                float V14 = pm.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = pm.V1(rectF7.width(), rectF8.width(), f5);
                if (efbVar.K0 && efbVar.Y0) {
                    rectF7.inset(-pm.M(12.0f), -pm.M(12.0f));
                }
                RectF rectF9 = pm.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = efbVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float V16 = pm.V1(efbVar.V / 2.0f, 0.0f, f5);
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
                    int[] iArr = efbVar.Z0;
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
                        f7 = efbVar.T;
                        if (f7 != f6 && efbVar.U != f6) {
                            canvas2.clipRect(f6, pm.V1(f6, f7, (float) Math.pow(1.0f - efbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), pm.V1(getMeasuredHeight(), efbVar.U, 1.0f - efbVar.Y));
                        }
                        if (bfbVar == null && (f9bVar3 = bfbVar.m) != null && f9bVar3.w && efbVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (bfbVar != null || bfbVar.c == null || (currentPeerView = efbVar.r0.getCurrentPeerView()) == null || (eb8Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = bfbVar.c.U0;
                            f9 = f6;
                            rectF8.set(eb8Var.getX() + currentPeerView.getX() + efbVar.b0 + efbVar.w.getLeft(), eb8Var.getY() + currentPeerView.getY() + efbVar.a0 + efbVar.w.getTop(), ((efbVar.b0 + efbVar.w.getRight()) - (efbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - eb8Var.getRight()), ((efbVar.a0 + efbVar.w.getBottom()) - (efbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - eb8Var.getBottom()));
                            pm.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = bfbVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.i0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            bfbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            bfbVar.c.t0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            yeb yebVar2 = bfbVar.f;
                            if (yebVar2 != null) {
                                yebVar2.k(f32, canvas2, rectF10, efbVar.I);
                            }
                            bfbVar.c.g(canvas2);
                            zeb zebVar2 = bfbVar.e;
                            if (zebVar2 != null) {
                                zebVar2.d(canvas2, rectF10, f32);
                            }
                            bfbVar.c.t0(z6, false);
                            bfbVar.c.g0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (ub8Var != null) {
                            jd0 jd0Var2 = ub8Var.a;
                            float f33 = efbVar.b0;
                            float f34 = efbVar.a0;
                            if (efbVar.K0 && efbVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = jd0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != efbVar.r0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, jd0Var2.getMeasuredWidth() + f33, jd0Var2.getMeasuredHeight() + f34);
                            }
                            pm.Z1(efbVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (bfbVar != null && (yebVar = bfbVar.f) != null) {
                                yebVar.k(1.0f - f8, canvas2, rectF10, efbVar.I);
                            }
                            if (efbVar.Y0) {
                                boolean z7 = (bfbVar == null || bfbVar.l == null) ? false : true;
                                if (z7 && efbVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (bfbVar != null && (f9bVar2 = bfbVar.m) != null && f9bVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - pm.M(4.0f), rectF10.top - pm.M(4.0f), rectF10.right + pm.M(4.0f), rectF10.bottom + pm.M(4.0f), ws7.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    jd0Var2.getImageReceiver().i0(rectF10);
                                    jd0Var2.getImageReceiver().o0((int) pm.V1(rectF10.width() / 2.0f, ((bfbVar == null || bfbVar.b == null) ? null : Integer.valueOf((int) (bfbVar.b.a1[0] * ((!bfbVar.n || (view = bfbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) bfbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - efbVar.Y));
                                    jd0Var2.getImageReceiver().t0(true, false);
                                    float f35 = z7 ? efbVar.Y : 1.0f;
                                    if (bfbVar == null || bfbVar.k >= 1.0f || (paint = bfbVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, bfbVar.j);
                                        f10 = f8;
                                        f11 = pm.V1(bfbVar.k, f35, f10);
                                    }
                                    jd0Var2.getImageReceiver().setAlpha(f11);
                                    ub8Var.a(efbVar.Y, canvas2, rectF10, !efb.D1);
                                    jd0Var2.getImageReceiver().g(canvas2);
                                    jd0Var2.getImageReceiver().setAlpha(f35);
                                    jd0Var2.getImageReceiver().t0(false, false);
                                    if (bfbVar != null && (f9bVar = bfbVar.m) != null && f9bVar.w) {
                                        RectF rectF11 = pm.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        h9b.k(1.0f - efbVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (efbVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = bfbVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), bfbVar.l.w());
                                            ImageReceiver imageReceiver3 = bfbVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.i0(rectF10);
                                            bfbVar.l.o0((int) (rectF10.width() / 2.0f));
                                            bfbVar.l.t0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - efbVar.Y) * f2), 31);
                                            bfbVar.l.g(canvas2);
                                            canvas2.restore();
                                            bfbVar.l.t0(z8, false);
                                            bfbVar.l.i0(rectF12);
                                            bfbVar.l.o0(i6);
                                        }
                                        if (bfbVar != null && (zebVar = bfbVar.e) != null) {
                                            zebVar.d(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (efbVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = bfbVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), bfbVar.l.w());
                                    ImageReceiver imageReceiver32 = bfbVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.i0(rectF10);
                                    bfbVar.l.o0((int) (rectF10.width() / 2.0f));
                                    bfbVar.l.t0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - efbVar.Y) * f2), 31);
                                    bfbVar.l.g(canvas2);
                                    canvas2.restore();
                                    bfbVar.l.t0(z82, false);
                                    bfbVar.l.i0(rectF122);
                                    bfbVar.l.o0(i62);
                                }
                                if (bfbVar != null) {
                                    zebVar.d(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (efbVar.Q != null) {
                            float i7 = Utilities.i(efbVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = pm.P;
                                float f36 = efbVar.R;
                                float f37 = efbVar.S;
                                rectF13.set(f36, f37, efbVar.V + f36, efbVar.W + f37);
                                rectF13.inset(-pm.M(16.0f), -pm.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(efbVar.O, efbVar.P);
                                ((hh3) efbVar.Q).C(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (efb.D1) {
                            ArrayList arrayList = efbVar.B0;
                            efbVar.W();
                            efbVar.Y = 0.0f;
                            efbVar.Q(true);
                            efbVar.d = false;
                            efb.A1 = true;
                            efbVar.f0 = efbVar.a0;
                            if (bfbVar.d != null && (x = efbVar.x()) != null && (f79Var = x.S0.d) != null) {
                                f79 f79Var2 = bfbVar.d;
                                f79Var.c = f79Var2.c;
                                f79Var.f = f79Var2.f;
                                f79Var.b = f79Var2.b;
                                f79Var.a = System.currentTimeMillis();
                                f79Var.c();
                            }
                            efbVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            efbVar.J = ofFloat;
                            ofFloat.addUpdateListener(new oeb(efbVar, (byte) 1));
                            efbVar.M0.d();
                            ueb uebVar4 = efbVar.w;
                            if (uebVar4 != null) {
                                dm5.c = true;
                                b = 2;
                                uebVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            efbVar.J.addListener(new peb(efbVar, b));
                            efbVar.J.setStartDelay(40L);
                            efbVar.J.setDuration(250L);
                            efbVar.J.setInterpolator(t43.f);
                            efbVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            efb.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = pm.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = pm.Y1(f18, efbVar.Z0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = pm.Y1(f18, efbVar.Z0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = pm.Y1(f18, efbVar.Z0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = efbVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, pm.V1(f6, f7, (float) Math.pow(1.0f - efbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), pm.V1(getMeasuredHeight(), efbVar.U, 1.0f - efbVar.Y));
                }
                if (bfbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (bfbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (ub8Var != null) {
                }
                if (efbVar.Q != null) {
                }
                canvas2.restore();
                if (efb.D1) {
                }
            }
        }
        efbVar.w.setAlpha(efbVar.Y);
        float f38 = (f3 * 0.15f) + (efbVar.Y * 0.1f) + 0.75f;
        efbVar.w.setScaleX(f38);
        efbVar.w.setScaleY(f38);
        efbVar.w.setTranslationY(efbVar.a0);
        efbVar.w.setTranslationX(efbVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (efb.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        efb efbVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            efbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        efbVar.p();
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
        veb vebVar;
        int i;
        c99 c99Var;
        efb efbVar = this.m0;
        float[] fArr = efbVar.s0;
        xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            ib8 ib8Var = currentPeerView.o0;
            if (ib8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ib8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (efbVar.s1 && currentPeerView != null && (c99Var = currentPeerView.V2) != null) {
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
            Rect rect = pm.Q;
            c99Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            c99Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            efbVar.n0 = false;
            pm.r(efbVar.e1);
            float f3 = efbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                efbVar.K = ofFloat;
                ofFloat.addUpdateListener(new qeb(this, b));
                efbVar.K.addListener(new reb(this, b));
                efbVar.K.setDuration(250L);
                efbVar.K.setInterpolator(t43.f);
                efbVar.K.start();
            }
            if (efbVar.Z >= 0.3f) {
                efbVar.o(true);
            }
            efbVar.O(false);
            efbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            efbVar.e0 = false;
            if (currentPeerView != null) {
                c6 c6Var = currentPeerView.c0;
                ucb ucbVar = currentPeerView.g0;
                eb8 eb8Var = currentPeerView.G0;
                wj5 wj5Var = currentPeerView.j0;
                if (wj5Var != null && wj5Var.c0 && ucbVar != null && !wj5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (eb8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (eb8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(ucbVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                wj5 wj5Var2 = currentPeerView.k0;
                if (wj5Var2 != null && wj5Var2.c0 && c6Var != null && !wj5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (eb8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (eb8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(c6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            efbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (efbVar.y || efbVar.K0 || efbVar.L0) ? false : true;
        float f4 = efbVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !efbVar.n0 && efbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (vebVar = efbVar.r0).M0) == 0 && vebVar.O0 == 0.0f && floatValue < 0.0f) || (i == vebVar.getAdapter().b() - 1 && vebVar.O0 == 0.0f && floatValue > 0.0f))) || efbVar.b0 != 0.0f) {
                float f5 = efbVar.b0;
                if (f5 == 0.0f) {
                    efbVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && efbVar.c0 > 0.0f) || (floatValue > 0.0f && efbVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                efbVar.b0 = f5 - floatValue;
                efbVar.V();
                float f6 = efbVar.b0;
                if ((f6 > 0.0f && efbVar.c0 < 0.0f) || (f6 < 0.0f && efbVar.c0 > 0.0f)) {
                    efbVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && efbVar.i0 == 0.0f && !efbVar.n0 && !efbVar.O0 && !efbVar.L0 && efbVar.r0.J0 != 1) {
                    pm.t1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    xb8 currentPeerView2 = efbVar.r0.getCurrentPeerView();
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
                        if (efbVar.i0 != 0.0f && !efbVar.j1 && efbVar.t0 < pm.M(20.0f)) {
                            efbVar.k(efbVar.x.f > 0.5f);
                        }
                        xb8 x2 = efbVar.x();
                        if (x2 != null) {
                            x2.o0.z0 = false;
                        }
                    }
                    if (z && !efbVar.e0) {
                        efbVar.i();
                    }
                    if (!dispatchTouchEvent && (!efb.A1 || !efbVar.u0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            pm.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            xb8 currentPeerView22 = efbVar.r0.getCurrentPeerView();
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

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        efb efbVar = this.m0;
        if (efbVar.b && !efbVar.c) {
            e eVar = this.l0;
            pm.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new seb(this));
        ws7.f(efbVar.h).b(efbVar, ws7.G5);
        ws7.f(efbVar.h).b(efbVar, ws7.E5);
        ws7.f(efbVar.h).b(efbVar, ws7.f1);
        ws7.f(efbVar.h).b(efbVar, ws7.e1);
        ws7.f(efbVar.h).b(efbVar, ws7.F5);
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        efb efbVar = this.m0;
        ws7.f(efbVar.h).n(efbVar, ws7.G5);
        ws7.f(efbVar.h).n(efbVar, ws7.E5);
        ws7.f(efbVar.h).n(efbVar, ws7.f1);
        ws7.f(efbVar.h).n(efbVar, ws7.e1);
        ws7.f(efbVar.h).n(efbVar, ws7.F5);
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
        ra8 ra8Var;
        dfb dfbVar;
        xb8 currentPeerView;
        boolean z;
        boolean z2;
        ocb ocbVar;
        y40 y40Var;
        xb8 currentPeerView2;
        wb8 wb8Var;
        e0d e0dVar;
        mfc mfcVar;
        TLRPC.Document document;
        ra8 ra8Var2;
        efb efbVar = this.m0;
        hb8 hb8Var = efbVar.e1;
        if (motionEvent.getAction() == 0 && efbVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            efbVar.k0 = false;
            efbVar.j0 = (efbVar.L0 || efbVar.v(efbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            efbVar.l0 = (efbVar.L0 || efbVar.v(efbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            efbVar.O(efbVar.j0 && !efbVar.p1);
            xb8 x2 = efbVar.x();
            if (efbVar.j0 && x2 != null && (ra8Var2 = x2.p0) != null) {
                ra8Var2.setAllowTouches(false);
            }
            if (efbVar.j0 && !efbVar.L0 && efbVar.p1) {
                ocb ocbVar2 = new ocb(this, (byte) 6);
                efbVar.q1 = ocbVar2;
                pm.i3(ocbVar2, 150L);
            }
            if (efbVar.j0 && !efbVar.y && !efbVar.L0 && !efbVar.m1) {
                pm.i3(hb8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (efbVar.d1 && efbVar.o0 && !efbVar.i1 && !efbVar.n0 && (y40Var = efbVar.J0) != null && ((dfb) y40Var.c) != null && (currentPeerView2 = efbVar.r0.getCurrentPeerView()) != null && (wb8Var = currentPeerView2.s1) != null && wb8Var.b == null && wb8Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (e0dVar = wb8Var.a) != null && (mfcVar = e0dVar.media) != null && (document = mfcVar.document) != null) {
                    j = (long) (z77.K0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    dfb dfbVar2 = (dfb) efbVar.J0.c;
                    f = 1.0f;
                    if (((int) (dfbVar2.seek((x3 - this.c0) / pm.M(220.0f), j) * 10.0f)) != ((int) (dfbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x3;
                    if (abs > abs2 && !efbVar.o0 && !efbVar.k0 && abs > pm.e * 2.0f) {
                        efbVar.k0 = true;
                    }
                    if (!efbVar.n0 && !efbVar.o0 && !efbVar.y && efbVar.l0) {
                        if (abs > abs2 && abs > pm.e * 2.0f) {
                            efbVar.n0 = true;
                            currentPeerView = efbVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    efbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || efbVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || efbVar.x1 != null) ? false : true;
                                    efbVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        efbVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        efbVar.m();
                                    }
                                    efbVar.d0 = 0.0f;
                                    ocbVar = efbVar.q1;
                                    if (ocbVar != null) {
                                        pm.r(ocbVar);
                                        efbVar.q1.run();
                                        efbVar.q1 = null;
                                    }
                                    pm.r(hb8Var);
                                }
                            }
                            z = false;
                            efbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || efbVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            efbVar.g0 = z2;
                            if (z2) {
                                efbVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            efbVar.d0 = 0.0f;
                            ocbVar = efbVar.q1;
                            if (ocbVar != null) {
                            }
                            pm.r(hb8Var);
                        }
                        efbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                efbVar.k0 = true;
            }
            if (!efbVar.n0) {
                if (abs > abs2) {
                    efbVar.n0 = true;
                    currentPeerView = efbVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    efbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || efbVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    efbVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    efbVar.d0 = 0.0f;
                    ocbVar = efbVar.q1;
                    if (ocbVar != null) {
                    }
                    pm.r(hb8Var);
                }
                efbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                pm.r(hb8Var);
                ocb ocbVar3 = efbVar.q1;
                if (ocbVar3 != null) {
                    pm.r(ocbVar3);
                    efbVar.q1 = null;
                }
                efbVar.O(false);
                efbVar.k0 = false;
                efbVar.o0 = false;
                y40 y40Var2 = efbVar.J0;
                if (y40Var2 != null && (dfbVar = (dfb) y40Var2.c) != null) {
                    dfbVar.setSeeking(false);
                }
                xb8 x4 = efbVar.x();
                if (x4 != null && (ra8Var = x4.p0) != null) {
                    ra8Var.setAllowTouches(true);
                }
            }
        }
        b8a b8aVar = efbVar.x;
        boolean z3 = b8aVar != null && b8aVar.f == f;
        if (!efbVar.n0 && !z3) {
            efbVar.m0.onTouchEvent(motionEvent);
        }
        return efbVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        efb efbVar = this.m0;
        ((FrameLayout.LayoutParams) efbVar.g1.getLayoutParams()).topMargin = pm.m - pm.M(2.0f);
        efbVar.g1.getLayoutParams().height = pm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ra8 ra8Var;
        int action = motionEvent.getAction();
        efb efbVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            efbVar.n0 = false;
            efbVar.O(false);
            if (efbVar.Z >= 1.0f) {
                efbVar.o(true);
            } else if (!efbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(efbVar.a0, 0.0f);
                efbVar.K = ofFloat;
                ofFloat.addUpdateListener(new qeb(this, b));
                efbVar.K.addListener(new reb(this, b));
                efbVar.K.setDuration(150L);
                efbVar.K.setInterpolator(t43.f);
                efbVar.K.start();
            }
            xb8 x = efbVar.x();
            if (x != null && (ra8Var = x.p0) != null) {
                ra8Var.setAllowTouches(true);
            }
        }
        if (!efbVar.n0 && !efbVar.y && efbVar.d0 == 0.0f && ((efbVar.i0 == 0.0f || (!efbVar.j0 && !efbVar.k0)) && !efbVar.m1)) {
            return false;
        }
        efbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
