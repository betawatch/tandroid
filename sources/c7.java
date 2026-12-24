// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        z66 z66Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f;
        float f2;
        nja njaVar;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                t7 t7Var = (t7) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
                    view.getHitRect(t7Var.M);
                    if (!t7Var.M.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        t7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                o oVar = (o) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = oVar.L) != null && o8Var2.isShowing()) {
                    view.getHitRect(oVar.H0);
                    if (!oVar.H0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        oVar.L.d(true);
                    }
                }
                return false;
            case 2:
                t72 t72Var = (t72) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    t72Var.q0();
                }
                return false;
            case 3:
                p13 p13Var = (p13) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (p13Var.n) {
                        p13Var.c();
                    } else {
                        p13Var.b();
                    }
                }
                return true;
            case 4:
                o8 o8Var5 = (o8) ((i9) obj).b;
                if (motionEvent.getActionMasked() == 1 && o8Var5 != null && o8Var5.isShowing()) {
                    Rect rect = cn.Q;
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
                if (externalActionActivity.d.i()) {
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
                            actionBarLayout.k(true, false);
                        }
                    }
                }
                return true;
            case 6:
                g76 g76Var = (g76) ((WeakReference) obj).get();
                if (g76Var == null || (z66Var = g76Var.m) == null || !z66Var.isShowing()) {
                    view.setOnTouchListener(null);
                    return false;
                }
                if (view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    g76Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked == 1) {
                    g76Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = g76Var.I0;
                    if (view2 != null) {
                        g76Var.I0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    g76Var.H0 = null;
                } else if (actionMasked == 3) {
                    View view3 = g76Var.I0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        g76Var.I0 = null;
                    }
                    view.setOnTouchListener(null);
                    g76Var.H0 = null;
                }
                return true;
            case 7:
                zb6 zb6Var = (zb6) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = zb6Var.w1) != null && o8Var3.isShowing()) {
                    view.getHitRect(zb6Var.y1);
                    if (!zb6Var.y1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        zb6Var.w1.d(true);
                    }
                }
                return false;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.J1;
                if (launchActivity.s0.getFragmentStack().isEmpty() || motionEvent.getAction() != 1) {
                    return false;
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                int[] iArr2 = new int[2];
                launchActivity.t0.getView().getLocationOnScreen(iArr2);
                int i3 = iArr2[0];
                int i4 = iArr2[1];
                if (launchActivity.t0.i()) {
                    return false;
                }
                if (x2 > i3 && x2 < launchActivity.t0.getView().getWidth() + i3 && y2 > i4 && y2 < launchActivity.t0.getView().getHeight() + i4) {
                    return false;
                }
                if (!launchActivity.t0.getFragmentStack().isEmpty()) {
                    while (true) {
                        int size2 = launchActivity.t0.getFragmentStack().size() - 1;
                        ActionBarLayout actionBarLayout2 = launchActivity.t0;
                        if (size2 > 0) {
                            actionBarLayout2.c0(actionBarLayout2.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout2.k(true, false);
                        }
                    }
                }
                return true;
            case 9:
                mf7 mf7Var = (mf7) obj;
                mf7Var.getClass();
                return p13.e().i(motionEvent, mf7Var.getListView(), mf7Var.x, null, mf7Var.a);
            case 10:
                aj7 aj7Var = (aj7) obj;
                if (motionEvent.getAction() == 1) {
                    aj7Var.g0.a(true);
                }
                return true;
            case 11:
                xd8 xd8Var = (xd8) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = xd8Var.n1) != null && o8Var4.isShowing()) {
                    view.getHitRect(xd8Var.p1);
                    if (!xd8Var.p1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        xd8Var.n1.d(true);
                    }
                }
                return false;
            case 12:
                ap8 ap8Var = (ap8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = cn.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f3 = ap8Var.f;
                    float f4 = M;
                    float f5 = f3 - f4;
                    if (f5 < x3 && f3 + f4 > x3) {
                        float f6 = ap8Var.h;
                        if (f6 - f4 < y3 && f6 + f4 > y3) {
                            ap8Var.n = (byte) 1;
                            ap8Var.requestDisallowInterceptTouchEvent(true);
                            ap8Var.r = x3;
                            ap8Var.s = y3;
                        }
                    }
                    float f7 = ap8Var.d;
                    float f8 = f5 + f7;
                    if (f8 < x3 && f3 + f4 + f7 > x3) {
                        float f9 = ap8Var.h;
                        if (f9 - f4 < y3 && f9 + f4 > y3) {
                            ap8Var.n = (byte) 2;
                            ap8Var.requestDisallowInterceptTouchEvent(true);
                            ap8Var.r = x3;
                            ap8Var.s = y3;
                        }
                    }
                    if (f5 < x3 && f3 + f4 > x3) {
                        float f10 = ap8Var.h;
                        float f11 = ap8Var.e;
                        if ((f10 - f4) + f11 < y3 && f10 + f4 + f11 > y3) {
                            ap8Var.n = (byte) 3;
                            ap8Var.requestDisallowInterceptTouchEvent(true);
                            ap8Var.r = x3;
                            ap8Var.s = y3;
                        }
                    }
                    if (f8 < x3 && f3 + f4 + f7 > x3) {
                        float f12 = ap8Var.h;
                        float f13 = ap8Var.e;
                        if ((f12 - f4) + f13 < y3 && f12 + f4 + f13 > y3) {
                            ap8Var.n = (byte) 4;
                            ap8Var.requestDisallowInterceptTouchEvent(true);
                            ap8Var.r = x3;
                            ap8Var.s = y3;
                        }
                    }
                    if (f3 < x3 && f3 + f7 > x3) {
                        float f14 = ap8Var.h;
                        if (f14 < y3 && f14 + ap8Var.e > y3) {
                            ap8Var.n = (byte) 5;
                            ap8Var.requestDisallowInterceptTouchEvent(true);
                            ap8Var.r = x3;
                            ap8Var.s = y3;
                        }
                    }
                    ap8Var.n = (byte) 0;
                    ap8Var.r = x3;
                    ap8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    ap8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = ap8Var.n) != 0) {
                    float f15 = x3 - ap8Var.r;
                    float f16 = y3 - ap8Var.s;
                    if (b == 5) {
                        float f17 = ap8Var.f + f15;
                        ap8Var.f = f17;
                        float f18 = ap8Var.h + f16;
                        ap8Var.h = f18;
                        int i5 = ap8Var.y;
                        float f19 = i5;
                        if (f17 < f19) {
                            ap8Var.f = f19;
                        } else {
                            float f20 = ap8Var.d;
                            float f21 = f17 + f20;
                            float f22 = i5 + ap8Var.w;
                            if (f21 > f22) {
                                ap8Var.f = f22 - f20;
                            }
                        }
                        int i6 = ap8Var.H;
                        float f23 = i6;
                        if (f18 < f23) {
                            ap8Var.h = f23;
                        } else {
                            float f24 = ap8Var.e;
                            float f25 = f18 + f24;
                            float f26 = i6 + ap8Var.x;
                            if (f25 > f26) {
                                ap8Var.h = f26 - f24;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = ap8Var.d;
                        if (f27 - f15 < 160.0f) {
                            f15 = f27 - 160.0f;
                        }
                        float f28 = ap8Var.f;
                        float f29 = f28 + f15;
                        float f30 = ap8Var.y;
                        if (f29 < f30) {
                            f15 = f30 - f28;
                        }
                        if (ap8Var.K) {
                            float f31 = ap8Var.e;
                            if (f31 - f16 < 160.0f) {
                                f16 = f31 - 160.0f;
                            }
                            float f32 = ap8Var.h;
                            float f33 = f32 + f16;
                            float f34 = ap8Var.H;
                            if (f33 < f34) {
                                f16 = f34 - f32;
                            }
                            ap8Var.f = f28 + f15;
                            ap8Var.h = f32 + f16;
                            ap8Var.d = f27 - f15;
                            ap8Var.e = f31 - f16;
                        } else {
                            float f35 = ap8Var.h;
                            float f36 = f35 + f15;
                            float f37 = ap8Var.H;
                            if (f36 < f37) {
                                f15 = f37 - f35;
                            }
                            ap8Var.f = f28 + f15;
                            ap8Var.h = f35 + f15;
                            ap8Var.d = f27 - f15;
                            ap8Var.e -= f15;
                        }
                    } else if (b == 2) {
                        float f38 = ap8Var.d;
                        if (f38 + f15 < 160.0f) {
                            f15 = -(f38 - 160.0f);
                        }
                        float f39 = ap8Var.f;
                        float f40 = f39 + f38 + f15;
                        float f41 = ap8Var.y + ap8Var.w;
                        if (f40 > f41) {
                            f15 = (f41 - f39) - f38;
                        }
                        if (ap8Var.K) {
                            float f42 = ap8Var.e;
                            if (f42 - f16 < 160.0f) {
                                f16 = f42 - 160.0f;
                            }
                            float f43 = ap8Var.h;
                            float f44 = f43 + f16;
                            float f45 = ap8Var.H;
                            if (f44 < f45) {
                                f16 = f45 - f43;
                            }
                            ap8Var.h = f43 + f16;
                            ap8Var.d = f38 + f15;
                            ap8Var.e = f42 - f16;
                        } else {
                            float f46 = ap8Var.h;
                            float f47 = f46 - f15;
                            float f48 = ap8Var.H;
                            if (f47 < f48) {
                                f15 = f46 - f48;
                            }
                            ap8Var.h = f46 - f15;
                            ap8Var.d = f38 + f15;
                            ap8Var.e += f15;
                        }
                    } else if (b == 3) {
                        float f49 = ap8Var.d;
                        if (f49 - f15 < 160.0f) {
                            f15 = f49 - 160.0f;
                        }
                        float f50 = ap8Var.f;
                        float f51 = f50 + f15;
                        float f52 = ap8Var.y;
                        if (f51 < f52) {
                            f15 = f52 - f50;
                        }
                        boolean z = ap8Var.K;
                        float f53 = ap8Var.h;
                        if (z) {
                            float f54 = ap8Var.e;
                            float f55 = f53 + f54 + f16;
                            float f56 = ap8Var.H + ap8Var.x;
                            if (f55 > f56) {
                                f16 = (f56 - f53) - f54;
                            }
                            ap8Var.f = f50 + f15;
                            ap8Var.d = f49 - f15;
                            float f57 = f54 + f16;
                            ap8Var.e = f57;
                            if (f57 < 160.0f) {
                                ap8Var.e = 160.0f;
                            }
                        } else {
                            float f58 = f53 + f49;
                            float f59 = f58 - f15;
                            int i7 = ap8Var.H;
                            int i8 = ap8Var.x;
                            if (f59 > i7 + i8) {
                                f15 = (f58 - i7) - i8;
                            }
                            ap8Var.f = f50 + f15;
                            ap8Var.d = f49 - f15;
                            ap8Var.e -= f15;
                        }
                    } else if (b == 4) {
                        float f60 = ap8Var.f;
                        float f61 = ap8Var.d;
                        float f62 = f60 + f61 + f15;
                        float f63 = ap8Var.y + ap8Var.w;
                        if (f62 > f63) {
                            f15 = (f63 - f60) - f61;
                        }
                        boolean z2 = ap8Var.K;
                        float f64 = ap8Var.h;
                        if (z2) {
                            float f65 = ap8Var.e;
                            float f66 = f64 + f65 + f16;
                            float f67 = ap8Var.H + ap8Var.x;
                            if (f66 > f67) {
                                f16 = (f67 - f64) - f65;
                            }
                            f = f61 + f15;
                            ap8Var.d = f;
                            f2 = f65 + f16;
                            ap8Var.e = f2;
                        } else {
                            float f68 = f64 + f61 + f15;
                            float f69 = ap8Var.H + ap8Var.x;
                            if (f68 > f69) {
                                f15 = (f69 - f64) - f61;
                            }
                            f = f61 + f15;
                            ap8Var.d = f;
                            f2 = ap8Var.e + f15;
                            ap8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            ap8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            ap8Var.e = 160.0f;
                        }
                    }
                    ap8Var.r = x3;
                    ap8Var.s = y3;
                    ap8Var.invalidate();
                }
                return true;
            case 13:
                kz8 kz8Var = (kz8) obj;
                if (kz8Var.X == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) kz8Var.X).getBackgroundDrawable();
                RectF rectF = cn.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(kz8Var.X.getX(), kz8Var.X.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                kz8Var.b(true);
                return true;
            case 14:
                xja xjaVar = (xja) obj;
                if (motionEvent.getAction() != 0 || (njaVar = xjaVar.Y1) == null) {
                    return false;
                }
                njaVar.run();
                return true;
            case 15:
                iob iobVar = (iob) obj;
                if (iobVar.K1) {
                    return false;
                }
                return p13.e().i(motionEvent, iobVar.l1, iobVar.A1, iobVar.f2, iobVar.K0);
            default:
                kec kecVar = (kec) obj;
                if (kecVar.W == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) kecVar.W).getBackgroundDrawable();
                RectF rectF2 = cn.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(kecVar.W.getX(), kecVar.W.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                kecVar.b(true);
                return true;
        }
    }
}
