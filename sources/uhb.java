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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class uhb extends osa {
    public final SparseArray A0;
    public final /* synthetic */ e B0;
    public final /* synthetic */ gib C0;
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
    public uhb(gib gibVar, Context context, e eVar) {
        super(context, null);
        this.C0 = gibVar;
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
    @Override // osa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        kb8 kb8Var;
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
        jcb jcbVar;
        float f12;
        Paint paint;
        View view;
        jcb jcbVar2;
        bib bibVar;
        aib aibVar;
        nb8 currentPeerView;
        sa8 sa8Var;
        jcb jcbVar3;
        byte b;
        nb8 x;
        p79 p79Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        gib gibVar = this.C0;
        RectF rectF4 = gibVar.U;
        dib dibVar = gibVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(lo2.o(-16777216, (int) ((((1.0f - gibVar.W) * 0.5f) + 0.5f) * gibVar.V * 255.0f)));
        int i3 = 0;
        if (gibVar.b) {
            boolean z3 = (1.0f - gibVar.W) * gibVar.V == 1.0f;
            if (gibVar.K0 != z3) {
                gibVar.K0 = z3;
                e eVar = this.B0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        nb8 currentPeerView2 = gibVar.o0.getCurrentPeerView();
        RectF rectF5 = this.z0;
        RectF rectF6 = this.y0;
        if (currentPeerView2 != null) {
            kb8 kb8Var2 = currentPeerView2.i1;
            if (gibVar.V0) {
                kb8Var2.a.getImageReceiver().v0(gibVar.V == 1.0f, true);
            } else {
                kb8Var2.a.getImageReceiver().v0(true, false);
            }
            if (gibVar.h1) {
                gibVar.h1 = false;
                View view2 = kb8Var2.a;
                jc0 jc0Var = kb8Var2.a;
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
                        if (view2.getParent() != gibVar.o0) {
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
                rectF6.set(f15, f16, jc0Var.getMeasuredWidth() + f15, jc0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.W0.getTop() + currentPeerView2.getTop(), gibVar.w.getMeasuredWidth(), gibVar.w.getMeasuredHeight());
                gibVar.w.getMatrix().mapRect(rectF6);
                gibVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            kb8Var = kb8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            kb8Var = null;
        }
        gibVar.d1.setAlpha(f - gibVar.W);
        if (gibVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(gibVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        gibVar.o0.setHorizontalProgressToDismiss((gibVar.Y / gibVar.w.getMeasuredWidth()) * gibVar.V);
        if (gibVar.O != 0.0f || gibVar.P != 0.0f) {
            float f18 = gibVar.V;
            if (f18 != 1.0f) {
                if (gibVar.H0 && gibVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(my6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    gibVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    gibVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!gibVar.H0 || dibVar == null || dibVar.c == null) {
                    rectF = rectF6;
                } else {
                    vhb vhbVar = gibVar.w;
                    rectF = rectF6;
                    vhbVar.setAlpha(vhbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                vhb vhbVar2 = gibVar.w;
                float left = (gibVar.O - vhbVar2.getLeft()) - (gibVar.w.getMeasuredWidth() / 2.0f);
                float f19 = gibVar.V;
                vhbVar2.setTranslationX((gibVar.Y * f19) + ((1.0f - f19) * left));
                vhb vhbVar3 = gibVar.w;
                float top = (gibVar.P - vhbVar3.getTop()) - (gibVar.w.getMeasuredHeight() / 2.0f);
                float f20 = gibVar.V;
                vhbVar3.setTranslationY((gibVar.X * f20) + ((1.0f - f20) * top));
                float S1 = ol.S1(gibVar.S / gibVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                gibVar.w.setScaleX(S1);
                gibVar.w.setScaleY(S1);
                this.u0.rewind();
                float f21 = gibVar.O;
                float f22 = gibVar.S / 2.0f;
                float f23 = gibVar.P;
                float f24 = gibVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.v0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = gibVar.H0;
                RectF rectF8 = this.w0;
                if (z4 && gibVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.W0.getTop() + gibVar.c0, getMeasuredWidth(), getMeasuredHeight() + gibVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (gibVar.H0 && gibVar.V0) {
                    rectF7.inset(ol.M(12.0f), ol.M(12.0f));
                }
                float S12 = ol.S1(rectF7.centerX(), rectF8.centerX(), gibVar.V);
                float S13 = ol.S1(rectF7.centerY(), rectF8.centerY(), gibVar.V);
                float S14 = ol.S1(rectF7.height(), rectF8.height(), f5);
                float S15 = ol.S1(rectF7.width(), rectF8.width(), f5);
                if (gibVar.H0 && gibVar.V0) {
                    rectF7.inset(-ol.M(12.0f), -ol.M(12.0f));
                }
                RectF rectF9 = ol.P;
                float f26 = S15 / 2.0f;
                float f27 = S14 / 2.0f;
                rectF9.set(S12 - f26, S13 - f27, S12 + f26, S13 + f27);
                boolean z5 = gibVar.V0;
                float[] fArr2 = this.t0;
                if (z5) {
                    float S16 = ol.S1(gibVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = gibVar.W0;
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
                        f7 = gibVar.Q;
                        if (f7 != f6 && gibVar.R != f6) {
                            canvas2.clipRect(f6, ol.S1(f6, f7, (float) Math.pow(1.0f - gibVar.V, 0.4000000059604645d)), getMeasuredWidth(), ol.S1(getMeasuredHeight(), gibVar.R, 1.0f - gibVar.V));
                        }
                        if (dibVar == null && (jcbVar3 = dibVar.m) != null && jcbVar3.w && gibVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.u0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.x0;
                        if (dibVar != null || dibVar.c == null || (currentPeerView = gibVar.o0.getCurrentPeerView()) == null || (sa8Var = currentPeerView.W0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = dibVar.c.R0;
                            rectF8.set(sa8Var.getX() + currentPeerView.getX() + gibVar.Y + gibVar.w.getLeft(), sa8Var.getY() + currentPeerView.getY() + gibVar.X + gibVar.w.getTop(), ((gibVar.Y + gibVar.w.getRight()) - (gibVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - sa8Var.getRight()), ((gibVar.X + gibVar.w.getBottom()) - (gibVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - sa8Var.getBottom()));
                            ol.W1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = dibVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            dibVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            dibVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            aib aibVar2 = dibVar.f;
                            if (aibVar2 != null) {
                                aibVar2.h(f32, canvas2, rectF10, gibVar.F);
                            }
                            dibVar.c.h(canvas2, null);
                            bib bibVar2 = dibVar.e;
                            if (bibVar2 != null) {
                                bibVar2.l(canvas2, rectF10, f32);
                            }
                            dibVar.c.v0(z6, false);
                            dibVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (kb8Var == null) {
                            jc0 jc0Var2 = kb8Var.a;
                            float f33 = gibVar.Y;
                            float f34 = gibVar.X;
                            if (gibVar.H0 && gibVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = jc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != gibVar.o0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, jc0Var2.getMeasuredWidth() + f33, jc0Var2.getMeasuredHeight() + f34);
                            }
                            ol.W1(gibVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (dibVar != null && (aibVar = dibVar.f) != null) {
                                aibVar.h(1.0f - f8, canvas2, rectF10, gibVar.F);
                            }
                            if (gibVar.V0) {
                                boolean z7 = (dibVar == null || dibVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (gibVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (gibVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = dibVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), dibVar.l.x());
                                            ImageReceiver imageReceiver3 = dibVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            dibVar.l.q0((int) (rectF10.width() / 2.0f));
                                            dibVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - gibVar.V) * f2), 31);
                                            dibVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            dibVar.l.v0(z8, false);
                                            dibVar.l.k0(rectF11);
                                            dibVar.l.q0(i6);
                                        }
                                        if (dibVar != null && (bibVar = dibVar.e) != null) {
                                            bibVar.l(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (dibVar != null && (jcbVar2 = dibVar.m) != null && jcbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - ol.M(4.0f), rectF10.top - ol.M(4.0f), rectF10.right + ol.M(4.0f), rectF10.bottom + ol.M(4.0f), ds7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                jc0Var2.getImageReceiver().k0(rectF10);
                                jc0Var2.getImageReceiver().q0((int) ol.S1(rectF10.width() / 2.0f, ((dibVar == null || dibVar.b == null) ? null : Integer.valueOf((int) (dibVar.b.X0[0] * ((!dibVar.n || (view = dibVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) dibVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - gibVar.V));
                                jc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? gibVar.V : 1.0f;
                                if (dibVar == null || dibVar.k >= 1.0f || (paint = dibVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, dibVar.j);
                                    f10 = f8;
                                    f11 = ol.S1(dibVar.k, f35, f10);
                                }
                                jc0Var2.getImageReceiver().setAlpha(f11);
                                kb8Var.a(gibVar.V, canvas2, rectF10, !gib.A1);
                                jc0Var2.getImageReceiver().h(canvas2, null);
                                jc0Var2.getImageReceiver().setAlpha(f35);
                                jc0Var2.getImageReceiver().v0(false, false);
                                if (dibVar != null && (jcbVar = dibVar.m) != null && jcbVar.w) {
                                    RectF rectF12 = ol.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    mcb.k(1.0f - gibVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (gibVar.V != f12) {
                                        ImageReceiver imageReceiver22 = dibVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), dibVar.l.x());
                                        ImageReceiver imageReceiver32 = dibVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        dibVar.l.q0((int) (rectF10.width() / 2.0f));
                                        dibVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - gibVar.V) * f2), 31);
                                        dibVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        dibVar.l.v0(z82, false);
                                        dibVar.l.k0(rectF112);
                                        dibVar.l.q0(i62);
                                    }
                                    if (dibVar != null) {
                                        bibVar.l(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (gibVar.V != f12) {
                                }
                                if (dibVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (gibVar.N != null) {
                            float i7 = Utilities.i(gibVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = ol.P;
                                float f36 = gibVar.O;
                                float f37 = gibVar.P;
                                rectF13.set(f36, f37, gibVar.S + f36, gibVar.T + f37);
                                rectF13.inset(-ol.M(16.0f), -ol.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(gibVar.L, gibVar.M);
                                ((mh3) gibVar.N).K(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (gib.A1) {
                            ArrayList arrayList = gibVar.y0;
                            gibVar.W();
                            gibVar.V = f9;
                            gibVar.Q(true);
                            gibVar.d = false;
                            gib.x1 = true;
                            gibVar.c0 = gibVar.X;
                            if (dibVar.d != null && (x = gibVar.x()) != null && (p79Var = x.i1.d) != null) {
                                p79 p79Var2 = dibVar.d;
                                p79Var.c = p79Var2.c;
                                p79Var.f = p79Var2.f;
                                p79Var.b = p79Var2.b;
                                p79Var.a = System.currentTimeMillis();
                                p79Var.c();
                            }
                            gibVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            gibVar.G = ofFloat;
                            ofFloat.addUpdateListener(new ohb(gibVar, (byte) 1));
                            gibVar.J0.d();
                            vhb vhbVar4 = gibVar.w;
                            if (vhbVar4 != null) {
                                mm5.c = true;
                                b = 2;
                                vhbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            gibVar.G.addListener(new phb(gibVar, b));
                            gibVar.G.setStartDelay(40L);
                            gibVar.G.setDuration(250L);
                            gibVar.G.setInterpolator(j63.f);
                            gibVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            gib.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float V1 = ol.V1(f18, iArr[i], i9);
                    fArr[z] = V1;
                    fArr[i9] = V1;
                    float V12 = ol.V1(f18, gibVar.W0[z], i9);
                    fArr[3] = V12;
                    fArr[i2] = V12;
                    float V13 = ol.V1(f18, gibVar.W0[i2], i9);
                    fArr[5] = V13;
                    fArr[4] = V13;
                    float V14 = ol.V1(f18, gibVar.W0[3], i9);
                    fArr[7] = V14;
                    fArr[6] = V14;
                }
                f6 = 0.0f;
                this.u0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = gibVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, ol.S1(f6, f7, (float) Math.pow(1.0f - gibVar.V, 0.4000000059604645d)), getMeasuredWidth(), ol.S1(getMeasuredHeight(), gibVar.R, 1.0f - gibVar.V));
                }
                if (dibVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.u0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.x0;
                if (dibVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (kb8Var == null) {
                }
                if (gibVar.N != null) {
                }
                canvas2.restore();
                if (gib.A1) {
                }
            }
        }
        gibVar.w.setAlpha(gibVar.V);
        float f38 = (f3 * 0.15f) + (gibVar.V * 0.1f) + 0.75f;
        gibVar.w.setScaleX(f38);
        gibVar.w.setScaleY(f38);
        gibVar.w.setTranslationY(gibVar.X);
        gibVar.w.setTranslationX(gibVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (gib.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        gib gibVar = this.C0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            gibVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        gibVar.p();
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
        whb whbVar;
        int i;
        q99 q99Var;
        gib gibVar = this.C0;
        float[] fArr = gibVar.p0;
        nb8 currentPeerView = gibVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            wa8 wa8Var = currentPeerView.E0;
            if (wa8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!wa8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (gibVar.p1 && currentPeerView != null && (q99Var = currentPeerView.l3) != null) {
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
            Rect rect = ol.Q;
            q99Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Y0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            q99Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gibVar.k0 = false;
            ol.r(gibVar.b1);
            float f3 = gibVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                gibVar.H = ofFloat;
                ofFloat.addUpdateListener(new rhb(this, b));
                gibVar.H.addListener(new shb(this, b));
                gibVar.H.setDuration(250L);
                gibVar.H.setInterpolator(j63.f);
                gibVar.H.start();
            }
            if (gibVar.W >= 0.3f) {
                gibVar.o(true);
            }
            gibVar.O(false);
            gibVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            gibVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.s0;
                sfb sfbVar = currentPeerView.w0;
                sa8 sa8Var = currentPeerView.W0;
                ek5 ek5Var = currentPeerView.z0;
                if (ek5Var != null && ek5Var.W && sfbVar != null && !ek5Var.D0.contains(motionEvent.getX() - (currentPeerView.z0.getX() + (sa8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.z0.getY() + (sa8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(sfbVar, motionEvent)) {
                    currentPeerView.z0.f(true);
                }
                ek5 ek5Var2 = currentPeerView.A0;
                if (ek5Var2 != null && ek5Var2.W && b6Var != null && !ek5Var2.D0.contains(motionEvent.getX() - (currentPeerView.A0.getX() + (sa8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.A0.getY() + (sa8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(b6Var, motionEvent)) {
                    currentPeerView.A0.f(true);
                }
            }
            gibVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (gibVar.y || gibVar.H0 || gibVar.I0) ? false : true;
        float f4 = gibVar.f0;
        SparseArray sparseArray = this.A0;
        if (f4 == 0.0f && !gibVar.k0 && gibVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (whbVar = gibVar.o0).J0) == 0 && whbVar.L0 == 0.0f && floatValue < 0.0f) || (i == whbVar.getAdapter().b() - 1 && whbVar.L0 == 0.0f && floatValue > 0.0f))) || gibVar.Y != 0.0f) {
                float f5 = gibVar.Y;
                if (f5 == 0.0f) {
                    gibVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && gibVar.Z > 0.0f) || (floatValue > 0.0f && gibVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                gibVar.Y = f5 - floatValue;
                gibVar.V();
                float f6 = gibVar.Y;
                if ((f6 > 0.0f && gibVar.Z < 0.0f) || (f6 < 0.0f && gibVar.Z > 0.0f)) {
                    gibVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && gibVar.f0 == 0.0f && !gibVar.k0 && !gibVar.L0 && !gibVar.I0 && gibVar.o0.G0 != 1) {
                    ol.q1(currentPeerView.W0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    nb8 currentPeerView2 = gibVar.o0.getCurrentPeerView();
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
                        if (gibVar.f0 != 0.0f && !gibVar.g1 && gibVar.q0 < ol.M(20.0f)) {
                            gibVar.k(gibVar.x.f > 0.5f);
                        }
                        nb8 x2 = gibVar.x();
                        if (x2 != null) {
                            x2.E0.w0 = false;
                        }
                    }
                    if (z && !gibVar.b0) {
                        gibVar.h();
                    }
                    if (!dispatchTouchEvent && (!gib.x1 || !gibVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            ol.q1(currentPeerView.W0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            nb8 currentPeerView22 = gibVar.o0.getCurrentPeerView();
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

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gib gibVar = this.C0;
        if (gibVar.b && !gibVar.c) {
            e eVar = this.B0;
            ol.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new thb(this));
        ds7.f(gibVar.h).b(gibVar, ds7.A5);
        ds7.f(gibVar.h).b(gibVar, ds7.y5);
        ds7.f(gibVar.h).b(gibVar, ds7.d1);
        ds7.f(gibVar.h).b(gibVar, ds7.c1);
        ds7.f(gibVar.h).b(gibVar, ds7.z5);
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        gib gibVar = this.C0;
        ds7.f(gibVar.h).n(gibVar, ds7.A5);
        ds7.f(gibVar.h).n(gibVar, ds7.y5);
        ds7.f(gibVar.h).n(gibVar, ds7.d1);
        ds7.f(gibVar.h).n(gibVar, ds7.c1);
        ds7.f(gibVar.h).n(gibVar, ds7.z5);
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
        aa8 aa8Var;
        fib fibVar;
        nb8 currentPeerView;
        boolean z;
        boolean z2;
        ncb ncbVar;
        z30 z30Var;
        nb8 currentPeerView2;
        mb8 mb8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        aa8 aa8Var2;
        gib gibVar = this.C0;
        va8 va8Var = gibVar.b1;
        if (motionEvent.getAction() == 0 && gibVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.s0 = x;
            this.q0 = x;
            this.r0 = motionEvent.getY();
            gibVar.h0 = false;
            gibVar.g0 = (gibVar.I0 || gibVar.v(gibVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            gibVar.i0 = (gibVar.I0 || gibVar.v(gibVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            gibVar.O(gibVar.g0 && !gibVar.m1);
            nb8 x2 = gibVar.x();
            if (gibVar.g0 && x2 != null && (aa8Var2 = x2.F0) != null) {
                aa8Var2.setAllowTouches(false);
            }
            if (gibVar.g0 && !gibVar.I0 && gibVar.m1) {
                ncb ncbVar2 = new ncb(this, (byte) 12);
                gibVar.n1 = ncbVar2;
                ol.e3(ncbVar2, 150L);
            }
            if (gibVar.g0 && !gibVar.y && !gibVar.I0 && !gibVar.j1) {
                ol.e3(va8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.r0 - motionEvent.getY());
            float abs2 = Math.abs(this.q0 - motionEvent.getX());
            if (gibVar.a1 && gibVar.l0 && !gibVar.f1 && !gibVar.k0 && (z30Var = gibVar.G0) != null && ((fib) z30Var.c) != null && (currentPeerView2 = gibVar.o0.getCurrentPeerView()) != null && (mb8Var = currentPeerView2.I1) != null && mb8Var.b == null && mb8Var.e) {
                long j = currentPeerView2.L2;
                if (j <= 0 && (storyItem = mb8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (s87.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    fib fibVar2 = (fib) gibVar.G0.c;
                    f = 1.0f;
                    if (((int) (fibVar2.seek((x3 - this.s0) / ol.M(220.0f), j) * 10.0f)) != ((int) (fibVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.W0.invalidate();
                    this.s0 = x3;
                    if (abs > abs2 && !gibVar.l0 && !gibVar.h0 && abs > ol.e * 2.0f) {
                        gibVar.h0 = true;
                    }
                    if (!gibVar.k0 && !gibVar.l0 && !gibVar.y && gibVar.i0) {
                        if (abs > abs2 && abs > ol.e * 2.0f) {
                            gibVar.k0 = true;
                            currentPeerView = gibVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.h0();
                                if (!currentPeerView.I1.f && (currentPeerView.w1 || (currentPeerView.x1 && currentPeerView.v3))) {
                                    z = true;
                                    gibVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || gibVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.W2 || currentPeerView.I1.a == null || gibVar.u1 != null) ? false : true;
                                    gibVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        gibVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        gibVar.m();
                                    }
                                    gibVar.a0 = 0.0f;
                                    ncbVar = gibVar.n1;
                                    if (ncbVar != null) {
                                        ol.r(ncbVar);
                                        gibVar.n1.run();
                                        gibVar.n1 = null;
                                    }
                                    ol.r(va8Var);
                                }
                            }
                            z = false;
                            gibVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || gibVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            gibVar.d0 = z2;
                            if (z2) {
                                gibVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            gibVar.a0 = 0.0f;
                            ncbVar = gibVar.n1;
                            if (ncbVar != null) {
                            }
                            ol.r(va8Var);
                        }
                        gibVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                gibVar.h0 = true;
            }
            if (!gibVar.k0) {
                if (abs > abs2) {
                    gibVar.k0 = true;
                    currentPeerView = gibVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    gibVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || gibVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    gibVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    gibVar.a0 = 0.0f;
                    ncbVar = gibVar.n1;
                    if (ncbVar != null) {
                    }
                    ol.r(va8Var);
                }
                gibVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                ol.r(va8Var);
                ncb ncbVar3 = gibVar.n1;
                if (ncbVar3 != null) {
                    ol.r(ncbVar3);
                    gibVar.n1 = null;
                }
                gibVar.O(false);
                gibVar.h0 = false;
                gibVar.l0 = false;
                z30 z30Var2 = gibVar.G0;
                if (z30Var2 != null && (fibVar = (fib) z30Var2.c) != null) {
                    fibVar.setSeeking(false);
                }
                nb8 x4 = gibVar.x();
                if (x4 != null && (aa8Var = x4.F0) != null) {
                    aa8Var.setAllowTouches(true);
                }
            }
        }
        q9a q9aVar = gibVar.x;
        boolean z3 = q9aVar != null && q9aVar.f == f;
        if (!gibVar.k0 && !z3) {
            gibVar.j0.onTouchEvent(motionEvent);
        }
        return gibVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gib gibVar = this.C0;
        ((FrameLayout.LayoutParams) gibVar.d1.getLayoutParams()).topMargin = ol.m - ol.M(2.0f);
        gibVar.d1.getLayoutParams().height = ol.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aa8 aa8Var;
        int action = motionEvent.getAction();
        gib gibVar = this.C0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            gibVar.k0 = false;
            gibVar.O(false);
            if (gibVar.W >= 1.0f) {
                gibVar.o(true);
            } else if (!gibVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gibVar.X, 0.0f);
                gibVar.H = ofFloat;
                ofFloat.addUpdateListener(new rhb(this, b));
                gibVar.H.addListener(new shb(this, b));
                gibVar.H.setDuration(150L);
                gibVar.H.setInterpolator(j63.f);
                gibVar.H.start();
            }
            nb8 x = gibVar.x();
            if (x != null && (aa8Var = x.F0) != null) {
                aa8Var.setAllowTouches(true);
            }
        }
        if (!gibVar.k0 && !gibVar.y && gibVar.a0 == 0.0f && ((gibVar.f0 == 0.0f || (!gibVar.g0 && !gibVar.h0)) && !gibVar.j1)) {
            return false;
        }
        gibVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.C0.g0 = false;
    }
}
