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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        b94 b94Var;
        pz5 pz5Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f;
        float f2;
        b9a b9aVar;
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
                y52 y52Var = (y52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    y52Var.q0();
                }
                return false;
            case 3:
                yy2 yy2Var = (yy2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (yy2Var.n) {
                        yy2Var.c();
                    } else {
                        yy2Var.b();
                    }
                }
                return true;
            case 4:
                o8 o8Var5 = (o8) ((h9) obj).b;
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
                            actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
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
                        fx9 fx9Var = rVar.Q;
                        if (fx9Var != null && i3 == 5) {
                            boolean z = rVar.l0;
                            rVar.l0 = !z;
                            fx9.v();
                            if (fx9Var.b0 == 5 && (b94Var = fx9Var.X) != null) {
                                b94Var.R(!z ? 0.0f : 1.0f);
                            }
                            gnc gncVar = rVar.V;
                            if (gncVar != null) {
                                gncVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            js8.s(imageView.animate(), rVar.l0 ? 1.0f : 0.0f, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        ex9 ex9Var = rVar.S;
                        if (ex9Var.a == 3 && !ex9Var.f) {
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
                            xw9 xw9Var = rVar.T;
                            float f3 = xw9Var == null ? 1.0f : xw9Var.c;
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
                wz5 wz5Var = (wz5) ((WeakReference) obj).get();
                if (wz5Var == null || (pz5Var = wz5Var.m) == null || !pz5Var.isShowing()) {
                    view.setOnTouchListener(null);
                    return false;
                }
                if (view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    wz5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked == 1) {
                    wz5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = wz5Var.I0;
                    if (view2 != null) {
                        wz5Var.I0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    wz5Var.H0 = null;
                } else if (actionMasked == 3) {
                    View view3 = wz5Var.I0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        wz5Var.I0 = null;
                    }
                    view.setOnTouchListener(null);
                    wz5Var.H0 = null;
                }
                return true;
            case 8:
                o46 o46Var = (o46) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = o46Var.r1) != null && o8Var3.isShowing()) {
                    view.getHitRect(o46Var.t1);
                    if (!o46Var.t1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        o46Var.r1.d(true);
                    }
                }
                return false;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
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
                            actionBarLayout2.c0(actionBarLayout2.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout2.j(true, false);
                        }
                    }
                }
                return true;
            case 10:
                u77 u77Var = (u77) obj;
                u77Var.getClass();
                return yy2.e().i(motionEvent, u77Var.getListView(), u77Var.x, null, u77Var.a);
            case 11:
                lb7 lb7Var = (lb7) obj;
                if (motionEvent.getAction() == 1) {
                    lb7Var.d0.a(true);
                }
                return true;
            case 12:
                y48 y48Var = (y48) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = y48Var.h1) != null && o8Var4.isShowing()) {
                    view.getHitRect(y48Var.j1);
                    if (!y48Var.j1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        y48Var.h1.d(true);
                    }
                }
                return false;
            case 13:
                zf8 zf8Var = (zf8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = bm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f4 = zf8Var.f;
                    float f5 = M;
                    float f6 = f4 - f5;
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f7 = zf8Var.h;
                        if (f7 - f5 < y3 && f7 + f5 > y3) {
                            zf8Var.n = (byte) 1;
                            zf8Var.requestDisallowInterceptTouchEvent(true);
                            zf8Var.r = x3;
                            zf8Var.s = y3;
                        }
                    }
                    float f8 = zf8Var.d;
                    float f9 = f6 + f8;
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f10 = zf8Var.h;
                        if (f10 - f5 < y3 && f10 + f5 > y3) {
                            zf8Var.n = (byte) 2;
                            zf8Var.requestDisallowInterceptTouchEvent(true);
                            zf8Var.r = x3;
                            zf8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f11 = zf8Var.h;
                        float f12 = zf8Var.e;
                        if ((f11 - f5) + f12 < y3 && f11 + f5 + f12 > y3) {
                            zf8Var.n = (byte) 3;
                            zf8Var.requestDisallowInterceptTouchEvent(true);
                            zf8Var.r = x3;
                            zf8Var.s = y3;
                        }
                    }
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f13 = zf8Var.h;
                        float f14 = zf8Var.e;
                        if ((f13 - f5) + f14 < y3 && f13 + f5 + f14 > y3) {
                            zf8Var.n = (byte) 4;
                            zf8Var.requestDisallowInterceptTouchEvent(true);
                            zf8Var.r = x3;
                            zf8Var.s = y3;
                        }
                    }
                    if (f4 < x3 && f4 + f8 > x3) {
                        float f15 = zf8Var.h;
                        if (f15 < y3 && f15 + zf8Var.e > y3) {
                            zf8Var.n = (byte) 5;
                            zf8Var.requestDisallowInterceptTouchEvent(true);
                            zf8Var.r = x3;
                            zf8Var.s = y3;
                        }
                    }
                    zf8Var.n = (byte) 0;
                    zf8Var.r = x3;
                    zf8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    zf8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = zf8Var.n) != 0) {
                    float f16 = x3 - zf8Var.r;
                    float f17 = y3 - zf8Var.s;
                    if (b == 5) {
                        float f18 = zf8Var.f + f16;
                        zf8Var.f = f18;
                        float f19 = zf8Var.h + f17;
                        zf8Var.h = f19;
                        int i6 = zf8Var.y;
                        float f20 = i6;
                        if (f18 < f20) {
                            zf8Var.f = f20;
                        } else {
                            float f21 = zf8Var.d;
                            float f22 = f18 + f21;
                            float f23 = i6 + zf8Var.w;
                            if (f22 > f23) {
                                zf8Var.f = f23 - f21;
                            }
                        }
                        int i7 = zf8Var.E;
                        float f24 = i7;
                        if (f19 < f24) {
                            zf8Var.h = f24;
                        } else {
                            float f25 = zf8Var.e;
                            float f26 = f19 + f25;
                            float f27 = i7 + zf8Var.x;
                            if (f26 > f27) {
                                zf8Var.h = f27 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f28 = zf8Var.d;
                        if (f28 - f16 < 160.0f) {
                            f16 = f28 - 160.0f;
                        }
                        float f29 = zf8Var.f;
                        float f30 = f29 + f16;
                        float f31 = zf8Var.y;
                        if (f30 < f31) {
                            f16 = f31 - f29;
                        }
                        if (zf8Var.H) {
                            float f32 = zf8Var.e;
                            if (f32 - f17 < 160.0f) {
                                f17 = f32 - 160.0f;
                            }
                            float f33 = zf8Var.h;
                            float f34 = f33 + f17;
                            float f35 = zf8Var.E;
                            if (f34 < f35) {
                                f17 = f35 - f33;
                            }
                            zf8Var.f = f29 + f16;
                            zf8Var.h = f33 + f17;
                            zf8Var.d = f28 - f16;
                            zf8Var.e = f32 - f17;
                        } else {
                            float f36 = zf8Var.h;
                            float f37 = f36 + f16;
                            float f38 = zf8Var.E;
                            if (f37 < f38) {
                                f16 = f38 - f36;
                            }
                            zf8Var.f = f29 + f16;
                            zf8Var.h = f36 + f16;
                            zf8Var.d = f28 - f16;
                            zf8Var.e -= f16;
                        }
                    } else if (b == 2) {
                        float f39 = zf8Var.d;
                        if (f39 + f16 < 160.0f) {
                            f16 = -(f39 - 160.0f);
                        }
                        float f40 = zf8Var.f;
                        float f41 = f40 + f39 + f16;
                        float f42 = zf8Var.y + zf8Var.w;
                        if (f41 > f42) {
                            f16 = (f42 - f40) - f39;
                        }
                        if (zf8Var.H) {
                            float f43 = zf8Var.e;
                            if (f43 - f17 < 160.0f) {
                                f17 = f43 - 160.0f;
                            }
                            float f44 = zf8Var.h;
                            float f45 = f44 + f17;
                            float f46 = zf8Var.E;
                            if (f45 < f46) {
                                f17 = f46 - f44;
                            }
                            zf8Var.h = f44 + f17;
                            zf8Var.d = f39 + f16;
                            zf8Var.e = f43 - f17;
                        } else {
                            float f47 = zf8Var.h;
                            float f48 = f47 - f16;
                            float f49 = zf8Var.E;
                            if (f48 < f49) {
                                f16 = f47 - f49;
                            }
                            zf8Var.h = f47 - f16;
                            zf8Var.d = f39 + f16;
                            zf8Var.e += f16;
                        }
                    } else if (b == 3) {
                        float f50 = zf8Var.d;
                        if (f50 - f16 < 160.0f) {
                            f16 = f50 - 160.0f;
                        }
                        float f51 = zf8Var.f;
                        float f52 = f51 + f16;
                        float f53 = zf8Var.y;
                        if (f52 < f53) {
                            f16 = f53 - f51;
                        }
                        boolean z2 = zf8Var.H;
                        float f54 = zf8Var.h;
                        if (z2) {
                            float f55 = zf8Var.e;
                            float f56 = f54 + f55 + f17;
                            float f57 = zf8Var.E + zf8Var.x;
                            if (f56 > f57) {
                                f17 = (f57 - f54) - f55;
                            }
                            zf8Var.f = f51 + f16;
                            zf8Var.d = f50 - f16;
                            float f58 = f55 + f17;
                            zf8Var.e = f58;
                            if (f58 < 160.0f) {
                                zf8Var.e = 160.0f;
                            }
                        } else {
                            float f59 = f54 + f50;
                            float f60 = f59 - f16;
                            int i8 = zf8Var.E;
                            int i9 = zf8Var.x;
                            if (f60 > i8 + i9) {
                                f16 = (f59 - i8) - i9;
                            }
                            zf8Var.f = f51 + f16;
                            zf8Var.d = f50 - f16;
                            zf8Var.e -= f16;
                        }
                    } else if (b == 4) {
                        float f61 = zf8Var.f;
                        float f62 = zf8Var.d;
                        float f63 = f61 + f62 + f16;
                        float f64 = zf8Var.y + zf8Var.w;
                        if (f63 > f64) {
                            f16 = (f64 - f61) - f62;
                        }
                        boolean z3 = zf8Var.H;
                        float f65 = zf8Var.h;
                        if (z3) {
                            float f66 = zf8Var.e;
                            float f67 = f65 + f66 + f17;
                            float f68 = zf8Var.E + zf8Var.x;
                            if (f67 > f68) {
                                f17 = (f68 - f65) - f66;
                            }
                            f = f62 + f16;
                            zf8Var.d = f;
                            f2 = f66 + f17;
                            zf8Var.e = f2;
                        } else {
                            float f69 = f65 + f62 + f16;
                            float f70 = zf8Var.E + zf8Var.x;
                            if (f69 > f70) {
                                f16 = (f70 - f65) - f62;
                            }
                            f = f62 + f16;
                            zf8Var.d = f;
                            f2 = zf8Var.e + f16;
                            zf8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            zf8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            zf8Var.e = 160.0f;
                        }
                    }
                    zf8Var.r = x3;
                    zf8Var.s = y3;
                    zf8Var.invalidate();
                }
                return true;
            case 14:
                kq8 kq8Var = (kq8) obj;
                if (kq8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) kq8Var.U).getBackgroundDrawable();
                RectF rectF = bm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(kq8Var.U.getX(), kq8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                kq8Var.b(true);
                return true;
            case 15:
                m9a m9aVar = (m9a) obj;
                if (motionEvent.getAction() != 0 || (b9aVar = m9aVar.V1) == null) {
                    return false;
                }
                b9aVar.run();
                return true;
            case 16:
                fdb fdbVar = (fdb) obj;
                if (fdbVar.H1) {
                    return false;
                }
                return yy2.e().i(motionEvent, fdbVar.i1, fdbVar.x1, fdbVar.c2, fdbVar.H0);
            default:
                z1c z1cVar = (z1c) obj;
                if (z1cVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) z1cVar.T).getBackgroundDrawable();
                RectF rectF2 = bm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(z1cVar.T.getX(), z1cVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                z1cVar.b(true);
                return true;
        }
    }
}
