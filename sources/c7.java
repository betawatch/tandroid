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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        o94 o94Var;
        z06 z06Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f;
        float f2;
        yba ybaVar;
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
                o52 o52Var = (o52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    o52Var.r0();
                }
                return false;
            case 3:
                fz2 fz2Var = (fz2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (fz2Var.n) {
                        fz2Var.c();
                    } else {
                        fz2Var.b();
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
                        c0a c0aVar = rVar.Q;
                        if (c0aVar != null && i3 == 5) {
                            boolean z = rVar.l0;
                            rVar.l0 = !z;
                            c0a.v();
                            if (c0aVar.b0 == 5 && (o94Var = c0aVar.X) != null) {
                                o94Var.R(!z ? 0.0f : 1.0f);
                            }
                            fsc fscVar = rVar.V;
                            if (fscVar != null) {
                                fscVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            vu8.t(imageView.animate(), rVar.l0 ? 1.0f : 0.0f, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        b0a b0aVar = rVar.S;
                        if (b0aVar.a == 3 && !b0aVar.f) {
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
                            uz9 uz9Var = rVar.T;
                            float f3 = uz9Var == null ? 1.0f : uz9Var.c;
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
                    View view2 = g16Var.I0;
                    if (view2 != null) {
                        g16Var.I0 = null;
                        view2.setPressed(false);
                        view2.performClick();
                    }
                    view.setOnTouchListener(null);
                    g16Var.H0 = null;
                } else if (actionMasked == 3) {
                    View view3 = g16Var.I0;
                    if (view3 != null) {
                        view3.setPressed(false);
                        g16Var.I0 = null;
                    }
                    view.setOnTouchListener(null);
                    g16Var.H0 = null;
                }
                return true;
            case 8:
                y56 y56Var = (y56) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = y56Var.t1) != null && o8Var3.isShowing()) {
                    view.getHitRect(y56Var.v1);
                    if (!y56Var.v1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        y56Var.t1.d(true);
                    }
                }
                return false;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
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
                l97 l97Var = (l97) obj;
                l97Var.getClass();
                return fz2.e().i(motionEvent, l97Var.getListView(), l97Var.x, null, l97Var.a);
            case 11:
                bd7 bd7Var = (bd7) obj;
                if (motionEvent.getAction() == 1) {
                    bd7Var.d0.a(true);
                }
                return true;
            case 12:
                l78 l78Var = (l78) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = l78Var.k1) != null && o8Var4.isShowing()) {
                    view.getHitRect(l78Var.m1);
                    if (!l78Var.m1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        l78Var.k1.d(true);
                    }
                }
                return false;
            case 13:
                ni8 ni8Var = (ni8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = bm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f4 = ni8Var.f;
                    float f5 = M;
                    float f6 = f4 - f5;
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f7 = ni8Var.h;
                        if (f7 - f5 < y3 && f7 + f5 > y3) {
                            ni8Var.n = (byte) 1;
                            ni8Var.requestDisallowInterceptTouchEvent(true);
                            ni8Var.r = x3;
                            ni8Var.s = y3;
                        }
                    }
                    float f8 = ni8Var.d;
                    float f9 = f6 + f8;
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f10 = ni8Var.h;
                        if (f10 - f5 < y3 && f10 + f5 > y3) {
                            ni8Var.n = (byte) 2;
                            ni8Var.requestDisallowInterceptTouchEvent(true);
                            ni8Var.r = x3;
                            ni8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f4 + f5 > x3) {
                        float f11 = ni8Var.h;
                        float f12 = ni8Var.e;
                        if ((f11 - f5) + f12 < y3 && f11 + f5 + f12 > y3) {
                            ni8Var.n = (byte) 3;
                            ni8Var.requestDisallowInterceptTouchEvent(true);
                            ni8Var.r = x3;
                            ni8Var.s = y3;
                        }
                    }
                    if (f9 < x3 && f4 + f5 + f8 > x3) {
                        float f13 = ni8Var.h;
                        float f14 = ni8Var.e;
                        if ((f13 - f5) + f14 < y3 && f13 + f5 + f14 > y3) {
                            ni8Var.n = (byte) 4;
                            ni8Var.requestDisallowInterceptTouchEvent(true);
                            ni8Var.r = x3;
                            ni8Var.s = y3;
                        }
                    }
                    if (f4 < x3 && f4 + f8 > x3) {
                        float f15 = ni8Var.h;
                        if (f15 < y3 && f15 + ni8Var.e > y3) {
                            ni8Var.n = (byte) 5;
                            ni8Var.requestDisallowInterceptTouchEvent(true);
                            ni8Var.r = x3;
                            ni8Var.s = y3;
                        }
                    }
                    ni8Var.n = (byte) 0;
                    ni8Var.r = x3;
                    ni8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    ni8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = ni8Var.n) != 0) {
                    float f16 = x3 - ni8Var.r;
                    float f17 = y3 - ni8Var.s;
                    if (b == 5) {
                        float f18 = ni8Var.f + f16;
                        ni8Var.f = f18;
                        float f19 = ni8Var.h + f17;
                        ni8Var.h = f19;
                        int i6 = ni8Var.y;
                        float f20 = i6;
                        if (f18 < f20) {
                            ni8Var.f = f20;
                        } else {
                            float f21 = ni8Var.d;
                            float f22 = f18 + f21;
                            float f23 = i6 + ni8Var.w;
                            if (f22 > f23) {
                                ni8Var.f = f23 - f21;
                            }
                        }
                        int i7 = ni8Var.E;
                        float f24 = i7;
                        if (f19 < f24) {
                            ni8Var.h = f24;
                        } else {
                            float f25 = ni8Var.e;
                            float f26 = f19 + f25;
                            float f27 = i7 + ni8Var.x;
                            if (f26 > f27) {
                                ni8Var.h = f27 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f28 = ni8Var.d;
                        if (f28 - f16 < 160.0f) {
                            f16 = f28 - 160.0f;
                        }
                        float f29 = ni8Var.f;
                        float f30 = f29 + f16;
                        float f31 = ni8Var.y;
                        if (f30 < f31) {
                            f16 = f31 - f29;
                        }
                        if (ni8Var.H) {
                            float f32 = ni8Var.e;
                            if (f32 - f17 < 160.0f) {
                                f17 = f32 - 160.0f;
                            }
                            float f33 = ni8Var.h;
                            float f34 = f33 + f17;
                            float f35 = ni8Var.E;
                            if (f34 < f35) {
                                f17 = f35 - f33;
                            }
                            ni8Var.f = f29 + f16;
                            ni8Var.h = f33 + f17;
                            ni8Var.d = f28 - f16;
                            ni8Var.e = f32 - f17;
                        } else {
                            float f36 = ni8Var.h;
                            float f37 = f36 + f16;
                            float f38 = ni8Var.E;
                            if (f37 < f38) {
                                f16 = f38 - f36;
                            }
                            ni8Var.f = f29 + f16;
                            ni8Var.h = f36 + f16;
                            ni8Var.d = f28 - f16;
                            ni8Var.e -= f16;
                        }
                    } else if (b == 2) {
                        float f39 = ni8Var.d;
                        if (f39 + f16 < 160.0f) {
                            f16 = -(f39 - 160.0f);
                        }
                        float f40 = ni8Var.f;
                        float f41 = f40 + f39 + f16;
                        float f42 = ni8Var.y + ni8Var.w;
                        if (f41 > f42) {
                            f16 = (f42 - f40) - f39;
                        }
                        if (ni8Var.H) {
                            float f43 = ni8Var.e;
                            if (f43 - f17 < 160.0f) {
                                f17 = f43 - 160.0f;
                            }
                            float f44 = ni8Var.h;
                            float f45 = f44 + f17;
                            float f46 = ni8Var.E;
                            if (f45 < f46) {
                                f17 = f46 - f44;
                            }
                            ni8Var.h = f44 + f17;
                            ni8Var.d = f39 + f16;
                            ni8Var.e = f43 - f17;
                        } else {
                            float f47 = ni8Var.h;
                            float f48 = f47 - f16;
                            float f49 = ni8Var.E;
                            if (f48 < f49) {
                                f16 = f47 - f49;
                            }
                            ni8Var.h = f47 - f16;
                            ni8Var.d = f39 + f16;
                            ni8Var.e += f16;
                        }
                    } else if (b == 3) {
                        float f50 = ni8Var.d;
                        if (f50 - f16 < 160.0f) {
                            f16 = f50 - 160.0f;
                        }
                        float f51 = ni8Var.f;
                        float f52 = f51 + f16;
                        float f53 = ni8Var.y;
                        if (f52 < f53) {
                            f16 = f53 - f51;
                        }
                        boolean z2 = ni8Var.H;
                        float f54 = ni8Var.h;
                        if (z2) {
                            float f55 = ni8Var.e;
                            float f56 = f54 + f55 + f17;
                            float f57 = ni8Var.E + ni8Var.x;
                            if (f56 > f57) {
                                f17 = (f57 - f54) - f55;
                            }
                            ni8Var.f = f51 + f16;
                            ni8Var.d = f50 - f16;
                            float f58 = f55 + f17;
                            ni8Var.e = f58;
                            if (f58 < 160.0f) {
                                ni8Var.e = 160.0f;
                            }
                        } else {
                            float f59 = f54 + f50;
                            float f60 = f59 - f16;
                            int i8 = ni8Var.E;
                            int i9 = ni8Var.x;
                            if (f60 > i8 + i9) {
                                f16 = (f59 - i8) - i9;
                            }
                            ni8Var.f = f51 + f16;
                            ni8Var.d = f50 - f16;
                            ni8Var.e -= f16;
                        }
                    } else if (b == 4) {
                        float f61 = ni8Var.f;
                        float f62 = ni8Var.d;
                        float f63 = f61 + f62 + f16;
                        float f64 = ni8Var.y + ni8Var.w;
                        if (f63 > f64) {
                            f16 = (f64 - f61) - f62;
                        }
                        boolean z3 = ni8Var.H;
                        float f65 = ni8Var.h;
                        if (z3) {
                            float f66 = ni8Var.e;
                            float f67 = f65 + f66 + f17;
                            float f68 = ni8Var.E + ni8Var.x;
                            if (f67 > f68) {
                                f17 = (f68 - f65) - f66;
                            }
                            f = f62 + f16;
                            ni8Var.d = f;
                            f2 = f66 + f17;
                            ni8Var.e = f2;
                        } else {
                            float f69 = f65 + f62 + f16;
                            float f70 = ni8Var.E + ni8Var.x;
                            if (f69 > f70) {
                                f16 = (f70 - f65) - f62;
                            }
                            f = f62 + f16;
                            ni8Var.d = f;
                            f2 = ni8Var.e + f16;
                            ni8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            ni8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            ni8Var.e = 160.0f;
                        }
                    }
                    ni8Var.r = x3;
                    ni8Var.s = y3;
                    ni8Var.invalidate();
                }
                return true;
            case 14:
                ws8 ws8Var = (ws8) obj;
                if (ws8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) ws8Var.U).getBackgroundDrawable();
                RectF rectF = bm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(ws8Var.U.getX(), ws8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                ws8Var.b(true);
                return true;
            case 15:
                jca jcaVar = (jca) obj;
                if (motionEvent.getAction() != 0 || (ybaVar = jcaVar.V1) == null) {
                    return false;
                }
                ybaVar.run();
                return true;
            case 16:
                ngb ngbVar = (ngb) obj;
                if (ngbVar.H1) {
                    return false;
                }
                return fz2.e().i(motionEvent, ngbVar.i1, ngbVar.x1, ngbVar.c2, ngbVar.H0);
            default:
                m6c m6cVar = (m6c) obj;
                if (m6cVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) m6cVar.T).getBackgroundDrawable();
                RectF rectF2 = bm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(m6cVar.T.getX(), m6cVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                m6cVar.b(true);
                return true;
        }
    }
}
