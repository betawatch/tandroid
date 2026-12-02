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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
        y74 y74Var;
        bx5 bx5Var;
        m8 m8Var3;
        m8 m8Var4;
        byte b;
        float f;
        float f2;
        x5a x5aVar;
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
                c52 c52Var = (c52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    c52Var.q0();
                }
                return false;
            case 3:
                vx2 vx2Var = (vx2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (vx2Var.n) {
                        vx2Var.c();
                    } else {
                        vx2Var.b();
                    }
                }
                return true;
            case 4:
                m8 m8Var5 = (m8) ((f9) obj).b;
                if (motionEvent.getActionMasked() == 1 && m8Var5 != null && m8Var5.isShowing()) {
                    Rect rect = gl.Q;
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
                        du9 du9Var = rVar.Q;
                        if (du9Var != null && i3 == 5) {
                            boolean z = rVar.l0;
                            rVar.l0 = !z;
                            du9.v();
                            if (du9Var.b0 == 5 && (y74Var = du9Var.X) != null) {
                                y74Var.R(!z ? 0.0f : 1.0f);
                            }
                            vjc vjcVar = rVar.V;
                            if (vjcVar != null) {
                                vjcVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            zo8.s(imageView.animate(), rVar.l0 ? 1.0f : 0.0f, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        cu9 cu9Var = rVar.S;
                        if (cu9Var.a == 3 && !cu9Var.f) {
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
                            vt9 vt9Var = rVar.T;
                            float f3 = vt9Var == null ? 1.0f : vt9Var.c;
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
                hx5 hx5Var = (hx5) ((WeakReference) obj).get();
                if (hx5Var == null || (bx5Var = hx5Var.m) == null || !bx5Var.isShowing()) {
                    view.setOnTouchListener(null);
                    return false;
                }
                if (view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    hx5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked == 1) {
                    hx5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = hx5Var.A0;
                    if (view2 != null) {
                        hx5Var.A0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    hx5Var.z0 = null;
                } else if (actionMasked == 3) {
                    View view3 = hx5Var.A0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        hx5Var.A0 = null;
                    }
                    view.setOnTouchListener(null);
                    hx5Var.z0 = null;
                }
                return true;
            case 8:
                y16 y16Var = (y16) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var3 = y16Var.H1) != null && m8Var3.isShowing()) {
                    view.getHitRect(y16Var.J1);
                    if (!y16Var.J1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        y16Var.H1.d(true);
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
                f57 f57Var = (f57) obj;
                f57Var.getClass();
                return vx2.e().i(motionEvent, f57Var.getListView(), f57Var.x, null, f57Var.a);
            case 11:
                v87 v87Var = (v87) obj;
                if (motionEvent.getAction() == 1) {
                    v87Var.d0.a(true);
                }
                return true;
            case 12:
                m18 m18Var = (m18) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var4 = m18Var.x1) != null && m8Var4.isShowing()) {
                    view.getHitRect(m18Var.z1);
                    if (!m18Var.z1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        m18Var.x1.d(true);
                    }
                }
                return false;
            case 13:
                pc8 pc8Var = (pc8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = gl.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f4 = pc8Var.f;
                    float f5 = M;
                    float f6 = f4 - f5;
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f7 = pc8Var.h;
                        if (f7 - f5 < y3 && f7 + f5 > y3) {
                            pc8Var.n = (byte) 1;
                            pc8Var.requestDisallowInterceptTouchEvent(true);
                            pc8Var.r = x3;
                            pc8Var.s = y3;
                        }
                    }
                    float f8 = pc8Var.d;
                    float f9 = f6 + f8;
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f10 = pc8Var.h;
                        if (f10 - f5 < y3 && f10 + f5 > y3) {
                            pc8Var.n = (byte) 2;
                            pc8Var.requestDisallowInterceptTouchEvent(true);
                            pc8Var.r = x3;
                            pc8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f11 = pc8Var.h;
                        float f12 = pc8Var.e;
                        if ((f11 - f5) + f12 < y3 && f11 + f5 + f12 > y3) {
                            pc8Var.n = (byte) 3;
                            pc8Var.requestDisallowInterceptTouchEvent(true);
                            pc8Var.r = x3;
                            pc8Var.s = y3;
                        }
                    }
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f13 = pc8Var.h;
                        float f14 = pc8Var.e;
                        if ((f13 - f5) + f14 < y3 && f13 + f5 + f14 > y3) {
                            pc8Var.n = (byte) 4;
                            pc8Var.requestDisallowInterceptTouchEvent(true);
                            pc8Var.r = x3;
                            pc8Var.s = y3;
                        }
                    }
                    if (f4 < x3 && f4 + f8 > x3) {
                        float f15 = pc8Var.h;
                        if (f15 < y3 && f15 + pc8Var.e > y3) {
                            pc8Var.n = (byte) 5;
                            pc8Var.requestDisallowInterceptTouchEvent(true);
                            pc8Var.r = x3;
                            pc8Var.s = y3;
                        }
                    }
                    pc8Var.n = (byte) 0;
                    pc8Var.r = x3;
                    pc8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    pc8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = pc8Var.n) != 0) {
                    float f16 = x3 - pc8Var.r;
                    float f17 = y3 - pc8Var.s;
                    if (b == 5) {
                        float f18 = pc8Var.f + f16;
                        pc8Var.f = f18;
                        float f19 = pc8Var.h + f17;
                        pc8Var.h = f19;
                        int i6 = pc8Var.y;
                        float f20 = i6;
                        if (f18 < f20) {
                            pc8Var.f = f20;
                        } else {
                            float f21 = pc8Var.d;
                            float f22 = f18 + f21;
                            float f23 = i6 + pc8Var.w;
                            if (f22 > f23) {
                                pc8Var.f = f23 - f21;
                            }
                        }
                        int i7 = pc8Var.E;
                        float f24 = i7;
                        if (f19 < f24) {
                            pc8Var.h = f24;
                        } else {
                            float f25 = pc8Var.e;
                            float f26 = f19 + f25;
                            float f27 = i7 + pc8Var.x;
                            if (f26 > f27) {
                                pc8Var.h = f27 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f28 = pc8Var.d;
                        if (f28 - f16 < 160.0f) {
                            f16 = f28 - 160.0f;
                        }
                        float f29 = pc8Var.f;
                        float f30 = f29 + f16;
                        float f31 = pc8Var.y;
                        if (f30 < f31) {
                            f16 = f31 - f29;
                        }
                        if (pc8Var.H) {
                            float f32 = pc8Var.e;
                            if (f32 - f17 < 160.0f) {
                                f17 = f32 - 160.0f;
                            }
                            float f33 = pc8Var.h;
                            float f34 = f33 + f17;
                            float f35 = pc8Var.E;
                            if (f34 < f35) {
                                f17 = f35 - f33;
                            }
                            pc8Var.f = f29 + f16;
                            pc8Var.h = f33 + f17;
                            pc8Var.d = f28 - f16;
                            pc8Var.e = f32 - f17;
                        } else {
                            float f36 = pc8Var.h;
                            float f37 = f36 + f16;
                            float f38 = pc8Var.E;
                            if (f37 < f38) {
                                f16 = f38 - f36;
                            }
                            pc8Var.f = f29 + f16;
                            pc8Var.h = f36 + f16;
                            pc8Var.d = f28 - f16;
                            pc8Var.e -= f16;
                        }
                    } else if (b == 2) {
                        float f39 = pc8Var.d;
                        if (f39 + f16 < 160.0f) {
                            f16 = -(f39 - 160.0f);
                        }
                        float f40 = pc8Var.f;
                        float f41 = f40 + f39 + f16;
                        float f42 = pc8Var.y + pc8Var.w;
                        if (f41 > f42) {
                            f16 = (f42 - f40) - f39;
                        }
                        if (pc8Var.H) {
                            float f43 = pc8Var.e;
                            if (f43 - f17 < 160.0f) {
                                f17 = f43 - 160.0f;
                            }
                            float f44 = pc8Var.h;
                            float f45 = f44 + f17;
                            float f46 = pc8Var.E;
                            if (f45 < f46) {
                                f17 = f46 - f44;
                            }
                            pc8Var.h = f44 + f17;
                            pc8Var.d = f39 + f16;
                            pc8Var.e = f43 - f17;
                        } else {
                            float f47 = pc8Var.h;
                            float f48 = f47 - f16;
                            float f49 = pc8Var.E;
                            if (f48 < f49) {
                                f16 = f47 - f49;
                            }
                            pc8Var.h = f47 - f16;
                            pc8Var.d = f39 + f16;
                            pc8Var.e += f16;
                        }
                    } else if (b == 3) {
                        float f50 = pc8Var.d;
                        if (f50 - f16 < 160.0f) {
                            f16 = f50 - 160.0f;
                        }
                        float f51 = pc8Var.f;
                        float f52 = f51 + f16;
                        float f53 = pc8Var.y;
                        if (f52 < f53) {
                            f16 = f53 - f51;
                        }
                        boolean z2 = pc8Var.H;
                        float f54 = pc8Var.h;
                        if (z2) {
                            float f55 = pc8Var.e;
                            float f56 = f54 + f55 + f17;
                            float f57 = pc8Var.E + pc8Var.x;
                            if (f56 > f57) {
                                f17 = (f57 - f54) - f55;
                            }
                            pc8Var.f = f51 + f16;
                            pc8Var.d = f50 - f16;
                            float f58 = f55 + f17;
                            pc8Var.e = f58;
                            if (f58 < 160.0f) {
                                pc8Var.e = 160.0f;
                            }
                        } else {
                            float f59 = f54 + f50;
                            float f60 = f59 - f16;
                            int i8 = pc8Var.E;
                            int i9 = pc8Var.x;
                            if (f60 > i8 + i9) {
                                f16 = (f59 - i8) - i9;
                            }
                            pc8Var.f = f51 + f16;
                            pc8Var.d = f50 - f16;
                            pc8Var.e -= f16;
                        }
                    } else if (b == 4) {
                        float f61 = pc8Var.f;
                        float f62 = pc8Var.d;
                        float f63 = f61 + f62 + f16;
                        float f64 = pc8Var.y + pc8Var.w;
                        if (f63 > f64) {
                            f16 = (f64 - f61) - f62;
                        }
                        boolean z3 = pc8Var.H;
                        float f65 = pc8Var.h;
                        if (z3) {
                            float f66 = pc8Var.e;
                            float f67 = f65 + f66 + f17;
                            float f68 = pc8Var.E + pc8Var.x;
                            if (f67 > f68) {
                                f17 = (f68 - f65) - f66;
                            }
                            f = f62 + f16;
                            pc8Var.d = f;
                            f2 = f66 + f17;
                            pc8Var.e = f2;
                        } else {
                            float f69 = f65 + f62 + f16;
                            float f70 = pc8Var.E + pc8Var.x;
                            if (f69 > f70) {
                                f16 = (f70 - f65) - f62;
                            }
                            f = f62 + f16;
                            pc8Var.d = f;
                            f2 = pc8Var.e + f16;
                            pc8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            pc8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            pc8Var.e = 160.0f;
                        }
                    }
                    pc8Var.r = x3;
                    pc8Var.s = y3;
                    pc8Var.invalidate();
                }
                return true;
            case 14:
                an8 an8Var = (an8) obj;
                if (an8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) an8Var.U).getBackgroundDrawable();
                RectF rectF = gl.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(an8Var.U.getX(), an8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                an8Var.b(true);
                return true;
            case 15:
                i6a i6aVar = (i6a) obj;
                if (motionEvent.getAction() != 0 || (x5aVar = i6aVar.V1) == null) {
                    return false;
                }
                x5aVar.run();
                return true;
            case 16:
                u9b u9bVar = (u9b) obj;
                if (u9bVar.H1) {
                    return false;
                }
                return vx2.e().i(motionEvent, u9bVar.i1, u9bVar.x1, u9bVar.c2, u9bVar.H0);
            default:
                qyb qybVar = (qyb) obj;
                if (qybVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) qybVar.T).getBackgroundDrawable();
                RectF rectF2 = gl.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(qybVar.T.getX(), qybVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                qybVar.b(true);
                return true;
        }
    }
}
