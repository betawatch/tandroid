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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        z74 z74Var;
        cx5 cx5Var;
        m8 m8Var3;
        m8 m8Var4;
        byte b;
        float f;
        float f2;
        w5a w5aVar;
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
                        cu9 cu9Var = rVar.Q;
                        if (cu9Var != null && i3 == 5) {
                            boolean z = rVar.l0;
                            rVar.l0 = !z;
                            cu9.v();
                            if (cu9Var.b0 == 5 && (z74Var = cu9Var.X) != null) {
                                z74Var.R(!z ? 0.0f : 1.0f);
                            }
                            sjc sjcVar = rVar.V;
                            if (sjcVar != null) {
                                sjcVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            yo8.s(imageView.animate(), rVar.l0 ? 1.0f : 0.0f, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        bu9 bu9Var = rVar.S;
                        if (bu9Var.a == 3 && !bu9Var.f) {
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
                            ut9 ut9Var = rVar.T;
                            float f3 = ut9Var == null ? 1.0f : ut9Var.c;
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
                ix5 ix5Var = (ix5) ((WeakReference) obj).get();
                if (ix5Var == null || (cx5Var = ix5Var.m) == null || !cx5Var.isShowing()) {
                    view.setOnTouchListener(null);
                    return false;
                }
                if (view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    ix5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked == 1) {
                    ix5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view2 = ix5Var.A0;
                    if (view2 != null) {
                        ix5Var.A0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    ix5Var.z0 = null;
                } else if (actionMasked == 3) {
                    View view3 = ix5Var.A0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        ix5Var.A0 = null;
                    }
                    view.setOnTouchListener(null);
                    ix5Var.z0 = null;
                }
                return true;
            case 8:
                z16 z16Var = (z16) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var3 = z16Var.H1) != null && m8Var3.isShowing()) {
                    view.getHitRect(z16Var.J1);
                    if (!z16Var.J1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        z16Var.H1.d(true);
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
                g57 g57Var = (g57) obj;
                g57Var.getClass();
                return vx2.e().i(motionEvent, g57Var.getListView(), g57Var.x, null, g57Var.a);
            case 11:
                w87 w87Var = (w87) obj;
                if (motionEvent.getAction() == 1) {
                    w87Var.d0.a(true);
                }
                return true;
            case 12:
                l18 l18Var = (l18) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var4 = l18Var.x1) != null && m8Var4.isShowing()) {
                    view.getHitRect(l18Var.z1);
                    if (!l18Var.z1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        l18Var.x1.d(true);
                    }
                }
                return false;
            case 13:
                oc8 oc8Var = (oc8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = gl.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f4 = oc8Var.f;
                    float f5 = M;
                    float f6 = f4 - f5;
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f7 = oc8Var.h;
                        if (f7 - f5 < y3 && f7 + f5 > y3) {
                            oc8Var.n = (byte) 1;
                            oc8Var.requestDisallowInterceptTouchEvent(true);
                            oc8Var.r = x3;
                            oc8Var.s = y3;
                        }
                    }
                    float f8 = oc8Var.d;
                    float f9 = f6 + f8;
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f10 = oc8Var.h;
                        if (f10 - f5 < y3 && f10 + f5 > y3) {
                            oc8Var.n = (byte) 2;
                            oc8Var.requestDisallowInterceptTouchEvent(true);
                            oc8Var.r = x3;
                            oc8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f11 = oc8Var.h;
                        float f12 = oc8Var.e;
                        if ((f11 - f5) + f12 < y3 && f11 + f5 + f12 > y3) {
                            oc8Var.n = (byte) 3;
                            oc8Var.requestDisallowInterceptTouchEvent(true);
                            oc8Var.r = x3;
                            oc8Var.s = y3;
                        }
                    }
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f13 = oc8Var.h;
                        float f14 = oc8Var.e;
                        if ((f13 - f5) + f14 < y3 && f13 + f5 + f14 > y3) {
                            oc8Var.n = (byte) 4;
                            oc8Var.requestDisallowInterceptTouchEvent(true);
                            oc8Var.r = x3;
                            oc8Var.s = y3;
                        }
                    }
                    if (f4 < x3 && f4 + f8 > x3) {
                        float f15 = oc8Var.h;
                        if (f15 < y3 && f15 + oc8Var.e > y3) {
                            oc8Var.n = (byte) 5;
                            oc8Var.requestDisallowInterceptTouchEvent(true);
                            oc8Var.r = x3;
                            oc8Var.s = y3;
                        }
                    }
                    oc8Var.n = (byte) 0;
                    oc8Var.r = x3;
                    oc8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    oc8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = oc8Var.n) != 0) {
                    float f16 = x3 - oc8Var.r;
                    float f17 = y3 - oc8Var.s;
                    if (b == 5) {
                        float f18 = oc8Var.f + f16;
                        oc8Var.f = f18;
                        float f19 = oc8Var.h + f17;
                        oc8Var.h = f19;
                        int i6 = oc8Var.y;
                        float f20 = i6;
                        if (f18 < f20) {
                            oc8Var.f = f20;
                        } else {
                            float f21 = oc8Var.d;
                            float f22 = f18 + f21;
                            float f23 = i6 + oc8Var.w;
                            if (f22 > f23) {
                                oc8Var.f = f23 - f21;
                            }
                        }
                        int i7 = oc8Var.E;
                        float f24 = i7;
                        if (f19 < f24) {
                            oc8Var.h = f24;
                        } else {
                            float f25 = oc8Var.e;
                            float f26 = f19 + f25;
                            float f27 = i7 + oc8Var.x;
                            if (f26 > f27) {
                                oc8Var.h = f27 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f28 = oc8Var.d;
                        if (f28 - f16 < 160.0f) {
                            f16 = f28 - 160.0f;
                        }
                        float f29 = oc8Var.f;
                        float f30 = f29 + f16;
                        float f31 = oc8Var.y;
                        if (f30 < f31) {
                            f16 = f31 - f29;
                        }
                        if (oc8Var.H) {
                            float f32 = oc8Var.e;
                            if (f32 - f17 < 160.0f) {
                                f17 = f32 - 160.0f;
                            }
                            float f33 = oc8Var.h;
                            float f34 = f33 + f17;
                            float f35 = oc8Var.E;
                            if (f34 < f35) {
                                f17 = f35 - f33;
                            }
                            oc8Var.f = f29 + f16;
                            oc8Var.h = f33 + f17;
                            oc8Var.d = f28 - f16;
                            oc8Var.e = f32 - f17;
                        } else {
                            float f36 = oc8Var.h;
                            float f37 = f36 + f16;
                            float f38 = oc8Var.E;
                            if (f37 < f38) {
                                f16 = f38 - f36;
                            }
                            oc8Var.f = f29 + f16;
                            oc8Var.h = f36 + f16;
                            oc8Var.d = f28 - f16;
                            oc8Var.e -= f16;
                        }
                    } else if (b == 2) {
                        float f39 = oc8Var.d;
                        if (f39 + f16 < 160.0f) {
                            f16 = -(f39 - 160.0f);
                        }
                        float f40 = oc8Var.f;
                        float f41 = f40 + f39 + f16;
                        float f42 = oc8Var.y + oc8Var.w;
                        if (f41 > f42) {
                            f16 = (f42 - f40) - f39;
                        }
                        if (oc8Var.H) {
                            float f43 = oc8Var.e;
                            if (f43 - f17 < 160.0f) {
                                f17 = f43 - 160.0f;
                            }
                            float f44 = oc8Var.h;
                            float f45 = f44 + f17;
                            float f46 = oc8Var.E;
                            if (f45 < f46) {
                                f17 = f46 - f44;
                            }
                            oc8Var.h = f44 + f17;
                            oc8Var.d = f39 + f16;
                            oc8Var.e = f43 - f17;
                        } else {
                            float f47 = oc8Var.h;
                            float f48 = f47 - f16;
                            float f49 = oc8Var.E;
                            if (f48 < f49) {
                                f16 = f47 - f49;
                            }
                            oc8Var.h = f47 - f16;
                            oc8Var.d = f39 + f16;
                            oc8Var.e += f16;
                        }
                    } else if (b == 3) {
                        float f50 = oc8Var.d;
                        if (f50 - f16 < 160.0f) {
                            f16 = f50 - 160.0f;
                        }
                        float f51 = oc8Var.f;
                        float f52 = f51 + f16;
                        float f53 = oc8Var.y;
                        if (f52 < f53) {
                            f16 = f53 - f51;
                        }
                        boolean z2 = oc8Var.H;
                        float f54 = oc8Var.h;
                        if (z2) {
                            float f55 = oc8Var.e;
                            float f56 = f54 + f55 + f17;
                            float f57 = oc8Var.E + oc8Var.x;
                            if (f56 > f57) {
                                f17 = (f57 - f54) - f55;
                            }
                            oc8Var.f = f51 + f16;
                            oc8Var.d = f50 - f16;
                            float f58 = f55 + f17;
                            oc8Var.e = f58;
                            if (f58 < 160.0f) {
                                oc8Var.e = 160.0f;
                            }
                        } else {
                            float f59 = f54 + f50;
                            float f60 = f59 - f16;
                            int i8 = oc8Var.E;
                            int i9 = oc8Var.x;
                            if (f60 > i8 + i9) {
                                f16 = (f59 - i8) - i9;
                            }
                            oc8Var.f = f51 + f16;
                            oc8Var.d = f50 - f16;
                            oc8Var.e -= f16;
                        }
                    } else if (b == 4) {
                        float f61 = oc8Var.f;
                        float f62 = oc8Var.d;
                        float f63 = f61 + f62 + f16;
                        float f64 = oc8Var.y + oc8Var.w;
                        if (f63 > f64) {
                            f16 = (f64 - f61) - f62;
                        }
                        boolean z3 = oc8Var.H;
                        float f65 = oc8Var.h;
                        if (z3) {
                            float f66 = oc8Var.e;
                            float f67 = f65 + f66 + f17;
                            float f68 = oc8Var.E + oc8Var.x;
                            if (f67 > f68) {
                                f17 = (f68 - f65) - f66;
                            }
                            f = f62 + f16;
                            oc8Var.d = f;
                            f2 = f66 + f17;
                            oc8Var.e = f2;
                        } else {
                            float f69 = f65 + f62 + f16;
                            float f70 = oc8Var.E + oc8Var.x;
                            if (f69 > f70) {
                                f16 = (f70 - f65) - f62;
                            }
                            f = f62 + f16;
                            oc8Var.d = f;
                            f2 = oc8Var.e + f16;
                            oc8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            oc8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            oc8Var.e = 160.0f;
                        }
                    }
                    oc8Var.r = x3;
                    oc8Var.s = y3;
                    oc8Var.invalidate();
                }
                return true;
            case 14:
                zm8 zm8Var = (zm8) obj;
                if (zm8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) zm8Var.U).getBackgroundDrawable();
                RectF rectF = gl.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(zm8Var.U.getX(), zm8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                zm8Var.b(true);
                return true;
            case 15:
                h6a h6aVar = (h6a) obj;
                if (motionEvent.getAction() != 0 || (w5aVar = h6aVar.V1) == null) {
                    return false;
                }
                w5aVar.run();
                return true;
            case 16:
                t9b t9bVar = (t9b) obj;
                if (t9bVar.H1) {
                    return false;
                }
                return vx2.e().i(motionEvent, t9bVar.i1, t9bVar.x1, t9bVar.c2, t9bVar.H0);
            default:
                oyb oybVar = (oyb) obj;
                if (oybVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) oybVar.T).getBackgroundDrawable();
                RectF rectF2 = gl.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(oybVar.T.getX(), oybVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                oybVar.b(true);
                return true;
        }
    }
}
