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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class emb extends nwa {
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
    public final /* synthetic */ qmb j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emb(qmb qmbVar, Context context, e eVar) {
        super(context, null);
        this.j0 = qmbVar;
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
        cf8 cf8Var;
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
        pgb pgbVar;
        float f12;
        Paint paint;
        View view;
        pgb pgbVar2;
        lmb lmbVar;
        kmb kmbVar;
        ff8 currentPeerView;
        le8 le8Var;
        pgb pgbVar3;
        byte b;
        ff8 w;
        jb9 jb9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        qmb qmbVar = this.j0;
        RectF rectF4 = qmbVar.U;
        nmb nmbVar = qmbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(hp2.o(-16777216, (int) ((((1.0f - qmbVar.W) * 0.5f) + 0.5f) * qmbVar.V * 255.0f)));
        int i3 = 0;
        if (qmbVar.b) {
            boolean z3 = (1.0f - qmbVar.W) * qmbVar.V == 1.0f;
            if (qmbVar.K0 != z3) {
                qmbVar.K0 = z3;
                e eVar = this.i0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        ff8 currentPeerView2 = qmbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.g0;
        RectF rectF6 = this.f0;
        if (currentPeerView2 != null) {
            cf8 cf8Var2 = currentPeerView2.P0;
            if (qmbVar.V0) {
                cf8Var2.a.getImageReceiver().v0(qmbVar.V == 1.0f, true);
            } else {
                cf8Var2.a.getImageReceiver().v0(true, false);
            }
            if (qmbVar.h1) {
                qmbVar.h1 = false;
                View view2 = cf8Var2.a;
                vc0 vc0Var = cf8Var2.a;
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
                        if (view2.getParent() != qmbVar.o0) {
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
                rectF5.set(0.0f, currentPeerView2.D0.getTop() + currentPeerView2.getTop(), qmbVar.w.getMeasuredWidth(), qmbVar.w.getMeasuredHeight());
                qmbVar.w.getMatrix().mapRect(rectF6);
                qmbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            cf8Var = cf8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            cf8Var = null;
        }
        qmbVar.d1.setAlpha(f - qmbVar.W);
        if (qmbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(qmbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        qmbVar.o0.setHorizontalProgressToDismiss((qmbVar.Y / qmbVar.w.getMeasuredWidth()) * qmbVar.V);
        if (qmbVar.O != 0.0f || qmbVar.P != 0.0f) {
            float f18 = qmbVar.V;
            if (f18 != 1.0f) {
                if (qmbVar.H0 && qmbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(e37.z(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    qmbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    qmbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!qmbVar.H0 || nmbVar == null || nmbVar.c == null) {
                    rectF = rectF6;
                } else {
                    fmb fmbVar = qmbVar.w;
                    rectF = rectF6;
                    fmbVar.setAlpha(fmbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                fmb fmbVar2 = qmbVar.w;
                float left = (qmbVar.O - fmbVar2.getLeft()) - (qmbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = qmbVar.V;
                fmbVar2.setTranslationX((qmbVar.Y * f19) + ((1.0f - f19) * left));
                fmb fmbVar3 = qmbVar.w;
                float top = (qmbVar.P - fmbVar3.getTop()) - (qmbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = qmbVar.V;
                fmbVar3.setTranslationY((qmbVar.X * f20) + ((1.0f - f20) * top));
                float U1 = bm.U1(qmbVar.S / qmbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                qmbVar.w.setScaleX(U1);
                qmbVar.w.setScaleY(U1);
                this.b0.rewind();
                float f21 = qmbVar.O;
                float f22 = qmbVar.S / 2.0f;
                float f23 = qmbVar.P;
                float f24 = qmbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.c0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = qmbVar.H0;
                RectF rectF8 = this.d0;
                if (z4 && qmbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.D0.getTop() + qmbVar.c0, getMeasuredWidth(), getMeasuredHeight() + qmbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (qmbVar.H0 && qmbVar.V0) {
                    rectF7.inset(bm.M(12.0f), bm.M(12.0f));
                }
                float U12 = bm.U1(rectF7.centerX(), rectF8.centerX(), qmbVar.V);
                float U13 = bm.U1(rectF7.centerY(), rectF8.centerY(), qmbVar.V);
                float U14 = bm.U1(rectF7.height(), rectF8.height(), f5);
                float U15 = bm.U1(rectF7.width(), rectF8.width(), f5);
                if (qmbVar.H0 && qmbVar.V0) {
                    rectF7.inset(-bm.M(12.0f), -bm.M(12.0f));
                }
                RectF rectF9 = bm.P;
                float f26 = U15 / 2.0f;
                float f27 = U14 / 2.0f;
                rectF9.set(U12 - f26, U13 - f27, U12 + f26, U13 + f27);
                boolean z5 = qmbVar.V0;
                float[] fArr2 = this.a0;
                if (z5) {
                    float U16 = bm.U1(qmbVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = qmbVar.W0;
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
                        f7 = qmbVar.Q;
                        if (f7 != f6 && qmbVar.R != f6) {
                            canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - qmbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), qmbVar.R, 1.0f - qmbVar.V));
                        }
                        if (nmbVar == null && (pgbVar3 = nmbVar.m) != null && pgbVar3.w && qmbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.b0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.e0;
                        if (nmbVar != null || nmbVar.c == null || (currentPeerView = qmbVar.o0.getCurrentPeerView()) == null || (le8Var = currentPeerView.D0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = nmbVar.c.R0;
                            rectF8.set(le8Var.getX() + currentPeerView.getX() + qmbVar.Y + qmbVar.w.getLeft(), le8Var.getY() + currentPeerView.getY() + qmbVar.X + qmbVar.w.getTop(), ((qmbVar.Y + qmbVar.w.getRight()) - (qmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - le8Var.getRight()), ((qmbVar.X + qmbVar.w.getBottom()) - (qmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - le8Var.getBottom()));
                            bm.Y1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = nmbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            nmbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            nmbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            kmb kmbVar2 = nmbVar.f;
                            if (kmbVar2 != null) {
                                kmbVar2.g(f32, canvas2, rectF10, qmbVar.F);
                            }
                            nmbVar.c.h(canvas2, null);
                            lmb lmbVar2 = nmbVar.e;
                            if (lmbVar2 != null) {
                                lmbVar2.m(canvas2, rectF10, f32);
                            }
                            nmbVar.c.v0(z6, false);
                            nmbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (cf8Var == null) {
                            vc0 vc0Var2 = cf8Var.a;
                            float f33 = qmbVar.Y;
                            float f34 = qmbVar.X;
                            if (qmbVar.H0 && qmbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = vc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != qmbVar.o0) {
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
                            bm.Y1(qmbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (nmbVar != null && (kmbVar = nmbVar.f) != null) {
                                kmbVar.g(1.0f - f8, canvas2, rectF10, qmbVar.F);
                            }
                            if (qmbVar.V0) {
                                boolean z7 = (nmbVar == null || nmbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (qmbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (qmbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = nmbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), nmbVar.l.x());
                                            ImageReceiver imageReceiver3 = nmbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            nmbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            nmbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - qmbVar.V) * f2), 31);
                                            nmbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            nmbVar.l.v0(z8, false);
                                            nmbVar.l.k0(rectF11);
                                            nmbVar.l.q0(i6);
                                        }
                                        if (nmbVar != null && (lmbVar = nmbVar.e) != null) {
                                            lmbVar.m(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (nmbVar != null && (pgbVar2 = nmbVar.m) != null && pgbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - bm.M(4.0f), rectF10.top - bm.M(4.0f), rectF10.right + bm.M(4.0f), rectF10.bottom + bm.M(4.0f), sv7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                vc0Var2.getImageReceiver().k0(rectF10);
                                vc0Var2.getImageReceiver().q0((int) bm.U1(rectF10.width() / 2.0f, ((nmbVar == null || nmbVar.b == null) ? null : Integer.valueOf((int) (nmbVar.b.X0[0] * ((!nmbVar.n || (view = nmbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) nmbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - qmbVar.V));
                                vc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? qmbVar.V : 1.0f;
                                if (nmbVar == null || nmbVar.k >= 1.0f || (paint = nmbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, nmbVar.j);
                                    f10 = f8;
                                    f11 = bm.U1(nmbVar.k, f35, f10);
                                }
                                vc0Var2.getImageReceiver().setAlpha(f11);
                                cf8Var.a(qmbVar.V, canvas2, rectF10, !qmb.A1);
                                vc0Var2.getImageReceiver().h(canvas2, null);
                                vc0Var2.getImageReceiver().setAlpha(f35);
                                vc0Var2.getImageReceiver().v0(false, false);
                                if (nmbVar != null && (pgbVar = nmbVar.m) != null && pgbVar.w) {
                                    RectF rectF12 = bm.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    sgb.k(1.0f - qmbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (qmbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = nmbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), nmbVar.l.x());
                                        ImageReceiver imageReceiver32 = nmbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        nmbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        nmbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - qmbVar.V) * f2), 31);
                                        nmbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        nmbVar.l.v0(z82, false);
                                        nmbVar.l.k0(rectF112);
                                        nmbVar.l.q0(i62);
                                    }
                                    if (nmbVar != null) {
                                        lmbVar.m(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (qmbVar.V != f12) {
                                }
                                if (nmbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (qmbVar.N != null) {
                            float i7 = Utilities.i(qmbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = bm.P;
                                float f36 = qmbVar.O;
                                float f37 = qmbVar.P;
                                rectF13.set(f36, f37, qmbVar.S + f36, qmbVar.T + f37);
                                rectF13.inset(-bm.M(16.0f), -bm.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(qmbVar.L, qmbVar.M);
                                ((ki3) qmbVar.N).I(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (qmb.A1) {
                            ArrayList arrayList = qmbVar.y0;
                            qmbVar.W();
                            qmbVar.V = f9;
                            qmbVar.Q(true);
                            qmbVar.d = false;
                            qmb.x1 = true;
                            qmbVar.c0 = qmbVar.X;
                            if (nmbVar.d != null && (w = qmbVar.w()) != null && (jb9Var = w.P0.d) != null) {
                                jb9 jb9Var2 = nmbVar.d;
                                jb9Var.c = jb9Var2.c;
                                jb9Var.f = jb9Var2.f;
                                jb9Var.b = jb9Var2.b;
                                jb9Var.a = System.currentTimeMillis();
                                jb9Var.c();
                            }
                            qmbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            qmbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new ylb(qmbVar, (byte) 1));
                            qmbVar.J0.d();
                            fmb fmbVar4 = qmbVar.w;
                            if (fmbVar4 != null) {
                                cp5.c = true;
                                b = 2;
                                fmbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            qmbVar.G.addListener(new zlb(qmbVar, b));
                            qmbVar.G.setStartDelay(40L);
                            qmbVar.G.setDuration(250L);
                            qmbVar.G.setInterpolator(f73.f);
                            qmbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            qmb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float X1 = bm.X1(f18, iArr[i], i9);
                    fArr[z] = X1;
                    fArr[i9] = X1;
                    float X12 = bm.X1(f18, qmbVar.W0[z], i9);
                    fArr[3] = X12;
                    fArr[i2] = X12;
                    float X13 = bm.X1(f18, qmbVar.W0[i2], i9);
                    fArr[5] = X13;
                    fArr[4] = X13;
                    float X14 = bm.X1(f18, qmbVar.W0[3], i9);
                    fArr[7] = X14;
                    fArr[6] = X14;
                }
                f6 = 0.0f;
                this.b0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = qmbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - qmbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), qmbVar.R, 1.0f - qmbVar.V));
                }
                if (nmbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.b0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.e0;
                if (nmbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (cf8Var == null) {
                }
                if (qmbVar.N != null) {
                }
                canvas2.restore();
                if (qmb.A1) {
                }
            }
        }
        qmbVar.w.setAlpha(qmbVar.V);
        float f38 = (f3 * 0.15f) + (qmbVar.V * 0.1f) + 0.75f;
        qmbVar.w.setScaleX(f38);
        qmbVar.w.setScaleY(f38);
        qmbVar.w.setTranslationY(qmbVar.X);
        qmbVar.w.setTranslationX(qmbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (qmb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        qmb qmbVar = this.j0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            qmbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        qmbVar.p();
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
        gmb gmbVar;
        int i;
        kd9 kd9Var;
        qmb qmbVar = this.j0;
        float[] fArr = qmbVar.p0;
        ff8 currentPeerView = qmbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            pe8 pe8Var = currentPeerView.l0;
            if (pe8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!pe8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (qmbVar.p1 && currentPeerView != null && (kd9Var = currentPeerView.S2) != null) {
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
            kd9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            kd9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            qmbVar.k0 = false;
            bm.r(qmbVar.b1);
            float f3 = qmbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                qmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new bmb(this, b));
                qmbVar.H.addListener(new cmb(this, b));
                qmbVar.H.setDuration(250L);
                qmbVar.H.setInterpolator(f73.f);
                qmbVar.H.start();
            }
            if (qmbVar.W >= 0.3f) {
                qmbVar.o(true);
            }
            qmbVar.O(false);
            qmbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            qmbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                ckb ckbVar = currentPeerView.d0;
                le8 le8Var = currentPeerView.D0;
                vm5 vm5Var = currentPeerView.g0;
                if (vm5Var != null && vm5Var.W && ckbVar != null && !vm5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (le8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (le8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(ckbVar, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
                vm5 vm5Var2 = currentPeerView.h0;
                if (vm5Var2 != null && vm5Var2.W && b6Var != null && !vm5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (le8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (le8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            qmbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (qmbVar.y || qmbVar.H0 || qmbVar.I0) ? false : true;
        float f4 = qmbVar.f0;
        SparseArray sparseArray = this.h0;
        if (f4 == 0.0f && !qmbVar.k0 && qmbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (gmbVar = qmbVar.o0).J0) == 0 && gmbVar.L0 == 0.0f && floatValue < 0.0f) || (i == gmbVar.getAdapter().b() - 1 && gmbVar.L0 == 0.0f && floatValue > 0.0f))) || qmbVar.Y != 0.0f) {
                float f5 = qmbVar.Y;
                if (f5 == 0.0f) {
                    qmbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && qmbVar.Z > 0.0f) || (floatValue > 0.0f && qmbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                qmbVar.Y = f5 - floatValue;
                qmbVar.V();
                float f6 = qmbVar.Y;
                if ((f6 > 0.0f && qmbVar.Z < 0.0f) || (f6 < 0.0f && qmbVar.Z > 0.0f)) {
                    qmbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && qmbVar.f0 == 0.0f && !qmbVar.k0 && !qmbVar.L0 && !qmbVar.I0 && qmbVar.o0.G0 != 1) {
                    bm.s1(currentPeerView.D0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    ff8 currentPeerView2 = qmbVar.o0.getCurrentPeerView();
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
                        if (qmbVar.f0 != 0.0f && !qmbVar.g1 && qmbVar.q0 < bm.M(20.0f)) {
                            qmbVar.k(qmbVar.x.f > 0.5f);
                        }
                        ff8 w = qmbVar.w();
                        if (w != null) {
                            w.l0.w0 = false;
                        }
                    }
                    if (z && !qmbVar.b0) {
                        qmbVar.i();
                    }
                    if (!dispatchTouchEvent && (!qmb.x1 || !qmbVar.r0)) {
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
            ff8 currentPeerView22 = qmbVar.o0.getCurrentPeerView();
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

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qmb qmbVar = this.j0;
        if (qmbVar.b && !qmbVar.c) {
            e eVar = this.i0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new dmb(this));
        sv7.f(qmbVar.h).b(qmbVar, sv7.C5);
        sv7.f(qmbVar.h).b(qmbVar, sv7.A5);
        sv7.f(qmbVar.h).b(qmbVar, sv7.f1);
        sv7.f(qmbVar.h).b(qmbVar, sv7.e1);
        sv7.f(qmbVar.h).b(qmbVar, sv7.B5);
    }

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        qmb qmbVar = this.j0;
        sv7.f(qmbVar.h).n(qmbVar, sv7.C5);
        sv7.f(qmbVar.h).n(qmbVar, sv7.A5);
        sv7.f(qmbVar.h).n(qmbVar, sv7.f1);
        sv7.f(qmbVar.h).n(qmbVar, sv7.e1);
        sv7.f(qmbVar.h).n(qmbVar, sv7.B5);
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
        td8 td8Var;
        pmb pmbVar;
        ff8 currentPeerView;
        boolean z;
        boolean z2;
        y8b y8bVar;
        k40 k40Var;
        ff8 currentPeerView2;
        ef8 ef8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        td8 td8Var2;
        qmb qmbVar = this.j0;
        oe8 oe8Var = qmbVar.b1;
        if (motionEvent.getAction() == 0 && qmbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.W = x;
            this.U = x;
            this.V = motionEvent.getY();
            qmbVar.h0 = false;
            qmbVar.g0 = (qmbVar.I0 || qmbVar.v(qmbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            qmbVar.i0 = (qmbVar.I0 || qmbVar.v(qmbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            qmbVar.O(qmbVar.g0 && !qmbVar.m1);
            ff8 w = qmbVar.w();
            if (qmbVar.g0 && w != null && (td8Var2 = w.m0) != null) {
                td8Var2.setAllowTouches(false);
            }
            if (qmbVar.g0 && !qmbVar.I0 && qmbVar.m1) {
                y8b y8bVar2 = new y8b((Object) this, (byte) 25);
                qmbVar.n1 = y8bVar2;
                bm.g3(y8bVar2, 150L);
            }
            if (qmbVar.g0 && !qmbVar.y && !qmbVar.I0 && !qmbVar.j1) {
                bm.g3(oe8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.V - motionEvent.getY());
            float abs2 = Math.abs(this.U - motionEvent.getX());
            if (qmbVar.a1 && qmbVar.l0 && !qmbVar.f1 && !qmbVar.k0 && (k40Var = qmbVar.G0) != null && ((pmb) k40Var.c) != null && (currentPeerView2 = qmbVar.o0.getCurrentPeerView()) != null && (ef8Var = currentPeerView2.p1) != null && ef8Var.b == null && ef8Var.e) {
                long j = currentPeerView2.s2;
                if (j <= 0 && (storyItem = ef8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (bb7.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    pmb pmbVar2 = (pmb) qmbVar.G0.c;
                    f = 1.0f;
                    if (((int) (pmbVar2.seek((x2 - this.W) / bm.M(220.0f), j) * 10.0f)) != ((int) (pmbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.D0.invalidate();
                    this.W = x2;
                    if (abs > abs2 && !qmbVar.l0 && !qmbVar.h0 && abs > bm.e * 2.0f) {
                        qmbVar.h0 = true;
                    }
                    if (!qmbVar.k0 && !qmbVar.l0 && !qmbVar.y && qmbVar.i0) {
                        if (abs > abs2 && abs > bm.e * 2.0f) {
                            qmbVar.k0 = true;
                            currentPeerView = qmbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.p1.f && (currentPeerView.d1 || (currentPeerView.e1 && currentPeerView.c3))) {
                                    z = true;
                                    qmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || qmbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.D2 || currentPeerView.p1.a == null || qmbVar.u1 != null) ? false : true;
                                    qmbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        qmbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        qmbVar.m();
                                    }
                                    qmbVar.a0 = 0.0f;
                                    y8bVar = qmbVar.n1;
                                    if (y8bVar != null) {
                                        bm.r(y8bVar);
                                        qmbVar.n1.run();
                                        qmbVar.n1 = null;
                                    }
                                    bm.r(oe8Var);
                                }
                            }
                            z = false;
                            qmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || qmbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            qmbVar.d0 = z2;
                            if (z2) {
                                qmbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            qmbVar.a0 = 0.0f;
                            y8bVar = qmbVar.n1;
                            if (y8bVar != null) {
                            }
                            bm.r(oe8Var);
                        }
                        qmbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                qmbVar.h0 = true;
            }
            if (!qmbVar.k0) {
                if (abs > abs2) {
                    qmbVar.k0 = true;
                    currentPeerView = qmbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    qmbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || qmbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    qmbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    qmbVar.a0 = 0.0f;
                    y8bVar = qmbVar.n1;
                    if (y8bVar != null) {
                    }
                    bm.r(oe8Var);
                }
                qmbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                bm.r(oe8Var);
                y8b y8bVar3 = qmbVar.n1;
                if (y8bVar3 != null) {
                    bm.r(y8bVar3);
                    qmbVar.n1 = null;
                }
                qmbVar.O(false);
                qmbVar.h0 = false;
                qmbVar.l0 = false;
                k40 k40Var2 = qmbVar.G0;
                if (k40Var2 != null && (pmbVar = (pmb) k40Var2.c) != null) {
                    pmbVar.setSeeking(false);
                }
                ff8 w2 = qmbVar.w();
                if (w2 != null && (td8Var = w2.m0) != null) {
                    td8Var.setAllowTouches(true);
                }
            }
        }
        fda fdaVar = qmbVar.x;
        boolean z3 = fdaVar != null && fdaVar.f == f;
        if (!qmbVar.k0 && !z3) {
            qmbVar.j0.onTouchEvent(motionEvent);
        }
        return qmbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qmb qmbVar = this.j0;
        ((FrameLayout.LayoutParams) qmbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        qmbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        td8 td8Var;
        int action = motionEvent.getAction();
        qmb qmbVar = this.j0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            qmbVar.k0 = false;
            qmbVar.O(false);
            if (qmbVar.W >= 1.0f) {
                qmbVar.o(true);
            } else if (!qmbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(qmbVar.X, 0.0f);
                qmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new bmb(this, b));
                qmbVar.H.addListener(new cmb(this, b));
                qmbVar.H.setDuration(150L);
                qmbVar.H.setInterpolator(f73.f);
                qmbVar.H.start();
            }
            ff8 w = qmbVar.w();
            if (w != null && (td8Var = w.m0) != null) {
                td8Var.setAllowTouches(true);
            }
        }
        if (!qmbVar.k0 && !qmbVar.y && qmbVar.a0 == 0.0f && ((qmbVar.f0 == 0.0f || (!qmbVar.g0 && !qmbVar.h0)) && !qmbVar.j1)) {
            return false;
        }
        qmbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
