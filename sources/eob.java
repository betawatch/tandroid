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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class eob extends oya {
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
    public final /* synthetic */ qob j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eob(qob qobVar, Context context, e eVar) {
        super(context, null);
        this.j0 = qobVar;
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
        sg8 sg8Var;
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
        lib libVar;
        float f12;
        Paint paint;
        View view;
        lib libVar2;
        lob lobVar;
        kob kobVar;
        vg8 currentPeerView;
        cg8 cg8Var;
        lib libVar3;
        byte b;
        vg8 x;
        hd9 hd9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        qob qobVar = this.j0;
        RectF rectF4 = qobVar.U;
        nob nobVar = qobVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(fp2.p(-16777216, (int) ((((1.0f - qobVar.W) * 0.5f) + 0.5f) * qobVar.V * 255.0f)));
        int i3 = 0;
        if (qobVar.b) {
            boolean z3 = (1.0f - qobVar.W) * qobVar.V == 1.0f;
            if (qobVar.K0 != z3) {
                qobVar.K0 = z3;
                e eVar = this.i0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        vg8 currentPeerView2 = qobVar.o0.getCurrentPeerView();
        RectF rectF5 = this.g0;
        RectF rectF6 = this.f0;
        if (currentPeerView2 != null) {
            sg8 sg8Var2 = currentPeerView2.P0;
            if (qobVar.V0) {
                sg8Var2.a.getImageReceiver().t0(qobVar.V == 1.0f, true);
            } else {
                sg8Var2.a.getImageReceiver().t0(true, false);
            }
            if (qobVar.h1) {
                qobVar.h1 = false;
                View view2 = sg8Var2.a;
                vc0 vc0Var = sg8Var2.a;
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
                        if (view2.getParent() != qobVar.o0) {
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
                rectF5.set(0.0f, currentPeerView2.D0.getTop() + currentPeerView2.getTop(), qobVar.w.getMeasuredWidth(), qobVar.w.getMeasuredHeight());
                qobVar.w.getMatrix().mapRect(rectF6);
                qobVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            sg8Var = sg8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            sg8Var = null;
        }
        qobVar.d1.setAlpha(f - qobVar.W);
        if (qobVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(qobVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        qobVar.o0.setHorizontalProgressToDismiss((qobVar.Y / qobVar.w.getMeasuredWidth()) * qobVar.V);
        if (qobVar.O != 0.0f || qobVar.P != 0.0f) {
            float f18 = qobVar.V;
            if (f18 != 1.0f) {
                if (qobVar.H0 && qobVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(j47.z(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    qobVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    qobVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!qobVar.H0 || nobVar == null || nobVar.c == null) {
                    rectF = rectF6;
                } else {
                    fob fobVar = qobVar.w;
                    rectF = rectF6;
                    fobVar.setAlpha(fobVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                fob fobVar2 = qobVar.w;
                float left = (qobVar.O - fobVar2.getLeft()) - (qobVar.w.getMeasuredWidth() / 2.0f);
                float f19 = qobVar.V;
                fobVar2.setTranslationX((qobVar.Y * f19) + ((1.0f - f19) * left));
                fob fobVar3 = qobVar.w;
                float top = (qobVar.P - fobVar3.getTop()) - (qobVar.w.getMeasuredHeight() / 2.0f);
                float f20 = qobVar.V;
                fobVar3.setTranslationY((qobVar.X * f20) + ((1.0f - f20) * top));
                float V1 = bm.V1(qobVar.S / qobVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                qobVar.w.setScaleX(V1);
                qobVar.w.setScaleY(V1);
                this.b0.rewind();
                float f21 = qobVar.O;
                float f22 = qobVar.S / 2.0f;
                float f23 = qobVar.P;
                float f24 = qobVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.c0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = qobVar.H0;
                RectF rectF8 = this.d0;
                if (z4 && qobVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.D0.getTop() + qobVar.c0, getMeasuredWidth(), getMeasuredHeight() + qobVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (qobVar.H0 && qobVar.V0) {
                    rectF7.inset(bm.M(12.0f), bm.M(12.0f));
                }
                float V12 = bm.V1(rectF7.centerX(), rectF8.centerX(), qobVar.V);
                float V13 = bm.V1(rectF7.centerY(), rectF8.centerY(), qobVar.V);
                float V14 = bm.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = bm.V1(rectF7.width(), rectF8.width(), f5);
                if (qobVar.H0 && qobVar.V0) {
                    rectF7.inset(-bm.M(12.0f), -bm.M(12.0f));
                }
                RectF rectF9 = bm.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = qobVar.V0;
                float[] fArr2 = this.a0;
                if (z5) {
                    float V16 = bm.V1(qobVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = qobVar.W0;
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
                        f7 = qobVar.Q;
                        if (f7 != f6 && qobVar.R != f6) {
                            canvas2.clipRect(f6, bm.V1(f6, f7, (float) Math.pow(1.0f - qobVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.V1(getMeasuredHeight(), qobVar.R, 1.0f - qobVar.V));
                        }
                        if (nobVar == null && (libVar3 = nobVar.m) != null && libVar3.w && qobVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.b0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.e0;
                        if (nobVar != null || nobVar.c == null || (currentPeerView = qobVar.o0.getCurrentPeerView()) == null || (cg8Var = currentPeerView.D0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = nobVar.c.R0;
                            f9 = f6;
                            rectF8.set(cg8Var.getX() + currentPeerView.getX() + qobVar.Y + qobVar.w.getLeft(), cg8Var.getY() + currentPeerView.getY() + qobVar.X + qobVar.w.getTop(), ((qobVar.Y + qobVar.w.getRight()) - (qobVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - cg8Var.getRight()), ((qobVar.X + qobVar.w.getBottom()) - (qobVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - cg8Var.getBottom()));
                            bm.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = nobVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.i0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            nobVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            nobVar.c.t0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            kob kobVar2 = nobVar.f;
                            if (kobVar2 != null) {
                                kobVar2.g(f32, canvas2, rectF10, qobVar.F);
                            }
                            nobVar.c.g(canvas2);
                            lob lobVar2 = nobVar.e;
                            if (lobVar2 != null) {
                                lobVar2.m(canvas2, rectF10, f32);
                            }
                            nobVar.c.t0(z6, false);
                            nobVar.c.g0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (sg8Var != null) {
                            vc0 vc0Var2 = sg8Var.a;
                            float f33 = qobVar.Y;
                            float f34 = qobVar.X;
                            if (qobVar.H0 && qobVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = vc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != qobVar.o0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, vc0Var2.getMeasuredWidth() + f33, vc0Var2.getMeasuredHeight() + f34);
                            }
                            bm.Z1(qobVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (nobVar != null && (kobVar = nobVar.f) != null) {
                                kobVar.g(1.0f - f8, canvas2, rectF10, qobVar.F);
                            }
                            if (qobVar.V0) {
                                boolean z7 = (nobVar == null || nobVar.l == null) ? false : true;
                                if (z7 && qobVar.V == f9) {
                                    f10 = f8;
                                } else {
                                    if (nobVar != null && (libVar2 = nobVar.m) != null && libVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - bm.M(4.0f), rectF10.top - bm.M(4.0f), rectF10.right + bm.M(4.0f), rectF10.bottom + bm.M(4.0f), xw7.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    vc0Var2.getImageReceiver().i0(rectF10);
                                    vc0Var2.getImageReceiver().o0((int) bm.V1(rectF10.width() / 2.0f, ((nobVar == null || nobVar.b == null) ? null : Integer.valueOf((int) (nobVar.b.X0[0] * ((!nobVar.n || (view = nobVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) nobVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - qobVar.V));
                                    vc0Var2.getImageReceiver().t0(true, false);
                                    float f35 = z7 ? qobVar.V : 1.0f;
                                    if (nobVar == null || nobVar.k >= 1.0f || (paint = nobVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, nobVar.j);
                                        f10 = f8;
                                        f11 = bm.V1(nobVar.k, f35, f10);
                                    }
                                    vc0Var2.getImageReceiver().setAlpha(f11);
                                    sg8Var.a(qobVar.V, canvas2, rectF10, !qob.A1);
                                    vc0Var2.getImageReceiver().g(canvas2);
                                    vc0Var2.getImageReceiver().setAlpha(f35);
                                    vc0Var2.getImageReceiver().t0(false, false);
                                    if (nobVar != null && (libVar = nobVar.m) != null && libVar.w) {
                                        RectF rectF11 = bm.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        oib.k(1.0f - qobVar.V, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (qobVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = nobVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.v(), nobVar.l.w());
                                            ImageReceiver imageReceiver3 = nobVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.i0(rectF10);
                                            nobVar.l.o0((int) (rectF10.width() / 2.0f));
                                            nobVar.l.t0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - qobVar.V) * f2), 31);
                                            nobVar.l.g(canvas2);
                                            canvas2.restore();
                                            nobVar.l.t0(z8, false);
                                            nobVar.l.i0(rectF12);
                                            nobVar.l.o0(i6);
                                        }
                                        if (nobVar != null && (lobVar = nobVar.e) != null) {
                                            lobVar.m(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (qobVar.V != f12) {
                                    ImageReceiver imageReceiver22 = nobVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.v(), nobVar.l.w());
                                    ImageReceiver imageReceiver32 = nobVar.l;
                                    int i62 = imageReceiver32.X0[0];
                                    boolean z82 = imageReceiver32.R0;
                                    imageReceiver32.i0(rectF10);
                                    nobVar.l.o0((int) (rectF10.width() / 2.0f));
                                    nobVar.l.t0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - qobVar.V) * f2), 31);
                                    nobVar.l.g(canvas2);
                                    canvas2.restore();
                                    nobVar.l.t0(z82, false);
                                    nobVar.l.i0(rectF122);
                                    nobVar.l.o0(i62);
                                }
                                if (nobVar != null) {
                                    lobVar.m(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (qobVar.N != null) {
                            float i7 = Utilities.i(qobVar.V / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = bm.P;
                                float f36 = qobVar.O;
                                float f37 = qobVar.P;
                                rectF13.set(f36, f37, qobVar.S + f36, qobVar.T + f37);
                                rectF13.inset(-bm.M(16.0f), -bm.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(qobVar.L, qobVar.M);
                                ((ii3) qobVar.N).H(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (qob.A1) {
                            ArrayList arrayList = qobVar.y0;
                            qobVar.W();
                            qobVar.V = 0.0f;
                            qobVar.Q(true);
                            qobVar.d = false;
                            qob.x1 = true;
                            qobVar.c0 = qobVar.X;
                            if (nobVar.d != null && (x = qobVar.x()) != null && (hd9Var = x.P0.d) != null) {
                                hd9 hd9Var2 = nobVar.d;
                                hd9Var.c = hd9Var2.c;
                                hd9Var.f = hd9Var2.f;
                                hd9Var.b = hd9Var2.b;
                                hd9Var.a = System.currentTimeMillis();
                                hd9Var.c();
                            }
                            qobVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            qobVar.G = ofFloat;
                            ofFloat.addUpdateListener(new ynb(qobVar, (byte) 1));
                            qobVar.J0.d();
                            fob fobVar4 = qobVar.w;
                            if (fobVar4 != null) {
                                pp5.c = true;
                                b = 2;
                                fobVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            qobVar.G.addListener(new znb(qobVar, b));
                            qobVar.G.setStartDelay(40L);
                            qobVar.G.setDuration(250L);
                            qobVar.G.setInterpolator(a73.f);
                            qobVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            qob.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = bm.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = bm.Y1(f18, qobVar.W0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = bm.Y1(f18, qobVar.W0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = bm.Y1(f18, qobVar.W0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.b0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = qobVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, bm.V1(f6, f7, (float) Math.pow(1.0f - qobVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.V1(getMeasuredHeight(), qobVar.R, 1.0f - qobVar.V));
                }
                if (nobVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.b0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.e0;
                if (nobVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (sg8Var != null) {
                }
                if (qobVar.N != null) {
                }
                canvas2.restore();
                if (qob.A1) {
                }
            }
        }
        qobVar.w.setAlpha(qobVar.V);
        float f38 = (f3 * 0.15f) + (qobVar.V * 0.1f) + 0.75f;
        qobVar.w.setScaleX(f38);
        qobVar.w.setScaleY(f38);
        qobVar.w.setTranslationY(qobVar.X);
        qobVar.w.setTranslationX(qobVar.Y);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (qob.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        qob qobVar = this.j0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            qobVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        qobVar.p();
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
        gob gobVar;
        int i;
        hf9 hf9Var;
        qob qobVar = this.j0;
        float[] fArr = qobVar.p0;
        vg8 currentPeerView = qobVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            gg8 gg8Var = currentPeerView.l0;
            if (gg8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!gg8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (qobVar.p1 && currentPeerView != null && (hf9Var = currentPeerView.S2) != null) {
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
            hf9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            hf9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            qobVar.k0 = false;
            bm.r(qobVar.b1);
            float f3 = qobVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                qobVar.H = ofFloat;
                ofFloat.addUpdateListener(new bob(this, b));
                qobVar.H.addListener(new cob(this, b));
                qobVar.H.setDuration(250L);
                qobVar.H.setInterpolator(a73.f);
                qobVar.H.start();
            }
            if (qobVar.W >= 0.3f) {
                qobVar.o(true);
            }
            qobVar.O(false);
            qobVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            qobVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                cmb cmbVar = currentPeerView.d0;
                cg8 cg8Var = currentPeerView.D0;
                in5 in5Var = currentPeerView.g0;
                if (in5Var != null && in5Var.W && cmbVar != null && !in5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (cg8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (cg8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(cmbVar, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
                in5 in5Var2 = currentPeerView.h0;
                if (in5Var2 != null && in5Var2.W && b6Var != null && !in5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (cg8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (cg8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            qobVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (qobVar.y || qobVar.H0 || qobVar.I0) ? false : true;
        float f4 = qobVar.f0;
        SparseArray sparseArray = this.h0;
        if (f4 == 0.0f && !qobVar.k0 && qobVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (gobVar = qobVar.o0).J0) == 0 && gobVar.L0 == 0.0f && floatValue < 0.0f) || (i == gobVar.getAdapter().b() - 1 && gobVar.L0 == 0.0f && floatValue > 0.0f))) || qobVar.Y != 0.0f) {
                float f5 = qobVar.Y;
                if (f5 == 0.0f) {
                    qobVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && qobVar.Z > 0.0f) || (floatValue > 0.0f && qobVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                qobVar.Y = f5 - floatValue;
                qobVar.V();
                float f6 = qobVar.Y;
                if ((f6 > 0.0f && qobVar.Z < 0.0f) || (f6 < 0.0f && qobVar.Z > 0.0f)) {
                    qobVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && qobVar.f0 == 0.0f && !qobVar.k0 && !qobVar.L0 && !qobVar.I0 && qobVar.o0.G0 != 1) {
                    bm.t1(currentPeerView.D0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    vg8 currentPeerView2 = qobVar.o0.getCurrentPeerView();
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
                        if (qobVar.f0 != 0.0f && !qobVar.g1 && qobVar.q0 < bm.M(20.0f)) {
                            qobVar.k(qobVar.x.f > 0.5f);
                        }
                        vg8 x2 = qobVar.x();
                        if (x2 != null) {
                            x2.l0.w0 = false;
                        }
                    }
                    if (z && !qobVar.b0) {
                        qobVar.h();
                    }
                    if (!dispatchTouchEvent && (!qob.x1 || !qobVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            bm.t1(currentPeerView.D0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            vg8 currentPeerView22 = qobVar.o0.getCurrentPeerView();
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

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qob qobVar = this.j0;
        if (qobVar.b && !qobVar.c) {
            e eVar = this.i0;
            bm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new dob(this));
        xw7.f(qobVar.h).b(qobVar, xw7.F5);
        xw7.f(qobVar.h).b(qobVar, xw7.D5);
        xw7.f(qobVar.h).b(qobVar, xw7.f1);
        xw7.f(qobVar.h).b(qobVar, xw7.e1);
        xw7.f(qobVar.h).b(qobVar, xw7.E5);
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        qob qobVar = this.j0;
        xw7.f(qobVar.h).n(qobVar, xw7.F5);
        xw7.f(qobVar.h).n(qobVar, xw7.D5);
        xw7.f(qobVar.h).n(qobVar, xw7.f1);
        xw7.f(qobVar.h).n(qobVar, xw7.e1);
        xw7.f(qobVar.h).n(qobVar, xw7.E5);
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
        kf8 kf8Var;
        pob pobVar;
        vg8 currentPeerView;
        boolean z;
        boolean z2;
        mcb mcbVar;
        k40 k40Var;
        vg8 currentPeerView2;
        ug8 ug8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        kf8 kf8Var2;
        qob qobVar = this.j0;
        fg8 fg8Var = qobVar.b1;
        if (motionEvent.getAction() == 0 && qobVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.W = x;
            this.U = x;
            this.V = motionEvent.getY();
            qobVar.h0 = false;
            qobVar.g0 = (qobVar.I0 || qobVar.v(qobVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            qobVar.i0 = (qobVar.I0 || qobVar.v(qobVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            qobVar.O(qobVar.g0 && !qobVar.m1);
            vg8 x2 = qobVar.x();
            if (qobVar.g0 && x2 != null && (kf8Var2 = x2.m0) != null) {
                kf8Var2.setAllowTouches(false);
            }
            if (qobVar.g0 && !qobVar.I0 && qobVar.m1) {
                mcb mcbVar2 = new mcb((Object) this, (byte) 23);
                qobVar.n1 = mcbVar2;
                bm.h3(mcbVar2, 150L);
            }
            if (qobVar.g0 && !qobVar.y && !qobVar.I0 && !qobVar.j1) {
                bm.h3(fg8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.V - motionEvent.getY());
            float abs2 = Math.abs(this.U - motionEvent.getX());
            if (qobVar.a1 && qobVar.l0 && !qobVar.f1 && !qobVar.k0 && (k40Var = qobVar.G0) != null && ((pob) k40Var.c) != null && (currentPeerView2 = qobVar.o0.getCurrentPeerView()) != null && (ug8Var = currentPeerView2.p1) != null && ug8Var.b == null && ug8Var.e) {
                long j = currentPeerView2.s2;
                if (j <= 0 && (storyItem = ug8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (fc7.K0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    pob pobVar2 = (pob) qobVar.G0.c;
                    f = 1.0f;
                    if (((int) (pobVar2.seek((x3 - this.W) / bm.M(220.0f), j) * 10.0f)) != ((int) (pobVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.D0.invalidate();
                    this.W = x3;
                    if (abs > abs2 && !qobVar.l0 && !qobVar.h0 && abs > bm.e * 2.0f) {
                        qobVar.h0 = true;
                    }
                    if (!qobVar.k0 && !qobVar.l0 && !qobVar.y && qobVar.i0) {
                        if (abs > abs2 && abs > bm.e * 2.0f) {
                            qobVar.k0 = true;
                            currentPeerView = qobVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.p1.f && (currentPeerView.d1 || (currentPeerView.e1 && currentPeerView.c3))) {
                                    z = true;
                                    qobVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || qobVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.D2 || currentPeerView.p1.a == null || qobVar.u1 != null) ? false : true;
                                    qobVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        qobVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        qobVar.m();
                                    }
                                    qobVar.a0 = 0.0f;
                                    mcbVar = qobVar.n1;
                                    if (mcbVar != null) {
                                        bm.r(mcbVar);
                                        qobVar.n1.run();
                                        qobVar.n1 = null;
                                    }
                                    bm.r(fg8Var);
                                }
                            }
                            z = false;
                            qobVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || qobVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            qobVar.d0 = z2;
                            if (z2) {
                                qobVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            qobVar.a0 = 0.0f;
                            mcbVar = qobVar.n1;
                            if (mcbVar != null) {
                            }
                            bm.r(fg8Var);
                        }
                        qobVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                qobVar.h0 = true;
            }
            if (!qobVar.k0) {
                if (abs > abs2) {
                    qobVar.k0 = true;
                    currentPeerView = qobVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    qobVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || qobVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    qobVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    qobVar.a0 = 0.0f;
                    mcbVar = qobVar.n1;
                    if (mcbVar != null) {
                    }
                    bm.r(fg8Var);
                }
                qobVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                bm.r(fg8Var);
                mcb mcbVar3 = qobVar.n1;
                if (mcbVar3 != null) {
                    bm.r(mcbVar3);
                    qobVar.n1 = null;
                }
                qobVar.O(false);
                qobVar.h0 = false;
                qobVar.l0 = false;
                k40 k40Var2 = qobVar.G0;
                if (k40Var2 != null && (pobVar = (pob) k40Var2.c) != null) {
                    pobVar.setSeeking(false);
                }
                vg8 x4 = qobVar.x();
                if (x4 != null && (kf8Var = x4.m0) != null) {
                    kf8Var.setAllowTouches(true);
                }
            }
        }
        dfa dfaVar = qobVar.x;
        boolean z3 = dfaVar != null && dfaVar.f == f;
        if (!qobVar.k0 && !z3) {
            qobVar.j0.onTouchEvent(motionEvent);
        }
        return qobVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qob qobVar = this.j0;
        ((FrameLayout.LayoutParams) qobVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        qobVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kf8 kf8Var;
        int action = motionEvent.getAction();
        qob qobVar = this.j0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            qobVar.k0 = false;
            qobVar.O(false);
            if (qobVar.W >= 1.0f) {
                qobVar.o(true);
            } else if (!qobVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(qobVar.X, 0.0f);
                qobVar.H = ofFloat;
                ofFloat.addUpdateListener(new bob(this, b));
                qobVar.H.addListener(new cob(this, b));
                qobVar.H.setDuration(150L);
                qobVar.H.setInterpolator(a73.f);
                qobVar.H.start();
            }
            vg8 x = qobVar.x();
            if (x != null && (kf8Var = x.m0) != null) {
                kf8Var.setAllowTouches(true);
            }
        }
        if (!qobVar.k0 && !qobVar.y && qobVar.a0 == 0.0f && ((qobVar.f0 == 0.0f || (!qobVar.g0 && !qobVar.h0)) && !qobVar.j1)) {
            return false;
        }
        qobVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
