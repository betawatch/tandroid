// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b93 implements cz9, ib9, ow7, u2a, xp4, u9, cn5, zd5, gb6, m12, nnf, gd1, jj2 {
    public Object a;

    public b93(byte b) {
        switch (b) {
            case 6:
                this.a = new bm6();
                break;
            default:
                this.a = new k3b(mff.b);
                break;
        }
    }

    @Override // gd1
    public final md1 A() {
        d26 d26Var = ((oh8) this.a).D0;
        for (int i = 0; i < d26Var.getChildCount(); i++) {
            if (d26Var.getChildAt(i) instanceof md1) {
                return (md1) d26Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // m12
    public final void A0() {
        pm.x1(((hr5) this.a).a.getFragmentView().findFocus());
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        wx4 wx4Var;
        boolean z2;
        vx4 vx4Var = (vx4) this.a;
        int i = vx4.w;
        wx4 wx4Var2 = vx4Var.f;
        c1 c1Var = vx4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = vx4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            vx4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & ws7.d4;
        boolean z3 = i2 == 6;
        int actionIndex = z3 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (actionIndex != i3) {
                f = motionEvent.getX(i3) + f;
                f2 = motionEvent.getY(i3) + f2;
            }
        }
        float f3 = z3 ? pointerCount - 1 : pointerCount;
        float f4 = f / f3;
        float f5 = f2 / f3;
        if (i2 == 0) {
            if (vx4Var.g != null && wx4Var2.a()) {
                boolean hasMessages = c1Var.hasMessages(3);
                if (hasMessages) {
                    c1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = vx4Var.m;
                if (motionEvent4 != null && (motionEvent3 = vx4Var.n) != null && hasMessages && vx4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < vx4Var.b) {
                        vx4Var.o = true;
                        z = vx4Var.g.onDoubleTap(vx4Var.m) | vx4Var.g.onDoubleTapEvent(motionEvent);
                        vx4Var.p = f4;
                        vx4Var.r = f4;
                        vx4Var.q = f5;
                        vx4Var.s = f5;
                        motionEvent2 = vx4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        vx4Var.m = MotionEvent.obtain(motionEvent);
                        vx4Var.k = true;
                        vx4Var.l = true;
                        vx4Var.h = true;
                        vx4Var.j = false;
                        vx4Var.i = false;
                        if (vx4Var.t) {
                            c1Var.removeMessages(2);
                            c1Var.sendEmptyMessageAtTime(2, vx4Var.m.getDownTime() + i + vx4Var.u);
                        }
                        c1Var.sendEmptyMessageAtTime(1, vx4Var.m.getDownTime() + i);
                        return z | wx4Var2.onDown(motionEvent);
                    }
                }
                c1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            vx4Var.p = f4;
            vx4Var.r = f4;
            vx4Var.q = f5;
            vx4Var.s = f5;
            motionEvent2 = vx4Var.m;
            if (motionEvent2 != null) {
            }
            vx4Var.m = MotionEvent.obtain(motionEvent);
            vx4Var.k = true;
            vx4Var.l = true;
            vx4Var.h = true;
            vx4Var.j = false;
            vx4Var.i = false;
            if (vx4Var.t) {
            }
            c1Var.sendEmptyMessageAtTime(1, vx4Var.m.getDownTime() + i);
            return z | wx4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            vx4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (vx4Var.o) {
                onFling = vx4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (vx4Var.j) {
                    c1Var.removeMessages(3);
                    vx4Var.j = false;
                } else if (vx4Var.k) {
                    boolean onSingleTapUp = wx4Var2.onSingleTapUp(motionEvent);
                    if (vx4Var.i && (wx4Var = vx4Var.g) != null) {
                        wx4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = vx4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, vx4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > vx4Var.c || Math.abs(xVelocity) > vx4Var.c) {
                        onFling = wx4Var2.onFling(vx4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = vx4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            vx4Var.n = obtain;
            VelocityTracker velocityTracker3 = vx4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                vx4Var.v = null;
            }
            vx4Var.o = false;
            vx4Var.i = false;
            c1Var.removeMessages(1);
            c1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                vx4Var.v.recycle();
                vx4Var.v = null;
                vx4Var.o = false;
                vx4Var.h = false;
                vx4Var.k = false;
                vx4Var.l = false;
                vx4Var.i = false;
                if (vx4Var.j) {
                    vx4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                vx4Var.p = f4;
                vx4Var.r = f4;
                vx4Var.q = f5;
                vx4Var.s = f5;
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                vx4Var.o = false;
                vx4Var.k = false;
                vx4Var.l = false;
                vx4Var.i = false;
                if (vx4Var.j) {
                    vx4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                vx4Var.p = f4;
                vx4Var.r = f4;
                vx4Var.q = f5;
                vx4Var.s = f5;
                vx4Var.v.computeCurrentVelocity(1000, vx4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = vx4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = vx4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((vx4Var.v.getYVelocity(pointerId3) * yVelocity2) + (vx4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            vx4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!vx4Var.j) {
            float f6 = vx4Var.p - f4;
            float f7 = vx4Var.q - f5;
            if (vx4Var.o) {
                return vx4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (vx4Var.k) {
                int i5 = (int) (f4 - vx4Var.r);
                int i6 = (int) (f5 - vx4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > vx4Var.a) {
                    z2 = wx4Var2.onScroll(vx4Var.m, motionEvent, f6, f7);
                    vx4Var.p = f4;
                    vx4Var.q = f5;
                    vx4Var.k = false;
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    c1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > vx4Var.a) {
                    vx4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = wx4Var2.onScroll(vx4Var.m, motionEvent, f6, f7);
                vx4Var.p = f4;
                vx4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    public final void C(GroupCallMessage groupCallMessage) {
        rd5 rd5Var = (rd5) this.a;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if ((R instanceof ProfileActivity) && ((ProfileActivity) R).a() == groupCallMessage.fromId) {
            rd5Var.dismiss();
            return;
        }
        int A0 = rd5Var.A0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z = true;
        if (groupCallMessage.fromId == zhf.h(rd5Var.m1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (A0 > 0 && A0 != Integer.MAX_VALUE) {
            z = false;
        }
        R.presentFragment(profileActivity, false, z);
        rd5Var.dismiss();
    }

    @Override // gb6
    public final void C1(int i, int i2) {
        ((vb9) this.a).n(i, i2, null);
    }

    public final void D() {
        m59 m59Var = (m59) this.a;
        m59Var.getClass();
        try {
            wtg wtgVar = (wtg) m59Var.b;
            Parcel R = wtgVar.R();
            int i = hug.a;
            R.writeInt(0);
            wtgVar.V(R, 2);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void E() {
        m59 m59Var = (m59) this.a;
        m59Var.getClass();
        try {
            wtg wtgVar = (wtg) m59Var.b;
            Parcel R = wtgVar.R();
            int i = hug.a;
            R.writeInt(0);
            wtgVar.V(R, 3);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void F() {
        m59 m59Var = (m59) this.a;
        m59Var.getClass();
        try {
            wtg wtgVar = (wtg) m59Var.b;
            Parcel R = wtgVar.R();
            int i = hug.a;
            R.writeInt(0);
            wtgVar.V(R, 1);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override // jj2
    public final boolean F0(float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        View view = null;
        jn6Var.S = null;
        int childCount = jn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = jn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || jn6Var.T.contains(view)) ? false : true;
    }

    @Override // gd1
    public final long G() {
        return ((oh8) this.a).getCaptionsVideoPosition();
    }

    @Override // m12
    public final boolean G1() {
        return false;
    }

    public final void H(long j, int i, long j2) {
        cq6 cq6Var = (cq6) this.a;
        cq6Var.q0.getClass();
        if (i == 128) {
            cq6Var.k(i).h = null;
            cq6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            cq6Var.f0 = false;
            cq6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            bq6 bq6Var = new bq6();
            bq6Var.o = -1;
            bq6Var.p = -1;
            bq6Var.q = -1;
            bq6Var.r = -1;
            bq6Var.s = -1;
            bq6Var.t = 0;
            bq6Var.u = -1;
            bq6Var.v = 0.0f;
            bq6Var.w = 0.0f;
            bq6Var.x = 0.0f;
            bq6Var.y = null;
            bq6Var.z = -1;
            bq6Var.A = -1;
            bq6Var.B = -1;
            bq6Var.C = -1;
            bq6Var.D = 1000;
            bq6Var.E = ws7.d3;
            bq6Var.F = -1.0f;
            bq6Var.G = -1.0f;
            bq6Var.H = -1.0f;
            bq6Var.I = -1.0f;
            bq6Var.J = -1.0f;
            bq6Var.K = -1.0f;
            bq6Var.L = -1.0f;
            bq6Var.M = -1.0f;
            bq6Var.N = -1.0f;
            bq6Var.O = -1.0f;
            bq6Var.Q = 1;
            bq6Var.R = -1;
            bq6Var.S = -1;
            bq6Var.T = 8000;
            bq6Var.U = 0L;
            bq6Var.V = 0L;
            bq6Var.X = false;
            bq6Var.b0 = true;
            bq6Var.c0 = "eng";
            cq6Var.B = bq6Var;
            bq6Var.a = cq6Var.y;
            return;
        }
        if (i == 187) {
            if (cq6Var.C) {
                return;
            }
            cq6Var.g(i);
            cq6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            cq6Var.D = -1;
            cq6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            cq6Var.h(i);
            cq6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = cq6Var.u;
            if (j3 != -1 && j3 != j) {
                throw k48.a("Multiple Segment elements not supported", null);
            }
            cq6Var.u = j;
            cq6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (cq6Var.C) {
                return;
            }
            cq6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (cq6Var.P == -1 || cq6Var.S) {
                cq6Var.m();
                return;
            } else {
                cq6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            yp6 yp6Var = new yp6();
            yp6Var.b = -9223372036854775807L;
            yp6Var.c = -9223372036854775807L;
            cq6Var.A = yp6Var;
            return;
        }
        if (i != 183 || cq6Var.C) {
            return;
        }
        cq6Var.g(i);
        cq6Var.I = -1;
        cq6Var.J = -1L;
        cq6Var.K = -1L;
    }

    public final void I(int i, String str) {
        cq6 cq6Var = (cq6) this.a;
        if (i == 133) {
            cq6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            cq6Var.h(i);
            cq6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                cq6Var.y = str.equals("webm");
                return;
            }
            throw k48.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            cq6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            cq6Var.h(i);
            cq6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            cq6Var.h(i);
            cq6Var.B.c0 = str;
        }
    }

    @Override // gb6
    public final void J0(int i, int i2) {
        ((vb9) this.a).q(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K(i3b i3bVar) {
        Object obj;
        Object obj2;
        i3bVar.getClass();
        k3b k3bVar = (k3b) this.a;
        do {
            Object objectVolatile = jy.a.getObjectVolatile(k3bVar, k3b.e);
            obj = opg.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            i3b i3bVar2 = (i3b) obj2;
            if (!(i3bVar2 instanceof t99 ? true : lv5.a(i3bVar2, mff.b))) {
                if (!(i3bVar2 instanceof w63)) {
                    if (!(i3bVar2 instanceof bk4)) {
                        throw new gq2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (i3bVar2 != null) {
                    obj = i3bVar2;
                }
            }
            i3bVar2 = i3bVar;
            if (obj2 == null) {
            }
            if (i3bVar2 != null) {
            }
        } while (!k3bVar.d(obj2, obj));
    }

    @Override // jj2
    public final boolean N0(View view, float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        jn6.n(view, f, f2);
        pm.r(jn6Var.L);
        jn6Var.setSkipDrawSelector(true);
        jn6Var.m(true, false, f);
        jn6Var.invalidate();
        jn6Var.U.a(true, true);
        return true;
    }

    @Override // cz9
    public final boolean O1(int i, View view) {
        return false;
    }

    @Override // jj2
    public final void S0(View view, float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        jn6.n(view, f, f2);
        jn6Var.m(false, false, f);
        jn6Var.invalidate();
    }

    @Override // gd1
    public final FrameLayout T() {
        return (oh8) this.a;
    }

    @Override // jj2
    public final boolean U() {
        return false;
    }

    @Override // gd1
    public final long W() {
        return ((oh8) this.a).getCaptionsTrimEnd();
    }

    @Override // m12
    public final boolean Z() {
        return false;
    }

    @Override // cz9
    public final void a(float f) {
        uh3 uh3Var = (uh3) this.a;
        th3[] th3VarArr = uh3Var.f;
        if (f != 1.0f || th3VarArr[1].getVisibility() == 0) {
            if (uh3Var.r) {
                th3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                th3VarArr[1].setTranslationX(th3VarArr[0].getMeasuredWidth() - (f * th3VarArr[0].getMeasuredWidth()));
            } else {
                th3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                th3VarArr[1].setTranslationX((f * th3VarArr[0].getMeasuredWidth()) - th3VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                th3 th3Var = th3VarArr[0];
                th3VarArr[0] = th3VarArr[1];
                th3VarArr[1] = th3Var;
                th3Var.setVisibility(8);
            }
        }
    }

    @Override // cz9
    public final void b(int i, boolean z) {
        uh3 uh3Var = (uh3) this.a;
        th3[] th3VarArr = uh3Var.f;
        if (th3VarArr[0].f == i) {
            return;
        }
        uh3Var.x = i == uh3Var.e.getFirstTabId();
        th3 th3Var = th3VarArr[1];
        th3Var.f = i;
        th3Var.setVisibility(0);
        uh3Var.y0(true);
        uh3Var.r = z;
    }

    @Override // xp4
    public final Cursor b0(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    public final void c(StringBuilder sb, Iterator it) {
        xt2 xt2Var = (xt2) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(xt2.e(entry.getKey()));
            sb.append("=");
            sb.append(xt2.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) xt2Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(xt2.e(entry2.getKey()));
                sb.append("=");
                sb.append(xt2.e(entry2.getValue()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xp4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient != 0) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                b3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw k48.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, int i2, ec3 ec3Var) {
        int i3;
        byte b;
        int i4;
        int i5;
        byte b2;
        int i6;
        long j;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        cq6 cq6Var = (cq6) this.a;
        lkf lkfVar = cq6Var.b;
        SparseArray sparseArray = cq6Var.c;
        h48 h48Var = cq6Var.m;
        h48 h48Var2 = cq6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (cq6Var.V == 2) {
                    bq6 bq6Var = (bq6) sparseArray.get(cq6Var.b0);
                    int i12 = cq6Var.e0;
                    h48 h48Var3 = cq6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(bq6Var.c)) {
                        ec3Var.j(i2, false);
                        return;
                    }
                    h48Var3.K(i2);
                    ec3Var.e(h48Var3.a, 0, i2, false);
                    if (cq6Var.f) {
                        return;
                    }
                    byte[] bArr = h48Var3.a;
                    byte[] bArr2 = zk2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        h48Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                cq6Var.h(i);
                bq6 bq6Var2 = cq6Var.B;
                int i14 = bq6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    ec3Var.j(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                bq6Var2.P = bArr3;
                ec3Var.e(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                cq6Var.h(i);
                byte[] bArr4 = new byte[i2];
                cq6Var.B.k = bArr4;
                ec3Var.e(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                ec3Var.e(bArr5, 0, i2, false);
                cq6Var.h(i);
                cq6Var.B.l = new l8f(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(h48Var.a, (byte) 0);
                ec3Var.e(h48Var.a, 4 - i2, i2, false);
                h48Var.N(0);
                cq6Var.D = (int) h48Var.C();
                return;
            }
            if (i == 25506) {
                cq6Var.h(i);
                byte[] bArr6 = new byte[i2];
                cq6Var.B.m = bArr6;
                ec3Var.e(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw k48.a("Unexpected id: " + i, null);
            }
            cq6Var.h(i);
            byte[] bArr7 = new byte[i2];
            cq6Var.B.y = bArr7;
            ec3Var.e(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (cq6Var.V == 0) {
            cq6Var.b0 = (int) lkfVar.e(ec3Var, false, true, 8);
            cq6Var.c0 = lkfVar.b;
            cq6Var.X = -9223372036854775807L;
            cq6Var.V = (byte) 1;
            h48Var2.K(0);
        }
        bq6 bq6Var3 = (bq6) sparseArray.get(cq6Var.b0);
        if (bq6Var3 == null) {
            ec3Var.j(i2 - cq6Var.c0, false);
            cq6Var.V = (byte) 0;
            return;
        }
        bq6Var3.d0.getClass();
        if (cq6Var.V == 1) {
            cq6Var.n(ec3Var, 3);
            int i16 = (h48Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                cq6Var.Z = 1;
                int[] iArr2 = cq6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                cq6Var.a0 = iArr2;
                iArr2[0] = (i2 - cq6Var.c0) - 3;
            } else {
                cq6Var.n(ec3Var, 4);
                int i17 = (h48Var2.a[3] & ws7.d4) + 1;
                cq6Var.Z = i17;
                int[] iArr3 = cq6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                cq6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - cq6Var.c0) - 4;
                    int i19 = cq6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = cq6Var.Z - 1;
                        iArr = cq6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            cq6Var.n(ec3Var, i9);
                            int i23 = h48Var2.a[i22] & 255;
                            int[] iArr4 = cq6Var.a0;
                            i10 = iArr4[i20] + i23;
                            iArr4[i20] = i10;
                            if (i23 != 255) {
                                break;
                            } else {
                                i22 = i9;
                            }
                        }
                        i21 += i10;
                        i20++;
                        i22 = i9;
                    }
                    iArr[i8] = ((i2 - cq6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw k48.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = cq6Var.Z - 1;
                        int[] iArr5 = cq6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - cq6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        cq6Var.n(ec3Var, i28);
                        if (h48Var2.a[i26] == 0) {
                            throw k48.a("No valid varint length mask found", null);
                        }
                        int i29 = i11;
                        while (true) {
                            if (i29 >= i15) {
                                i5 = i15;
                                b2 = b3;
                                i6 = i11;
                                j = 0;
                                i7 = i28;
                                break;
                            }
                            i5 = i15;
                            int i30 = 1 << (7 - i29);
                            i6 = i11;
                            if ((h48Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                cq6Var.n(ec3Var, i7);
                                b2 = b3;
                                j = h48Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (h48Var2.a[i28] & 255);
                                    i28++;
                                }
                                if (i24 > 0) {
                                    j -= (1 << ((i29 * 7) + 6)) - 1;
                                }
                            } else {
                                i29++;
                                i11 = i6;
                                i15 = i5;
                            }
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            break;
                        }
                        int i31 = (int) j;
                        int[] iArr6 = cq6Var.a0;
                        if (i24 != 0) {
                            i31 += iArr6[i24 - 1];
                        }
                        iArr6[i24] = i31;
                        i25 += i31;
                        i24++;
                        i26 = i7;
                        i11 = i6;
                        i15 = i5;
                        b3 = b2;
                    }
                }
            }
            b = 2;
            i4 = 0;
            byte[] bArr8 = h48Var2.a;
            cq6Var.W = cq6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + cq6Var.T;
            cq6Var.d0 = (bq6Var3.f == 1 || (i == 163 && (h48Var2.a[b] & 128) == 128)) ? 1 : i4;
            cq6Var.V = b;
            cq6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = cq6Var.Y;
                if (i32 >= cq6Var.Z) {
                    cq6Var.V = (byte) 0;
                    return;
                } else {
                    cq6Var.i(bq6Var3, ((cq6Var.Y * bq6Var3.g) / 1000) + cq6Var.W, cq6Var.d0, cq6Var.r(ec3Var, bq6Var3, cq6Var.a0[i32], false), 0);
                    cq6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = cq6Var.Y;
                if (i33 >= cq6Var.Z) {
                    return;
                }
                int[] iArr7 = cq6Var.a0;
                iArr7[i33] = cq6Var.r(ec3Var, bq6Var3, iArr7[i33], true);
                cq6Var.Y++;
            }
        }
    }

    @Override // jj2
    public final boolean d1() {
        return true;
    }

    @Override // ib9
    public final boolean e(float f, float f2, int i, View view) {
        hj4 hj4Var = (hj4) this.a;
        if (view instanceof qia) {
            hj4Var.f(((qia) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof tia) {
            hj4Var.f(((tia) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof mia) {
            hj4Var.f(((mia) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof dx2) {
            hj4Var.f(((dx2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof hh3) {
            if (!hj4Var.s0.R()) {
                hh3 hh3Var = (hh3) view;
                if (hh3Var.X(f)) {
                    hj4Var.m0.C(hh3Var);
                    return true;
                }
            }
            hj4Var.f(((hh3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // ib9
    public final void g() {
        ((hj4) this.a).m0.finish();
    }

    @Override // gb6
    public final void g0(int i, int i2) {
        ((vb9) this.a).p(i, i2);
    }

    @Override // u2a
    public final CharSequence getContentDescription() {
        qn4 qn4Var = (qn4) this.a;
        float f = qn4Var.b;
        return String.valueOf(Math.round((qn4Var.a.getProgress() * (qn4Var.c - f)) + f));
    }

    @Override // jj2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // ib9
    public final void h(float f) {
        ((hj4) this.a).m0.v(f);
    }

    @Override // u2a
    public final int h0() {
        return 0;
    }

    public final SparseIntArray i(long j) {
        return (SparseIntArray) ((bm6) this.a).f(j);
    }

    public final i3b j() {
        Object objectVolatile = jy.a.getObjectVolatile((k3b) this.a, k3b.e);
        if (objectVolatile == opg.a) {
            objectVolatile = null;
        }
        return (i3b) objectVolatile;
    }

    @Override // gd1
    public final long j0() {
        return ((oh8) this.a).getCaptionsTrimStart();
    }

    public final StringBuilder k() {
        x1 x1Var = (x1) this.a;
        if (!(x1Var instanceof e48)) {
            return null;
        }
        StringBuilder sb = ((e48) x1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public final void l(int i, long j) {
        cq6 cq6Var = (cq6) this.a;
        if (i == 136) {
            cq6Var.h(i);
            cq6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            cq6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            cq6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            cq6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (cq6Var.C) {
                return;
            }
            cq6Var.g(i);
            if (cq6Var.K == -1) {
                cq6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (cq6Var.C) {
                return;
            }
            cq6Var.g(i);
            if (cq6Var.J == -1) {
                cq6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw k48.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw k48.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            cq6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            cq6Var.h(i);
            cq6Var.B.e = j;
            return;
        }
        switch (i) {
            case ws7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    cq6Var.h(i);
                    cq6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    cq6Var.h(i);
                    cq6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    cq6Var.h(i);
                    cq6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    cq6Var.h(i);
                    cq6Var.B.f = -1;
                    return;
                } else {
                    cq6Var.h(i);
                    cq6Var.B.f = 5;
                    return;
                }
            case ws7.h2 /* 152 */:
                cq6Var.k(i).d = j == 1;
                return;
            case ws7.k2 /* 155 */:
                cq6Var.X = cq6Var.p(j);
                return;
            case ws7.o2 /* 159 */:
                cq6Var.h(i);
                cq6Var.B.Q = (int) j;
                return;
            case ws7.F2 /* 176 */:
                cq6Var.h(i);
                cq6Var.B.o = (int) j;
                return;
            case ws7.I2 /* 179 */:
                if (cq6Var.C) {
                    return;
                }
                cq6Var.g(i);
                cq6Var.H = cq6Var.p(j);
                return;
            case ws7.P2 /* 186 */:
                cq6Var.h(i);
                cq6Var.B.p = (int) j;
                return;
            case 215:
                cq6Var.h(i);
                cq6Var.B.d = (int) j;
                return;
            case ws7.H3 /* 231 */:
                cq6Var.T = cq6Var.p(j);
                return;
            case ws7.N3 /* 238 */:
                cq6Var.e0 = (int) j;
                return;
            case ws7.V3 /* 247 */:
                if (cq6Var.C) {
                    return;
                }
                cq6Var.g(i);
                cq6Var.I = (int) j;
                return;
            case ws7.Z3 /* 251 */:
                cq6Var.f0 = true;
                return;
            case 16871:
                cq6Var.h(i);
                cq6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw k48.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw k48.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw k48.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw k48.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw k48.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                cq6Var.E = j + cq6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                cq6Var.h(i);
                if (i3 == 0) {
                    cq6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    cq6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    cq6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        cq6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                cq6Var.h(i);
                cq6Var.B.r = (int) j;
                return;
            case 21682:
                cq6Var.h(i);
                cq6Var.B.t = (int) j;
                return;
            case 21690:
                cq6Var.h(i);
                cq6Var.B.s = (int) j;
                return;
            case 21930:
                cq6Var.h(i);
                cq6Var.B.a0 = j == 1;
                return;
            case 21938:
                cq6Var.h(i);
                cq6Var.B.q = (int) j;
                return;
            case 21998:
                cq6Var.h(i);
                cq6Var.B.h = (int) j;
                return;
            case 22186:
                cq6Var.h(i);
                cq6Var.B.U = j;
                return;
            case 22203:
                cq6Var.h(i);
                cq6Var.B.V = j;
                return;
            case 25188:
                cq6Var.h(i);
                cq6Var.B.R = (int) j;
                return;
            case 30114:
                cq6Var.g0 = j;
                return;
            case 30321:
                cq6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    cq6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    cq6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    cq6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        cq6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                cq6Var.h(i);
                cq6Var.B.g = (int) j;
                return;
            case 2807729:
                cq6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        cq6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            cq6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                cq6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        cq6Var.h(i);
                        int j2 = jm2.j((int) j);
                        if (j2 != -1) {
                            cq6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        cq6Var.h(i);
                        int i6 = jm2.i((int) j);
                        if (i6 != -1) {
                            cq6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        cq6Var.h(i);
                        cq6Var.B.D = (int) j;
                        return;
                    case 21949:
                        cq6Var.h(i);
                        cq6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // gd1
    public final void l0(md1 md1Var) {
        ((oh8) this.a).U(md1Var);
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        hr5 hr5Var = (hr5) this.a;
        e eVar = hr5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (s12Var = hr5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            s12Var.X(i);
            if (i == 0) {
                hr5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = s12Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = hr5Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            gba gbaVar = new gba();
            arrayList.add(gbaVar);
            if (obj instanceof ds6) {
                ds6 ds6Var = (ds6) obj;
                String str = ds6Var.h;
                if (str != null) {
                    gbaVar.c = str;
                } else {
                    gbaVar.c = ds6Var.I;
                }
                gbaVar.e = ds6Var.c;
                gbaVar.f = ds6Var.g;
                gbaVar.k = ds6Var.s;
                gbaVar.p = ds6Var.d();
                gbaVar.o = ds6Var.b;
                gbaVar.z = ds6Var.m;
                gbaVar.q = true;
                CharSequence charSequence = ds6Var.a;
                gbaVar.d = charSequence != null ? charSequence.toString() : null;
                gbaVar.i = ds6Var.n;
                gbaVar.j = ds6Var.r;
                gbaVar.h = ds6Var.x;
                dbd dbdVar = ds6Var.S;
                gbaVar.v = dbdVar;
                z5 = dbdVar instanceof fbd;
            } else if (obj instanceof hs6) {
                hs6 hs6Var = (hs6) obj;
                String str2 = hs6Var.h;
                if (str2 != null) {
                    gbaVar.c = str2;
                } else {
                    gbaVar.l = hs6Var;
                }
                gbaVar.e = hs6Var.c;
                gbaVar.f = hs6Var.g;
                gbaVar.k = hs6Var.s;
                CharSequence charSequence2 = hs6Var.I;
                gbaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                gbaVar.i = hs6Var.n;
                gbaVar.j = hs6Var.r;
                gbaVar.h = hs6Var.x;
                pmb pmbVar = hs6Var.N;
                if (pmbVar != null && hs6Var.H) {
                    gbaVar.m = pmbVar;
                    gbaVar.n = hs6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        hr5Var.e(arrayList, z5);
        if (i != 8) {
            hr5Var.c.V(true);
        }
    }

    @Override // jj2
    public final void m(View view, float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        jn6.n(view, f, f2);
        jn6Var.m(false, true, f);
        pm.i3(jn6Var.L, 450L);
        View view2 = jn6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        jn6Var.S = null;
        jn6Var.invalidate();
        jn6Var.U.a(false, true);
    }

    @Override // u2a
    public final void n(boolean z, float f) {
        qn4 qn4Var = (qn4) this.a;
        float f2 = qn4Var.b;
        float A = of4.A(qn4Var.c, f2, f, f2);
        qn4Var.d = A;
        if (z) {
            gp gpVar = qn4Var.e;
            gpVar.getClass();
            gpVar.c(null, A);
        }
        qn4Var.invalidate();
    }

    @Override // m12
    public final void n0() {
        ((hr5) this.a).q();
    }

    @Override // gd1
    public final void o(boolean z) {
        oh8 oh8Var = (oh8) this.a;
        PhotoViewer photoViewer = oh8Var.Y1;
        bof bofVar = photoViewer.J2;
        if (bofVar != null) {
            if (z) {
                if (bofVar.c0()) {
                    oh8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                    return;
                }
                return;
            }
            if (oh8Var.X1) {
                oh8Var.X1 = false;
                if (photoViewer.K2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }

    @Override // jj2
    public final void q(View view, float f, float f2) {
        jn6 jn6Var = (jn6) this.a;
        jn6.n(view, f, f2);
        jn6Var.m(false, true, f);
        pm.i3(jn6Var.L, 450L);
        jn6Var.S = null;
        jn6Var.invalidate();
        jn6Var.U.a(false, true);
    }

    public final void r(il6 il6Var) {
        sl6 sl6Var = (sl6) this.a;
        boolean z = true;
        sl6Var.R = true;
        tl6 tl6Var = sl6Var.n0;
        tl6Var.N = false;
        tl6Var.R1(0, false);
        if (pm.P1()) {
            boolean z2 = tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = tl6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            ql6 ql6Var = sl6Var.a;
            if (ql6Var != null && "888".equals(ql6Var.getText().toString())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (tl6Var.w) {
                tl6Var.r.clear();
                if (!z2) {
                    tl6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    tl6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    tl6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    tl6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!tl6Var.r.isEmpty()) {
                    SharedPreferences g1 = gg7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !tl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !tl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            tl6Var.getParentActivity().requestPermissions((String[]) tl6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    alertDialog$Builder.j(rf6.M0(2131751694, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    bf bfVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        bfVar.X = rf6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        bfVar.X = rf6.M0(2131754228, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        bfVar.X = rf6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = ave.F5;
                    alertDialog$Builder.l(i2, 46, ave.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    tl6Var.h = tl6Var.showDialog(bfVar);
                    sl6Var.R = true;
                    return;
                }
            }
            z = true;
        }
        rl6 rl6Var = new rl6((byte) 0, this, il6Var);
        int i4 = il6.J;
        il6Var.h.b.a(z, z);
        pm.i3(rl6Var, 400L);
    }

    @Override // gd1
    public final FrameLayout s() {
        return ((oh8) this.a).Y1.i0;
    }

    @Override // gd1
    public final void s0(long j) {
        e84 e84Var;
        PhotoViewer photoViewer = ((oh8) this.a).Y1;
        bof bofVar = photoViewer.J2;
        if (bofVar == null || (e84Var = bofVar.d) == null || !e84Var.c0()) {
            return;
        }
        photoViewer.J2.o0(j);
    }

    public final void t(oz6 oz6Var, ty6 ty6Var, ArrayList arrayList) {
        t45 t45Var = (t45) this.a;
        if (oz6Var != t45Var.y || ty6Var == null) {
            if (oz6Var == t45Var.e) {
                if (ty6Var != null) {
                    t45Var.n(t45Var.d, ty6Var);
                }
                t45Var.d.n(arrayList);
                return;
            }
            return;
        }
        wz6 wz6Var = t45Var.x.a;
        String d = ty6Var.d();
        xz6 xz6Var = new xz6(wz6Var, d, t45Var.b(wz6Var, d), false);
        xz6Var.i(ty6Var);
        if (t45Var.d != xz6Var) {
            t45Var.h(t45Var, xz6Var, t45Var.y, 3, t45Var.x, arrayList);
            t45Var.x = null;
            t45Var.y = null;
        }
    }

    @Override // gd1
    public final wue u() {
        return ((oh8) this.a).v1;
    }

    @Override // u9
    public final void v(Object obj) {
        t9 t9Var = (t9) obj;
        os4 os4Var = (os4) this.a;
        ks4 ks4Var = (ks4) os4Var.F.pollFirst();
        if (ks4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ks4Var.a;
        int i = ks4Var.b;
        mr4 s = os4Var.c.s(str);
        if (s != null) {
            s.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // gd1
    public final void v0(p54 p54Var) {
        ((oh8) this.a).m0(p54Var);
    }

    @Override // gd1
    public final md1 w() {
        return ((oh8) this.a).W();
    }

    @Override // m12
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    @Override // ow7
    public final void x0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        jk4 jk4Var = (jk4) this.a;
        Handler handler = jk4Var.E0;
        bt3 bt3Var = jk4Var.F0;
        handler.removeCallbacks(bt3Var);
        TextView textView = jk4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(bt3Var, 2000L);
    }

    @Override // gb6
    public final void z(int i, int i2) {
        ((vb9) this.a).j(i, i2);
    }

    @Override // jj2
    public final void c0() {
    }

    @Override // cz9
    public final void f() {
    }

    @Override // jj2
    public final void i0() {
    }

    @Override // u2a
    public final void y() {
    }

    public /* synthetic */ b93(Object obj) {
        this.a = obj;
    }

    @Override // m12
    public final void I0(Object obj) {
    }

    @Override // m12
    public final void V(s8d s8dVar) {
    }

    public b93(Context context, wx4 wx4Var) {
        this.a = new vx4(context, wx4Var);
    }

    @Override // jj2
    public final void J(float f, float f2) {
    }

    @Override // jj2
    public final void p(float f, float f2) {
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
