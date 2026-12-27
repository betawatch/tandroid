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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class svb extends b6b {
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
    public final /* synthetic */ ewb m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public svb(ewb ewbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = ewbVar;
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
        cn8 cn8Var;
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
        aqb aqbVar;
        float f12;
        Paint paint;
        View view;
        aqb aqbVar2;
        zvb zvbVar;
        yvb yvbVar;
        fn8 currentPeerView;
        mm8 mm8Var;
        aqb aqbVar3;
        byte b;
        fn8 x;
        vj9 vj9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        ewb ewbVar = this.m0;
        RectF rectF4 = ewbVar.X;
        bwb bwbVar = ewbVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(gr2.p(-16777216, (int) ((((1.0f - ewbVar.Z) * 0.5f) + 0.5f) * ewbVar.Y * 255.0f)));
        int i3 = 0;
        if (ewbVar.b) {
            boolean z3 = (1.0f - ewbVar.Z) * ewbVar.Y == 1.0f;
            if (ewbVar.N0 != z3) {
                ewbVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        fn8 currentPeerView2 = ewbVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            cn8 cn8Var2 = currentPeerView2.S0;
            if (ewbVar.Y0) {
                cn8Var2.a.getImageReceiver().u0(ewbVar.Y == 1.0f, true);
            } else {
                cn8Var2.a.getImageReceiver().u0(true, false);
            }
            if (ewbVar.k1) {
                ewbVar.k1 = false;
                View view2 = cn8Var2.a;
                ee0 ee0Var = cn8Var2.a;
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
                        if (view2.getParent() != ewbVar.r0) {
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
                rectF6.set(f15, f16, ee0Var.getMeasuredWidth() + f15, ee0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), ewbVar.w.getMeasuredWidth(), ewbVar.w.getMeasuredHeight());
                ewbVar.w.getMatrix().mapRect(rectF6);
                ewbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            cn8Var = cn8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            cn8Var = null;
        }
        ewbVar.g1.setAlpha(f - ewbVar.Z);
        if (ewbVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(ewbVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        ewbVar.r0.setHorizontalProgressToDismiss((ewbVar.b0 / ewbVar.w.getMeasuredWidth()) * ewbVar.Y);
        if (ewbVar.R != 0.0f || ewbVar.S != 0.0f) {
            float f18 = ewbVar.Y;
            if (f18 != 1.0f) {
                if (ewbVar.K0 && ewbVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(de9.d(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    ewbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    ewbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!ewbVar.K0 || bwbVar == null || bwbVar.c == null) {
                    rectF = rectF6;
                } else {
                    tvb tvbVar = ewbVar.w;
                    rectF = rectF6;
                    tvbVar.setAlpha(tvbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                tvb tvbVar2 = ewbVar.w;
                float left = (ewbVar.R - tvbVar2.getLeft()) - (ewbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = ewbVar.Y;
                tvbVar2.setTranslationX((ewbVar.b0 * f19) + ((1.0f - f19) * left));
                tvb tvbVar3 = ewbVar.w;
                float top = (ewbVar.S - tvbVar3.getTop()) - (ewbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = ewbVar.Y;
                tvbVar3.setTranslationY((ewbVar.a0 * f20) + ((1.0f - f20) * top));
                float V1 = an.V1(ewbVar.V / ewbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                ewbVar.w.setScaleX(V1);
                ewbVar.w.setScaleY(V1);
                this.e0.rewind();
                float f21 = ewbVar.R;
                float f22 = ewbVar.V / 2.0f;
                float f23 = ewbVar.S;
                float f24 = ewbVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = ewbVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && ewbVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + ewbVar.f0, getMeasuredWidth(), getMeasuredHeight() + ewbVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (ewbVar.K0 && ewbVar.Y0) {
                    rectF7.inset(an.M(12.0f), an.M(12.0f));
                }
                float V12 = an.V1(rectF7.centerX(), rectF8.centerX(), ewbVar.Y);
                float V13 = an.V1(rectF7.centerY(), rectF8.centerY(), ewbVar.Y);
                float V14 = an.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = an.V1(rectF7.width(), rectF8.width(), f5);
                if (ewbVar.K0 && ewbVar.Y0) {
                    rectF7.inset(-an.M(12.0f), -an.M(12.0f));
                }
                RectF rectF9 = an.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = ewbVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float V16 = an.V1(ewbVar.V / 2.0f, 0.0f, f5);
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
                    int[] iArr = ewbVar.Z0;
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
                        f7 = ewbVar.T;
                        if (f7 != f6 && ewbVar.U != f6) {
                            canvas2.clipRect(f6, an.V1(f6, f7, (float) Math.pow(1.0f - ewbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), an.V1(getMeasuredHeight(), ewbVar.U, 1.0f - ewbVar.Y));
                        }
                        if (bwbVar == null && (aqbVar3 = bwbVar.m) != null && aqbVar3.w && ewbVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (bwbVar != null || bwbVar.c == null || (currentPeerView = ewbVar.r0.getCurrentPeerView()) == null || (mm8Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = bwbVar.c.U0;
                            f9 = f6;
                            rectF8.set(mm8Var.getX() + currentPeerView.getX() + ewbVar.b0 + ewbVar.w.getLeft(), mm8Var.getY() + currentPeerView.getY() + ewbVar.a0 + ewbVar.w.getTop(), ((ewbVar.b0 + ewbVar.w.getRight()) - (ewbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - mm8Var.getRight()), ((ewbVar.a0 + ewbVar.w.getBottom()) - (ewbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - mm8Var.getBottom()));
                            an.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = bwbVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.j0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            bwbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            bwbVar.c.u0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            yvb yvbVar2 = bwbVar.f;
                            if (yvbVar2 != null) {
                                yvbVar2.l(f32, canvas2, rectF10, ewbVar.I);
                            }
                            bwbVar.c.g(canvas2);
                            zvb zvbVar2 = bwbVar.e;
                            if (zvbVar2 != null) {
                                zvbVar2.k(canvas2, rectF10, f32);
                            }
                            bwbVar.c.u0(z6, false);
                            bwbVar.c.h0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (cn8Var != null) {
                            ee0 ee0Var2 = cn8Var.a;
                            float f33 = ewbVar.b0;
                            float f34 = ewbVar.a0;
                            if (ewbVar.K0 && ewbVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = ee0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != ewbVar.r0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, ee0Var2.getMeasuredWidth() + f33, ee0Var2.getMeasuredHeight() + f34);
                            }
                            an.Z1(ewbVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (bwbVar != null && (yvbVar = bwbVar.f) != null) {
                                yvbVar.l(1.0f - f8, canvas2, rectF10, ewbVar.I);
                            }
                            if (ewbVar.Y0) {
                                boolean z7 = (bwbVar == null || bwbVar.l == null) ? false : true;
                                if (z7 && ewbVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (bwbVar != null && (aqbVar2 = bwbVar.m) != null && aqbVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - an.M(4.0f), rectF10.top - an.M(4.0f), rectF10.right + an.M(4.0f), rectF10.bottom + an.M(4.0f), e38.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    ee0Var2.getImageReceiver().j0(rectF10);
                                    ee0Var2.getImageReceiver().p0((int) an.V1(rectF10.width() / 2.0f, ((bwbVar == null || bwbVar.b == null) ? null : Integer.valueOf((int) (bwbVar.b.a1[0] * ((!bwbVar.n || (view = bwbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) bwbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - ewbVar.Y));
                                    ee0Var2.getImageReceiver().u0(true, false);
                                    float f35 = z7 ? ewbVar.Y : 1.0f;
                                    if (bwbVar == null || bwbVar.k >= 1.0f || (paint = bwbVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, bwbVar.j);
                                        f10 = f8;
                                        f11 = an.V1(bwbVar.k, f35, f10);
                                    }
                                    ee0Var2.getImageReceiver().setAlpha(f11);
                                    cn8Var.a(ewbVar.Y, canvas2, rectF10, !ewb.D1);
                                    ee0Var2.getImageReceiver().g(canvas2);
                                    ee0Var2.getImageReceiver().setAlpha(f35);
                                    ee0Var2.getImageReceiver().u0(false, false);
                                    if (bwbVar != null && (aqbVar = bwbVar.m) != null && aqbVar.w) {
                                        RectF rectF11 = an.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        dqb.k(1.0f - ewbVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (ewbVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = bwbVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), bwbVar.l.w());
                                            ImageReceiver imageReceiver3 = bwbVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.j0(rectF10);
                                            bwbVar.l.p0((int) (rectF10.width() / 2.0f));
                                            bwbVar.l.u0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - ewbVar.Y) * f2), 31);
                                            bwbVar.l.g(canvas2);
                                            canvas2.restore();
                                            bwbVar.l.u0(z8, false);
                                            bwbVar.l.j0(rectF12);
                                            bwbVar.l.p0(i6);
                                        }
                                        if (bwbVar != null && (zvbVar = bwbVar.e) != null) {
                                            zvbVar.k(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (ewbVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = bwbVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), bwbVar.l.w());
                                    ImageReceiver imageReceiver32 = bwbVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.j0(rectF10);
                                    bwbVar.l.p0((int) (rectF10.width() / 2.0f));
                                    bwbVar.l.u0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - ewbVar.Y) * f2), 31);
                                    bwbVar.l.g(canvas2);
                                    canvas2.restore();
                                    bwbVar.l.u0(z82, false);
                                    bwbVar.l.j0(rectF122);
                                    bwbVar.l.p0(i62);
                                }
                                if (bwbVar != null) {
                                    zvbVar.k(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (ewbVar.Q != null) {
                            float i7 = Utilities.i(ewbVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = an.P;
                                float f36 = ewbVar.R;
                                float f37 = ewbVar.S;
                                rectF13.set(f36, f37, ewbVar.V + f36, ewbVar.W + f37);
                                rectF13.inset(-an.M(16.0f), -an.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(ewbVar.O, ewbVar.P);
                                ((vl3) ewbVar.Q).C(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (ewb.D1) {
                            ArrayList arrayList = ewbVar.B0;
                            ewbVar.W();
                            ewbVar.Y = 0.0f;
                            ewbVar.Q(true);
                            ewbVar.d = false;
                            ewb.A1 = true;
                            ewbVar.f0 = ewbVar.a0;
                            if (bwbVar.d != null && (x = ewbVar.x()) != null && (vj9Var = x.S0.d) != null) {
                                vj9 vj9Var2 = bwbVar.d;
                                vj9Var.c = vj9Var2.c;
                                vj9Var.f = vj9Var2.f;
                                vj9Var.b = vj9Var2.b;
                                vj9Var.a = System.currentTimeMillis();
                                vj9Var.c();
                            }
                            ewbVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            ewbVar.J = ofFloat;
                            ofFloat.addUpdateListener(new mvb(ewbVar, (byte) 1));
                            ewbVar.M0.d();
                            tvb tvbVar4 = ewbVar.w;
                            if (tvbVar4 != null) {
                                uu5.c = true;
                                b = 2;
                                tvbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            ewbVar.J.addListener(new nvb(ewbVar, b));
                            ewbVar.J.setStartDelay(40L);
                            ewbVar.J.setDuration(250L);
                            ewbVar.J.setInterpolator(d93.f);
                            ewbVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            ewb.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = an.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = an.Y1(f18, ewbVar.Z0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = an.Y1(f18, ewbVar.Z0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = an.Y1(f18, ewbVar.Z0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = ewbVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, an.V1(f6, f7, (float) Math.pow(1.0f - ewbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), an.V1(getMeasuredHeight(), ewbVar.U, 1.0f - ewbVar.Y));
                }
                if (bwbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (bwbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (cn8Var != null) {
                }
                if (ewbVar.Q != null) {
                }
                canvas2.restore();
                if (ewb.D1) {
                }
            }
        }
        ewbVar.w.setAlpha(ewbVar.Y);
        float f38 = (f3 * 0.15f) + (ewbVar.Y * 0.1f) + 0.75f;
        ewbVar.w.setScaleX(f38);
        ewbVar.w.setScaleY(f38);
        ewbVar.w.setTranslationY(ewbVar.a0);
        ewbVar.w.setTranslationX(ewbVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (ewb.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ewb ewbVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            ewbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        ewbVar.p();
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
        uvb uvbVar;
        int i;
        vl9 vl9Var;
        ewb ewbVar = this.m0;
        float[] fArr = ewbVar.s0;
        fn8 currentPeerView = ewbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            qm8 qm8Var = currentPeerView.o0;
            if (qm8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!qm8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (ewbVar.s1 && currentPeerView != null && (vl9Var = currentPeerView.V2) != null) {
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
            Rect rect = an.Q;
            vl9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            vl9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ewbVar.n0 = false;
            an.r(ewbVar.e1);
            float f3 = ewbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                ewbVar.K = ofFloat;
                ofFloat.addUpdateListener(new pvb(this, b));
                ewbVar.K.addListener(new qvb(this, b));
                ewbVar.K.setDuration(250L);
                ewbVar.K.setInterpolator(d93.f);
                ewbVar.K.start();
            }
            if (ewbVar.Z >= 0.3f) {
                ewbVar.o(true);
            }
            ewbVar.O(false);
            ewbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            ewbVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                qtb qtbVar = currentPeerView.g0;
                mm8 mm8Var = currentPeerView.G0;
                ns5 ns5Var = currentPeerView.j0;
                if (ns5Var != null && ns5Var.c0 && qtbVar != null && !ns5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (mm8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (mm8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(qtbVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                ns5 ns5Var2 = currentPeerView.k0;
                if (ns5Var2 != null && ns5Var2.c0 && b6Var != null && !ns5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (mm8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (mm8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            ewbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (ewbVar.y || ewbVar.K0 || ewbVar.L0) ? false : true;
        float f4 = ewbVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !ewbVar.n0 && ewbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (uvbVar = ewbVar.r0).M0) == 0 && uvbVar.O0 == 0.0f && floatValue < 0.0f) || (i == uvbVar.getAdapter().b() - 1 && uvbVar.O0 == 0.0f && floatValue > 0.0f))) || ewbVar.b0 != 0.0f) {
                float f5 = ewbVar.b0;
                if (f5 == 0.0f) {
                    ewbVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && ewbVar.c0 > 0.0f) || (floatValue > 0.0f && ewbVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                ewbVar.b0 = f5 - floatValue;
                ewbVar.V();
                float f6 = ewbVar.b0;
                if ((f6 > 0.0f && ewbVar.c0 < 0.0f) || (f6 < 0.0f && ewbVar.c0 > 0.0f)) {
                    ewbVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && ewbVar.i0 == 0.0f && !ewbVar.n0 && !ewbVar.O0 && !ewbVar.L0 && ewbVar.r0.J0 != 1) {
                    an.t1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    fn8 currentPeerView2 = ewbVar.r0.getCurrentPeerView();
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
                        if (ewbVar.i0 != 0.0f && !ewbVar.j1 && ewbVar.t0 < an.M(20.0f)) {
                            ewbVar.k(ewbVar.x.f > 0.5f);
                        }
                        fn8 x2 = ewbVar.x();
                        if (x2 != null) {
                            x2.o0.z0 = false;
                        }
                    }
                    if (z && !ewbVar.e0) {
                        ewbVar.i();
                    }
                    if (!dispatchTouchEvent && (!ewb.A1 || !ewbVar.u0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            an.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            fn8 currentPeerView22 = ewbVar.r0.getCurrentPeerView();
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

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ewb ewbVar = this.m0;
        if (ewbVar.b && !ewbVar.c) {
            e eVar = this.l0;
            an.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new rvb(this));
        e38.f(ewbVar.h).b(ewbVar, e38.G5);
        e38.f(ewbVar.h).b(ewbVar, e38.E5);
        e38.f(ewbVar.h).b(ewbVar, e38.f1);
        e38.f(ewbVar.h).b(ewbVar, e38.e1);
        e38.f(ewbVar.h).b(ewbVar, e38.F5);
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        ewb ewbVar = this.m0;
        e38.f(ewbVar.h).n(ewbVar, e38.G5);
        e38.f(ewbVar.h).n(ewbVar, e38.E5);
        e38.f(ewbVar.h).n(ewbVar, e38.f1);
        e38.f(ewbVar.h).n(ewbVar, e38.e1);
        e38.f(ewbVar.h).n(ewbVar, e38.F5);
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
        tl8 tl8Var;
        dwb dwbVar;
        fn8 currentPeerView;
        boolean z;
        boolean z2;
        oub oubVar;
        s50 s50Var;
        fn8 currentPeerView2;
        en8 en8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        tl8 tl8Var2;
        ewb ewbVar = this.m0;
        pm8 pm8Var = ewbVar.e1;
        if (motionEvent.getAction() == 0 && ewbVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            ewbVar.k0 = false;
            ewbVar.j0 = (ewbVar.L0 || ewbVar.v(ewbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            ewbVar.l0 = (ewbVar.L0 || ewbVar.v(ewbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            ewbVar.O(ewbVar.j0 && !ewbVar.p1);
            fn8 x2 = ewbVar.x();
            if (ewbVar.j0 && x2 != null && (tl8Var2 = x2.p0) != null) {
                tl8Var2.setAllowTouches(false);
            }
            if (ewbVar.j0 && !ewbVar.L0 && ewbVar.p1) {
                oub oubVar2 = new oub(this, (byte) 4);
                ewbVar.q1 = oubVar2;
                an.i3(oubVar2, 150L);
            }
            if (ewbVar.j0 && !ewbVar.y && !ewbVar.L0 && !ewbVar.m1) {
                an.i3(pm8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (ewbVar.d1 && ewbVar.o0 && !ewbVar.i1 && !ewbVar.n0 && (s50Var = ewbVar.J0) != null && ((dwb) s50Var.c) != null && (currentPeerView2 = ewbVar.r0.getCurrentPeerView()) != null && (en8Var = currentPeerView2.s1) != null && en8Var.b == null && en8Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (storyItem = en8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (vh7.K0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    dwb dwbVar2 = (dwb) ewbVar.J0.c;
                    f = 1.0f;
                    if (((int) (dwbVar2.seek((x3 - this.c0) / an.M(220.0f), j) * 10.0f)) != ((int) (dwbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x3;
                    if (abs > abs2 && !ewbVar.o0 && !ewbVar.k0 && abs > an.e * 2.0f) {
                        ewbVar.k0 = true;
                    }
                    if (!ewbVar.n0 && !ewbVar.o0 && !ewbVar.y && ewbVar.l0) {
                        if (abs > abs2 && abs > an.e * 2.0f) {
                            ewbVar.n0 = true;
                            currentPeerView = ewbVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    ewbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || ewbVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || ewbVar.x1 != null) ? false : true;
                                    ewbVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        ewbVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        ewbVar.n();
                                    }
                                    ewbVar.d0 = 0.0f;
                                    oubVar = ewbVar.q1;
                                    if (oubVar != null) {
                                        an.r(oubVar);
                                        ewbVar.q1.run();
                                        ewbVar.q1 = null;
                                    }
                                    an.r(pm8Var);
                                }
                            }
                            z = false;
                            ewbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || ewbVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            ewbVar.g0 = z2;
                            if (z2) {
                                ewbVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            ewbVar.d0 = 0.0f;
                            oubVar = ewbVar.q1;
                            if (oubVar != null) {
                            }
                            an.r(pm8Var);
                        }
                        ewbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                ewbVar.k0 = true;
            }
            if (!ewbVar.n0) {
                if (abs > abs2) {
                    ewbVar.n0 = true;
                    currentPeerView = ewbVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    ewbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || ewbVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    ewbVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    ewbVar.d0 = 0.0f;
                    oubVar = ewbVar.q1;
                    if (oubVar != null) {
                    }
                    an.r(pm8Var);
                }
                ewbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                an.r(pm8Var);
                oub oubVar3 = ewbVar.q1;
                if (oubVar3 != null) {
                    an.r(oubVar3);
                    ewbVar.q1 = null;
                }
                ewbVar.O(false);
                ewbVar.k0 = false;
                ewbVar.o0 = false;
                s50 s50Var2 = ewbVar.J0;
                if (s50Var2 != null && (dwbVar = (dwb) s50Var2.c) != null) {
                    dwbVar.setSeeking(false);
                }
                fn8 x4 = ewbVar.x();
                if (x4 != null && (tl8Var = x4.p0) != null) {
                    tl8Var.setAllowTouches(true);
                }
            }
        }
        lma lmaVar = ewbVar.x;
        boolean z3 = lmaVar != null && lmaVar.f == f;
        if (!ewbVar.n0 && !z3) {
            ewbVar.m0.onTouchEvent(motionEvent);
        }
        return ewbVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ewb ewbVar = this.m0;
        ((FrameLayout.LayoutParams) ewbVar.g1.getLayoutParams()).topMargin = an.m - an.M(2.0f);
        ewbVar.g1.getLayoutParams().height = an.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tl8 tl8Var;
        int action = motionEvent.getAction();
        ewb ewbVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            ewbVar.n0 = false;
            ewbVar.O(false);
            if (ewbVar.Z >= 1.0f) {
                ewbVar.o(true);
            } else if (!ewbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ewbVar.a0, 0.0f);
                ewbVar.K = ofFloat;
                ofFloat.addUpdateListener(new pvb(this, b));
                ewbVar.K.addListener(new qvb(this, b));
                ewbVar.K.setDuration(150L);
                ewbVar.K.setInterpolator(d93.f);
                ewbVar.K.start();
            }
            fn8 x = ewbVar.x();
            if (x != null && (tl8Var = x.p0) != null) {
                tl8Var.setAllowTouches(true);
            }
        }
        if (!ewbVar.n0 && !ewbVar.y && ewbVar.d0 == 0.0f && ((ewbVar.i0 == 0.0f || (!ewbVar.j0 && !ewbVar.k0)) && !ewbVar.m1)) {
            return false;
        }
        ewbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
