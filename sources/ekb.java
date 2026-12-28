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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ekb extends zua {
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
    public final /* synthetic */ qkb m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ekb(qkb qkbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = qkbVar;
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
        qeb qebVar;
        float f12;
        Paint paint;
        View view;
        qeb qebVar2;
        lkb lkbVar;
        kkb kkbVar;
        bf8 currentPeerView;
        ie8 ie8Var;
        qeb qebVar3;
        byte b;
        bf8 x;
        ua9 ua9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        qkb qkbVar = this.m0;
        RectF rectF4 = qkbVar.X;
        nkb nkbVar = qkbVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(ro2.p(-16777216, (int) ((((1.0f - qkbVar.Z) * 0.5f) + 0.5f) * qkbVar.Y * 255.0f)));
        int i3 = 0;
        if (qkbVar.b) {
            boolean z3 = (1.0f - qkbVar.Z) * qkbVar.Y == 1.0f;
            if (qkbVar.N0 != z3) {
                qkbVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        bf8 currentPeerView2 = qkbVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            ye8 ye8Var2 = currentPeerView2.S0;
            if (qkbVar.Y0) {
                ye8Var2.a.getImageReceiver().t0(qkbVar.Y == 1.0f, true);
            } else {
                ye8Var2.a.getImageReceiver().t0(true, false);
            }
            if (qkbVar.k1) {
                qkbVar.k1 = false;
                View view2 = ye8Var2.a;
                od0 od0Var = ye8Var2.a;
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
                        if (view2.getParent() != qkbVar.r0) {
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
                rectF6.set(f15, f16, od0Var.getMeasuredWidth() + f15, od0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), qkbVar.w.getMeasuredWidth(), qkbVar.w.getMeasuredHeight());
                qkbVar.w.getMatrix().mapRect(rectF6);
                qkbVar.w.getMatrix().mapRect(rectF5);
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
        qkbVar.g1.setAlpha(f - qkbVar.Z);
        if (qkbVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(qkbVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        qkbVar.r0.setHorizontalProgressToDismiss((qkbVar.b0 / qkbVar.w.getMeasuredWidth()) * qkbVar.Y);
        if (qkbVar.R != 0.0f || qkbVar.S != 0.0f) {
            float f18 = qkbVar.Y;
            if (f18 != 1.0f) {
                if (qkbVar.K0 && qkbVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(g59.d(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    qkbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    qkbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!qkbVar.K0 || nkbVar == null || nkbVar.c == null) {
                    rectF = rectF6;
                } else {
                    fkb fkbVar = qkbVar.w;
                    rectF = rectF6;
                    fkbVar.setAlpha(fkbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                fkb fkbVar2 = qkbVar.w;
                float left = (qkbVar.R - fkbVar2.getLeft()) - (qkbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = qkbVar.Y;
                fkbVar2.setTranslationX((qkbVar.b0 * f19) + ((1.0f - f19) * left));
                fkb fkbVar3 = qkbVar.w;
                float top = (qkbVar.S - fkbVar3.getTop()) - (qkbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = qkbVar.Y;
                fkbVar3.setTranslationY((qkbVar.a0 * f20) + ((1.0f - f20) * top));
                float V1 = nm.V1(qkbVar.V / qkbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                qkbVar.w.setScaleX(V1);
                qkbVar.w.setScaleY(V1);
                this.e0.rewind();
                float f21 = qkbVar.R;
                float f22 = qkbVar.V / 2.0f;
                float f23 = qkbVar.S;
                float f24 = qkbVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = qkbVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && qkbVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + qkbVar.f0, getMeasuredWidth(), getMeasuredHeight() + qkbVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (qkbVar.K0 && qkbVar.Y0) {
                    rectF7.inset(nm.M(12.0f), nm.M(12.0f));
                }
                float V12 = nm.V1(rectF7.centerX(), rectF8.centerX(), qkbVar.Y);
                float V13 = nm.V1(rectF7.centerY(), rectF8.centerY(), qkbVar.Y);
                float V14 = nm.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = nm.V1(rectF7.width(), rectF8.width(), f5);
                if (qkbVar.K0 && qkbVar.Y0) {
                    rectF7.inset(-nm.M(12.0f), -nm.M(12.0f));
                }
                RectF rectF9 = nm.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = qkbVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float V16 = nm.V1(qkbVar.V / 2.0f, 0.0f, f5);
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
                    int[] iArr = qkbVar.Z0;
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
                        f7 = qkbVar.T;
                        if (f7 != f6 && qkbVar.U != f6) {
                            canvas2.clipRect(f6, nm.V1(f6, f7, (float) Math.pow(1.0f - qkbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), nm.V1(getMeasuredHeight(), qkbVar.U, 1.0f - qkbVar.Y));
                        }
                        if (nkbVar == null && (qebVar3 = nkbVar.m) != null && qebVar3.w && qkbVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (nkbVar != null || nkbVar.c == null || (currentPeerView = qkbVar.r0.getCurrentPeerView()) == null || (ie8Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = nkbVar.c.U0;
                            f9 = f6;
                            rectF8.set(ie8Var.getX() + currentPeerView.getX() + qkbVar.b0 + qkbVar.w.getLeft(), ie8Var.getY() + currentPeerView.getY() + qkbVar.a0 + qkbVar.w.getTop(), ((qkbVar.b0 + qkbVar.w.getRight()) - (qkbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ie8Var.getRight()), ((qkbVar.a0 + qkbVar.w.getBottom()) - (qkbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ie8Var.getBottom()));
                            nm.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = nkbVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.i0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            nkbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            nkbVar.c.t0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            kkb kkbVar2 = nkbVar.f;
                            if (kkbVar2 != null) {
                                kkbVar2.k(f32, canvas2, rectF10, qkbVar.I);
                            }
                            nkbVar.c.g(canvas2);
                            lkb lkbVar2 = nkbVar.e;
                            if (lkbVar2 != null) {
                                lkbVar2.k(canvas2, rectF10, f32);
                            }
                            nkbVar.c.t0(z6, false);
                            nkbVar.c.g0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (ye8Var != null) {
                            od0 od0Var2 = ye8Var.a;
                            float f33 = qkbVar.b0;
                            float f34 = qkbVar.a0;
                            if (qkbVar.K0 && qkbVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = od0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != qkbVar.r0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, od0Var2.getMeasuredWidth() + f33, od0Var2.getMeasuredHeight() + f34);
                            }
                            nm.Z1(qkbVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (nkbVar != null && (kkbVar = nkbVar.f) != null) {
                                kkbVar.k(1.0f - f8, canvas2, rectF10, qkbVar.I);
                            }
                            if (qkbVar.Y0) {
                                boolean z7 = (nkbVar == null || nkbVar.l == null) ? false : true;
                                if (z7 && qkbVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (nkbVar != null && (qebVar2 = nkbVar.m) != null && qebVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - nm.M(4.0f), rectF10.top - nm.M(4.0f), rectF10.right + nm.M(4.0f), rectF10.bottom + nm.M(4.0f), yv7.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    od0Var2.getImageReceiver().i0(rectF10);
                                    od0Var2.getImageReceiver().o0((int) nm.V1(rectF10.width() / 2.0f, ((nkbVar == null || nkbVar.b == null) ? null : Integer.valueOf((int) (nkbVar.b.a1[0] * ((!nkbVar.n || (view = nkbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) nkbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - qkbVar.Y));
                                    od0Var2.getImageReceiver().t0(true, false);
                                    float f35 = z7 ? qkbVar.Y : 1.0f;
                                    if (nkbVar == null || nkbVar.k >= 1.0f || (paint = nkbVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, nkbVar.j);
                                        f10 = f8;
                                        f11 = nm.V1(nkbVar.k, f35, f10);
                                    }
                                    od0Var2.getImageReceiver().setAlpha(f11);
                                    ye8Var.a(qkbVar.Y, canvas2, rectF10, !qkb.D1);
                                    od0Var2.getImageReceiver().g(canvas2);
                                    od0Var2.getImageReceiver().setAlpha(f35);
                                    od0Var2.getImageReceiver().t0(false, false);
                                    if (nkbVar != null && (qebVar = nkbVar.m) != null && qebVar.w) {
                                        RectF rectF11 = nm.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        teb.k(1.0f - qkbVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (qkbVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = nkbVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), nkbVar.l.w());
                                            ImageReceiver imageReceiver3 = nkbVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.i0(rectF10);
                                            nkbVar.l.o0((int) (rectF10.width() / 2.0f));
                                            nkbVar.l.t0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - qkbVar.Y) * f2), 31);
                                            nkbVar.l.g(canvas2);
                                            canvas2.restore();
                                            nkbVar.l.t0(z8, false);
                                            nkbVar.l.i0(rectF12);
                                            nkbVar.l.o0(i6);
                                        }
                                        if (nkbVar != null && (lkbVar = nkbVar.e) != null) {
                                            lkbVar.k(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (qkbVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = nkbVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), nkbVar.l.w());
                                    ImageReceiver imageReceiver32 = nkbVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.i0(rectF10);
                                    nkbVar.l.o0((int) (rectF10.width() / 2.0f));
                                    nkbVar.l.t0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - qkbVar.Y) * f2), 31);
                                    nkbVar.l.g(canvas2);
                                    canvas2.restore();
                                    nkbVar.l.t0(z82, false);
                                    nkbVar.l.i0(rectF122);
                                    nkbVar.l.o0(i62);
                                }
                                if (nkbVar != null) {
                                    lkbVar.k(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (qkbVar.Q != null) {
                            float i7 = Utilities.i(qkbVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = nm.P;
                                float f36 = qkbVar.R;
                                float f37 = qkbVar.S;
                                rectF13.set(f36, f37, qkbVar.V + f36, qkbVar.W + f37);
                                rectF13.inset(-nm.M(16.0f), -nm.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(qkbVar.O, qkbVar.P);
                                ((xi3) qkbVar.Q).E(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (qkb.D1) {
                            ArrayList arrayList = qkbVar.B0;
                            qkbVar.W();
                            qkbVar.Y = 0.0f;
                            qkbVar.Q(true);
                            qkbVar.d = false;
                            qkb.A1 = true;
                            qkbVar.f0 = qkbVar.a0;
                            if (nkbVar.d != null && (x = qkbVar.x()) != null && (ua9Var = x.S0.d) != null) {
                                ua9 ua9Var2 = nkbVar.d;
                                ua9Var.c = ua9Var2.c;
                                ua9Var.f = ua9Var2.f;
                                ua9Var.b = ua9Var2.b;
                                ua9Var.a = System.currentTimeMillis();
                                ua9Var.c();
                            }
                            qkbVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            qkbVar.J = ofFloat;
                            ofFloat.addUpdateListener(new yjb(qkbVar, (byte) 1));
                            qkbVar.M0.d();
                            fkb fkbVar4 = qkbVar.w;
                            if (fkbVar4 != null) {
                                fp5.c = true;
                                b = 2;
                                fkbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            qkbVar.J.addListener(new zjb(qkbVar, b));
                            qkbVar.J.setStartDelay(40L);
                            qkbVar.J.setDuration(250L);
                            qkbVar.J.setInterpolator(h63.f);
                            qkbVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            qkb.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = nm.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = nm.Y1(f18, qkbVar.Z0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = nm.Y1(f18, qkbVar.Z0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = nm.Y1(f18, qkbVar.Z0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = qkbVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, nm.V1(f6, f7, (float) Math.pow(1.0f - qkbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), nm.V1(getMeasuredHeight(), qkbVar.U, 1.0f - qkbVar.Y));
                }
                if (nkbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (nkbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (ye8Var != null) {
                }
                if (qkbVar.Q != null) {
                }
                canvas2.restore();
                if (qkb.D1) {
                }
            }
        }
        qkbVar.w.setAlpha(qkbVar.Y);
        float f38 = (f3 * 0.15f) + (qkbVar.Y * 0.1f) + 0.75f;
        qkbVar.w.setScaleX(f38);
        qkbVar.w.setScaleY(f38);
        qkbVar.w.setTranslationY(qkbVar.a0);
        qkbVar.w.setTranslationX(qkbVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (qkb.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        qkb qkbVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            qkbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        qkbVar.p();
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
        gkb gkbVar;
        int i;
        vc9 vc9Var;
        qkb qkbVar = this.m0;
        float[] fArr = qkbVar.s0;
        bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            me8 me8Var = currentPeerView.o0;
            if (me8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!me8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (qkbVar.s1 && currentPeerView != null && (vc9Var = currentPeerView.V2) != null) {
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
            Rect rect = nm.Q;
            vc9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            vc9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            qkbVar.n0 = false;
            nm.r(qkbVar.e1);
            float f3 = qkbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                qkbVar.K = ofFloat;
                ofFloat.addUpdateListener(new bkb(this, b));
                qkbVar.K.addListener(new ckb(this, b));
                qkbVar.K.setDuration(250L);
                qkbVar.K.setInterpolator(h63.f);
                qkbVar.K.start();
            }
            if (qkbVar.Z >= 0.3f) {
                qkbVar.o(true);
            }
            qkbVar.O(false);
            qkbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            qkbVar.e0 = false;
            if (currentPeerView != null) {
                a6 a6Var = currentPeerView.c0;
                dib dibVar = currentPeerView.g0;
                ie8 ie8Var = currentPeerView.G0;
                ym5 ym5Var = currentPeerView.j0;
                if (ym5Var != null && ym5Var.c0 && dibVar != null && !ym5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (ie8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (ie8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(dibVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                ym5 ym5Var2 = currentPeerView.k0;
                if (ym5Var2 != null && ym5Var2.c0 && a6Var != null && !ym5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (ie8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (ie8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(a6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            qkbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (qkbVar.y || qkbVar.K0 || qkbVar.L0) ? false : true;
        float f4 = qkbVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !qkbVar.n0 && qkbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (gkbVar = qkbVar.r0).M0) == 0 && gkbVar.O0 == 0.0f && floatValue < 0.0f) || (i == gkbVar.getAdapter().b() - 1 && gkbVar.O0 == 0.0f && floatValue > 0.0f))) || qkbVar.b0 != 0.0f) {
                float f5 = qkbVar.b0;
                if (f5 == 0.0f) {
                    qkbVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && qkbVar.c0 > 0.0f) || (floatValue > 0.0f && qkbVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                qkbVar.b0 = f5 - floatValue;
                qkbVar.V();
                float f6 = qkbVar.b0;
                if ((f6 > 0.0f && qkbVar.c0 < 0.0f) || (f6 < 0.0f && qkbVar.c0 > 0.0f)) {
                    qkbVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && qkbVar.i0 == 0.0f && !qkbVar.n0 && !qkbVar.O0 && !qkbVar.L0 && qkbVar.r0.J0 != 1) {
                    nm.t1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    bf8 currentPeerView2 = qkbVar.r0.getCurrentPeerView();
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
                        if (qkbVar.i0 != 0.0f && !qkbVar.j1 && qkbVar.t0 < nm.M(20.0f)) {
                            qkbVar.k(qkbVar.x.f > 0.5f);
                        }
                        bf8 x2 = qkbVar.x();
                        if (x2 != null) {
                            x2.o0.z0 = false;
                        }
                    }
                    if (z && !qkbVar.e0) {
                        qkbVar.j();
                    }
                    if (!dispatchTouchEvent && (!qkb.A1 || !qkbVar.u0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            nm.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            bf8 currentPeerView22 = qkbVar.r0.getCurrentPeerView();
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

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qkb qkbVar = this.m0;
        if (qkbVar.b && !qkbVar.c) {
            e eVar = this.l0;
            nm.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new dkb(this));
        yv7.f(qkbVar.h).b(qkbVar, yv7.G5);
        yv7.f(qkbVar.h).b(qkbVar, yv7.E5);
        yv7.f(qkbVar.h).b(qkbVar, yv7.f1);
        yv7.f(qkbVar.h).b(qkbVar, yv7.e1);
        yv7.f(qkbVar.h).b(qkbVar, yv7.F5);
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        qkb qkbVar = this.m0;
        yv7.f(qkbVar.h).n(qkbVar, yv7.G5);
        yv7.f(qkbVar.h).n(qkbVar, yv7.E5);
        yv7.f(qkbVar.h).n(qkbVar, yv7.f1);
        yv7.f(qkbVar.h).n(qkbVar, yv7.e1);
        yv7.f(qkbVar.h).n(qkbVar, yv7.F5);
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
        qd8 qd8Var;
        pkb pkbVar;
        bf8 currentPeerView;
        boolean z;
        boolean z2;
        ghb ghbVar;
        d50 d50Var;
        bf8 currentPeerView2;
        af8 af8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        qd8 qd8Var2;
        qkb qkbVar = this.m0;
        le8 le8Var = qkbVar.e1;
        if (motionEvent.getAction() == 0 && qkbVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            qkbVar.k0 = false;
            qkbVar.j0 = (qkbVar.L0 || qkbVar.v(qkbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            qkbVar.l0 = (qkbVar.L0 || qkbVar.v(qkbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            qkbVar.O(qkbVar.j0 && !qkbVar.p1);
            bf8 x2 = qkbVar.x();
            if (qkbVar.j0 && x2 != null && (qd8Var2 = x2.p0) != null) {
                qd8Var2.setAllowTouches(false);
            }
            if (qkbVar.j0 && !qkbVar.L0 && qkbVar.p1) {
                ghb ghbVar2 = new ghb(this, (byte) 7);
                qkbVar.q1 = ghbVar2;
                nm.i3(ghbVar2, 150L);
            }
            if (qkbVar.j0 && !qkbVar.y && !qkbVar.L0 && !qkbVar.m1) {
                nm.i3(le8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (qkbVar.d1 && qkbVar.o0 && !qkbVar.i1 && !qkbVar.n0 && (d50Var = qkbVar.J0) != null && ((pkb) d50Var.c) != null && (currentPeerView2 = qkbVar.r0.getCurrentPeerView()) != null && (af8Var = currentPeerView2.s1) != null && af8Var.b == null && af8Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (storyItem = af8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (xa7.K0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    pkb pkbVar2 = (pkb) qkbVar.J0.c;
                    f = 1.0f;
                    if (((int) (pkbVar2.seek((x3 - this.c0) / nm.M(220.0f), j) * 10.0f)) != ((int) (pkbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x3;
                    if (abs > abs2 && !qkbVar.o0 && !qkbVar.k0 && abs > nm.e * 2.0f) {
                        qkbVar.k0 = true;
                    }
                    if (!qkbVar.n0 && !qkbVar.o0 && !qkbVar.y && qkbVar.l0) {
                        if (abs > abs2 && abs > nm.e * 2.0f) {
                            qkbVar.n0 = true;
                            currentPeerView = qkbVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    qkbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || qkbVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || qkbVar.x1 != null) ? false : true;
                                    qkbVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        qkbVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        qkbVar.n();
                                    }
                                    qkbVar.d0 = 0.0f;
                                    ghbVar = qkbVar.q1;
                                    if (ghbVar != null) {
                                        nm.r(ghbVar);
                                        qkbVar.q1.run();
                                        qkbVar.q1 = null;
                                    }
                                    nm.r(le8Var);
                                }
                            }
                            z = false;
                            qkbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || qkbVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            qkbVar.g0 = z2;
                            if (z2) {
                                qkbVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            qkbVar.d0 = 0.0f;
                            ghbVar = qkbVar.q1;
                            if (ghbVar != null) {
                            }
                            nm.r(le8Var);
                        }
                        qkbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                qkbVar.k0 = true;
            }
            if (!qkbVar.n0) {
                if (abs > abs2) {
                    qkbVar.n0 = true;
                    currentPeerView = qkbVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    qkbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || qkbVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    qkbVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    qkbVar.d0 = 0.0f;
                    ghbVar = qkbVar.q1;
                    if (ghbVar != null) {
                    }
                    nm.r(le8Var);
                }
                qkbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                nm.r(le8Var);
                ghb ghbVar3 = qkbVar.q1;
                if (ghbVar3 != null) {
                    nm.r(ghbVar3);
                    qkbVar.q1 = null;
                }
                qkbVar.O(false);
                qkbVar.k0 = false;
                qkbVar.o0 = false;
                d50 d50Var2 = qkbVar.J0;
                if (d50Var2 != null && (pkbVar = (pkb) d50Var2.c) != null) {
                    pkbVar.setSeeking(false);
                }
                bf8 x4 = qkbVar.x();
                if (x4 != null && (qd8Var = x4.p0) != null) {
                    qd8Var.setAllowTouches(true);
                }
            }
        }
        jca jcaVar = qkbVar.x;
        boolean z3 = jcaVar != null && jcaVar.f == f;
        if (!qkbVar.n0 && !z3) {
            qkbVar.m0.onTouchEvent(motionEvent);
        }
        return qkbVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qkb qkbVar = this.m0;
        ((FrameLayout.LayoutParams) qkbVar.g1.getLayoutParams()).topMargin = nm.m - nm.M(2.0f);
        qkbVar.g1.getLayoutParams().height = nm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qd8 qd8Var;
        int action = motionEvent.getAction();
        qkb qkbVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            qkbVar.n0 = false;
            qkbVar.O(false);
            if (qkbVar.Z >= 1.0f) {
                qkbVar.o(true);
            } else if (!qkbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(qkbVar.a0, 0.0f);
                qkbVar.K = ofFloat;
                ofFloat.addUpdateListener(new bkb(this, b));
                qkbVar.K.addListener(new ckb(this, b));
                qkbVar.K.setDuration(150L);
                qkbVar.K.setInterpolator(h63.f);
                qkbVar.K.start();
            }
            bf8 x = qkbVar.x();
            if (x != null && (qd8Var = x.p0) != null) {
                qd8Var.setAllowTouches(true);
            }
        }
        if (!qkbVar.n0 && !qkbVar.y && qkbVar.d0 == 0.0f && ((qkbVar.i0 == 0.0f || (!qkbVar.j0 && !qkbVar.k0)) && !qkbVar.m1)) {
            return false;
        }
        qkbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
