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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class gmb extends pwa {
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
    public final /* synthetic */ smb j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmb(smb smbVar, Context context, e eVar) {
        super(context, null);
        this.j0 = smbVar;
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
        ef8 ef8Var;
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
        rgb rgbVar;
        float f12;
        Paint paint;
        View view;
        rgb rgbVar2;
        nmb nmbVar;
        mmb mmbVar;
        hf8 currentPeerView;
        ne8 ne8Var;
        rgb rgbVar3;
        byte b;
        hf8 w;
        lb9 lb9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        smb smbVar = this.j0;
        RectF rectF4 = smbVar.U;
        pmb pmbVar = smbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(hp2.o(-16777216, (int) ((((1.0f - smbVar.W) * 0.5f) + 0.5f) * smbVar.V * 255.0f)));
        int i3 = 0;
        if (smbVar.b) {
            boolean z3 = (1.0f - smbVar.W) * smbVar.V == 1.0f;
            if (smbVar.K0 != z3) {
                smbVar.K0 = z3;
                e eVar = this.i0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        hf8 currentPeerView2 = smbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.g0;
        RectF rectF6 = this.f0;
        if (currentPeerView2 != null) {
            ef8 ef8Var2 = currentPeerView2.P0;
            if (smbVar.V0) {
                ef8Var2.a.getImageReceiver().v0(smbVar.V == 1.0f, true);
            } else {
                ef8Var2.a.getImageReceiver().v0(true, false);
            }
            if (smbVar.h1) {
                smbVar.h1 = false;
                View view2 = ef8Var2.a;
                vc0 vc0Var = ef8Var2.a;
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
                        if (view2.getParent() != smbVar.o0) {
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
                rectF5.set(0.0f, currentPeerView2.D0.getTop() + currentPeerView2.getTop(), smbVar.w.getMeasuredWidth(), smbVar.w.getMeasuredHeight());
                smbVar.w.getMatrix().mapRect(rectF6);
                smbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            ef8Var = ef8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            ef8Var = null;
        }
        smbVar.d1.setAlpha(f - smbVar.W);
        if (smbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(smbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        smbVar.o0.setHorizontalProgressToDismiss((smbVar.Y / smbVar.w.getMeasuredWidth()) * smbVar.V);
        if (smbVar.O != 0.0f || smbVar.P != 0.0f) {
            float f18 = smbVar.V;
            if (f18 != 1.0f) {
                if (smbVar.H0 && smbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(g37.z(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    smbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    smbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!smbVar.H0 || pmbVar == null || pmbVar.c == null) {
                    rectF = rectF6;
                } else {
                    hmb hmbVar = smbVar.w;
                    rectF = rectF6;
                    hmbVar.setAlpha(hmbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                hmb hmbVar2 = smbVar.w;
                float left = (smbVar.O - hmbVar2.getLeft()) - (smbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = smbVar.V;
                hmbVar2.setTranslationX((smbVar.Y * f19) + ((1.0f - f19) * left));
                hmb hmbVar3 = smbVar.w;
                float top = (smbVar.P - hmbVar3.getTop()) - (smbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = smbVar.V;
                hmbVar3.setTranslationY((smbVar.X * f20) + ((1.0f - f20) * top));
                float U1 = bm.U1(smbVar.S / smbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                smbVar.w.setScaleX(U1);
                smbVar.w.setScaleY(U1);
                this.b0.rewind();
                float f21 = smbVar.O;
                float f22 = smbVar.S / 2.0f;
                float f23 = smbVar.P;
                float f24 = smbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.c0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = smbVar.H0;
                RectF rectF8 = this.d0;
                if (z4 && smbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.D0.getTop() + smbVar.c0, getMeasuredWidth(), getMeasuredHeight() + smbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (smbVar.H0 && smbVar.V0) {
                    rectF7.inset(bm.M(12.0f), bm.M(12.0f));
                }
                float U12 = bm.U1(rectF7.centerX(), rectF8.centerX(), smbVar.V);
                float U13 = bm.U1(rectF7.centerY(), rectF8.centerY(), smbVar.V);
                float U14 = bm.U1(rectF7.height(), rectF8.height(), f5);
                float U15 = bm.U1(rectF7.width(), rectF8.width(), f5);
                if (smbVar.H0 && smbVar.V0) {
                    rectF7.inset(-bm.M(12.0f), -bm.M(12.0f));
                }
                RectF rectF9 = bm.P;
                float f26 = U15 / 2.0f;
                float f27 = U14 / 2.0f;
                rectF9.set(U12 - f26, U13 - f27, U12 + f26, U13 + f27);
                boolean z5 = smbVar.V0;
                float[] fArr2 = this.a0;
                if (z5) {
                    float U16 = bm.U1(smbVar.S / 2.0f, 0.0f, f5);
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
                    int[] iArr = smbVar.W0;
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
                        f7 = smbVar.Q;
                        if (f7 != f6 && smbVar.R != f6) {
                            canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - smbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), smbVar.R, 1.0f - smbVar.V));
                        }
                        if (pmbVar == null && (rgbVar3 = pmbVar.m) != null && rgbVar3.w && smbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.b0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.e0;
                        if (pmbVar != null || pmbVar.c == null || (currentPeerView = smbVar.o0.getCurrentPeerView()) == null || (ne8Var = currentPeerView.D0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = pmbVar.c.R0;
                            rectF8.set(ne8Var.getX() + currentPeerView.getX() + smbVar.Y + smbVar.w.getLeft(), ne8Var.getY() + currentPeerView.getY() + smbVar.X + smbVar.w.getTop(), ((smbVar.Y + smbVar.w.getRight()) - (smbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ne8Var.getRight()), ((smbVar.X + smbVar.w.getBottom()) - (smbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ne8Var.getBottom()));
                            bm.Y1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = pmbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            pmbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            pmbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            mmb mmbVar2 = pmbVar.f;
                            if (mmbVar2 != null) {
                                mmbVar2.g(f32, canvas2, rectF10, smbVar.F);
                            }
                            pmbVar.c.h(canvas2, null);
                            nmb nmbVar2 = pmbVar.e;
                            if (nmbVar2 != null) {
                                nmbVar2.m(canvas2, rectF10, f32);
                            }
                            pmbVar.c.v0(z6, false);
                            pmbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (ef8Var == null) {
                            vc0 vc0Var2 = ef8Var.a;
                            float f33 = smbVar.Y;
                            float f34 = smbVar.X;
                            if (smbVar.H0 && smbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = vc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != smbVar.o0) {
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
                            bm.Y1(smbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (pmbVar != null && (mmbVar = pmbVar.f) != null) {
                                mmbVar.g(1.0f - f8, canvas2, rectF10, smbVar.F);
                            }
                            if (smbVar.V0) {
                                boolean z7 = (pmbVar == null || pmbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (smbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (smbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = pmbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), pmbVar.l.x());
                                            ImageReceiver imageReceiver3 = pmbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            pmbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            pmbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - smbVar.V) * f2), 31);
                                            pmbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            pmbVar.l.v0(z8, false);
                                            pmbVar.l.k0(rectF11);
                                            pmbVar.l.q0(i6);
                                        }
                                        if (pmbVar != null && (nmbVar = pmbVar.e) != null) {
                                            nmbVar.m(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (pmbVar != null && (rgbVar2 = pmbVar.m) != null && rgbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - bm.M(4.0f), rectF10.top - bm.M(4.0f), rectF10.right + bm.M(4.0f), rectF10.bottom + bm.M(4.0f), uv7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                vc0Var2.getImageReceiver().k0(rectF10);
                                vc0Var2.getImageReceiver().q0((int) bm.U1(rectF10.width() / 2.0f, ((pmbVar == null || pmbVar.b == null) ? null : Integer.valueOf((int) (pmbVar.b.X0[0] * ((!pmbVar.n || (view = pmbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) pmbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - smbVar.V));
                                vc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? smbVar.V : 1.0f;
                                if (pmbVar == null || pmbVar.k >= 1.0f || (paint = pmbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, pmbVar.j);
                                    f10 = f8;
                                    f11 = bm.U1(pmbVar.k, f35, f10);
                                }
                                vc0Var2.getImageReceiver().setAlpha(f11);
                                ef8Var.a(smbVar.V, canvas2, rectF10, !smb.A1);
                                vc0Var2.getImageReceiver().h(canvas2, null);
                                vc0Var2.getImageReceiver().setAlpha(f35);
                                vc0Var2.getImageReceiver().v0(false, false);
                                if (pmbVar != null && (rgbVar = pmbVar.m) != null && rgbVar.w) {
                                    RectF rectF12 = bm.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    ugb.k(1.0f - smbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (smbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = pmbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), pmbVar.l.x());
                                        ImageReceiver imageReceiver32 = pmbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        pmbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        pmbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - smbVar.V) * f2), 31);
                                        pmbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        pmbVar.l.v0(z82, false);
                                        pmbVar.l.k0(rectF112);
                                        pmbVar.l.q0(i62);
                                    }
                                    if (pmbVar != null) {
                                        nmbVar.m(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (smbVar.V != f12) {
                                }
                                if (pmbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (smbVar.N != null) {
                            float i7 = Utilities.i(smbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = bm.P;
                                float f36 = smbVar.O;
                                float f37 = smbVar.P;
                                rectF13.set(f36, f37, smbVar.S + f36, smbVar.T + f37);
                                rectF13.inset(-bm.M(16.0f), -bm.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(smbVar.L, smbVar.M);
                                ((ki3) smbVar.N).I(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (smb.A1) {
                            ArrayList arrayList = smbVar.y0;
                            smbVar.W();
                            smbVar.V = f9;
                            smbVar.Q(true);
                            smbVar.d = false;
                            smb.x1 = true;
                            smbVar.c0 = smbVar.X;
                            if (pmbVar.d != null && (w = smbVar.w()) != null && (lb9Var = w.P0.d) != null) {
                                lb9 lb9Var2 = pmbVar.d;
                                lb9Var.c = lb9Var2.c;
                                lb9Var.f = lb9Var2.f;
                                lb9Var.b = lb9Var2.b;
                                lb9Var.a = System.currentTimeMillis();
                                lb9Var.c();
                            }
                            smbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            smbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new amb(smbVar, (byte) 1));
                            smbVar.J0.d();
                            hmb hmbVar4 = smbVar.w;
                            if (hmbVar4 != null) {
                                ep5.c = true;
                                b = 2;
                                hmbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            smbVar.G.addListener(new bmb(smbVar, b));
                            smbVar.G.setStartDelay(40L);
                            smbVar.G.setDuration(250L);
                            smbVar.G.setInterpolator(f73.f);
                            smbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            smb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float X1 = bm.X1(f18, iArr[i], i9);
                    fArr[z] = X1;
                    fArr[i9] = X1;
                    float X12 = bm.X1(f18, smbVar.W0[z], i9);
                    fArr[3] = X12;
                    fArr[i2] = X12;
                    float X13 = bm.X1(f18, smbVar.W0[i2], i9);
                    fArr[5] = X13;
                    fArr[4] = X13;
                    float X14 = bm.X1(f18, smbVar.W0[3], i9);
                    fArr[7] = X14;
                    fArr[6] = X14;
                }
                f6 = 0.0f;
                this.b0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = smbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, bm.U1(f6, f7, (float) Math.pow(1.0f - smbVar.V, 0.4000000059604645d)), getMeasuredWidth(), bm.U1(getMeasuredHeight(), smbVar.R, 1.0f - smbVar.V));
                }
                if (pmbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.b0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.e0;
                if (pmbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (ef8Var == null) {
                }
                if (smbVar.N != null) {
                }
                canvas2.restore();
                if (smb.A1) {
                }
            }
        }
        smbVar.w.setAlpha(smbVar.V);
        float f38 = (f3 * 0.15f) + (smbVar.V * 0.1f) + 0.75f;
        smbVar.w.setScaleX(f38);
        smbVar.w.setScaleY(f38);
        smbVar.w.setTranslationY(smbVar.X);
        smbVar.w.setTranslationX(smbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (smb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        smb smbVar = this.j0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            smbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        smbVar.p();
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
        imb imbVar;
        int i;
        md9 md9Var;
        smb smbVar = this.j0;
        float[] fArr = smbVar.p0;
        hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            re8 re8Var = currentPeerView.l0;
            if (re8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!re8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (smbVar.p1 && currentPeerView != null && (md9Var = currentPeerView.S2) != null) {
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
            md9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            md9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            smbVar.k0 = false;
            bm.r(smbVar.b1);
            float f3 = smbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                smbVar.H = ofFloat;
                ofFloat.addUpdateListener(new dmb(this, b));
                smbVar.H.addListener(new emb(this, b));
                smbVar.H.setDuration(250L);
                smbVar.H.setInterpolator(f73.f);
                smbVar.H.start();
            }
            if (smbVar.W >= 0.3f) {
                smbVar.o(true);
            }
            smbVar.O(false);
            smbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            smbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                ekb ekbVar = currentPeerView.d0;
                ne8 ne8Var = currentPeerView.D0;
                xm5 xm5Var = currentPeerView.g0;
                if (xm5Var != null && xm5Var.W && ekbVar != null && !xm5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (ne8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (ne8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(ekbVar, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
                xm5 xm5Var2 = currentPeerView.h0;
                if (xm5Var2 != null && xm5Var2.W && b6Var != null && !xm5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (ne8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (ne8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            smbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (smbVar.y || smbVar.H0 || smbVar.I0) ? false : true;
        float f4 = smbVar.f0;
        SparseArray sparseArray = this.h0;
        if (f4 == 0.0f && !smbVar.k0 && smbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (imbVar = smbVar.o0).J0) == 0 && imbVar.L0 == 0.0f && floatValue < 0.0f) || (i == imbVar.getAdapter().b() - 1 && imbVar.L0 == 0.0f && floatValue > 0.0f))) || smbVar.Y != 0.0f) {
                float f5 = smbVar.Y;
                if (f5 == 0.0f) {
                    smbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && smbVar.Z > 0.0f) || (floatValue > 0.0f && smbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                smbVar.Y = f5 - floatValue;
                smbVar.V();
                float f6 = smbVar.Y;
                if ((f6 > 0.0f && smbVar.Z < 0.0f) || (f6 < 0.0f && smbVar.Z > 0.0f)) {
                    smbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && smbVar.f0 == 0.0f && !smbVar.k0 && !smbVar.L0 && !smbVar.I0 && smbVar.o0.G0 != 1) {
                    bm.s1(currentPeerView.D0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    hf8 currentPeerView2 = smbVar.o0.getCurrentPeerView();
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
                        if (smbVar.f0 != 0.0f && !smbVar.g1 && smbVar.q0 < bm.M(20.0f)) {
                            smbVar.k(smbVar.x.f > 0.5f);
                        }
                        hf8 w = smbVar.w();
                        if (w != null) {
                            w.l0.w0 = false;
                        }
                    }
                    if (z && !smbVar.b0) {
                        smbVar.i();
                    }
                    if (!dispatchTouchEvent && (!smb.x1 || !smbVar.r0)) {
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
            hf8 currentPeerView22 = smbVar.o0.getCurrentPeerView();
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

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        smb smbVar = this.j0;
        if (smbVar.b && !smbVar.c) {
            e eVar = this.i0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new fmb(this));
        uv7.f(smbVar.h).b(smbVar, uv7.C5);
        uv7.f(smbVar.h).b(smbVar, uv7.A5);
        uv7.f(smbVar.h).b(smbVar, uv7.f1);
        uv7.f(smbVar.h).b(smbVar, uv7.e1);
        uv7.f(smbVar.h).b(smbVar, uv7.B5);
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        smb smbVar = this.j0;
        uv7.f(smbVar.h).n(smbVar, uv7.C5);
        uv7.f(smbVar.h).n(smbVar, uv7.A5);
        uv7.f(smbVar.h).n(smbVar, uv7.f1);
        uv7.f(smbVar.h).n(smbVar, uv7.e1);
        uv7.f(smbVar.h).n(smbVar, uv7.B5);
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
        vd8 vd8Var;
        rmb rmbVar;
        hf8 currentPeerView;
        boolean z;
        boolean z2;
        g8b g8bVar;
        k40 k40Var;
        hf8 currentPeerView2;
        gf8 gf8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        vd8 vd8Var2;
        smb smbVar = this.j0;
        qe8 qe8Var = smbVar.b1;
        if (motionEvent.getAction() == 0 && smbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.W = x;
            this.U = x;
            this.V = motionEvent.getY();
            smbVar.h0 = false;
            smbVar.g0 = (smbVar.I0 || smbVar.v(smbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            smbVar.i0 = (smbVar.I0 || smbVar.v(smbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            smbVar.O(smbVar.g0 && !smbVar.m1);
            hf8 w = smbVar.w();
            if (smbVar.g0 && w != null && (vd8Var2 = w.m0) != null) {
                vd8Var2.setAllowTouches(false);
            }
            if (smbVar.g0 && !smbVar.I0 && smbVar.m1) {
                g8b g8bVar2 = new g8b((Object) this, (byte) 26);
                smbVar.n1 = g8bVar2;
                bm.g3(g8bVar2, 150L);
            }
            if (smbVar.g0 && !smbVar.y && !smbVar.I0 && !smbVar.j1) {
                bm.g3(qe8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.V - motionEvent.getY());
            float abs2 = Math.abs(this.U - motionEvent.getX());
            if (smbVar.a1 && smbVar.l0 && !smbVar.f1 && !smbVar.k0 && (k40Var = smbVar.G0) != null && ((rmb) k40Var.c) != null && (currentPeerView2 = smbVar.o0.getCurrentPeerView()) != null && (gf8Var = currentPeerView2.p1) != null && gf8Var.b == null && gf8Var.e) {
                long j = currentPeerView2.s2;
                if (j <= 0 && (storyItem = gf8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (db7.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    rmb rmbVar2 = (rmb) smbVar.G0.c;
                    f = 1.0f;
                    if (((int) (rmbVar2.seek((x2 - this.W) / bm.M(220.0f), j) * 10.0f)) != ((int) (rmbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.D0.invalidate();
                    this.W = x2;
                    if (abs > abs2 && !smbVar.l0 && !smbVar.h0 && abs > bm.e * 2.0f) {
                        smbVar.h0 = true;
                    }
                    if (!smbVar.k0 && !smbVar.l0 && !smbVar.y && smbVar.i0) {
                        if (abs > abs2 && abs > bm.e * 2.0f) {
                            smbVar.k0 = true;
                            currentPeerView = smbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.p1.f && (currentPeerView.d1 || (currentPeerView.e1 && currentPeerView.c3))) {
                                    z = true;
                                    smbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || smbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.D2 || currentPeerView.p1.a == null || smbVar.u1 != null) ? false : true;
                                    smbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        smbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        smbVar.m();
                                    }
                                    smbVar.a0 = 0.0f;
                                    g8bVar = smbVar.n1;
                                    if (g8bVar != null) {
                                        bm.r(g8bVar);
                                        smbVar.n1.run();
                                        smbVar.n1 = null;
                                    }
                                    bm.r(qe8Var);
                                }
                            }
                            z = false;
                            smbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || smbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            smbVar.d0 = z2;
                            if (z2) {
                                smbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            smbVar.a0 = 0.0f;
                            g8bVar = smbVar.n1;
                            if (g8bVar != null) {
                            }
                            bm.r(qe8Var);
                        }
                        smbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                smbVar.h0 = true;
            }
            if (!smbVar.k0) {
                if (abs > abs2) {
                    smbVar.k0 = true;
                    currentPeerView = smbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    smbVar.m0 = (!z || currentPeerView == null || currentPeerView.e1 || currentPeerView.g1 || smbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    smbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    smbVar.a0 = 0.0f;
                    g8bVar = smbVar.n1;
                    if (g8bVar != null) {
                    }
                    bm.r(qe8Var);
                }
                smbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                bm.r(qe8Var);
                g8b g8bVar3 = smbVar.n1;
                if (g8bVar3 != null) {
                    bm.r(g8bVar3);
                    smbVar.n1 = null;
                }
                smbVar.O(false);
                smbVar.h0 = false;
                smbVar.l0 = false;
                k40 k40Var2 = smbVar.G0;
                if (k40Var2 != null && (rmbVar = (rmb) k40Var2.c) != null) {
                    rmbVar.setSeeking(false);
                }
                hf8 w2 = smbVar.w();
                if (w2 != null && (vd8Var = w2.m0) != null) {
                    vd8Var.setAllowTouches(true);
                }
            }
        }
        hda hdaVar = smbVar.x;
        boolean z3 = hdaVar != null && hdaVar.f == f;
        if (!smbVar.k0 && !z3) {
            smbVar.j0.onTouchEvent(motionEvent);
        }
        return smbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        smb smbVar = this.j0;
        ((FrameLayout.LayoutParams) smbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        smbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vd8 vd8Var;
        int action = motionEvent.getAction();
        smb smbVar = this.j0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            smbVar.k0 = false;
            smbVar.O(false);
            if (smbVar.W >= 1.0f) {
                smbVar.o(true);
            } else if (!smbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(smbVar.X, 0.0f);
                smbVar.H = ofFloat;
                ofFloat.addUpdateListener(new dmb(this, b));
                smbVar.H.addListener(new emb(this, b));
                smbVar.H.setDuration(150L);
                smbVar.H.setInterpolator(f73.f);
                smbVar.H.start();
            }
            hf8 w = smbVar.w();
            if (w != null && (vd8Var = w.m0) != null) {
                vd8Var.setAllowTouches(true);
            }
        }
        if (!smbVar.k0 && !smbVar.y && smbVar.a0 == 0.0f && ((smbVar.f0 == 0.0f || (!smbVar.g0 && !smbVar.h0)) && !smbVar.j1)) {
            return false;
        }
        smbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
