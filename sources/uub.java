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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class uub extends c5b {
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
    public final /* synthetic */ gvb m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uub(gvb gvbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = gvbVar;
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
        cm8 cm8Var;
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
        bpb bpbVar;
        float f12;
        Paint paint;
        View view;
        bpb bpbVar2;
        bvb bvbVar;
        avb avbVar;
        fm8 currentPeerView;
        ml8 ml8Var;
        bpb bpbVar3;
        byte b;
        fm8 x;
        vi9 vi9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        gvb gvbVar = this.m0;
        RectF rectF4 = gvbVar.X;
        dvb dvbVar = gvbVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(fr2.p(-16777216, (int) ((((1.0f - gvbVar.Z) * 0.5f) + 0.5f) * gvbVar.Y * 255.0f)));
        int i3 = 0;
        if (gvbVar.b) {
            boolean z3 = (1.0f - gvbVar.Z) * gvbVar.Y == 1.0f;
            if (gvbVar.N0 != z3) {
                gvbVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        fm8 currentPeerView2 = gvbVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            cm8 cm8Var2 = currentPeerView2.S0;
            if (gvbVar.Y0) {
                cm8Var2.a.getImageReceiver().u0(gvbVar.Y == 1.0f, true);
            } else {
                cm8Var2.a.getImageReceiver().u0(true, false);
            }
            if (gvbVar.k1) {
                gvbVar.k1 = false;
                View view2 = cm8Var2.a;
                ee0 ee0Var = cm8Var2.a;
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
                        if (view2.getParent() != gvbVar.r0) {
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
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), gvbVar.w.getMeasuredWidth(), gvbVar.w.getMeasuredHeight());
                gvbVar.w.getMatrix().mapRect(rectF6);
                gvbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            cm8Var = cm8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            cm8Var = null;
        }
        gvbVar.g1.setAlpha(f - gvbVar.Z);
        if (gvbVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(gvbVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        gvbVar.r0.setHorizontalProgressToDismiss((gvbVar.b0 / gvbVar.w.getMeasuredWidth()) * gvbVar.Y);
        if (gvbVar.R != 0.0f || gvbVar.S != 0.0f) {
            float f18 = gvbVar.Y;
            if (f18 != 1.0f) {
                if (gvbVar.K0 && gvbVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(dd9.d(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    gvbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    gvbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!gvbVar.K0 || dvbVar == null || dvbVar.c == null) {
                    rectF = rectF6;
                } else {
                    vub vubVar = gvbVar.w;
                    rectF = rectF6;
                    vubVar.setAlpha(vubVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                vub vubVar2 = gvbVar.w;
                float left = (gvbVar.R - vubVar2.getLeft()) - (gvbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = gvbVar.Y;
                vubVar2.setTranslationX((gvbVar.b0 * f19) + ((1.0f - f19) * left));
                vub vubVar3 = gvbVar.w;
                float top = (gvbVar.S - vubVar3.getTop()) - (gvbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = gvbVar.Y;
                vubVar3.setTranslationY((gvbVar.a0 * f20) + ((1.0f - f20) * top));
                float V1 = an.V1(gvbVar.V / gvbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                gvbVar.w.setScaleX(V1);
                gvbVar.w.setScaleY(V1);
                this.e0.rewind();
                float f21 = gvbVar.R;
                float f22 = gvbVar.V / 2.0f;
                float f23 = gvbVar.S;
                float f24 = gvbVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = gvbVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && gvbVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + gvbVar.f0, getMeasuredWidth(), getMeasuredHeight() + gvbVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (gvbVar.K0 && gvbVar.Y0) {
                    rectF7.inset(an.M(12.0f), an.M(12.0f));
                }
                float V12 = an.V1(rectF7.centerX(), rectF8.centerX(), gvbVar.Y);
                float V13 = an.V1(rectF7.centerY(), rectF8.centerY(), gvbVar.Y);
                float V14 = an.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = an.V1(rectF7.width(), rectF8.width(), f5);
                if (gvbVar.K0 && gvbVar.Y0) {
                    rectF7.inset(-an.M(12.0f), -an.M(12.0f));
                }
                RectF rectF9 = an.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = gvbVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float V16 = an.V1(gvbVar.V / 2.0f, 0.0f, f5);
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
                    int[] iArr = gvbVar.Z0;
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
                        f7 = gvbVar.T;
                        if (f7 != f6 && gvbVar.U != f6) {
                            canvas2.clipRect(f6, an.V1(f6, f7, (float) Math.pow(1.0f - gvbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), an.V1(getMeasuredHeight(), gvbVar.U, 1.0f - gvbVar.Y));
                        }
                        if (dvbVar == null && (bpbVar3 = dvbVar.m) != null && bpbVar3.w && gvbVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (dvbVar != null || dvbVar.c == null || (currentPeerView = gvbVar.r0.getCurrentPeerView()) == null || (ml8Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = dvbVar.c.U0;
                            f9 = f6;
                            rectF8.set(ml8Var.getX() + currentPeerView.getX() + gvbVar.b0 + gvbVar.w.getLeft(), ml8Var.getY() + currentPeerView.getY() + gvbVar.a0 + gvbVar.w.getTop(), ((gvbVar.b0 + gvbVar.w.getRight()) - (gvbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ml8Var.getRight()), ((gvbVar.a0 + gvbVar.w.getBottom()) - (gvbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ml8Var.getBottom()));
                            an.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = dvbVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.j0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            dvbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            dvbVar.c.u0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            avb avbVar2 = dvbVar.f;
                            if (avbVar2 != null) {
                                avbVar2.k(f32, canvas2, rectF10, gvbVar.I);
                            }
                            dvbVar.c.g(canvas2);
                            bvb bvbVar2 = dvbVar.e;
                            if (bvbVar2 != null) {
                                bvbVar2.k(canvas2, rectF10, f32);
                            }
                            dvbVar.c.u0(z6, false);
                            dvbVar.c.h0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (cm8Var != null) {
                            ee0 ee0Var2 = cm8Var.a;
                            float f33 = gvbVar.b0;
                            float f34 = gvbVar.a0;
                            if (gvbVar.K0 && gvbVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = ee0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != gvbVar.r0) {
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
                            an.Z1(gvbVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (dvbVar != null && (avbVar = dvbVar.f) != null) {
                                avbVar.k(1.0f - f8, canvas2, rectF10, gvbVar.I);
                            }
                            if (gvbVar.Y0) {
                                boolean z7 = (dvbVar == null || dvbVar.l == null) ? false : true;
                                if (z7 && gvbVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (dvbVar != null && (bpbVar2 = dvbVar.m) != null && bpbVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - an.M(4.0f), rectF10.top - an.M(4.0f), rectF10.right + an.M(4.0f), rectF10.bottom + an.M(4.0f), q28.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    ee0Var2.getImageReceiver().j0(rectF10);
                                    ee0Var2.getImageReceiver().p0((int) an.V1(rectF10.width() / 2.0f, ((dvbVar == null || dvbVar.b == null) ? null : Integer.valueOf((int) (dvbVar.b.a1[0] * ((!dvbVar.n || (view = dvbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) dvbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - gvbVar.Y));
                                    ee0Var2.getImageReceiver().u0(true, false);
                                    float f35 = z7 ? gvbVar.Y : 1.0f;
                                    if (dvbVar == null || dvbVar.k >= 1.0f || (paint = dvbVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, dvbVar.j);
                                        f10 = f8;
                                        f11 = an.V1(dvbVar.k, f35, f10);
                                    }
                                    ee0Var2.getImageReceiver().setAlpha(f11);
                                    cm8Var.a(gvbVar.Y, canvas2, rectF10, !gvb.D1);
                                    ee0Var2.getImageReceiver().g(canvas2);
                                    ee0Var2.getImageReceiver().setAlpha(f35);
                                    ee0Var2.getImageReceiver().u0(false, false);
                                    if (dvbVar != null && (bpbVar = dvbVar.m) != null && bpbVar.w) {
                                        RectF rectF11 = an.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        epb.k(1.0f - gvbVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (gvbVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = dvbVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), dvbVar.l.w());
                                            ImageReceiver imageReceiver3 = dvbVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.j0(rectF10);
                                            dvbVar.l.p0((int) (rectF10.width() / 2.0f));
                                            dvbVar.l.u0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - gvbVar.Y) * f2), 31);
                                            dvbVar.l.g(canvas2);
                                            canvas2.restore();
                                            dvbVar.l.u0(z8, false);
                                            dvbVar.l.j0(rectF12);
                                            dvbVar.l.p0(i6);
                                        }
                                        if (dvbVar != null && (bvbVar = dvbVar.e) != null) {
                                            bvbVar.k(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (gvbVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = dvbVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), dvbVar.l.w());
                                    ImageReceiver imageReceiver32 = dvbVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.j0(rectF10);
                                    dvbVar.l.p0((int) (rectF10.width() / 2.0f));
                                    dvbVar.l.u0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - gvbVar.Y) * f2), 31);
                                    dvbVar.l.g(canvas2);
                                    canvas2.restore();
                                    dvbVar.l.u0(z82, false);
                                    dvbVar.l.j0(rectF122);
                                    dvbVar.l.p0(i62);
                                }
                                if (dvbVar != null) {
                                    bvbVar.k(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (gvbVar.Q != null) {
                            float i7 = Utilities.i(gvbVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = an.P;
                                float f36 = gvbVar.R;
                                float f37 = gvbVar.S;
                                rectF13.set(f36, f37, gvbVar.V + f36, gvbVar.W + f37);
                                rectF13.inset(-an.M(16.0f), -an.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(gvbVar.O, gvbVar.P);
                                ((ul3) gvbVar.Q).C(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (gvb.D1) {
                            ArrayList arrayList = gvbVar.B0;
                            gvbVar.W();
                            gvbVar.Y = 0.0f;
                            gvbVar.Q(true);
                            gvbVar.d = false;
                            gvb.A1 = true;
                            gvbVar.f0 = gvbVar.a0;
                            if (dvbVar.d != null && (x = gvbVar.x()) != null && (vi9Var = x.S0.d) != null) {
                                vi9 vi9Var2 = dvbVar.d;
                                vi9Var.c = vi9Var2.c;
                                vi9Var.f = vi9Var2.f;
                                vi9Var.b = vi9Var2.b;
                                vi9Var.a = System.currentTimeMillis();
                                vi9Var.c();
                            }
                            gvbVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            gvbVar.J = ofFloat;
                            ofFloat.addUpdateListener(new oub(gvbVar, (byte) 1));
                            gvbVar.M0.d();
                            vub vubVar4 = gvbVar.w;
                            if (vubVar4 != null) {
                                su5.c = true;
                                b = 2;
                                vubVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            gvbVar.J.addListener(new pub(gvbVar, b));
                            gvbVar.J.setStartDelay(40L);
                            gvbVar.J.setDuration(250L);
                            gvbVar.J.setInterpolator(c93.f);
                            gvbVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            gvb.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = an.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = an.Y1(f18, gvbVar.Z0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = an.Y1(f18, gvbVar.Z0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = an.Y1(f18, gvbVar.Z0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = gvbVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, an.V1(f6, f7, (float) Math.pow(1.0f - gvbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), an.V1(getMeasuredHeight(), gvbVar.U, 1.0f - gvbVar.Y));
                }
                if (dvbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (dvbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (cm8Var != null) {
                }
                if (gvbVar.Q != null) {
                }
                canvas2.restore();
                if (gvb.D1) {
                }
            }
        }
        gvbVar.w.setAlpha(gvbVar.Y);
        float f38 = (f3 * 0.15f) + (gvbVar.Y * 0.1f) + 0.75f;
        gvbVar.w.setScaleX(f38);
        gvbVar.w.setScaleY(f38);
        gvbVar.w.setTranslationY(gvbVar.a0);
        gvbVar.w.setTranslationX(gvbVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (gvb.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        gvb gvbVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            gvbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        gvbVar.p();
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
        wub wubVar;
        int i;
        wk9 wk9Var;
        gvb gvbVar = this.m0;
        float[] fArr = gvbVar.s0;
        fm8 currentPeerView = gvbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            ql8 ql8Var = currentPeerView.o0;
            if (ql8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ql8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (gvbVar.s1 && currentPeerView != null && (wk9Var = currentPeerView.V2) != null) {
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
            wk9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            wk9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gvbVar.n0 = false;
            an.r(gvbVar.e1);
            float f3 = gvbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                gvbVar.K = ofFloat;
                ofFloat.addUpdateListener(new rub(this, b));
                gvbVar.K.addListener(new sub(this, b));
                gvbVar.K.setDuration(250L);
                gvbVar.K.setInterpolator(c93.f);
                gvbVar.K.start();
            }
            if (gvbVar.Z >= 0.3f) {
                gvbVar.o(true);
            }
            gvbVar.O(false);
            gvbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            gvbVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                rsb rsbVar = currentPeerView.g0;
                ml8 ml8Var = currentPeerView.G0;
                ls5 ls5Var = currentPeerView.j0;
                if (ls5Var != null && ls5Var.c0 && rsbVar != null && !ls5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (ml8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (ml8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(rsbVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                ls5 ls5Var2 = currentPeerView.k0;
                if (ls5Var2 != null && ls5Var2.c0 && b6Var != null && !ls5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (ml8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (ml8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            gvbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (gvbVar.y || gvbVar.K0 || gvbVar.L0) ? false : true;
        float f4 = gvbVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !gvbVar.n0 && gvbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (wubVar = gvbVar.r0).M0) == 0 && wubVar.O0 == 0.0f && floatValue < 0.0f) || (i == wubVar.getAdapter().b() - 1 && wubVar.O0 == 0.0f && floatValue > 0.0f))) || gvbVar.b0 != 0.0f) {
                float f5 = gvbVar.b0;
                if (f5 == 0.0f) {
                    gvbVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && gvbVar.c0 > 0.0f) || (floatValue > 0.0f && gvbVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                gvbVar.b0 = f5 - floatValue;
                gvbVar.V();
                float f6 = gvbVar.b0;
                if ((f6 > 0.0f && gvbVar.c0 < 0.0f) || (f6 < 0.0f && gvbVar.c0 > 0.0f)) {
                    gvbVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && gvbVar.i0 == 0.0f && !gvbVar.n0 && !gvbVar.O0 && !gvbVar.L0 && gvbVar.r0.J0 != 1) {
                    an.t1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    fm8 currentPeerView2 = gvbVar.r0.getCurrentPeerView();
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
                        if (gvbVar.i0 != 0.0f && !gvbVar.j1 && gvbVar.t0 < an.M(20.0f)) {
                            gvbVar.k(gvbVar.x.f > 0.5f);
                        }
                        fm8 x2 = gvbVar.x();
                        if (x2 != null) {
                            x2.o0.z0 = false;
                        }
                    }
                    if (z && !gvbVar.e0) {
                        gvbVar.i();
                    }
                    if (!dispatchTouchEvent && (!gvb.A1 || !gvbVar.u0)) {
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
            fm8 currentPeerView22 = gvbVar.r0.getCurrentPeerView();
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

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gvb gvbVar = this.m0;
        if (gvbVar.b && !gvbVar.c) {
            e eVar = this.l0;
            an.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new tub(this));
        q28.f(gvbVar.h).b(gvbVar, q28.G5);
        q28.f(gvbVar.h).b(gvbVar, q28.E5);
        q28.f(gvbVar.h).b(gvbVar, q28.f1);
        q28.f(gvbVar.h).b(gvbVar, q28.e1);
        q28.f(gvbVar.h).b(gvbVar, q28.F5);
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        gvb gvbVar = this.m0;
        q28.f(gvbVar.h).n(gvbVar, q28.G5);
        q28.f(gvbVar.h).n(gvbVar, q28.E5);
        q28.f(gvbVar.h).n(gvbVar, q28.f1);
        q28.f(gvbVar.h).n(gvbVar, q28.e1);
        q28.f(gvbVar.h).n(gvbVar, q28.F5);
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
        tk8 tk8Var;
        fvb fvbVar;
        fm8 currentPeerView;
        boolean z;
        boolean z2;
        ptb ptbVar;
        s50 s50Var;
        fm8 currentPeerView2;
        em8 em8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        tk8 tk8Var2;
        gvb gvbVar = this.m0;
        pl8 pl8Var = gvbVar.e1;
        if (motionEvent.getAction() == 0 && gvbVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            gvbVar.k0 = false;
            gvbVar.j0 = (gvbVar.L0 || gvbVar.v(gvbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            gvbVar.l0 = (gvbVar.L0 || gvbVar.v(gvbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            gvbVar.O(gvbVar.j0 && !gvbVar.p1);
            fm8 x2 = gvbVar.x();
            if (gvbVar.j0 && x2 != null && (tk8Var2 = x2.p0) != null) {
                tk8Var2.setAllowTouches(false);
            }
            if (gvbVar.j0 && !gvbVar.L0 && gvbVar.p1) {
                ptb ptbVar2 = new ptb(this, (byte) 4);
                gvbVar.q1 = ptbVar2;
                an.i3(ptbVar2, 150L);
            }
            if (gvbVar.j0 && !gvbVar.y && !gvbVar.L0 && !gvbVar.m1) {
                an.i3(pl8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (gvbVar.d1 && gvbVar.o0 && !gvbVar.i1 && !gvbVar.n0 && (s50Var = gvbVar.J0) != null && ((fvb) s50Var.c) != null && (currentPeerView2 = gvbVar.r0.getCurrentPeerView()) != null && (em8Var = currentPeerView2.s1) != null && em8Var.b == null && em8Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (storyItem = em8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (hh7.K0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    fvb fvbVar2 = (fvb) gvbVar.J0.c;
                    f = 1.0f;
                    if (((int) (fvbVar2.seek((x3 - this.c0) / an.M(220.0f), j) * 10.0f)) != ((int) (fvbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x3;
                    if (abs > abs2 && !gvbVar.o0 && !gvbVar.k0 && abs > an.e * 2.0f) {
                        gvbVar.k0 = true;
                    }
                    if (!gvbVar.n0 && !gvbVar.o0 && !gvbVar.y && gvbVar.l0) {
                        if (abs > abs2 && abs > an.e * 2.0f) {
                            gvbVar.n0 = true;
                            currentPeerView = gvbVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    gvbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || gvbVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || gvbVar.x1 != null) ? false : true;
                                    gvbVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        gvbVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        gvbVar.n();
                                    }
                                    gvbVar.d0 = 0.0f;
                                    ptbVar = gvbVar.q1;
                                    if (ptbVar != null) {
                                        an.r(ptbVar);
                                        gvbVar.q1.run();
                                        gvbVar.q1 = null;
                                    }
                                    an.r(pl8Var);
                                }
                            }
                            z = false;
                            gvbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || gvbVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            gvbVar.g0 = z2;
                            if (z2) {
                                gvbVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            gvbVar.d0 = 0.0f;
                            ptbVar = gvbVar.q1;
                            if (ptbVar != null) {
                            }
                            an.r(pl8Var);
                        }
                        gvbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                gvbVar.k0 = true;
            }
            if (!gvbVar.n0) {
                if (abs > abs2) {
                    gvbVar.n0 = true;
                    currentPeerView = gvbVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    gvbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || gvbVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    gvbVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    gvbVar.d0 = 0.0f;
                    ptbVar = gvbVar.q1;
                    if (ptbVar != null) {
                    }
                    an.r(pl8Var);
                }
                gvbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                an.r(pl8Var);
                ptb ptbVar3 = gvbVar.q1;
                if (ptbVar3 != null) {
                    an.r(ptbVar3);
                    gvbVar.q1 = null;
                }
                gvbVar.O(false);
                gvbVar.k0 = false;
                gvbVar.o0 = false;
                s50 s50Var2 = gvbVar.J0;
                if (s50Var2 != null && (fvbVar = (fvb) s50Var2.c) != null) {
                    fvbVar.setSeeking(false);
                }
                fm8 x4 = gvbVar.x();
                if (x4 != null && (tk8Var = x4.p0) != null) {
                    tk8Var.setAllowTouches(true);
                }
            }
        }
        lla llaVar = gvbVar.x;
        boolean z3 = llaVar != null && llaVar.f == f;
        if (!gvbVar.n0 && !z3) {
            gvbVar.m0.onTouchEvent(motionEvent);
        }
        return gvbVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gvb gvbVar = this.m0;
        ((FrameLayout.LayoutParams) gvbVar.g1.getLayoutParams()).topMargin = an.m - an.M(2.0f);
        gvbVar.g1.getLayoutParams().height = an.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tk8 tk8Var;
        int action = motionEvent.getAction();
        gvb gvbVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            gvbVar.n0 = false;
            gvbVar.O(false);
            if (gvbVar.Z >= 1.0f) {
                gvbVar.o(true);
            } else if (!gvbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gvbVar.a0, 0.0f);
                gvbVar.K = ofFloat;
                ofFloat.addUpdateListener(new rub(this, b));
                gvbVar.K.addListener(new sub(this, b));
                gvbVar.K.setDuration(150L);
                gvbVar.K.setInterpolator(c93.f);
                gvbVar.K.start();
            }
            fm8 x = gvbVar.x();
            if (x != null && (tk8Var = x.p0) != null) {
                tk8Var.setAllowTouches(true);
            }
        }
        if (!gvbVar.n0 && !gvbVar.y && gvbVar.d0 == 0.0f && ((gvbVar.i0 == 0.0f || (!gvbVar.j0 && !gvbVar.k0)) && !gvbVar.m1)) {
            return false;
        }
        gvbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
