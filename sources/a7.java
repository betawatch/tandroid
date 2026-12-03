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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        m8 m8Var;
        m8 m8Var2;
        u84 u84Var;
        xx5 xx5Var;
        m8 m8Var3;
        m8 m8Var4;
        byte b;
        float f;
        float f2;
        n6a n6aVar;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                r7 r7Var = (r7) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
                    view.getHitRect(r7Var.J);
                    if (!r7Var.J.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        r7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                o oVar = (o) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = oVar.I) != null && m8Var2.isShowing()) {
                    view.getHitRect(oVar.E0);
                    if (!oVar.E0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        oVar.I.d(true);
                    }
                }
                return false;
            case 2:
                q52 q52Var = (q52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    q52Var.q0();
                }
                return false;
            case 3:
                py2 py2Var = (py2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (py2Var.n) {
                        py2Var.c();
                    } else {
                        py2Var.b();
                    }
                }
                return true;
            case 4:
                m8 m8Var5 = (m8) ((f9) obj).b;
                if (motionEvent.getActionMasked() == 1 && m8Var5 != null && m8Var5.isShowing()) {
                    Rect rect = pl.Q;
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
                        tu9 tu9Var = rVar.Q;
                        if (tu9Var != null && i3 == 5) {
                            boolean z = rVar.l0;
                            rVar.l0 = !z;
                            tu9.v();
                            if (tu9Var.b0 == 5 && (u84Var = tu9Var.X) != null) {
                                u84Var.R(!z ? 0.0f : 1.0f);
                            }
                            pkc pkcVar = rVar.V;
                            if (pkcVar != null) {
                                pkcVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            op8.s(imageView.animate(), rVar.l0 ? 1.0f : 0.0f, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        su9 su9Var = rVar.S;
                        if (su9Var.a == 3 && !su9Var.f) {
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
                            lu9 lu9Var = rVar.T;
                            float f3 = lu9Var == null ? 1.0f : lu9Var.c;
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
                dy5 dy5Var = (dy5) ((WeakReference) obj).get();
                if (dy5Var == null || (xx5Var = dy5Var.m) == null || !xx5Var.isShowing()) {
                    view.setOnTouchListener(null);
                    return false;
                }
                if (view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    dy5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked == 1) {
                    dy5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = dy5Var.A0;
                    if (view2 != null) {
                        dy5Var.A0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    dy5Var.z0 = null;
                } else if (actionMasked == 3) {
                    View view3 = dy5Var.A0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        dy5Var.A0 = null;
                    }
                    view.setOnTouchListener(null);
                    dy5Var.z0 = null;
                }
                return true;
            case 8:
                u26 u26Var = (u26) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var3 = u26Var.L1) != null && m8Var3.isShowing()) {
                    view.getHitRect(u26Var.N1);
                    if (!u26Var.N1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        u26Var.L1.d(true);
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
                a67 a67Var = (a67) obj;
                a67Var.getClass();
                return py2.e().i(motionEvent, a67Var.getListView(), a67Var.x, null, a67Var.a);
            case 11:
                q97 q97Var = (q97) obj;
                if (motionEvent.getAction() == 1) {
                    q97Var.d0.a(true);
                }
                return true;
            case 12:
                c28 c28Var = (c28) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var4 = c28Var.B1) != null && m8Var4.isShowing()) {
                    view.getHitRect(c28Var.D1);
                    if (!c28Var.D1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        c28Var.B1.d(true);
                    }
                }
                return false;
            case 13:
                fd8 fd8Var = (fd8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = pl.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f4 = fd8Var.f;
                    float f5 = M;
                    float f6 = f4 - f5;
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f7 = fd8Var.h;
                        if (f7 - f5 < y3 && f7 + f5 > y3) {
                            fd8Var.n = (byte) 1;
                            fd8Var.requestDisallowInterceptTouchEvent(true);
                            fd8Var.r = x3;
                            fd8Var.s = y3;
                        }
                    }
                    float f8 = fd8Var.d;
                    float f9 = f6 + f8;
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f10 = fd8Var.h;
                        if (f10 - f5 < y3 && f10 + f5 > y3) {
                            fd8Var.n = (byte) 2;
                            fd8Var.requestDisallowInterceptTouchEvent(true);
                            fd8Var.r = x3;
                            fd8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f11 = fd8Var.h;
                        float f12 = fd8Var.e;
                        if ((f11 - f5) + f12 < y3 && f11 + f5 + f12 > y3) {
                            fd8Var.n = (byte) 3;
                            fd8Var.requestDisallowInterceptTouchEvent(true);
                            fd8Var.r = x3;
                            fd8Var.s = y3;
                        }
                    }
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f13 = fd8Var.h;
                        float f14 = fd8Var.e;
                        if ((f13 - f5) + f14 < y3 && f13 + f5 + f14 > y3) {
                            fd8Var.n = (byte) 4;
                            fd8Var.requestDisallowInterceptTouchEvent(true);
                            fd8Var.r = x3;
                            fd8Var.s = y3;
                        }
                    }
                    if (f4 < x3 && f4 + f8 > x3) {
                        float f15 = fd8Var.h;
                        if (f15 < y3 && f15 + fd8Var.e > y3) {
                            fd8Var.n = (byte) 5;
                            fd8Var.requestDisallowInterceptTouchEvent(true);
                            fd8Var.r = x3;
                            fd8Var.s = y3;
                        }
                    }
                    fd8Var.n = (byte) 0;
                    fd8Var.r = x3;
                    fd8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    fd8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = fd8Var.n) != 0) {
                    float f16 = x3 - fd8Var.r;
                    float f17 = y3 - fd8Var.s;
                    if (b == 5) {
                        float f18 = fd8Var.f + f16;
                        fd8Var.f = f18;
                        float f19 = fd8Var.h + f17;
                        fd8Var.h = f19;
                        int i6 = fd8Var.y;
                        float f20 = i6;
                        if (f18 < f20) {
                            fd8Var.f = f20;
                        } else {
                            float f21 = fd8Var.d;
                            float f22 = f18 + f21;
                            float f23 = i6 + fd8Var.w;
                            if (f22 > f23) {
                                fd8Var.f = f23 - f21;
                            }
                        }
                        int i7 = fd8Var.E;
                        float f24 = i7;
                        if (f19 < f24) {
                            fd8Var.h = f24;
                        } else {
                            float f25 = fd8Var.e;
                            float f26 = f19 + f25;
                            float f27 = i7 + fd8Var.x;
                            if (f26 > f27) {
                                fd8Var.h = f27 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f28 = fd8Var.d;
                        if (f28 - f16 < 160.0f) {
                            f16 = f28 - 160.0f;
                        }
                        float f29 = fd8Var.f;
                        float f30 = f29 + f16;
                        float f31 = fd8Var.y;
                        if (f30 < f31) {
                            f16 = f31 - f29;
                        }
                        if (fd8Var.H) {
                            float f32 = fd8Var.e;
                            if (f32 - f17 < 160.0f) {
                                f17 = f32 - 160.0f;
                            }
                            float f33 = fd8Var.h;
                            float f34 = f33 + f17;
                            float f35 = fd8Var.E;
                            if (f34 < f35) {
                                f17 = f35 - f33;
                            }
                            fd8Var.f = f29 + f16;
                            fd8Var.h = f33 + f17;
                            fd8Var.d = f28 - f16;
                            fd8Var.e = f32 - f17;
                        } else {
                            float f36 = fd8Var.h;
                            float f37 = f36 + f16;
                            float f38 = fd8Var.E;
                            if (f37 < f38) {
                                f16 = f38 - f36;
                            }
                            fd8Var.f = f29 + f16;
                            fd8Var.h = f36 + f16;
                            fd8Var.d = f28 - f16;
                            fd8Var.e -= f16;
                        }
                    } else if (b == 2) {
                        float f39 = fd8Var.d;
                        if (f39 + f16 < 160.0f) {
                            f16 = -(f39 - 160.0f);
                        }
                        float f40 = fd8Var.f;
                        float f41 = f40 + f39 + f16;
                        float f42 = fd8Var.y + fd8Var.w;
                        if (f41 > f42) {
                            f16 = (f42 - f40) - f39;
                        }
                        if (fd8Var.H) {
                            float f43 = fd8Var.e;
                            if (f43 - f17 < 160.0f) {
                                f17 = f43 - 160.0f;
                            }
                            float f44 = fd8Var.h;
                            float f45 = f44 + f17;
                            float f46 = fd8Var.E;
                            if (f45 < f46) {
                                f17 = f46 - f44;
                            }
                            fd8Var.h = f44 + f17;
                            fd8Var.d = f39 + f16;
                            fd8Var.e = f43 - f17;
                        } else {
                            float f47 = fd8Var.h;
                            float f48 = f47 - f16;
                            float f49 = fd8Var.E;
                            if (f48 < f49) {
                                f16 = f47 - f49;
                            }
                            fd8Var.h = f47 - f16;
                            fd8Var.d = f39 + f16;
                            fd8Var.e += f16;
                        }
                    } else if (b == 3) {
                        float f50 = fd8Var.d;
                        if (f50 - f16 < 160.0f) {
                            f16 = f50 - 160.0f;
                        }
                        float f51 = fd8Var.f;
                        float f52 = f51 + f16;
                        float f53 = fd8Var.y;
                        if (f52 < f53) {
                            f16 = f53 - f51;
                        }
                        boolean z2 = fd8Var.H;
                        float f54 = fd8Var.h;
                        if (z2) {
                            float f55 = fd8Var.e;
                            float f56 = f54 + f55 + f17;
                            float f57 = fd8Var.E + fd8Var.x;
                            if (f56 > f57) {
                                f17 = (f57 - f54) - f55;
                            }
                            fd8Var.f = f51 + f16;
                            fd8Var.d = f50 - f16;
                            float f58 = f55 + f17;
                            fd8Var.e = f58;
                            if (f58 < 160.0f) {
                                fd8Var.e = 160.0f;
                            }
                        } else {
                            float f59 = f54 + f50;
                            float f60 = f59 - f16;
                            int i8 = fd8Var.E;
                            int i9 = fd8Var.x;
                            if (f60 > i8 + i9) {
                                f16 = (f59 - i8) - i9;
                            }
                            fd8Var.f = f51 + f16;
                            fd8Var.d = f50 - f16;
                            fd8Var.e -= f16;
                        }
                    } else if (b == 4) {
                        float f61 = fd8Var.f;
                        float f62 = fd8Var.d;
                        float f63 = f61 + f62 + f16;
                        float f64 = fd8Var.y + fd8Var.w;
                        if (f63 > f64) {
                            f16 = (f64 - f61) - f62;
                        }
                        boolean z3 = fd8Var.H;
                        float f65 = fd8Var.h;
                        if (z3) {
                            float f66 = fd8Var.e;
                            float f67 = f65 + f66 + f17;
                            float f68 = fd8Var.E + fd8Var.x;
                            if (f67 > f68) {
                                f17 = (f68 - f65) - f66;
                            }
                            f = f62 + f16;
                            fd8Var.d = f;
                            f2 = f66 + f17;
                            fd8Var.e = f2;
                        } else {
                            float f69 = f65 + f62 + f16;
                            float f70 = fd8Var.E + fd8Var.x;
                            if (f69 > f70) {
                                f16 = (f70 - f65) - f62;
                            }
                            f = f62 + f16;
                            fd8Var.d = f;
                            f2 = fd8Var.e + f16;
                            fd8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            fd8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            fd8Var.e = 160.0f;
                        }
                    }
                    fd8Var.r = x3;
                    fd8Var.s = y3;
                    fd8Var.invalidate();
                }
                return true;
            case 14:
                pn8 pn8Var = (pn8) obj;
                if (pn8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) pn8Var.U).getBackgroundDrawable();
                RectF rectF = pl.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(pn8Var.U.getX(), pn8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                pn8Var.b(true);
                return true;
            case 15:
                y6a y6aVar = (y6a) obj;
                if (motionEvent.getAction() != 0 || (n6aVar = y6aVar.V1) == null) {
                    return false;
                }
                n6aVar.run();
                return true;
            case 16:
                nab nabVar = (nab) obj;
                if (nabVar.H1) {
                    return false;
                }
                return py2.e().i(motionEvent, nabVar.i1, nabVar.x1, nabVar.c2, nabVar.H0);
            default:
                izb izbVar = (izb) obj;
                if (izbVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) izbVar.T).getBackgroundDrawable();
                RectF rectF2 = pl.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(izbVar.T.getX(), izbVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                izbVar.b(true);
                return true;
        }
    }
}
