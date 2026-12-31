// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class c7a implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c7a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v7a v7aVar = (v7a) obj;
                v7aVar.d.abortAnimation();
                ValueAnimator valueAnimator = v7aVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    v7aVar.Q.cancel();
                    v7aVar.Q = null;
                }
                v7aVar.P = false;
                v7aVar.S.x = false;
                return true;
            default:
                ((efb) obj).j1 = false;
                return !r4.v(r4.s, motionEvent.getX(), motionEvent.getY(), false);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v7a v7aVar = (v7a) obj;
                v7aVar.d.fling((int) v7aVar.e, 0, (int) (-f), 0, (int) v7aVar.f, (int) v7aVar.h, 0, 0);
                v7aVar.invalidate();
                break;
            default:
                efb efbVar = (efb) obj;
                if (efbVar.d0 != 0.0f && efbVar.x1 == null && f2 < -1000.0f && !efbVar.e0) {
                    efbVar.e0 = true;
                    try {
                        efbVar.s.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    efbVar.R();
                }
                if (efbVar.i0 != 0.0f) {
                    if (f2 < -1000.0f) {
                        efbVar.k(true);
                    } else if (f2 > 1000.0f) {
                        efbVar.k(false);
                    } else {
                        efbVar.k(efbVar.x.f > 0.5f);
                    }
                }
                efbVar.j1 = true;
                break;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        byte b = this.a;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        c41 c41Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v7a v7aVar = (v7a) obj;
                float f4 = v7aVar.e + f;
                v7aVar.e = f4;
                float f5 = v7aVar.f;
                if (f4 < f5) {
                    v7aVar.e = f5;
                    f4 = f5;
                }
                float f6 = v7aVar.h;
                if (f4 > f6) {
                    v7aVar.e = f6;
                }
                v7aVar.invalidate();
                break;
            default:
                efb efbVar = (efb) obj;
                if (efbVar.n0) {
                    if (efbVar.p0) {
                        efbVar.d0 += f2;
                        float M = pm.M(200.0f);
                        if (efbVar.d0 > M && !efbVar.e0) {
                            efbVar.e0 = true;
                            efbVar.R();
                            try {
                                efbVar.s.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                        }
                        efbVar.h0 = Utilities.i(efbVar.d0 / M, 1.0f, 0.0f);
                        if (efbVar.r0.getCurrentPeerView() != null) {
                            efbVar.r0.getCurrentPeerView().invalidate();
                        }
                        if (efbVar.d0 < 0.0f) {
                            efbVar.d0 = 0.0f;
                            efbVar.p0 = false;
                        }
                        break;
                    }
                    if (efbVar.g0) {
                        float f7 = efbVar.i0;
                        if (f7 <= efbVar.x.c || f2 <= 0.0f) {
                            efbVar.i0 = f7 + f2;
                        } else {
                            efbVar.i0 = (0.05f * f2) + f7;
                        }
                        teb tebVar = efbVar.s;
                        c41 c41Var2 = c41.x;
                        if (c41Var2 != null && c41Var2.h == tebVar) {
                            c41Var2.b();
                        }
                        if (efbVar.r0.getCurrentPeerView() != null) {
                            efbVar.r0.getCurrentPeerView().invalidate();
                        }
                        efbVar.w.invalidate();
                        if (efbVar.i0 < 0.0f) {
                            efbVar.i0 = 0.0f;
                            efbVar.g0 = false;
                        }
                    }
                    if (efbVar.Z > 0.8f) {
                        float f8 = -f2;
                        if ((f8 > 0.0f && efbVar.a0 > 0.0f) || (f8 < 0.0f && efbVar.a0 < 0.0f)) {
                            f3 = 0.3f;
                            efbVar.a0 -= f2 * f3;
                            teb tebVar2 = efbVar.s;
                            c41Var = c41.x;
                            if (c41Var != null && c41Var.h == tebVar2) {
                                c41Var.b();
                            }
                            efbVar.V();
                        }
                    }
                    f3 = 0.6f;
                    efbVar.a0 -= f2 * f3;
                    teb tebVar22 = efbVar.s;
                    c41Var = c41.x;
                    if (c41Var != null) {
                        c41Var.b();
                    }
                    efbVar.V();
                }
                break;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        byte b = this.a;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xb8 currentPeerView;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v7a v7aVar = (v7a) obj;
                ArrayList arrayList = v7aVar.K;
                for (int i = 0; i < arrayList.size(); i++) {
                    d7a d7aVar = (d7a) arrayList.get(i);
                    if (((d7a) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                        int i2 = v7aVar.O;
                        int i3 = d7aVar.b;
                        if (i2 != i3) {
                            v7aVar.c(i3, true, false);
                        } else {
                            v7aVar.R.k(false);
                        }
                    }
                }
                break;
            default:
                efb efbVar = (efb) obj;
                if (efbVar.i0 == 0.0f && efbVar.j0) {
                    if (!efbVar.y && !efbVar.O0 && !efbVar.p1 && !efbVar.l1 && !efbVar.m1) {
                        xb8 x = efbVar.x();
                        if (x == null || !x.s1.f) {
                            boolean z = motionEvent.getX() > ((float) efbVar.w.getMeasuredWidth()) * 0.33f;
                            xb8 currentPeerView2 = efbVar.r0.getCurrentPeerView();
                            if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                                if (efbVar.r0.E(z)) {
                                    veb vebVar = efbVar.r0;
                                    vebVar.P0 = true;
                                    vebVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    o6a o6aVar = vebVar.Q0;
                                    pm.r(o6aVar);
                                    pm.i3(o6aVar, 150L);
                                    break;
                                } else if (z) {
                                    efbVar.o(true);
                                    break;
                                } else {
                                    dfb dfbVar = efbVar.D0;
                                    if (dfbVar != null) {
                                        dfbVar.loopBack();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        veb vebVar2 = efbVar.r0;
                        if (vebVar2 != null && (currentPeerView = vebVar2.getCurrentPeerView()) != null) {
                            currentPeerView.c0();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    private final void a(MotionEvent motionEvent) {
    }

    private final void b(MotionEvent motionEvent) {
    }

    private final void c(MotionEvent motionEvent) {
    }

    private final void d(MotionEvent motionEvent) {
    }
}
