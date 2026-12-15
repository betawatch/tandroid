// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c7 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        o8 o8Var;
        o8 o8Var2;
        r94 r94Var;
        o06 o06Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f;
        float f2;
        daa daaVar;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                t7 t7Var = (t7) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
                    view.getHitRect(t7Var.J);
                    if (!t7Var.J.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        t7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                o oVar = (o) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = oVar.I) != null && o8Var2.isShowing()) {
                    view.getHitRect(oVar.E0);
                    if (!oVar.E0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        oVar.I.d(true);
                    }
                }
                return false;
            case 2:
                u52 u52Var = (u52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    u52Var.r0();
                }
                return false;
            case 3:
                iz2 iz2Var = (iz2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (iz2Var.n) {
                        iz2Var.c();
                    } else {
                        iz2Var.b();
                    }
                }
                return true;
            case 4:
                o8 o8Var5 = (o8) ((i9) obj).b;
                if (motionEvent.getActionMasked() == 1 && o8Var5 != null && o8Var5.isShowing()) {
                    Rect rect = bm.Q;
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        o8Var5.d(true);
                    }
                }
                return false;
            case 5:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                if (externalActionActivity.c.getFragmentStack().isEmpty() || motionEvent.getAction() != 1) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int[] iArr = new int[2];
                externalActionActivity.d.getView().getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                if (externalActionActivity.d.h()) {
                    return false;
                }
                if (x > i && x < externalActionActivity.d.getView().getWidth() + i && y > i2 && y < externalActionActivity.d.getView().getHeight() + i2) {
                    return false;
                }
                if (!externalActionActivity.d.getFragmentStack().isEmpty()) {
                    while (true) {
                        int size = externalActionActivity.d.getFragmentStack().size() - 1;
                        ActionBarLayout actionBarLayout = externalActionActivity.d;
                        if (size > 0) {
                            actionBarLayout.b0((e) actionBarLayout.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout.j(true, false);
                        }
                    }
                }
                return true;
            case 6:
                r rVar = (r) obj;
                if (rVar.Q == null || rVar.S == null) {
                    return false;
                }
                if (motionEvent.getActionMasked() == 0) {
                    ValueAnimator valueAnimator = rVar.d0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    rVar.E0 = false;
                    rVar.C0 = motionEvent.getPointerId(0);
                    rVar.D0 = -1;
                    int i3 = rVar.S.a;
                    if (i3 == 5) {
                        ImageView imageView = rVar.J;
                        iy9 iy9Var = rVar.Q;
                        if (iy9Var != null && i3 == 5) {
                            boolean z = rVar.l0;
                            rVar.l0 = !z;
                            iy9.v();
                            if (iy9Var.b0 == 5 && (r94Var = iy9Var.X) != null) {
                                r94Var.R(!z ? 0.0f : 1.0f);
                            }
                            bpc bpcVar = rVar.V;
                            if (bpcVar != null) {
                                bpcVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            ft8.t(imageView.animate(), rVar.l0 ? 1.0f : 0.0f, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        hy9 hy9Var = rVar.S;
                        if (hy9Var.a == 3 && !hy9Var.f) {
                            rVar.C0 = motionEvent.getPointerId(0);
                            rVar.D0 = motionEvent.getPointerId(1);
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            rVar.A0 = hypot;
                            rVar.E0 = hypot > 0.0f;
                            rVar.B0 = 0.0f;
                        }
                    }
                    if (motionEvent.getActionMasked() == 2 && rVar.E0) {
                        int findPointerIndex = motionEvent.findPointerIndex(rVar.C0);
                        int findPointerIndex2 = motionEvent.findPointerIndex(rVar.D0);
                        if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                            rVar.l();
                        } else {
                            float hypot2 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / rVar.A0;
                            ay9 ay9Var = rVar.T;
                            float f3 = ay9Var == null ? 1.0f : ay9Var.c;
                            float max = f3 > 1.0f ? Math.max(0.0f, Math.min(1.0f, (((Math.max(0.0f, hypot2 - 1.0f) / 1.5f) + 1.0f) - 1.0f) / (f3 - 1.0f))) : 0.0f;
                            rVar.B0 = max;
                            rVar.Q.y(max);
                        }
                    } else if (motionEvent.getActionMasked() == 6 && rVar.E0) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        if (pointerId == rVar.C0 || pointerId == rVar.D0) {
                            rVar.l();
                        }
                    } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && rVar.E0) {
                        rVar.l();
                    }
                }
                return true;
            case 7:
                v06 v06Var = (v06) ((WeakReference) obj).get();
                if (v06Var == null || (o06Var = v06Var.m) == null || !o06Var.isShowing()) {
                    view.setOnTouchListener(null);
                    return false;
                }
                if (view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    v06Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked == 1) {
                    v06Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = v06Var.I0;
                    if (view2 != null) {
                        v06Var.I0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    v06Var.H0 = null;
                } else if (actionMasked == 3) {
                    View view3 = v06Var.I0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        v06Var.I0 = null;
                    }
                    view.setOnTouchListener(null);
                    v06Var.H0 = null;
                }
                return true;
            case 8:
                m56 m56Var = (m56) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = m56Var.s1) != null && o8Var3.isShowing()) {
                    view.getHitRect(m56Var.u1);
                    if (!m56Var.u1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        m56Var.s1.d(true);
                    }
                }
                return false;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.D1;
                if (launchActivity.p0.getFragmentStack().isEmpty() || motionEvent.getAction() != 1) {
                    return false;
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                int[] iArr2 = new int[2];
                launchActivity.q0.getView().getLocationOnScreen(iArr2);
                int i4 = iArr2[0];
                int i5 = iArr2[1];
                if (launchActivity.q0.h()) {
                    return false;
                }
                if (x2 > i4 && x2 < launchActivity.q0.getView().getWidth() + i4 && y2 > i5 && y2 < launchActivity.q0.getView().getHeight() + i5) {
                    return false;
                }
                if (!launchActivity.q0.getFragmentStack().isEmpty()) {
                    while (true) {
                        int size2 = launchActivity.q0.getFragmentStack().size() - 1;
                        ActionBarLayout actionBarLayout2 = launchActivity.q0;
                        if (size2 > 0) {
                            actionBarLayout2.b0(actionBarLayout2.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout2.j(true, false);
                        }
                    }
                }
                return true;
            case 10:
                j87 j87Var = (j87) obj;
                j87Var.getClass();
                return iz2.e().i(motionEvent, j87Var.getListView(), j87Var.x, null, j87Var.a);
            case 11:
                zb7 zb7Var = (zb7) obj;
                if (motionEvent.getAction() == 1) {
                    zb7Var.d0.a(true);
                }
                return true;
            case 12:
                u58 u58Var = (u58) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = u58Var.i1) != null && o8Var4.isShowing()) {
                    view.getHitRect(u58Var.k1);
                    if (!u58Var.k1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        u58Var.i1.d(true);
                    }
                }
                return false;
            case 13:
                yg8 yg8Var = (yg8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = bm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f4 = yg8Var.f;
                    float f5 = M;
                    float f6 = f4 - f5;
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f7 = yg8Var.h;
                        if (f7 - f5 < y3 && f7 + f5 > y3) {
                            yg8Var.n = (byte) 1;
                            yg8Var.requestDisallowInterceptTouchEvent(true);
                            yg8Var.r = x3;
                            yg8Var.s = y3;
                        }
                    }
                    float f8 = yg8Var.d;
                    float f9 = f6 + f8;
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f10 = yg8Var.h;
                        if (f10 - f5 < y3 && f10 + f5 > y3) {
                            yg8Var.n = (byte) 2;
                            yg8Var.requestDisallowInterceptTouchEvent(true);
                            yg8Var.r = x3;
                            yg8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f11 = yg8Var.h;
                        float f12 = yg8Var.e;
                        if ((f11 - f5) + f12 < y3 && f11 + f5 + f12 > y3) {
                            yg8Var.n = (byte) 3;
                            yg8Var.requestDisallowInterceptTouchEvent(true);
                            yg8Var.r = x3;
                            yg8Var.s = y3;
                        }
                    }
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f13 = yg8Var.h;
                        float f14 = yg8Var.e;
                        if ((f13 - f5) + f14 < y3 && f13 + f5 + f14 > y3) {
                            yg8Var.n = (byte) 4;
                            yg8Var.requestDisallowInterceptTouchEvent(true);
                            yg8Var.r = x3;
                            yg8Var.s = y3;
                        }
                    }
                    if (f4 < x3 && f4 + f8 > x3) {
                        float f15 = yg8Var.h;
                        if (f15 < y3 && f15 + yg8Var.e > y3) {
                            yg8Var.n = (byte) 5;
                            yg8Var.requestDisallowInterceptTouchEvent(true);
                            yg8Var.r = x3;
                            yg8Var.s = y3;
                        }
                    }
                    yg8Var.n = (byte) 0;
                    yg8Var.r = x3;
                    yg8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    yg8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = yg8Var.n) != 0) {
                    float f16 = x3 - yg8Var.r;
                    float f17 = y3 - yg8Var.s;
                    if (b == 5) {
                        float f18 = yg8Var.f + f16;
                        yg8Var.f = f18;
                        float f19 = yg8Var.h + f17;
                        yg8Var.h = f19;
                        int i6 = yg8Var.y;
                        float f20 = i6;
                        if (f18 < f20) {
                            yg8Var.f = f20;
                        } else {
                            float f21 = yg8Var.d;
                            float f22 = f18 + f21;
                            float f23 = i6 + yg8Var.w;
                            if (f22 > f23) {
                                yg8Var.f = f23 - f21;
                            }
                        }
                        int i7 = yg8Var.E;
                        float f24 = i7;
                        if (f19 < f24) {
                            yg8Var.h = f24;
                        } else {
                            float f25 = yg8Var.e;
                            float f26 = f19 + f25;
                            float f27 = i7 + yg8Var.x;
                            if (f26 > f27) {
                                yg8Var.h = f27 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f28 = yg8Var.d;
                        if (f28 - f16 < 160.0f) {
                            f16 = f28 - 160.0f;
                        }
                        float f29 = yg8Var.f;
                        float f30 = f29 + f16;
                        float f31 = yg8Var.y;
                        if (f30 < f31) {
                            f16 = f31 - f29;
                        }
                        if (yg8Var.H) {
                            float f32 = yg8Var.e;
                            if (f32 - f17 < 160.0f) {
                                f17 = f32 - 160.0f;
                            }
                            float f33 = yg8Var.h;
                            float f34 = f33 + f17;
                            float f35 = yg8Var.E;
                            if (f34 < f35) {
                                f17 = f35 - f33;
                            }
                            yg8Var.f = f29 + f16;
                            yg8Var.h = f33 + f17;
                            yg8Var.d = f28 - f16;
                            yg8Var.e = f32 - f17;
                        } else {
                            float f36 = yg8Var.h;
                            float f37 = f36 + f16;
                            float f38 = yg8Var.E;
                            if (f37 < f38) {
                                f16 = f38 - f36;
                            }
                            yg8Var.f = f29 + f16;
                            yg8Var.h = f36 + f16;
                            yg8Var.d = f28 - f16;
                            yg8Var.e -= f16;
                        }
                    } else if (b == 2) {
                        float f39 = yg8Var.d;
                        if (f39 + f16 < 160.0f) {
                            f16 = -(f39 - 160.0f);
                        }
                        float f40 = yg8Var.f;
                        float f41 = f40 + f39 + f16;
                        float f42 = yg8Var.y + yg8Var.w;
                        if (f41 > f42) {
                            f16 = (f42 - f40) - f39;
                        }
                        if (yg8Var.H) {
                            float f43 = yg8Var.e;
                            if (f43 - f17 < 160.0f) {
                                f17 = f43 - 160.0f;
                            }
                            float f44 = yg8Var.h;
                            float f45 = f44 + f17;
                            float f46 = yg8Var.E;
                            if (f45 < f46) {
                                f17 = f46 - f44;
                            }
                            yg8Var.h = f44 + f17;
                            yg8Var.d = f39 + f16;
                            yg8Var.e = f43 - f17;
                        } else {
                            float f47 = yg8Var.h;
                            float f48 = f47 - f16;
                            float f49 = yg8Var.E;
                            if (f48 < f49) {
                                f16 = f47 - f49;
                            }
                            yg8Var.h = f47 - f16;
                            yg8Var.d = f39 + f16;
                            yg8Var.e += f16;
                        }
                    } else if (b == 3) {
                        float f50 = yg8Var.d;
                        if (f50 - f16 < 160.0f) {
                            f16 = f50 - 160.0f;
                        }
                        float f51 = yg8Var.f;
                        float f52 = f51 + f16;
                        float f53 = yg8Var.y;
                        if (f52 < f53) {
                            f16 = f53 - f51;
                        }
                        boolean z2 = yg8Var.H;
                        float f54 = yg8Var.h;
                        if (z2) {
                            float f55 = yg8Var.e;
                            float f56 = f54 + f55 + f17;
                            float f57 = yg8Var.E + yg8Var.x;
                            if (f56 > f57) {
                                f17 = (f57 - f54) - f55;
                            }
                            yg8Var.f = f51 + f16;
                            yg8Var.d = f50 - f16;
                            float f58 = f55 + f17;
                            yg8Var.e = f58;
                            if (f58 < 160.0f) {
                                yg8Var.e = 160.0f;
                            }
                        } else {
                            float f59 = f54 + f50;
                            float f60 = f59 - f16;
                            int i8 = yg8Var.E;
                            int i9 = yg8Var.x;
                            if (f60 > i8 + i9) {
                                f16 = (f59 - i8) - i9;
                            }
                            yg8Var.f = f51 + f16;
                            yg8Var.d = f50 - f16;
                            yg8Var.e -= f16;
                        }
                    } else if (b == 4) {
                        float f61 = yg8Var.f;
                        float f62 = yg8Var.d;
                        float f63 = f61 + f62 + f16;
                        float f64 = yg8Var.y + yg8Var.w;
                        if (f63 > f64) {
                            f16 = (f64 - f61) - f62;
                        }
                        boolean z3 = yg8Var.H;
                        float f65 = yg8Var.h;
                        if (z3) {
                            float f66 = yg8Var.e;
                            float f67 = f65 + f66 + f17;
                            float f68 = yg8Var.E + yg8Var.x;
                            if (f67 > f68) {
                                f17 = (f68 - f65) - f66;
                            }
                            f = f62 + f16;
                            yg8Var.d = f;
                            f2 = f66 + f17;
                            yg8Var.e = f2;
                        } else {
                            float f69 = f65 + f62 + f16;
                            float f70 = yg8Var.E + yg8Var.x;
                            if (f69 > f70) {
                                f16 = (f70 - f65) - f62;
                            }
                            f = f62 + f16;
                            yg8Var.d = f;
                            f2 = yg8Var.e + f16;
                            yg8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            yg8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            yg8Var.e = 160.0f;
                        }
                    }
                    yg8Var.r = x3;
                    yg8Var.s = y3;
                    yg8Var.invalidate();
                }
                return true;
            case 14:
                gr8 gr8Var = (gr8) obj;
                if (gr8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) gr8Var.U).getBackgroundDrawable();
                RectF rectF = bm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(gr8Var.U.getX(), gr8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                gr8Var.b(true);
                return true;
            case 15:
                paa paaVar = (paa) obj;
                if (motionEvent.getAction() != 0 || (daaVar = paaVar.V1) == null) {
                    return false;
                }
                daaVar.run();
                return true;
            case 16:
                seb sebVar = (seb) obj;
                if (sebVar.H1) {
                    return false;
                }
                return iz2.e().i(motionEvent, sebVar.i1, sebVar.x1, sebVar.c2, sebVar.H0);
            default:
                w3c w3cVar = (w3c) obj;
                if (w3cVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) w3cVar.T).getBackgroundDrawable();
                RectF rectF2 = bm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(w3cVar.T.getX(), w3cVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                w3cVar.b(true);
                return true;
        }
    }
}
