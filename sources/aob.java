// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class aob implements GestureDetector.OnGestureListener {
    public final /* synthetic */ qob a;

    public aob(qob qobVar) {
        this.a = qobVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        qob qobVar = this.a;
        qobVar.g1 = false;
        return !qobVar.v(qobVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        qob qobVar = this.a;
        if (qobVar.a0 != 0.0f && qobVar.u1 == null && f2 < -1000.0f && !qobVar.b0) {
            qobVar.b0 = true;
            try {
                qobVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            qobVar.R();
        }
        if (qobVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                qobVar.k(true);
            } else if (f2 > 1000.0f) {
                qobVar.k(false);
            } else {
                qobVar.k(qobVar.x.f > 0.5f);
            }
        }
        qobVar.g1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        b41 b41Var;
        qob qobVar = this.a;
        if (!qobVar.k0) {
            return false;
        }
        if (qobVar.m0) {
            qobVar.a0 += f2;
            float M = bm.M(200.0f);
            if (qobVar.a0 > M && !qobVar.b0) {
                qobVar.b0 = true;
                qobVar.R();
                try {
                    qobVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            qobVar.e0 = Utilities.i(qobVar.a0 / M, 1.0f, 0.0f);
            if (qobVar.o0.getCurrentPeerView() != null) {
                qobVar.o0.getCurrentPeerView().invalidate();
            }
            if (qobVar.a0 < 0.0f) {
                qobVar.a0 = 0.0f;
                qobVar.m0 = false;
            }
            return true;
        }
        if (qobVar.d0) {
            float f4 = qobVar.f0;
            if (f4 <= qobVar.x.c || f2 <= 0.0f) {
                qobVar.f0 = f4 + f2;
            } else {
                qobVar.f0 = (0.05f * f2) + f4;
            }
            eob eobVar = qobVar.s;
            b41 b41Var2 = b41.x;
            if (b41Var2 != null && b41Var2.h == eobVar) {
                b41Var2.b();
            }
            if (qobVar.o0.getCurrentPeerView() != null) {
                qobVar.o0.getCurrentPeerView().invalidate();
            }
            qobVar.w.invalidate();
            if (qobVar.f0 < 0.0f) {
                qobVar.f0 = 0.0f;
                qobVar.d0 = false;
            }
            return true;
        }
        if (qobVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && qobVar.X > 0.0f) || (f5 < 0.0f && qobVar.X < 0.0f)) {
                f3 = 0.3f;
                qobVar.X -= f2 * f3;
                eob eobVar2 = qobVar.s;
                b41Var = b41.x;
                if (b41Var != null && b41Var.h == eobVar2) {
                    b41Var.b();
                }
                qobVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        qobVar.X -= f2 * f3;
        eob eobVar22 = qobVar.s;
        b41Var = b41.x;
        if (b41Var != null) {
            b41Var.b();
        }
        qobVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        vg8 currentPeerView;
        qob qobVar = this.a;
        if (qobVar.f0 == 0.0f && qobVar.g0) {
            if (qobVar.y || qobVar.L0 || qobVar.m1 || qobVar.i1 || qobVar.j1) {
                gob gobVar = qobVar.o0;
                if (gobVar != null && (currentPeerView = gobVar.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            } else {
                vg8 x = qobVar.x();
                if (x == null || !x.p1.f) {
                    boolean z = motionEvent.getX() > ((float) qobVar.w.getMeasuredWidth()) * 0.33f;
                    vg8 currentPeerView2 = qobVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (qobVar.o0.E(z)) {
                            gob gobVar2 = qobVar.o0;
                            gobVar2.M0 = true;
                            gobVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            uva uvaVar = gobVar2.N0;
                            bm.r(uvaVar);
                            bm.h3(uvaVar, 150L);
                            return false;
                        }
                        if (z) {
                            qobVar.o(true);
                            return false;
                        }
                        pob pobVar = qobVar.A0;
                        if (pobVar != null) {
                            pobVar.loopBack();
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
