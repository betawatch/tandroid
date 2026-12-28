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
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        m8 m8Var;
        m8 m8Var2;
        z06 z06Var;
        m8 m8Var3;
        m8 m8Var4;
        byte b;
        float f;
        float f2;
        l9a l9aVar;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                r7 r7Var = (r7) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
                    view.getHitRect(r7Var.M);
                    if (!r7Var.M.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        r7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                l lVar = (l) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = lVar.L) != null && m8Var2.isShowing()) {
                    view.getHitRect(lVar.H0);
                    if (!lVar.H0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        lVar.L.d(true);
                    }
                }
                return false;
            case 2:
                m52 m52Var = (m52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    m52Var.r0();
                }
                return false;
            case 3:
                my2 my2Var = (my2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (my2Var.n) {
                        my2Var.c();
                    } else {
                        my2Var.b();
                    }
                }
                return true;
            case 4:
                m8 m8Var5 = (m8) ((g9) obj).b;
                if (motionEvent.getActionMasked() == 1 && m8Var5 != null && m8Var5.isShowing()) {
                    Rect rect = nm.Q;
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        m8Var5.d(true);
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
                g16 g16Var = (g16) ((WeakReference) obj).get();
                if (g16Var == null || (z06Var = g16Var.m) == null || !z06Var.isShowing()) {
                    view.setOnTouchListener(null);
                    return false;
                }
                if (view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    g16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked == 1) {
                    g16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = g16Var.L0;
                    if (view2 != null) {
                        g16Var.L0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    g16Var.K0 = null;
                } else if (actionMasked == 3) {
                    View view3 = g16Var.L0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        g16Var.L0 = null;
                    }
                    view.setOnTouchListener(null);
                    g16Var.K0 = null;
                }
                return true;
            case 7:
                t56 t56Var = (t56) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var3 = t56Var.w1) != null && m8Var3.isShowing()) {
                    view.getHitRect(t56Var.y1);
                    if (!t56Var.y1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        t56Var.w1.d(true);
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
                f87 f87Var = (f87) obj;
                f87Var.getClass();
                return my2.e().i(motionEvent, f87Var.getListView(), f87Var.x, null, f87Var.a);
            case 10:
                qb7 qb7Var = (qb7) obj;
                if (motionEvent.getAction() == 1) {
                    qb7Var.g0.a(true);
                }
                return true;
            case 11:
                y58 y58Var = (y58) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var4 = y58Var.n1) != null && m8Var4.isShowing()) {
                    view.getHitRect(y58Var.p1);
                    if (!y58Var.p1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        y58Var.n1.d(true);
                    }
                }
                return false;
            case 12:
                ng8 ng8Var = (ng8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = nm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f3 = ng8Var.f;
                    float f4 = M;
                    float f5 = f3 - f4;
                    if (f5 < x3 && f3 + f4 > x3) {
                        float f6 = ng8Var.h;
                        if (f6 - f4 < y3 && f6 + f4 > y3) {
                            ng8Var.n = (byte) 1;
                            ng8Var.requestDisallowInterceptTouchEvent(true);
                            ng8Var.r = x3;
                            ng8Var.s = y3;
                        }
                    }
                    float f7 = ng8Var.d;
                    float f8 = f5 + f7;
                    if (f8 < x3 && f3 + f4 + f7 > x3) {
                        float f9 = ng8Var.h;
                        if (f9 - f4 < y3 && f9 + f4 > y3) {
                            ng8Var.n = (byte) 2;
                            ng8Var.requestDisallowInterceptTouchEvent(true);
                            ng8Var.r = x3;
                            ng8Var.s = y3;
                        }
                    }
                    if (f5 < x3 && f3 + f4 > x3) {
                        float f10 = ng8Var.h;
                        float f11 = ng8Var.e;
                        if ((f10 - f4) + f11 < y3 && f10 + f4 + f11 > y3) {
                            ng8Var.n = (byte) 3;
                            ng8Var.requestDisallowInterceptTouchEvent(true);
                            ng8Var.r = x3;
                            ng8Var.s = y3;
                        }
                    }
                    if (f8 < x3 && f3 + f4 + f7 > x3) {
                        float f12 = ng8Var.h;
                        float f13 = ng8Var.e;
                        if ((f12 - f4) + f13 < y3 && f12 + f4 + f13 > y3) {
                            ng8Var.n = (byte) 4;
                            ng8Var.requestDisallowInterceptTouchEvent(true);
                            ng8Var.r = x3;
                            ng8Var.s = y3;
                        }
                    }
                    if (f3 < x3 && f3 + f7 > x3) {
                        float f14 = ng8Var.h;
                        if (f14 < y3 && f14 + ng8Var.e > y3) {
                            ng8Var.n = (byte) 5;
                            ng8Var.requestDisallowInterceptTouchEvent(true);
                            ng8Var.r = x3;
                            ng8Var.s = y3;
                        }
                    }
                    ng8Var.n = (byte) 0;
                    ng8Var.r = x3;
                    ng8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    ng8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = ng8Var.n) != 0) {
                    float f15 = x3 - ng8Var.r;
                    float f16 = y3 - ng8Var.s;
                    if (b == 5) {
                        float f17 = ng8Var.f + f15;
                        ng8Var.f = f17;
                        float f18 = ng8Var.h + f16;
                        ng8Var.h = f18;
                        int i5 = ng8Var.y;
                        float f19 = i5;
                        if (f17 < f19) {
                            ng8Var.f = f19;
                        } else {
                            float f20 = ng8Var.d;
                            float f21 = f17 + f20;
                            float f22 = i5 + ng8Var.w;
                            if (f21 > f22) {
                                ng8Var.f = f22 - f20;
                            }
                        }
                        int i6 = ng8Var.H;
                        float f23 = i6;
                        if (f18 < f23) {
                            ng8Var.h = f23;
                        } else {
                            float f24 = ng8Var.e;
                            float f25 = f18 + f24;
                            float f26 = i6 + ng8Var.x;
                            if (f25 > f26) {
                                ng8Var.h = f26 - f24;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = ng8Var.d;
                        if (f27 - f15 < 160.0f) {
                            f15 = f27 - 160.0f;
                        }
                        float f28 = ng8Var.f;
                        float f29 = f28 + f15;
                        float f30 = ng8Var.y;
                        if (f29 < f30) {
                            f15 = f30 - f28;
                        }
                        if (ng8Var.K) {
                            float f31 = ng8Var.e;
                            if (f31 - f16 < 160.0f) {
                                f16 = f31 - 160.0f;
                            }
                            float f32 = ng8Var.h;
                            float f33 = f32 + f16;
                            float f34 = ng8Var.H;
                            if (f33 < f34) {
                                f16 = f34 - f32;
                            }
                            ng8Var.f = f28 + f15;
                            ng8Var.h = f32 + f16;
                            ng8Var.d = f27 - f15;
                            ng8Var.e = f31 - f16;
                        } else {
                            float f35 = ng8Var.h;
                            float f36 = f35 + f15;
                            float f37 = ng8Var.H;
                            if (f36 < f37) {
                                f15 = f37 - f35;
                            }
                            ng8Var.f = f28 + f15;
                            ng8Var.h = f35 + f15;
                            ng8Var.d = f27 - f15;
                            ng8Var.e -= f15;
                        }
                    } else if (b == 2) {
                        float f38 = ng8Var.d;
                        if (f38 + f15 < 160.0f) {
                            f15 = -(f38 - 160.0f);
                        }
                        float f39 = ng8Var.f;
                        float f40 = f39 + f38 + f15;
                        float f41 = ng8Var.y + ng8Var.w;
                        if (f40 > f41) {
                            f15 = (f41 - f39) - f38;
                        }
                        if (ng8Var.K) {
                            float f42 = ng8Var.e;
                            if (f42 - f16 < 160.0f) {
                                f16 = f42 - 160.0f;
                            }
                            float f43 = ng8Var.h;
                            float f44 = f43 + f16;
                            float f45 = ng8Var.H;
                            if (f44 < f45) {
                                f16 = f45 - f43;
                            }
                            ng8Var.h = f43 + f16;
                            ng8Var.d = f38 + f15;
                            ng8Var.e = f42 - f16;
                        } else {
                            float f46 = ng8Var.h;
                            float f47 = f46 - f15;
                            float f48 = ng8Var.H;
                            if (f47 < f48) {
                                f15 = f46 - f48;
                            }
                            ng8Var.h = f46 - f15;
                            ng8Var.d = f38 + f15;
                            ng8Var.e += f15;
                        }
                    } else if (b == 3) {
                        float f49 = ng8Var.d;
                        if (f49 - f15 < 160.0f) {
                            f15 = f49 - 160.0f;
                        }
                        float f50 = ng8Var.f;
                        float f51 = f50 + f15;
                        float f52 = ng8Var.y;
                        if (f51 < f52) {
                            f15 = f52 - f50;
                        }
                        boolean z = ng8Var.K;
                        float f53 = ng8Var.h;
                        if (z) {
                            float f54 = ng8Var.e;
                            float f55 = f53 + f54 + f16;
                            float f56 = ng8Var.H + ng8Var.x;
                            if (f55 > f56) {
                                f16 = (f56 - f53) - f54;
                            }
                            ng8Var.f = f50 + f15;
                            ng8Var.d = f49 - f15;
                            float f57 = f54 + f16;
                            ng8Var.e = f57;
                            if (f57 < 160.0f) {
                                ng8Var.e = 160.0f;
                            }
                        } else {
                            float f58 = f53 + f49;
                            float f59 = f58 - f15;
                            int i7 = ng8Var.H;
                            int i8 = ng8Var.x;
                            if (f59 > i7 + i8) {
                                f15 = (f58 - i7) - i8;
                            }
                            ng8Var.f = f50 + f15;
                            ng8Var.d = f49 - f15;
                            ng8Var.e -= f15;
                        }
                    } else if (b == 4) {
                        float f60 = ng8Var.f;
                        float f61 = ng8Var.d;
                        float f62 = f60 + f61 + f15;
                        float f63 = ng8Var.y + ng8Var.w;
                        if (f62 > f63) {
                            f15 = (f63 - f60) - f61;
                        }
                        boolean z2 = ng8Var.K;
                        float f64 = ng8Var.h;
                        if (z2) {
                            float f65 = ng8Var.e;
                            float f66 = f64 + f65 + f16;
                            float f67 = ng8Var.H + ng8Var.x;
                            if (f66 > f67) {
                                f16 = (f67 - f64) - f65;
                            }
                            f = f61 + f15;
                            ng8Var.d = f;
                            f2 = f65 + f16;
                            ng8Var.e = f2;
                        } else {
                            float f68 = f64 + f61 + f15;
                            float f69 = ng8Var.H + ng8Var.x;
                            if (f68 > f69) {
                                f15 = (f69 - f64) - f61;
                            }
                            f = f61 + f15;
                            ng8Var.d = f;
                            f2 = ng8Var.e + f15;
                            ng8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            ng8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            ng8Var.e = 160.0f;
                        }
                    }
                    ng8Var.r = x3;
                    ng8Var.s = y3;
                    ng8Var.invalidate();
                }
                return true;
            case 13:
                vq8 vq8Var = (vq8) obj;
                if (vq8Var.X == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) vq8Var.X).getBackgroundDrawable();
                RectF rectF = nm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(vq8Var.X.getX(), vq8Var.X.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                vq8Var.b(true);
                return true;
            case 14:
                v9a v9aVar = (v9a) obj;
                if (motionEvent.getAction() != 0 || (l9aVar = v9aVar.Y1) == null) {
                    return false;
                }
                l9aVar.run();
                return true;
            case 15:
                tcb tcbVar = (tcb) obj;
                if (tcbVar.K1) {
                    return false;
                }
                return my2.e().i(motionEvent, tcbVar.l1, tcbVar.A1, tcbVar.f2, tcbVar.K0);
            default:
                ooe ooeVar = (ooe) obj;
                if (ooeVar.W == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) ooeVar.W).getBackgroundDrawable();
                RectF rectF2 = nm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(ooeVar.W.getX(), ooeVar.W.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                ooeVar.b(true);
                return true;
        }
    }
}
