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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class k9b extends gla {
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
    public final /* synthetic */ v9b m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9b(v9b v9bVar, Context context, e eVar) {
        super(context, null);
        this.m0 = v9bVar;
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
        c98 c98Var;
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
        a4b a4bVar;
        float f12;
        Paint paint;
        View view;
        a4b a4bVar2;
        q9b q9bVar;
        p9b p9bVar;
        f98 currentPeerView;
        m88 m88Var;
        a4b a4bVar3;
        byte b;
        f98 x;
        r39 r39Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        v9b v9bVar = this.m0;
        RectF rectF4 = v9bVar.X;
        s9b s9bVar = v9bVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(im2.p(-16777216, (int) ((((1.0f - v9bVar.Z) * 0.5f) + 0.5f) * v9bVar.Y * 255.0f)));
        int i3 = 0;
        if (v9bVar.b) {
            boolean z3 = (1.0f - v9bVar.Z) * v9bVar.Y == 1.0f;
            if (v9bVar.N0 != z3) {
                v9bVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        f98 currentPeerView2 = v9bVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            c98 c98Var2 = currentPeerView2.S0;
            if (v9bVar.Y0) {
                c98Var2.a.getImageReceiver().t0(v9bVar.Y == 1.0f, true);
            } else {
                c98Var2.a.getImageReceiver().t0(true, false);
            }
            if (v9bVar.k1) {
                v9bVar.k1 = false;
                View view2 = c98Var2.a;
                id0 id0Var = c98Var2.a;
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
                        if (view2.getParent() != v9bVar.r0) {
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
                rectF6.set(f15, f16, id0Var.getMeasuredWidth() + f15, id0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), v9bVar.w.getMeasuredWidth(), v9bVar.w.getMeasuredHeight());
                v9bVar.w.getMatrix().mapRect(rectF6);
                v9bVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            c98Var = c98Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            c98Var = null;
        }
        v9bVar.g1.setAlpha(f - v9bVar.Z);
        if (v9bVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(v9bVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        v9bVar.r0.setHorizontalProgressToDismiss((v9bVar.b0 / v9bVar.w.getMeasuredWidth()) * v9bVar.Y);
        if (v9bVar.R != 0.0f || v9bVar.S != 0.0f) {
            float f18 = v9bVar.Y;
            if (f18 != 1.0f) {
                if (v9bVar.K0 && v9bVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(s98.t(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    v9bVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    v9bVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!v9bVar.K0 || s9bVar == null || s9bVar.c == null) {
                    rectF = rectF6;
                } else {
                    l9b l9bVar = v9bVar.w;
                    rectF = rectF6;
                    l9bVar.setAlpha(l9bVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                l9b l9bVar2 = v9bVar.w;
                float left = (v9bVar.R - l9bVar2.getLeft()) - (v9bVar.w.getMeasuredWidth() / 2.0f);
                float f19 = v9bVar.Y;
                l9bVar2.setTranslationX((v9bVar.b0 * f19) + ((1.0f - f19) * left));
                l9b l9bVar3 = v9bVar.w;
                float top = (v9bVar.S - l9bVar3.getTop()) - (v9bVar.w.getMeasuredHeight() / 2.0f);
                float f20 = v9bVar.Y;
                l9bVar3.setTranslationY((v9bVar.a0 * f20) + ((1.0f - f20) * top));
                float V1 = pm.V1(v9bVar.V / v9bVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                v9bVar.w.setScaleX(V1);
                v9bVar.w.setScaleY(V1);
                this.e0.rewind();
                float f21 = v9bVar.R;
                float f22 = v9bVar.V / 2.0f;
                float f23 = v9bVar.S;
                float f24 = v9bVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = v9bVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && v9bVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + v9bVar.f0, getMeasuredWidth(), getMeasuredHeight() + v9bVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (v9bVar.K0 && v9bVar.Y0) {
                    rectF7.inset(pm.M(12.0f), pm.M(12.0f));
                }
                float V12 = pm.V1(rectF7.centerX(), rectF8.centerX(), v9bVar.Y);
                float V13 = pm.V1(rectF7.centerY(), rectF8.centerY(), v9bVar.Y);
                float V14 = pm.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = pm.V1(rectF7.width(), rectF8.width(), f5);
                if (v9bVar.K0 && v9bVar.Y0) {
                    rectF7.inset(-pm.M(12.0f), -pm.M(12.0f));
                }
                RectF rectF9 = pm.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = v9bVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float V16 = pm.V1(v9bVar.V / 2.0f, 0.0f, f5);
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
                    int[] iArr = v9bVar.Z0;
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
                        f7 = v9bVar.T;
                        if (f7 != f6 && v9bVar.U != f6) {
                            canvas2.clipRect(f6, pm.V1(f6, f7, (float) Math.pow(1.0f - v9bVar.Y, 0.4000000059604645d)), getMeasuredWidth(), pm.V1(getMeasuredHeight(), v9bVar.U, 1.0f - v9bVar.Y));
                        }
                        if (s9bVar == null && (a4bVar3 = s9bVar.m) != null && a4bVar3.w && v9bVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (s9bVar != null || s9bVar.c == null || (currentPeerView = v9bVar.r0.getCurrentPeerView()) == null || (m88Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = s9bVar.c.U0;
                            f9 = f6;
                            rectF8.set(m88Var.getX() + currentPeerView.getX() + v9bVar.b0 + v9bVar.w.getLeft(), m88Var.getY() + currentPeerView.getY() + v9bVar.a0 + v9bVar.w.getTop(), ((v9bVar.b0 + v9bVar.w.getRight()) - (v9bVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - m88Var.getRight()), ((v9bVar.a0 + v9bVar.w.getBottom()) - (v9bVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - m88Var.getBottom()));
                            pm.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = s9bVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.i0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            s9bVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            s9bVar.c.t0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            p9b p9bVar2 = s9bVar.f;
                            if (p9bVar2 != null) {
                                p9bVar2.i(f32, canvas2, rectF10, v9bVar.I);
                            }
                            s9bVar.c.g(canvas2);
                            q9b q9bVar2 = s9bVar.e;
                            if (q9bVar2 != null) {
                                q9bVar2.m(canvas2, rectF10, f32);
                            }
                            s9bVar.c.t0(z6, false);
                            s9bVar.c.g0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (c98Var != null) {
                            id0 id0Var2 = c98Var.a;
                            float f33 = v9bVar.b0;
                            float f34 = v9bVar.a0;
                            if (v9bVar.K0 && v9bVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = id0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != v9bVar.r0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, id0Var2.getMeasuredWidth() + f33, id0Var2.getMeasuredHeight() + f34);
                            }
                            pm.Z1(v9bVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (s9bVar != null && (p9bVar = s9bVar.f) != null) {
                                p9bVar.i(1.0f - f8, canvas2, rectF10, v9bVar.I);
                            }
                            if (v9bVar.Y0) {
                                boolean z7 = (s9bVar == null || s9bVar.l == null) ? false : true;
                                if (z7 && v9bVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (s9bVar != null && (a4bVar2 = s9bVar.m) != null && a4bVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - pm.M(4.0f), rectF10.top - pm.M(4.0f), rectF10.right + pm.M(4.0f), rectF10.bottom + pm.M(4.0f), jq7.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    id0Var2.getImageReceiver().i0(rectF10);
                                    id0Var2.getImageReceiver().o0((int) pm.V1(rectF10.width() / 2.0f, ((s9bVar == null || s9bVar.b == null) ? null : Integer.valueOf((int) (s9bVar.b.a1[0] * ((!s9bVar.n || (view = s9bVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) s9bVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - v9bVar.Y));
                                    id0Var2.getImageReceiver().t0(true, false);
                                    float f35 = z7 ? v9bVar.Y : 1.0f;
                                    if (s9bVar == null || s9bVar.k >= 1.0f || (paint = s9bVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, s9bVar.j);
                                        f10 = f8;
                                        f11 = pm.V1(s9bVar.k, f35, f10);
                                    }
                                    id0Var2.getImageReceiver().setAlpha(f11);
                                    c98Var.a(v9bVar.Y, canvas2, rectF10, !v9b.D1);
                                    id0Var2.getImageReceiver().g(canvas2);
                                    id0Var2.getImageReceiver().setAlpha(f35);
                                    id0Var2.getImageReceiver().t0(false, false);
                                    if (s9bVar != null && (a4bVar = s9bVar.m) != null && a4bVar.w) {
                                        RectF rectF11 = pm.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        c4b.k(1.0f - v9bVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (v9bVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = s9bVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), s9bVar.l.w());
                                            ImageReceiver imageReceiver3 = s9bVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.i0(rectF10);
                                            s9bVar.l.o0((int) (rectF10.width() / 2.0f));
                                            s9bVar.l.t0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - v9bVar.Y) * f2), 31);
                                            s9bVar.l.g(canvas2);
                                            canvas2.restore();
                                            s9bVar.l.t0(z8, false);
                                            s9bVar.l.i0(rectF12);
                                            s9bVar.l.o0(i6);
                                        }
                                        if (s9bVar != null && (q9bVar = s9bVar.e) != null) {
                                            q9bVar.m(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (v9bVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = s9bVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), s9bVar.l.w());
                                    ImageReceiver imageReceiver32 = s9bVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.i0(rectF10);
                                    s9bVar.l.o0((int) (rectF10.width() / 2.0f));
                                    s9bVar.l.t0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - v9bVar.Y) * f2), 31);
                                    s9bVar.l.g(canvas2);
                                    canvas2.restore();
                                    s9bVar.l.t0(z82, false);
                                    s9bVar.l.i0(rectF122);
                                    s9bVar.l.o0(i62);
                                }
                                if (s9bVar != null) {
                                    q9bVar.m(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (v9bVar.Q != null) {
                            float i7 = Utilities.i(v9bVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = pm.P;
                                float f36 = v9bVar.R;
                                float f37 = v9bVar.S;
                                rectF13.set(f36, f37, v9bVar.V + f36, v9bVar.W + f37);
                                rectF13.inset(-pm.M(16.0f), -pm.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(v9bVar.O, v9bVar.P);
                                ((fg3) v9bVar.Q).C(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (v9b.D1) {
                            ArrayList arrayList = v9bVar.B0;
                            v9bVar.W();
                            v9bVar.Y = 0.0f;
                            v9bVar.Q(true);
                            v9bVar.d = false;
                            v9b.A1 = true;
                            v9bVar.f0 = v9bVar.a0;
                            if (s9bVar.d != null && (x = v9bVar.x()) != null && (r39Var = x.S0.d) != null) {
                                r39 r39Var2 = s9bVar.d;
                                r39Var.c = r39Var2.c;
                                r39Var.f = r39Var2.f;
                                r39Var.b = r39Var2.b;
                                r39Var.a = System.currentTimeMillis();
                                r39Var.c();
                            }
                            v9bVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            v9bVar.J = ofFloat;
                            ofFloat.addUpdateListener(new f9b(v9bVar, (byte) 1));
                            v9bVar.M0.d();
                            l9b l9bVar4 = v9bVar.w;
                            if (l9bVar4 != null) {
                                fk5.c = true;
                                b = 2;
                                l9bVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            v9bVar.J.addListener(new g9b(v9bVar, b));
                            v9bVar.J.setStartDelay(40L);
                            v9bVar.J.setDuration(250L);
                            v9bVar.J.setInterpolator(q33.f);
                            v9bVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            v9b.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = pm.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = pm.Y1(f18, v9bVar.Z0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = pm.Y1(f18, v9bVar.Z0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = pm.Y1(f18, v9bVar.Z0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = v9bVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, pm.V1(f6, f7, (float) Math.pow(1.0f - v9bVar.Y, 0.4000000059604645d)), getMeasuredWidth(), pm.V1(getMeasuredHeight(), v9bVar.U, 1.0f - v9bVar.Y));
                }
                if (s9bVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (s9bVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (c98Var != null) {
                }
                if (v9bVar.Q != null) {
                }
                canvas2.restore();
                if (v9b.D1) {
                }
            }
        }
        v9bVar.w.setAlpha(v9bVar.Y);
        float f38 = (f3 * 0.15f) + (v9bVar.Y * 0.1f) + 0.75f;
        v9bVar.w.setScaleX(f38);
        v9bVar.w.setScaleY(f38);
        v9bVar.w.setTranslationY(v9bVar.a0);
        v9bVar.w.setTranslationX(v9bVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (v9b.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        v9b v9bVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            v9bVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        v9bVar.p();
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
        m9b m9bVar;
        int i;
        o59 o59Var;
        v9b v9bVar = this.m0;
        float[] fArr = v9bVar.s0;
        f98 currentPeerView = v9bVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            q88 q88Var = currentPeerView.o0;
            if (q88Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!q88Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (v9bVar.s1 && currentPeerView != null && (o59Var = currentPeerView.V2) != null) {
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
            o59Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            o59Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            v9bVar.n0 = false;
            pm.r(v9bVar.e1);
            float f3 = v9bVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                v9bVar.K = ofFloat;
                ofFloat.addUpdateListener(new h9b(this, b));
                v9bVar.K.addListener(new i9b(this, b));
                v9bVar.K.setDuration(250L);
                v9bVar.K.setInterpolator(q33.f);
                v9bVar.K.start();
            }
            if (v9bVar.Z >= 0.3f) {
                v9bVar.o(true);
            }
            v9bVar.O(false);
            v9bVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            v9bVar.e0 = false;
            if (currentPeerView != null) {
                c6 c6Var = currentPeerView.c0;
                k7b k7bVar = currentPeerView.g0;
                m88 m88Var = currentPeerView.G0;
                yh5 yh5Var = currentPeerView.j0;
                if (yh5Var != null && yh5Var.c0 && k7bVar != null && !yh5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (m88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (m88Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(k7bVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                yh5 yh5Var2 = currentPeerView.k0;
                if (yh5Var2 != null && yh5Var2.c0 && c6Var != null && !yh5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (m88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (m88Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(c6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            v9bVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (v9bVar.y || v9bVar.K0 || v9bVar.L0) ? false : true;
        float f4 = v9bVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !v9bVar.n0 && v9bVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (m9bVar = v9bVar.r0).M0) == 0 && m9bVar.O0 == 0.0f && floatValue < 0.0f) || (i == m9bVar.getAdapter().b() - 1 && m9bVar.O0 == 0.0f && floatValue > 0.0f))) || v9bVar.b0 != 0.0f) {
                float f5 = v9bVar.b0;
                if (f5 == 0.0f) {
                    v9bVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && v9bVar.c0 > 0.0f) || (floatValue > 0.0f && v9bVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                v9bVar.b0 = f5 - floatValue;
                v9bVar.V();
                float f6 = v9bVar.b0;
                if ((f6 > 0.0f && v9bVar.c0 < 0.0f) || (f6 < 0.0f && v9bVar.c0 > 0.0f)) {
                    v9bVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && v9bVar.i0 == 0.0f && !v9bVar.n0 && !v9bVar.O0 && !v9bVar.L0 && v9bVar.r0.J0 != 1) {
                    pm.t1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    f98 currentPeerView2 = v9bVar.r0.getCurrentPeerView();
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
                        if (v9bVar.i0 != 0.0f && !v9bVar.j1 && v9bVar.t0 < pm.M(20.0f)) {
                            v9bVar.k(v9bVar.x.f > 0.5f);
                        }
                        f98 x2 = v9bVar.x();
                        if (x2 != null) {
                            x2.o0.z0 = false;
                        }
                    }
                    if (z && !v9bVar.e0) {
                        v9bVar.f();
                    }
                    if (!dispatchTouchEvent && (!v9b.A1 || !v9bVar.u0)) {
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
            f98 currentPeerView22 = v9bVar.r0.getCurrentPeerView();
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

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v9b v9bVar = this.m0;
        if (v9bVar.b && !v9bVar.c) {
            e eVar = this.l0;
            pm.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new j9b(this));
        jq7.f(v9bVar.h).b(v9bVar, jq7.G5);
        jq7.f(v9bVar.h).b(v9bVar, jq7.E5);
        jq7.f(v9bVar.h).b(v9bVar, jq7.f1);
        jq7.f(v9bVar.h).b(v9bVar, jq7.e1);
        jq7.f(v9bVar.h).b(v9bVar, jq7.F5);
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        v9b v9bVar = this.m0;
        jq7.f(v9bVar.h).n(v9bVar, jq7.G5);
        jq7.f(v9bVar.h).n(v9bVar, jq7.E5);
        jq7.f(v9bVar.h).n(v9bVar, jq7.f1);
        jq7.f(v9bVar.h).n(v9bVar, jq7.e1);
        jq7.f(v9bVar.h).n(v9bVar, jq7.F5);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ee  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        y78 y78Var;
        u9b u9bVar;
        f98 currentPeerView;
        boolean z;
        boolean z2;
        x7b x7bVar;
        x40 x40Var;
        f98 currentPeerView2;
        e98 e98Var;
        i0d i0dVar;
        y78 y78Var2;
        v9b v9bVar = this.m0;
        p88 p88Var = v9bVar.e1;
        if (motionEvent.getAction() == 0 && v9bVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            v9bVar.k0 = false;
            v9bVar.j0 = (v9bVar.L0 || v9bVar.v(v9bVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            v9bVar.l0 = (v9bVar.L0 || v9bVar.v(v9bVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            v9bVar.O(v9bVar.j0 && !v9bVar.p1);
            f98 x2 = v9bVar.x();
            if (v9bVar.j0 && x2 != null && (y78Var2 = x2.p0) != null) {
                y78Var2.setAllowTouches(false);
            }
            if (v9bVar.j0 && !v9bVar.L0 && v9bVar.p1) {
                x7b x7bVar2 = new x7b(this, (byte) 5);
                v9bVar.q1 = x7bVar2;
                pm.i3(x7bVar2, 150L);
            }
            if (v9bVar.j0 && !v9bVar.y && !v9bVar.L0 && !v9bVar.m1) {
                pm.i3(p88Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (v9bVar.d1 && v9bVar.o0 && !v9bVar.i1 && !v9bVar.n0 && (x40Var = v9bVar.J0) != null && ((u9b) x40Var.c) != null && (currentPeerView2 = v9bVar.r0.getCurrentPeerView()) != null && (e98Var = currentPeerView2.s1) != null && e98Var.b == null && e98Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (i0dVar = e98Var.a) != null && kdi.a(i0dVar) != null && kdi.a(e98Var.a).document != null) {
                    j = (long) (n57.K0(kdi.a(e98Var.a).document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    u9b u9bVar2 = (u9b) v9bVar.J0.c;
                    f = 1.0f;
                    if (((int) (u9bVar2.seek((x3 - this.c0) / pm.M(220.0f), j) * 10.0f)) != ((int) (u9bVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x3;
                    if (abs > abs2 && !v9bVar.o0 && !v9bVar.k0 && abs > pm.e * 2.0f) {
                        v9bVar.k0 = true;
                    }
                    if (!v9bVar.n0 && !v9bVar.o0 && !v9bVar.y && v9bVar.l0) {
                        if (abs > abs2 && abs > pm.e * 2.0f) {
                            v9bVar.n0 = true;
                            currentPeerView = v9bVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    v9bVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || v9bVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || v9bVar.x1 != null) ? false : true;
                                    v9bVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        v9bVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        v9bVar.n();
                                    }
                                    v9bVar.d0 = 0.0f;
                                    x7bVar = v9bVar.q1;
                                    if (x7bVar != null) {
                                        pm.r(x7bVar);
                                        v9bVar.q1.run();
                                        v9bVar.q1 = null;
                                    }
                                    pm.r(p88Var);
                                }
                            }
                            z = false;
                            v9bVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || v9bVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            v9bVar.g0 = z2;
                            if (z2) {
                                v9bVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            v9bVar.d0 = 0.0f;
                            x7bVar = v9bVar.q1;
                            if (x7bVar != null) {
                            }
                            pm.r(p88Var);
                        }
                        v9bVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                v9bVar.k0 = true;
            }
            if (!v9bVar.n0) {
                if (abs > abs2) {
                    v9bVar.n0 = true;
                    currentPeerView = v9bVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    v9bVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || v9bVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    v9bVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    v9bVar.d0 = 0.0f;
                    x7bVar = v9bVar.q1;
                    if (x7bVar != null) {
                    }
                    pm.r(p88Var);
                }
                v9bVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                pm.r(p88Var);
                x7b x7bVar3 = v9bVar.q1;
                if (x7bVar3 != null) {
                    pm.r(x7bVar3);
                    v9bVar.q1 = null;
                }
                v9bVar.O(false);
                v9bVar.k0 = false;
                v9bVar.o0 = false;
                x40 x40Var2 = v9bVar.J0;
                if (x40Var2 != null && (u9bVar = (u9b) x40Var2.c) != null) {
                    u9bVar.setSeeking(false);
                }
                f98 x4 = v9bVar.x();
                if (x4 != null && (y78Var = x4.p0) != null) {
                    y78Var.setAllowTouches(true);
                }
            }
        }
        p3a p3aVar = v9bVar.x;
        boolean z3 = p3aVar != null && p3aVar.f == f;
        if (!v9bVar.n0 && !z3) {
            v9bVar.m0.onTouchEvent(motionEvent);
        }
        return v9bVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v9b v9bVar = this.m0;
        ((FrameLayout.LayoutParams) v9bVar.g1.getLayoutParams()).topMargin = pm.m - pm.M(2.0f);
        v9bVar.g1.getLayoutParams().height = pm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y78 y78Var;
        int action = motionEvent.getAction();
        v9b v9bVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            v9bVar.n0 = false;
            v9bVar.O(false);
            if (v9bVar.Z >= 1.0f) {
                v9bVar.o(true);
            } else if (!v9bVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(v9bVar.a0, 0.0f);
                v9bVar.K = ofFloat;
                ofFloat.addUpdateListener(new h9b(this, b));
                v9bVar.K.addListener(new i9b(this, b));
                v9bVar.K.setDuration(150L);
                v9bVar.K.setInterpolator(q33.f);
                v9bVar.K.start();
            }
            f98 x = v9bVar.x();
            if (x != null && (y78Var = x.p0) != null) {
                y78Var.setAllowTouches(true);
            }
        }
        if (!v9bVar.n0 && !v9bVar.y && v9bVar.d0 == 0.0f && ((v9bVar.i0 == 0.0f || (!v9bVar.j0 && !v9bVar.k0)) && !v9bVar.m1)) {
            return false;
        }
        v9bVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
