// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q2a implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q2a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j3a j3aVar = (j3a) obj;
                j3aVar.d.abortAnimation();
                ValueAnimator valueAnimator = j3aVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    j3aVar.Q.cancel();
                    j3aVar.Q = null;
                }
                j3aVar.P = false;
                j3aVar.S.x = false;
                return true;
            default:
                ((v9b) obj).j1 = false;
                return !r4.v(r4.s, motionEvent.getX(), motionEvent.getY(), false);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j3a j3aVar = (j3a) obj;
                j3aVar.d.fling((int) j3aVar.e, 0, (int) (-f), 0, (int) j3aVar.f, (int) j3aVar.h, 0, 0);
                j3aVar.invalidate();
                break;
            default:
                v9b v9bVar = (v9b) obj;
                if (v9bVar.d0 != 0.0f && v9bVar.x1 == null && f2 < -1000.0f && !v9bVar.e0) {
                    v9bVar.e0 = true;
                    try {
                        v9bVar.s.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    v9bVar.R();
                }
                if (v9bVar.i0 != 0.0f) {
                    if (f2 < -1000.0f) {
                        v9bVar.k(true);
                    } else if (f2 > 1000.0f) {
                        v9bVar.k(false);
                    } else {
                        v9bVar.k(v9bVar.x.f > 0.5f);
                    }
                }
                v9bVar.j1 = true;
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
        w31 w31Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j3a j3aVar = (j3a) obj;
                float f4 = j3aVar.e + f;
                j3aVar.e = f4;
                float f5 = j3aVar.f;
                if (f4 < f5) {
                    j3aVar.e = f5;
                    f4 = f5;
                }
                float f6 = j3aVar.h;
                if (f4 > f6) {
                    j3aVar.e = f6;
                }
                j3aVar.invalidate();
                break;
            default:
                v9b v9bVar = (v9b) obj;
                if (v9bVar.n0) {
                    if (v9bVar.p0) {
                        v9bVar.d0 += f2;
                        float M = pm.M(200.0f);
                        if (v9bVar.d0 > M && !v9bVar.e0) {
                            v9bVar.e0 = true;
                            v9bVar.R();
                            try {
                                v9bVar.s.performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                        }
                        v9bVar.h0 = Utilities.i(v9bVar.d0 / M, 1.0f, 0.0f);
                        if (v9bVar.r0.getCurrentPeerView() != null) {
                            v9bVar.r0.getCurrentPeerView().invalidate();
                        }
                        if (v9bVar.d0 < 0.0f) {
                            v9bVar.d0 = 0.0f;
                            v9bVar.p0 = false;
                        }
                        break;
                    }
                    if (v9bVar.g0) {
                        float f7 = v9bVar.i0;
                        if (f7 <= v9bVar.x.c || f2 <= 0.0f) {
                            v9bVar.i0 = f7 + f2;
                        } else {
                            v9bVar.i0 = (0.05f * f2) + f7;
                        }
                        k9b k9bVar = v9bVar.s;
                        w31 w31Var2 = w31.x;
                        if (w31Var2 != null && w31Var2.h == k9bVar) {
                            w31Var2.b();
                        }
                        if (v9bVar.r0.getCurrentPeerView() != null) {
                            v9bVar.r0.getCurrentPeerView().invalidate();
                        }
                        v9bVar.w.invalidate();
                        if (v9bVar.i0 < 0.0f) {
                            v9bVar.i0 = 0.0f;
                            v9bVar.g0 = false;
                        }
                    }
                    if (v9bVar.Z > 0.8f) {
                        float f8 = -f2;
                        if ((f8 > 0.0f && v9bVar.a0 > 0.0f) || (f8 < 0.0f && v9bVar.a0 < 0.0f)) {
                            f3 = 0.3f;
                            v9bVar.a0 -= f2 * f3;
                            k9b k9bVar2 = v9bVar.s;
                            w31Var = w31.x;
                            if (w31Var != null && w31Var.h == k9bVar2) {
                                w31Var.b();
                            }
                            v9bVar.V();
                        }
                    }
                    f3 = 0.6f;
                    v9bVar.a0 -= f2 * f3;
                    k9b k9bVar22 = v9bVar.s;
                    w31Var = w31.x;
                    if (w31Var != null) {
                        w31Var.b();
                    }
                    v9bVar.V();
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
        f98 currentPeerView;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j3a j3aVar = (j3a) obj;
                ArrayList arrayList = j3aVar.K;
                for (int i = 0; i < arrayList.size(); i++) {
                    r2a r2aVar = (r2a) arrayList.get(i);
                    if (((r2a) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                        int i2 = j3aVar.O;
                        int i3 = r2aVar.b;
                        if (i2 != i3) {
                            j3aVar.c(i3, true, false);
                        } else {
                            j3aVar.R.k(false);
                        }
                    }
                }
                break;
            default:
                v9b v9bVar = (v9b) obj;
                if (v9bVar.i0 == 0.0f && v9bVar.j0) {
                    if (!v9bVar.y && !v9bVar.O0 && !v9bVar.p1 && !v9bVar.l1 && !v9bVar.m1) {
                        f98 x = v9bVar.x();
                        if (x == null || !x.s1.f) {
                            boolean z = motionEvent.getX() > ((float) v9bVar.w.getMeasuredWidth()) * 0.33f;
                            f98 currentPeerView2 = v9bVar.r0.getCurrentPeerView();
                            if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                                if (v9bVar.r0.E(z)) {
                                    m9b m9bVar = v9bVar.r0;
                                    m9bVar.P0 = true;
                                    m9bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    wq9 wq9Var = m9bVar.Q0;
                                    pm.r(wq9Var);
                                    pm.i3(wq9Var, 150L);
                                    break;
                                } else if (z) {
                                    v9bVar.o(true);
                                    break;
                                } else {
                                    u9b u9bVar = v9bVar.D0;
                                    if (u9bVar != null) {
                                        u9bVar.loopBack();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        m9b m9bVar2 = v9bVar.r0;
                        if (m9bVar2 != null && (currentPeerView = m9bVar2.getCurrentPeerView()) != null) {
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
