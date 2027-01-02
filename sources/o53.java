// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o53 implements zm4, yt7, qn3, yv2, r79, ky9, do4, u9, el5, dc5, d96, z02, mnf, ad1, pre, al5, ib9, r50 {
    public final /* synthetic */ byte a;
    public Object b;

    public o53(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new ArrayList();
                break;
            default:
                this.b = new xj6();
                break;
        }
    }

    @Override // ad1
    public final long A() {
        return ((ue8) this.b).getCaptionsTrimEnd();
    }

    @Override // do4
    public final Cursor B(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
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

    @Override // yv2
    public final void C(dsb dsbVar) {
        wy3 wy3Var = (wy3) this.b;
        e eVar = wy3Var.l1;
        if (eVar instanceof ku1) {
            ((ku1) eVar).Jb(dsbVar);
        }
        wy3Var.C0();
        wy3Var.dismiss();
    }

    @Override // ad1
    public final long D() {
        return ((ue8) this.b).getCaptionsTrimStart();
    }

    @Override // yt7
    public final void D1(Object obj) {
        switch (this.a) {
            case 3:
                r46 r46Var = (r46) obj;
                kg3 kg3Var = (kg3) this.b;
                if (r46Var != null && kg3Var.v0) {
                    zi4.f(kg3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    break;
                }
                break;
            default:
                CharSequence charSequence = (CharSequence) obj;
                pi4 pi4Var = (pi4) this.b;
                Handler handler = pi4Var.E0;
                zq3 zq3Var = pi4Var.F0;
                handler.removeCallbacks(zq3Var);
                TextView textView = pi4Var.K0;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                handler.postDelayed(zq3Var, 2000L);
                break;
        }
    }

    @Override // ad1
    public final void E(gd1 gd1Var) {
        ((ue8) this.b).U(gd1Var);
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        w8d f;
        if (!yhf.h(yhf.w0).p() || !n57.T2(dsbVar) || (f = yhf.h(yhf.w0).f()) == null) {
            return null;
        }
        Long i = hif.i(f);
        return Boolean.valueOf(dsbVar != null && (i == null || i.longValue() != dsbVar.id));
    }

    @Override // r50
    public final void G() {
        q64 q64Var = ((jo6) this.b).b0;
        if (q64Var != null) {
            q64Var.a.m0 = true;
        }
    }

    @Override // ky9
    public final int G0() {
        byte b = this.a;
        return 0;
    }

    @Override // u9
    public final void H(Object obj) {
        t9 t9Var = (t9) obj;
        uq4 uq4Var = (uq4) this.b;
        qq4 qq4Var = (qq4) uq4Var.F.pollFirst();
        if (qq4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = qq4Var.a;
        int i = qq4Var.b;
        sp4 z = uq4Var.c.z(str);
        if (z != null) {
            z.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // z02
    public final void J(o1 o1Var) {
        o1Var.run();
    }

    @Override // r50
    public final void J0() {
        ((jo6) this.b).o1 = true;
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    @Override // ib9
    public final void L() {
        te8 te8Var = (te8) this.b;
        te8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new x46(te8Var, (byte) 7)).setInterpolator(q33.h);
    }

    @Override // ky9
    public final void M() {
        byte b = this.a;
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return yhf.h(yhf.w0).p() && n57.T2(dsbVar);
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    @Override // ad1
    public final void O(long j) {
        m64 m64Var;
        PhotoViewer photoViewer = ((ue8) this.b).Y1;
        aof aofVar = photoViewer.J2;
        if (aofVar == null || (m64Var = aofVar.d) == null || !m64Var.c0()) {
            return;
        }
        photoViewer.J2.o0(j);
    }

    @Override // z02
    public final void O0() {
        ((jp5) this.b).q();
    }

    @Override // d96
    public final void P(int i, int i2) {
        ((d89) this.b).q(i, i2);
    }

    @Override // r50
    public final void P0(hjh hjhVar) {
        xy6 xy6Var = ((jo6) this.b).e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new i50(xy6Var, hjhVar, (byte) 0));
        }
    }

    @Override // yv2
    public final boolean Q(int i) {
        e eVar = ((wy3) this.b).l1;
        if (!(eVar instanceof ku1) || !((ku1) eVar).U4()) {
            return false;
        }
        if (yhf.h(yhf.w0).p()) {
            return true;
        }
        return ((ku1) eVar).l() != null && hif.D(((ku1) eVar).l());
    }

    @Override // ad1
    public final void R(y34 y34Var) {
        ((ue8) this.b).m0(y34Var);
    }

    @Override // d96
    public final void S(int i, int i2) {
        ((d89) this.b).o(i, i2, null);
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f12 f12Var;
        jp5 jp5Var = (jp5) this.b;
        e eVar = jp5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (f12Var = jp5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            f12Var.X(i);
            if (i == 0) {
                jp5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = f12Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = jp5Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            t6a t6aVar = new t6a();
            arrayList.add(t6aVar);
            if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                String str = vp6Var.h;
                if (str != null) {
                    t6aVar.c = str;
                } else {
                    t6aVar.c = vp6Var.I;
                }
                t6aVar.e = vp6Var.c;
                t6aVar.f = vp6Var.g;
                t6aVar.k = vp6Var.s;
                t6aVar.p = vp6Var.d();
                t6aVar.o = vp6Var.b;
                t6aVar.z = vp6Var.m;
                t6aVar.q = true;
                CharSequence charSequence = vp6Var.a;
                t6aVar.d = charSequence != null ? charSequence.toString() : null;
                t6aVar.i = vp6Var.n;
                t6aVar.j = vp6Var.r;
                t6aVar.h = vp6Var.x;
                hbd hbdVar = vp6Var.S;
                t6aVar.v = hbdVar;
                z5 = hbdVar instanceof jbd;
            } else if (obj instanceof zp6) {
                zp6 zp6Var = (zp6) obj;
                String str2 = zp6Var.h;
                if (str2 != null) {
                    t6aVar.c = str2;
                } else {
                    t6aVar.l = zp6Var;
                }
                t6aVar.e = zp6Var.c;
                t6aVar.f = zp6Var.g;
                t6aVar.k = zp6Var.s;
                CharSequence charSequence2 = zp6Var.I;
                t6aVar.d = charSequence2 != null ? charSequence2.toString() : null;
                t6aVar.i = zp6Var.n;
                t6aVar.j = zp6Var.r;
                t6aVar.h = zp6Var.x;
                ghb ghbVar = zp6Var.N;
                if (ghbVar != null && zp6Var.H) {
                    t6aVar.m = ghbVar;
                    t6aVar.n = zp6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        jp5Var.e(arrayList, z5);
        if (i != 8) {
            jp5Var.c.V(true);
        }
    }

    public final void Z(StringBuilder sb, Iterator it) {
        se3 se3Var = (se3) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(se3.w0(entry.getKey()));
            sb.append("=");
            sb.append(se3.w0(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) se3Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(se3.w0(entry2.getKey()));
                sb.append("=");
                sb.append(se3.w0(entry2.getValue()));
            }
        }
    }

    @Override // yv2
    public final long a() {
        return 0L;
    }

    public final SparseIntArray a0(long j) {
        return (SparseIntArray) ((xj6) this.b).f(j);
    }

    @Override // ib9
    public final void a1() {
        te8 te8Var = (te8) this.b;
        te8Var.b.a.o();
        te8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = te8Var.O;
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.h2(true, true);
    }

    @Override // yv2
    public final boolean b() {
        return false;
    }

    public final void b0(gx6 gx6Var, lw6 lw6Var, ArrayList arrayList) {
        x25 x25Var = (x25) this.b;
        if (gx6Var != x25Var.y || lw6Var == null) {
            if (gx6Var == x25Var.e) {
                if (lw6Var != null) {
                    x25Var.n(x25Var.d, lw6Var);
                }
                x25Var.d.n(arrayList);
                return;
            }
            return;
        }
        px6 px6Var = x25Var.x.a;
        String d = lw6Var.d();
        qx6 qx6Var = new qx6(px6Var, d, x25Var.b(px6Var, d), false);
        qx6Var.i(lw6Var);
        if (x25Var.d != qx6Var) {
            x25Var.h(x25Var, qx6Var, x25Var.y, 3, x25Var.x, arrayList);
            x25Var.x = null;
            x25Var.y = null;
        }
    }

    @Override // yv2
    public final n57 b1() {
        return null;
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    @Override // ad1
    public final void c(boolean z) {
        ue8 ue8Var = (ue8) this.b;
        PhotoViewer photoViewer = ue8Var.Y1;
        aof aofVar = photoViewer.J2;
        if (aofVar != null) {
            if (z) {
                if (aofVar.c0()) {
                    ue8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                    return;
                }
                return;
            }
            if (ue8Var.X1) {
                ue8Var.X1 = false;
                if (photoViewer.K2 || photoViewer.U0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // do4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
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

    @Override // r50
    public final void d(int i) {
        dk6 dk6Var;
        jo6 jo6Var = (jo6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (dk6Var = jo6Var.g1) != null) {
            dk6Var.d(i);
        }
        xy6 xy6Var = jo6Var.e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new ze((Object) xy6Var, i, (byte) 5));
        }
    }

    @Override // z02
    public final void d1() {
        pm.x1(((jp5) this.b).a.getFragmentView().findFocus());
    }

    @Override // ad1
    public final FrameLayout e() {
        return ((ue8) this.b).Y1.i0;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e0(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        cw4 cw4Var;
        boolean z2;
        bw4 bw4Var = (bw4) this.b;
        int i = bw4.w;
        cw4 cw4Var2 = bw4Var.f;
        c1 c1Var = bw4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = bw4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            bw4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & jq7.d4;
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
            if (bw4Var.g != null && cw4Var2.a()) {
                boolean hasMessages = c1Var.hasMessages(3);
                if (hasMessages) {
                    c1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = bw4Var.m;
                if (motionEvent4 != null && (motionEvent3 = bw4Var.n) != null && hasMessages && bw4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < bw4Var.b) {
                        bw4Var.o = true;
                        z = bw4Var.g.onDoubleTap(bw4Var.m) | bw4Var.g.onDoubleTapEvent(motionEvent);
                        bw4Var.p = f4;
                        bw4Var.r = f4;
                        bw4Var.q = f5;
                        bw4Var.s = f5;
                        motionEvent2 = bw4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        bw4Var.m = MotionEvent.obtain(motionEvent);
                        bw4Var.k = true;
                        bw4Var.l = true;
                        bw4Var.h = true;
                        bw4Var.j = false;
                        bw4Var.i = false;
                        if (bw4Var.t) {
                            c1Var.removeMessages(2);
                            c1Var.sendEmptyMessageAtTime(2, bw4Var.m.getDownTime() + i + bw4Var.u);
                        }
                        c1Var.sendEmptyMessageAtTime(1, bw4Var.m.getDownTime() + i);
                        return z | cw4Var2.onDown(motionEvent);
                    }
                }
                c1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            bw4Var.p = f4;
            bw4Var.r = f4;
            bw4Var.q = f5;
            bw4Var.s = f5;
            motionEvent2 = bw4Var.m;
            if (motionEvent2 != null) {
            }
            bw4Var.m = MotionEvent.obtain(motionEvent);
            bw4Var.k = true;
            bw4Var.l = true;
            bw4Var.h = true;
            bw4Var.j = false;
            bw4Var.i = false;
            if (bw4Var.t) {
            }
            c1Var.sendEmptyMessageAtTime(1, bw4Var.m.getDownTime() + i);
            return z | cw4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            bw4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (bw4Var.o) {
                onFling = bw4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (bw4Var.j) {
                    c1Var.removeMessages(3);
                    bw4Var.j = false;
                } else if (bw4Var.k) {
                    boolean onSingleTapUp = cw4Var2.onSingleTapUp(motionEvent);
                    if (bw4Var.i && (cw4Var = bw4Var.g) != null) {
                        cw4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = bw4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, bw4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > bw4Var.c || Math.abs(xVelocity) > bw4Var.c) {
                        onFling = cw4Var2.onFling(bw4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = bw4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            bw4Var.n = obtain;
            VelocityTracker velocityTracker3 = bw4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                bw4Var.v = null;
            }
            bw4Var.o = false;
            bw4Var.i = false;
            c1Var.removeMessages(1);
            c1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                bw4Var.v.recycle();
                bw4Var.v = null;
                bw4Var.o = false;
                bw4Var.h = false;
                bw4Var.k = false;
                bw4Var.l = false;
                bw4Var.i = false;
                if (bw4Var.j) {
                    bw4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                bw4Var.p = f4;
                bw4Var.r = f4;
                bw4Var.q = f5;
                bw4Var.s = f5;
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                bw4Var.o = false;
                bw4Var.k = false;
                bw4Var.l = false;
                bw4Var.i = false;
                if (bw4Var.j) {
                    bw4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                bw4Var.p = f4;
                bw4Var.r = f4;
                bw4Var.q = f5;
                bw4Var.s = f5;
                bw4Var.v.computeCurrentVelocity(1000, bw4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = bw4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = bw4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((bw4Var.v.getYVelocity(pointerId3) * yVelocity2) + (bw4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            bw4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!bw4Var.j) {
            float f6 = bw4Var.p - f4;
            float f7 = bw4Var.q - f5;
            if (bw4Var.o) {
                return bw4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (bw4Var.k) {
                int i5 = (int) (f4 - bw4Var.r);
                int i6 = (int) (f5 - bw4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > bw4Var.a) {
                    z2 = cw4Var2.onScroll(bw4Var.m, motionEvent, f6, f7);
                    bw4Var.p = f4;
                    bw4Var.q = f5;
                    bw4Var.k = false;
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    c1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > bw4Var.a) {
                    bw4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = cw4Var2.onScroll(bw4Var.m, motionEvent, f6, f7);
                bw4Var.p = f4;
                bw4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // yv2
    public final boolean f() {
        e eVar = ((wy3) this.b).l1;
        if (eVar instanceof ku1) {
            return ((ku1) eVar).f8();
        }
        return false;
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, View view) {
        oh4 oh4Var = (oh4) this.b;
        if (view instanceof aea) {
            oh4Var.f(((aea) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof dea) {
            oh4Var.f(((dea) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof wda) {
            oh4Var.f(((wda) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof ew2) {
            oh4Var.f(((ew2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof fg3) {
            if (!oh4Var.s0.r()) {
                fg3 fg3Var = (fg3) view;
                if (fg3Var.V(f)) {
                    oh4Var.m0.m(fg3Var);
                    return true;
                }
            }
            oh4Var.f(((fg3) view).getMessage(), view, 0);
        }
        return true;
    }

    public final void g0(GroupCallMessage groupCallMessage) {
        vb5 vb5Var = (vb5) this.b;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if ((R instanceof ProfileActivity) && ((ProfileActivity) R).a() == groupCallMessage.fromId) {
            vb5Var.dismiss();
            return;
        }
        int B0 = vb5Var.B0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z = true;
        if (groupCallMessage.fromId == yhf.h(vb5Var.m1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (B0 > 0 && B0 != Integer.MAX_VALUE) {
            z = false;
        }
        R.presentFragment(profileActivity, false, z);
        vb5Var.dismiss();
    }

    @Override // yv2
    public final boolean g1() {
        return false;
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 10:
                wl4 wl4Var = (wl4) this.b;
                float f = wl4Var.b;
                return String.valueOf(Math.round((wl4Var.a.getProgress() * (wl4Var.c - f)) + f));
            default:
                return " ";
        }
    }

    @Override // r79
    public final void h() {
        ((oh4) this.b).m0.finish();
    }

    @Override // ib9
    public final boolean h0() {
        return true;
    }

    @Override // ad1
    public final ave i() {
        return ((ue8) this.b).v1;
    }

    public final void i0() {
        cla claVar = (cla) this.b;
        claVar.getClass();
        try {
            ptg ptgVar = (ptg) claVar.b;
            Parcel R = ptgVar.R();
            int i = aug.a;
            R.writeInt(0);
            ptgVar.V(R, 2);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // r50
    public final void i1() {
        q64 q64Var = ((jo6) this.b).b0;
        if (q64Var != null) {
            q64Var.a();
        }
    }

    @Override // r50
    public final void j(boolean z) {
        xy6 xy6Var = ((jo6) this.b).e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new xhf(xy6Var, z, (byte) 3));
        }
    }

    public final void j0() {
        cla claVar = (cla) this.b;
        claVar.getClass();
        try {
            ptg ptgVar = (ptg) claVar.b;
            Parcel R = ptgVar.R();
            int i = aug.a;
            R.writeInt(0);
            ptgVar.V(R, 3);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // r50
    public final void k(long j) {
        jo6 jo6Var = (jo6) this.b;
        jo6Var.r1 = true;
        xy6 xy6Var = jo6Var.e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new uu((Object) xy6Var, j, (byte) 2));
        }
    }

    public final void k0() {
        cla claVar = (cla) this.b;
        claVar.getClass();
        try {
            ptg ptgVar = (ptg) claVar.b;
            Parcel R = ptgVar.R();
            int i = aug.a;
            R.writeInt(0);
            ptgVar.V(R, 1);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // d96
    public final void l(int i, int i2) {
        ((d89) this.b).j(i, i2);
    }

    @Override // r79
    public final void m(float f) {
        ((oh4) this.b).m0.j(f);
    }

    @Override // r50
    public final void m0(hjh hjhVar) {
        xy6 xy6Var = ((jo6) this.b).e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new i50(xy6Var, hjhVar, (byte) 1));
        }
    }

    @Override // ky9
    public final void n(boolean z, float f) {
        switch (this.a) {
            case 10:
                wl4 wl4Var = (wl4) this.b;
                float f2 = wl4Var.b;
                float A = vd4.A(wl4Var.c, f2, f, f2);
                wl4Var.d = A;
                if (z) {
                    gp gpVar = wl4Var.e;
                    gpVar.getClass();
                    gpVar.c(null, A);
                }
                wl4Var.invalidate();
                break;
            default:
                v96 v96Var = (v96) this.b;
                x96 x96Var = v96Var.H;
                int round = Math.round(f * 100.0f);
                if (round != a3i.c()) {
                    a3i.g = s3i.b(round, 0, 100);
                    a3i.k();
                    a3i.d(false);
                    x96Var.j0();
                    ArrayList arrayList = x96Var.s;
                    if (arrayList.isEmpty()) {
                        x96Var.i0();
                    } else if (arrayList.size() >= 2) {
                        arrayList.set(1, new r96(2, 0, 0, 0, a3i.c() <= 0 ? md6.M0(2131748507, null) : a3i.c() >= 100 ? md6.M0(2131748506, null) : md6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(a3i.c())))));
                        x96Var.d.g(1);
                    }
                    if (round <= 0 || round >= 100) {
                        try {
                            v96Var.performHapticFeedback(3, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    public final ArrayList n0(int i, int i2, int i3, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.b;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        int size = arrayList3.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList3.get(i4);
            i4++;
            int[] iArr = (int[]) obj;
            if (!z || iArr[2] != 0) {
                if (i3 != 0) {
                    if (iArr[2] <= i3) {
                        arrayList.add(iArr);
                        arrayList2.remove(iArr);
                    }
                } else if (iArr[0] == i) {
                    if (i2 != 0 && iArr[1] != i2) {
                    }
                    arrayList.add(iArr);
                    arrayList2.remove(iArr);
                }
            }
        }
        return arrayList;
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
        xtb xtbVar;
        wy3 wy3Var = (wy3) this.b;
        if (dsbVar == null) {
            xtbVar = new aub();
        } else {
            ytb ytbVar = new ytb();
            ytbVar.document_id = dsbVar.id;
            xtbVar = ytbVar;
        }
        w8d f = yhf.h(yhf.w0).f();
        Object aubVar = f == null ? new aub() : f.emoji_status;
        rd7.w1(wy3Var.a).A5(xtbVar, null);
        yw3 yw3Var = new yw3(this, aubVar, (byte) 1);
        if (dsbVar != null) {
            new d41((FrameLayout) wy3Var.b, wy3Var.K0).r(dsbVar, md6.M0(2131745068, null), md6.M0(2131743236, null), yw3Var).j();
            return;
        }
        o31 o31Var = new o31(wy3Var.getContext(), wy3Var.K0);
        o31Var.b.setText(md6.M0(2131745818, null));
        o31Var.a.setImageResource(R.drawable.msg_settings_premium);
        u31 u31Var = new u31(wy3Var.K0, wy3Var.getContext(), true);
        u31Var.b = yw3Var;
        o31Var.setButton(u31Var);
        w31.f((FrameLayout) wy3Var.b, o31Var, 1500).j();
    }

    @Override // ad1
    public final gd1 o() {
        return ((ue8) this.b).W();
    }

    @Override // al5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((df6) this.b).m(location);
    }

    @Override // ad1
    public final gd1 p() {
        a06 a06Var = ((ue8) this.b).D0;
        for (int i = 0; i < a06Var.getChildCount(); i++) {
            if (a06Var.getChildAt(i) instanceof gd1) {
                return (gd1) a06Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // zm4
    public final Object q(an4 an4Var, iw2 iw2Var) {
        Object q = ((nf3) this.b).q(new h73(an4Var, (byte) 0), iw2Var);
        return q == dx2.a ? q : egf.a;
    }

    @Override // yv2
    public final bfc r() {
        return null;
    }

    @Override // ad1
    public final long s() {
        return ((ue8) this.b).getCaptionsVideoPosition();
    }

    @Override // r50
    public final void s0() {
        ((jo6) this.b).u();
    }

    @Override // z02
    public final boolean s2() {
        return false;
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boc u() {
        return null;
    }

    @Override // ib9
    public final void u1() {
        ((te8) this.b).x.setViewHidden(true);
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(n57.V(dsbVar));
        valueOf.setSpan(new pn(dsbVar, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pm.g(valueOf)) {
            wy3 wy3Var = (wy3) this.b;
            new d41((FrameLayout) wy3Var.b, wy3Var.K0).i(md6.M0(2131751107, null)).j();
        }
    }

    @Override // ad1
    public final FrameLayout w() {
        return (ue8) this.b;
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    @Override // r50
    public final void x() {
        ((jo6) this.b).q1 = true;
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // r50
    public final void x1(long j, int i, long j2) {
        xy6 xy6Var = ((jo6) this.b).e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new h50((Object) xy6Var, i, j, j2, (byte) 0));
        }
    }

    @Override // yv2
    public final boolean y() {
        return true;
    }

    @Override // r50
    public final void y0(Exception exc) {
        dog.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        xy6 xy6Var = ((jo6) this.b).e1;
        Handler handler = (Handler) xy6Var.b;
        if (handler != null) {
            handler.post(new f50(xy6Var, exc, (byte) 1));
        }
    }

    @Override // d96
    public final void z(int i, int i2) {
        ((d89) this.b).p(i, i2);
    }

    private final void c0() {
    }

    private final void d0() {
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // ib9
    public final void N() {
    }

    @Override // ib9
    public final void V() {
    }

    @Override // yv2
    public final void l0() {
    }

    @Override // yv2
    public final void m2() {
    }

    @Override // yv2
    public final void o0() {
    }

    @Override // yv2
    public final void R2(String str) {
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
    }

    @Override // yv2
    public final void V0(String str) {
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
    }

    @Override // yv2
    public final void Y(String str) {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
    }

    public /* synthetic */ o53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public o53(Context context, Uri uri) {
        this.a = (byte) 11;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public /* synthetic */ o53(byte b, boolean z) {
        this.a = b;
    }

    public o53(Context context, cw4 cw4Var) {
        this.a = (byte) 13;
        this.b = new bw4(context, cw4Var);
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
    }
}
