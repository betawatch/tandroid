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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        p66 p66Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f;
        float f2;
        fia fiaVar;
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
                l72 l72Var = (l72) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    l72Var.r0();
                }
                return false;
            case 3:
                g13 g13Var = (g13) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (g13Var.n) {
                        g13Var.c();
                    } else {
                        g13Var.b();
                    }
                }
                return true;
            case 4:
                o8 o8Var5 = (o8) ((i9) obj).b;
                if (motionEvent.getActionMasked() == 1 && o8Var5 != null && o8Var5.isShowing()) {
                    Rect rect = an.Q;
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
                w66 w66Var = (w66) ((WeakReference) obj).get();
                if (w66Var == null || (p66Var = w66Var.m) == null || !p66Var.isShowing()) {
                    view.setOnTouchListener(null);
                    return false;
                }
                if (view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    w66Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked == 1) {
                    w66Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = w66Var.L0;
                    if (view2 != null) {
                        w66Var.L0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    w66Var.K0 = null;
                } else if (actionMasked == 3) {
                    View view3 = w66Var.L0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        w66Var.L0 = null;
                    }
                    view.setOnTouchListener(null);
                    w66Var.K0 = null;
                }
                return true;
            case 7:
                pb6 pb6Var = (pb6) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = pb6Var.w1) != null && o8Var3.isShowing()) {
                    view.getHitRect(pb6Var.y1);
                    if (!pb6Var.y1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        pb6Var.w1.d(true);
                    }
                }
                return false;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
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
                pe7 pe7Var = (pe7) obj;
                pe7Var.getClass();
                return g13.e().i(motionEvent, pe7Var.getListView(), pe7Var.x, null, pe7Var.a);
            case 10:
                di7 di7Var = (di7) obj;
                if (motionEvent.getAction() == 1) {
                    di7Var.g0.a(true);
                }
                return true;
            case 11:
                sc8 sc8Var = (sc8) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = sc8Var.n1) != null && o8Var4.isShowing()) {
                    view.getHitRect(sc8Var.p1);
                    if (!sc8Var.p1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        sc8Var.n1.d(true);
                    }
                }
                return false;
            case 12:
                wn8 wn8Var = (wn8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = an.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f3 = wn8Var.f;
                    float f4 = M;
                    float f5 = f3 - f4;
                    if (f5 < x3 && f3 + f4 > x3) {
                        float f6 = wn8Var.h;
                        if (f6 - f4 < y3 && f6 + f4 > y3) {
                            wn8Var.n = (byte) 1;
                            wn8Var.requestDisallowInterceptTouchEvent(true);
                            wn8Var.r = x3;
                            wn8Var.s = y3;
                        }
                    }
                    float f7 = wn8Var.d;
                    float f8 = f5 + f7;
                    if (f8 < x3 && f3 + f4 + f7 > x3) {
                        float f9 = wn8Var.h;
                        if (f9 - f4 < y3 && f9 + f4 > y3) {
                            wn8Var.n = (byte) 2;
                            wn8Var.requestDisallowInterceptTouchEvent(true);
                            wn8Var.r = x3;
                            wn8Var.s = y3;
                        }
                    }
                    if (f5 < x3 && f3 + f4 > x3) {
                        float f10 = wn8Var.h;
                        float f11 = wn8Var.e;
                        if ((f10 - f4) + f11 < y3 && f10 + f4 + f11 > y3) {
                            wn8Var.n = (byte) 3;
                            wn8Var.requestDisallowInterceptTouchEvent(true);
                            wn8Var.r = x3;
                            wn8Var.s = y3;
                        }
                    }
                    if (f8 < x3 && f3 + f4 + f7 > x3) {
                        float f12 = wn8Var.h;
                        float f13 = wn8Var.e;
                        if ((f12 - f4) + f13 < y3 && f12 + f4 + f13 > y3) {
                            wn8Var.n = (byte) 4;
                            wn8Var.requestDisallowInterceptTouchEvent(true);
                            wn8Var.r = x3;
                            wn8Var.s = y3;
                        }
                    }
                    if (f3 < x3 && f3 + f7 > x3) {
                        float f14 = wn8Var.h;
                        if (f14 < y3 && f14 + wn8Var.e > y3) {
                            wn8Var.n = (byte) 5;
                            wn8Var.requestDisallowInterceptTouchEvent(true);
                            wn8Var.r = x3;
                            wn8Var.s = y3;
                        }
                    }
                    wn8Var.n = (byte) 0;
                    wn8Var.r = x3;
                    wn8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    wn8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = wn8Var.n) != 0) {
                    float f15 = x3 - wn8Var.r;
                    float f16 = y3 - wn8Var.s;
                    if (b == 5) {
                        float f17 = wn8Var.f + f15;
                        wn8Var.f = f17;
                        float f18 = wn8Var.h + f16;
                        wn8Var.h = f18;
                        int i5 = wn8Var.y;
                        float f19 = i5;
                        if (f17 < f19) {
                            wn8Var.f = f19;
                        } else {
                            float f20 = wn8Var.d;
                            float f21 = f17 + f20;
                            float f22 = i5 + wn8Var.w;
                            if (f21 > f22) {
                                wn8Var.f = f22 - f20;
                            }
                        }
                        int i6 = wn8Var.H;
                        float f23 = i6;
                        if (f18 < f23) {
                            wn8Var.h = f23;
                        } else {
                            float f24 = wn8Var.e;
                            float f25 = f18 + f24;
                            float f26 = i6 + wn8Var.x;
                            if (f25 > f26) {
                                wn8Var.h = f26 - f24;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = wn8Var.d;
                        if (f27 - f15 < 160.0f) {
                            f15 = f27 - 160.0f;
                        }
                        float f28 = wn8Var.f;
                        float f29 = f28 + f15;
                        float f30 = wn8Var.y;
                        if (f29 < f30) {
                            f15 = f30 - f28;
                        }
                        if (wn8Var.K) {
                            float f31 = wn8Var.e;
                            if (f31 - f16 < 160.0f) {
                                f16 = f31 - 160.0f;
                            }
                            float f32 = wn8Var.h;
                            float f33 = f32 + f16;
                            float f34 = wn8Var.H;
                            if (f33 < f34) {
                                f16 = f34 - f32;
                            }
                            wn8Var.f = f28 + f15;
                            wn8Var.h = f32 + f16;
                            wn8Var.d = f27 - f15;
                            wn8Var.e = f31 - f16;
                        } else {
                            float f35 = wn8Var.h;
                            float f36 = f35 + f15;
                            float f37 = wn8Var.H;
                            if (f36 < f37) {
                                f15 = f37 - f35;
                            }
                            wn8Var.f = f28 + f15;
                            wn8Var.h = f35 + f15;
                            wn8Var.d = f27 - f15;
                            wn8Var.e -= f15;
                        }
                    } else if (b == 2) {
                        float f38 = wn8Var.d;
                        if (f38 + f15 < 160.0f) {
                            f15 = -(f38 - 160.0f);
                        }
                        float f39 = wn8Var.f;
                        float f40 = f39 + f38 + f15;
                        float f41 = wn8Var.y + wn8Var.w;
                        if (f40 > f41) {
                            f15 = (f41 - f39) - f38;
                        }
                        if (wn8Var.K) {
                            float f42 = wn8Var.e;
                            if (f42 - f16 < 160.0f) {
                                f16 = f42 - 160.0f;
                            }
                            float f43 = wn8Var.h;
                            float f44 = f43 + f16;
                            float f45 = wn8Var.H;
                            if (f44 < f45) {
                                f16 = f45 - f43;
                            }
                            wn8Var.h = f43 + f16;
                            wn8Var.d = f38 + f15;
                            wn8Var.e = f42 - f16;
                        } else {
                            float f46 = wn8Var.h;
                            float f47 = f46 - f15;
                            float f48 = wn8Var.H;
                            if (f47 < f48) {
                                f15 = f46 - f48;
                            }
                            wn8Var.h = f46 - f15;
                            wn8Var.d = f38 + f15;
                            wn8Var.e += f15;
                        }
                    } else if (b == 3) {
                        float f49 = wn8Var.d;
                        if (f49 - f15 < 160.0f) {
                            f15 = f49 - 160.0f;
                        }
                        float f50 = wn8Var.f;
                        float f51 = f50 + f15;
                        float f52 = wn8Var.y;
                        if (f51 < f52) {
                            f15 = f52 - f50;
                        }
                        boolean z = wn8Var.K;
                        float f53 = wn8Var.h;
                        if (z) {
                            float f54 = wn8Var.e;
                            float f55 = f53 + f54 + f16;
                            float f56 = wn8Var.H + wn8Var.x;
                            if (f55 > f56) {
                                f16 = (f56 - f53) - f54;
                            }
                            wn8Var.f = f50 + f15;
                            wn8Var.d = f49 - f15;
                            float f57 = f54 + f16;
                            wn8Var.e = f57;
                            if (f57 < 160.0f) {
                                wn8Var.e = 160.0f;
                            }
                        } else {
                            float f58 = f53 + f49;
                            float f59 = f58 - f15;
                            int i7 = wn8Var.H;
                            int i8 = wn8Var.x;
                            if (f59 > i7 + i8) {
                                f15 = (f58 - i7) - i8;
                            }
                            wn8Var.f = f50 + f15;
                            wn8Var.d = f49 - f15;
                            wn8Var.e -= f15;
                        }
                    } else if (b == 4) {
                        float f60 = wn8Var.f;
                        float f61 = wn8Var.d;
                        float f62 = f60 + f61 + f15;
                        float f63 = wn8Var.y + wn8Var.w;
                        if (f62 > f63) {
                            f15 = (f63 - f60) - f61;
                        }
                        boolean z2 = wn8Var.K;
                        float f64 = wn8Var.h;
                        if (z2) {
                            float f65 = wn8Var.e;
                            float f66 = f64 + f65 + f16;
                            float f67 = wn8Var.H + wn8Var.x;
                            if (f66 > f67) {
                                f16 = (f67 - f64) - f65;
                            }
                            f = f61 + f15;
                            wn8Var.d = f;
                            f2 = f65 + f16;
                            wn8Var.e = f2;
                        } else {
                            float f68 = f64 + f61 + f15;
                            float f69 = wn8Var.H + wn8Var.x;
                            if (f68 > f69) {
                                f15 = (f69 - f64) - f61;
                            }
                            f = f61 + f15;
                            wn8Var.d = f;
                            f2 = wn8Var.e + f15;
                            wn8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            wn8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            wn8Var.e = 160.0f;
                        }
                    }
                    wn8Var.r = x3;
                    wn8Var.s = y3;
                    wn8Var.invalidate();
                }
                return true;
            case 13:
                fy8 fy8Var = (fy8) obj;
                if (fy8Var.X == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) fy8Var.X).getBackgroundDrawable();
                RectF rectF = an.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(fy8Var.X.getX(), fy8Var.X.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                fy8Var.b(true);
                return true;
            case 14:
                pia piaVar = (pia) obj;
                if (motionEvent.getAction() != 0 || (fiaVar = piaVar.Y1) == null) {
                    return false;
                }
                fiaVar.run();
                return true;
            case 15:
                cnb cnbVar = (cnb) obj;
                if (cnbVar.K1) {
                    return false;
                }
                return g13.e().i(motionEvent, cnbVar.l1, cnbVar.A1, cnbVar.f2, cnbVar.K0);
            default:
                bwd bwdVar = (bwd) obj;
                if (bwdVar.W == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) bwdVar.W).getBackgroundDrawable();
                RectF rectF2 = an.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(bwdVar.W.getX(), bwdVar.W.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                bwdVar.b(true);
                return true;
        }
    }
}
