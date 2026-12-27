// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bl3 implements nda, w68, uga, jw4, u9, vv5, dle, va4, kn2, nme, df1, id1, rwa, q7, aq8 {
    public final /* synthetic */ byte a;
    public Object b;

    public bl3(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new te8(10);
                break;
            case 21:
                this.b = new Bundle();
                break;
            default:
                this.b = new ConcurrentHashMap(16);
                break;
        }
    }

    public static void S(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override // df1
    public final FrameLayout A() {
        return ((qub) this.b).s1;
    }

    @Override // df1
    public final krd B() {
        return ((qub) this.b).m1;
    }

    @Override // id1
    public final boolean C(String str, bd1 bd1Var) {
        return false;
    }

    @Override // id1
    public final void C0(xv7 xv7Var) {
        rh8 rh8Var = (rh8) this.b;
        if (!TextUtils.isEmpty(xv7Var.b)) {
            rh8Var.c0[0].setText(xv7Var.b);
        }
        if (!TextUtils.isEmpty(xv7Var.d)) {
            rh8Var.c0[1].setText(xv7Var.d);
        }
        if (!TextUtils.isEmpty(xv7Var.c)) {
            rh8Var.c0[2].setText(xv7Var.c);
        }
        int i = xv7Var.n;
        if (i != 0) {
            if (i == 1) {
                rh8Var.x = "male";
                rh8Var.c0[4].setText(qo6.M0(2131747073, null));
            } else if (i == 2) {
                rh8Var.x = "female";
                rh8Var.c0[4].setText(qo6.M0(2131747134, null));
            }
        }
        if (!TextUtils.isEmpty(xv7Var.m)) {
            String str = xv7Var.m;
            rh8Var.s = str;
            String str2 = (String) rh8Var.c1.get(str);
            if (str2 != null) {
                rh8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(xv7Var.l)) {
            String str3 = xv7Var.l;
            rh8Var.w = str3;
            String str4 = (String) rh8Var.c1.get(str3);
            if (str4 != null) {
                rh8Var.c0[6].setText(str4);
            }
        }
        int i2 = xv7Var.k;
        if (i2 <= 0 || xv7Var.j <= 0 || xv7Var.i <= 0) {
            return;
        }
        rh8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(xv7Var.j), Integer.valueOf(xv7Var.i)));
    }

    public final void D(c97 c97Var, h87 h87Var, ArrayList arrayList) {
        pb5 pb5Var = (pb5) this.b;
        if (c97Var != pb5Var.y || h87Var == null) {
            if (c97Var == pb5Var.e) {
                if (h87Var != null) {
                    pb5Var.n(pb5Var.d, h87Var);
                }
                pb5Var.d.n(arrayList);
                return;
            }
            return;
        }
        k97 k97Var = pb5Var.x.a;
        String d = h87Var.d();
        l97 l97Var = new l97(k97Var, d, pb5Var.b(k97Var, d), false);
        l97Var.i(h87Var);
        if (pb5Var.d != l97Var) {
            pb5Var.h(pb5Var, l97Var, pb5Var.y, 3, pb5Var.x, arrayList);
            pb5Var.x = null;
            pb5Var.y = null;
        }
    }

    @Override // df1
    public final jf1 E() {
        qub qubVar = (qub) this.b;
        qubVar.V1 = true;
        return qubVar.Y();
    }

    @Override // nda
    public final fv6 F() {
        return null;
    }

    @Override // kn2
    public final boolean G(float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        View view = null;
        nw6Var.S = null;
        int childCount = nw6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = nw6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || nw6Var.T.contains(view)) ? false : true;
    }

    @Override // nda
    public final fv6 H() {
        return null;
    }

    @Override // kn2
    public final boolean I(View view, float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        nw6.n(view, f, f2);
        an.r(nw6Var.L);
        nw6Var.setSkipDrawSelector(true);
        nw6Var.m(true, false, f);
        nw6Var.invalidate();
        nw6Var.U.a(true, true);
        return true;
    }

    @Override // nda
    public final boolean J(int i) {
        return i == ((dfa) this.b).h0;
    }

    @Override // df1
    public final void J0(long j) {
        td4 td4Var;
        bvb bvbVar = ((qub) this.b).M1;
        if (bvbVar != null) {
            rle rleVar = bvbVar.e;
            if (rleVar == null || ((td4Var = rleVar.d) != null && td4Var.c0())) {
                bvbVar.m(j);
            }
        }
    }

    @Override // kn2
    public final void K(View view, float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        nw6.n(view, f, f2);
        nw6Var.m(false, false, f);
        nw6Var.invalidate();
    }

    @Override // df1
    public final void K0(db4 db4Var) {
        ((qub) this.b).v0(db4Var);
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
        dfa dfaVar = (dfa) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            dfaVar.N.add(((mda) arrayList.get(i)).a);
        }
        ip3 ip3Var = dfaVar.Y;
        if (ip3Var != null) {
            ip3Var.d(dfaVar.H0 > 0, false);
        }
        dfaVar.f();
    }

    @Override // df1
    public final jf1 N() {
        od8 od8Var = ((qub) this.b).v0;
        for (int i = 0; i < od8Var.getChildCount(); i++) {
            if (od8Var.getChildAt(i) instanceof jf1) {
                return (jf1) od8Var.getChildAt(i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean P(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        m45 m45Var;
        boolean z2;
        l45 l45Var = (l45) this.b;
        int i = l45.w;
        m45 m45Var2 = l45Var.f;
        c1 c1Var = l45Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = l45Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            l45Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & e38.d4;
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
            if (l45Var.g != null && m45Var2.a()) {
                boolean hasMessages = c1Var.hasMessages(3);
                if (hasMessages) {
                    c1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = l45Var.m;
                if (motionEvent4 != null && (motionEvent3 = l45Var.n) != null && hasMessages && l45Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < l45Var.b) {
                        l45Var.o = true;
                        z = l45Var.g.onDoubleTap(l45Var.m) | l45Var.g.onDoubleTapEvent(motionEvent);
                        l45Var.p = f4;
                        l45Var.r = f4;
                        l45Var.q = f5;
                        l45Var.s = f5;
                        motionEvent2 = l45Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        l45Var.m = MotionEvent.obtain(motionEvent);
                        l45Var.k = true;
                        l45Var.l = true;
                        l45Var.h = true;
                        l45Var.j = false;
                        l45Var.i = false;
                        if (l45Var.t) {
                            c1Var.removeMessages(2);
                            c1Var.sendEmptyMessageAtTime(2, l45Var.m.getDownTime() + i + l45Var.u);
                        }
                        c1Var.sendEmptyMessageAtTime(1, l45Var.m.getDownTime() + i);
                        return z | m45Var2.onDown(motionEvent);
                    }
                }
                c1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            l45Var.p = f4;
            l45Var.r = f4;
            l45Var.q = f5;
            l45Var.s = f5;
            motionEvent2 = l45Var.m;
            if (motionEvent2 != null) {
            }
            l45Var.m = MotionEvent.obtain(motionEvent);
            l45Var.k = true;
            l45Var.l = true;
            l45Var.h = true;
            l45Var.j = false;
            l45Var.i = false;
            if (l45Var.t) {
            }
            c1Var.sendEmptyMessageAtTime(1, l45Var.m.getDownTime() + i);
            return z | m45Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            l45Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (l45Var.o) {
                onFling = l45Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (l45Var.j) {
                    c1Var.removeMessages(3);
                    l45Var.j = false;
                } else if (l45Var.k) {
                    boolean onSingleTapUp = m45Var2.onSingleTapUp(motionEvent);
                    if (l45Var.i && (m45Var = l45Var.g) != null) {
                        m45Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = l45Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, l45Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > l45Var.c || Math.abs(xVelocity) > l45Var.c) {
                        onFling = m45Var2.onFling(l45Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = l45Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            l45Var.n = obtain;
            VelocityTracker velocityTracker3 = l45Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                l45Var.v = null;
            }
            l45Var.o = false;
            l45Var.i = false;
            c1Var.removeMessages(1);
            c1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                l45Var.v.recycle();
                l45Var.v = null;
                l45Var.o = false;
                l45Var.h = false;
                l45Var.k = false;
                l45Var.l = false;
                l45Var.i = false;
                if (l45Var.j) {
                    l45Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                l45Var.p = f4;
                l45Var.r = f4;
                l45Var.q = f5;
                l45Var.s = f5;
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                l45Var.o = false;
                l45Var.k = false;
                l45Var.l = false;
                l45Var.i = false;
                if (l45Var.j) {
                    l45Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                l45Var.p = f4;
                l45Var.r = f4;
                l45Var.q = f5;
                l45Var.s = f5;
                l45Var.v.computeCurrentVelocity(1000, l45Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = l45Var.v.getXVelocity(pointerId2);
                float yVelocity2 = l45Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((l45Var.v.getYVelocity(pointerId3) * yVelocity2) + (l45Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            l45Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!l45Var.j) {
            float f6 = l45Var.p - f4;
            float f7 = l45Var.q - f5;
            if (l45Var.o) {
                return l45Var.g.onDoubleTapEvent(motionEvent);
            }
            if (l45Var.k) {
                int i5 = (int) (f4 - l45Var.r);
                int i6 = (int) (f5 - l45Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > l45Var.a) {
                    z2 = m45Var2.onScroll(l45Var.m, motionEvent, f6, f7);
                    l45Var.p = f4;
                    l45Var.q = f5;
                    l45Var.k = false;
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    c1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > l45Var.a) {
                    l45Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = m45Var2.onScroll(l45Var.m, motionEvent, f6, f7);
                l45Var.p = f4;
                l45Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // kn2
    public final boolean Q() {
        return true;
    }

    @Override // df1
    public final long R() {
        bvb bvbVar = ((qub) this.b).M1;
        if (bvbVar != null) {
            return bvbVar.getCurrentPosition();
        }
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r3.N(r9);
        r8 = r3.b;
        r3.O(6);
        r9 = r3.z();
        r10 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r1 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if ((r17.h() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        rmf.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.e(r6, 10, r9, false);
        r6 = new yx5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mt7 T(pg3 pg3Var, wx5 wx5Var, int i) {
        int i2;
        long j = pg3Var.c;
        te8 te8Var = (te8) this.b;
        int i3 = 0;
        mt7 mt7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = te8Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    pg3Var.e(te8Var.a, i6 - i7, i7, false);
                    te8Var.N(i5);
                    te8Var.M(i6);
                    if (te8Var.a() < 3) {
                        ye5.l("position=", te8Var.b, ", limit=", te8Var.c);
                        return null;
                    }
                    int D = te8Var.D();
                    te8Var.b -= 3;
                    if (D != 4801587) {
                        if (anf.a(te8Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        te8Var.O(3);
                        int A = te8Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        te8Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        pg3Var.f = 0;
        pg3Var.a(i3, false);
        return mt7Var;
    }

    public final void U(String str, Bitmap bitmap) {
        pu puVar = MediaMetadataCompat.d;
        if (!puVar.containsKey(str) || ((Integer) puVar.get(str)).intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            po6.j(qz6.n("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void V(long j) {
        pu puVar = MediaMetadataCompat.d;
        if (!puVar.containsKey("android.media.metadata.DURATION") || ((Integer) puVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        } else {
            po6.j("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    @Override // w68
    public final void V0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        pq4 pq4Var = (pq4) this.b;
        Handler handler = pq4Var.E0;
        u04 u04Var = pq4Var.F0;
        handler.removeCallbacks(u04Var);
        TextView textView = pq4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(u04Var, 2000L);
    }

    @Override // df1
    public final FrameLayout W() {
        return (qub) this.b;
    }

    public final void X(String str, String str2) {
        pu puVar = MediaMetadataCompat.d;
        if (!puVar.containsKey(str) || ((Integer) puVar.get(str)).intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            po6.j(qz6.n("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // id1
    public final String Y() {
        return null;
    }

    public final void Z() {
        g9a g9aVar = (g9a) this.b;
        g9aVar.getClass();
        try {
            fsf fsfVar = (fsf) g9aVar.b;
            Parcel R = fsfVar.R();
            int i = qsf.a;
            R.writeInt(0);
            fsfVar.V(R, 2);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override // aq8
    public final void a() {
        jq8 jq8Var = (jq8) this.b;
        jq8Var.a.k0();
        jq8Var.b.k0();
    }

    @Override // df1
    public final long a0() {
        urb urbVar = ((qub) this.b).R1;
        if (urbVar == null) {
            return 0L;
        }
        return (long) (urbVar.a0 * urbVar.h0);
    }

    public final void b0() {
        g9a g9aVar = (g9a) this.b;
        g9aVar.getClass();
        try {
            fsf fsfVar = (fsf) g9aVar.b;
            Parcel R = fsfVar.R();
            int i = qsf.a;
            R.writeInt(0);
            fsfVar.V(R, 3);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override // kn2
    public final void c(View view, float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        nw6.n(view, f, f2);
        nw6Var.m(false, true, f);
        an.i3(nw6Var.L, 450L);
        View view2 = nw6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        nw6Var.S = null;
        nw6Var.invalidate();
        nw6Var.U.a(false, true);
    }

    public final void c0() {
        g9a g9aVar = (g9a) this.b;
        g9aVar.getClass();
        try {
            fsf fsfVar = (fsf) g9aVar.b;
            Parcel R = fsfVar.R();
            int i = qsf.a;
            R.writeInt(0);
            fsfVar.V(R, 1);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jw4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != 0) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    public final void d0(long j, int i, long j2) {
        oz6 oz6Var = (oz6) this.b;
        oz6Var.q0.getClass();
        if (i == 128) {
            oz6Var.k(i).h = null;
            oz6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            oz6Var.f0 = false;
            oz6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            nz6 nz6Var = new nz6();
            nz6Var.o = -1;
            nz6Var.p = -1;
            nz6Var.q = -1;
            nz6Var.r = -1;
            nz6Var.s = -1;
            nz6Var.t = 0;
            nz6Var.u = -1;
            nz6Var.v = 0.0f;
            nz6Var.w = 0.0f;
            nz6Var.x = 0.0f;
            nz6Var.y = null;
            nz6Var.z = -1;
            nz6Var.A = -1;
            nz6Var.B = -1;
            nz6Var.C = -1;
            nz6Var.D = 1000;
            nz6Var.E = e38.d3;
            nz6Var.F = -1.0f;
            nz6Var.G = -1.0f;
            nz6Var.H = -1.0f;
            nz6Var.I = -1.0f;
            nz6Var.J = -1.0f;
            nz6Var.K = -1.0f;
            nz6Var.L = -1.0f;
            nz6Var.M = -1.0f;
            nz6Var.N = -1.0f;
            nz6Var.O = -1.0f;
            nz6Var.Q = 1;
            nz6Var.R = -1;
            nz6Var.S = -1;
            nz6Var.T = 8000;
            nz6Var.U = 0L;
            nz6Var.V = 0L;
            nz6Var.X = false;
            nz6Var.b0 = true;
            nz6Var.c0 = "eng";
            oz6Var.B = nz6Var;
            nz6Var.a = oz6Var.y;
            return;
        }
        if (i == 187) {
            if (oz6Var.C) {
                return;
            }
            oz6Var.g(i);
            oz6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            oz6Var.D = -1;
            oz6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            oz6Var.h(i);
            oz6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = oz6Var.u;
            if (j3 != -1 && j3 != j) {
                throw we8.a("Multiple Segment elements not supported", null);
            }
            oz6Var.u = j;
            oz6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (oz6Var.C) {
                return;
            }
            oz6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (oz6Var.P == -1 || oz6Var.S) {
                oz6Var.m();
                return;
            } else {
                oz6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            kz6 kz6Var = new kz6();
            kz6Var.b = -9223372036854775807L;
            kz6Var.c = -9223372036854775807L;
            oz6Var.A = kz6Var;
            return;
        }
        if (i != 183 || oz6Var.C) {
            return;
        }
        oz6Var.g(i);
        oz6Var.I = -1;
        oz6Var.J = -1L;
        oz6Var.K = -1L;
    }

    @Override // va4
    public final void e() {
        ((bt8) this.b).o0(null, true);
    }

    public final void e0(int i, String str) {
        oz6 oz6Var = (oz6) this.b;
        if (i == 133) {
            oz6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            oz6Var.h(i);
            oz6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                oz6Var.y = str.equals("webm");
                return;
            }
            throw we8.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            oz6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            oz6Var.h(i);
            oz6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            oz6Var.h(i);
            oz6Var.B.c0 = str;
        }
    }

    @Override // q7
    public final void f() {
        bq8 bq8Var = (bq8) this.b;
        bq8Var.U.setText(qo6.M0(bq8Var.c0 ? 2131744902 : 2131744901, null));
        bq8Var.U.setIcon(bq8Var.c0 ? R.drawable.msg_media : R.drawable.msg_list);
    }

    public final void f0(ru5 ru5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((z5f) this.b).c) {
        }
        throw new ea8(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), ru5Var);
    }

    @Override // uga
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 4:
                zt4 zt4Var = (zt4) this.b;
                float f = zt4Var.b;
                return String.valueOf(Math.round((zt4Var.a.getProgress() * (zt4Var.c - f)) + f));
            default:
                return " ";
        }
    }

    @Override // kn2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // kn2
    public final void h(View view, float f, float f2) {
        nw6 nw6Var = (nw6) this.b;
        nw6.n(view, f, f2);
        nw6Var.m(false, true, f);
        an.i3(nw6Var.L, 450L);
        nw6Var.S = null;
        nw6Var.invalidate();
        nw6Var.U.a(false, true);
    }

    @Override // uga
    public final int h0() {
        byte b = this.a;
        return 0;
    }

    @Override // aq8
    public final void i(String str) {
        ((jq8) this.b).u0(str);
    }

    @Override // u9
    public final void j(Object obj) {
        t9 t9Var = (t9) obj;
        bz4 bz4Var = (bz4) this.b;
        xy4 xy4Var = (xy4) bz4Var.F.pollFirst();
        if (xy4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = xy4Var.a;
        int i = xy4Var.b;
        yx4 q = bz4Var.c.q(str);
        if (q != null) {
            q.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // nda
    public final void k(int i) {
        dfa dfaVar = (dfa) this.b;
        dfaVar.H0--;
        dfaVar.i0 = i;
        if (dfaVar.j0 != i) {
            dfaVar.s.clear();
        }
        if (dfaVar.k0 != i) {
            dfaVar.M.clear();
        }
        dfaVar.R = true;
        ip3 ip3Var = dfaVar.Y;
        if (ip3Var != null) {
            ip3Var.d(dfaVar.H0 > 0, true);
        }
        dfaVar.f();
        ip3 ip3Var2 = dfaVar.Y;
        if (ip3Var2 != null) {
            ip3Var2.c();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw we8.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i, int i2, pg3 pg3Var) {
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
        oz6 oz6Var = (oz6) this.b;
        die dieVar = oz6Var.b;
        SparseArray sparseArray = oz6Var.c;
        te8 te8Var = oz6Var.m;
        te8 te8Var2 = oz6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (oz6Var.V == 2) {
                    nz6 nz6Var = (nz6) sparseArray.get(oz6Var.b0);
                    int i12 = oz6Var.e0;
                    te8 te8Var3 = oz6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(nz6Var.c)) {
                        pg3Var.j(i2, false);
                        return;
                    }
                    te8Var3.K(i2);
                    pg3Var.d(te8Var3.a, 0, i2, false);
                    if (oz6Var.f) {
                        return;
                    }
                    byte[] bArr = te8Var3.a;
                    byte[] bArr2 = ap2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        te8Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                oz6Var.h(i);
                nz6 nz6Var2 = oz6Var.B;
                int i14 = nz6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    pg3Var.j(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                nz6Var2.P = bArr3;
                pg3Var.d(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                oz6Var.h(i);
                byte[] bArr4 = new byte[i2];
                oz6Var.B.k = bArr4;
                pg3Var.d(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                pg3Var.d(bArr5, 0, i2, false);
                oz6Var.h(i);
                oz6Var.B.l = new y5e(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(te8Var.a, (byte) 0);
                pg3Var.d(te8Var.a, 4 - i2, i2, false);
                te8Var.N(0);
                oz6Var.D = (int) te8Var.C();
                return;
            }
            if (i == 25506) {
                oz6Var.h(i);
                byte[] bArr6 = new byte[i2];
                oz6Var.B.m = bArr6;
                pg3Var.d(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw we8.a("Unexpected id: " + i, null);
            }
            oz6Var.h(i);
            byte[] bArr7 = new byte[i2];
            oz6Var.B.y = bArr7;
            pg3Var.d(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (oz6Var.V == 0) {
            oz6Var.b0 = (int) dieVar.e(pg3Var, false, true, 8);
            oz6Var.c0 = dieVar.b;
            oz6Var.X = -9223372036854775807L;
            oz6Var.V = (byte) 1;
            te8Var2.K(0);
        }
        nz6 nz6Var3 = (nz6) sparseArray.get(oz6Var.b0);
        if (nz6Var3 == null) {
            pg3Var.j(i2 - oz6Var.c0, false);
            oz6Var.V = (byte) 0;
            return;
        }
        nz6Var3.d0.getClass();
        if (oz6Var.V == 1) {
            oz6Var.n(pg3Var, 3);
            int i16 = (te8Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                oz6Var.Z = 1;
                int[] iArr2 = oz6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                oz6Var.a0 = iArr2;
                iArr2[0] = (i2 - oz6Var.c0) - 3;
            } else {
                oz6Var.n(pg3Var, 4);
                int i17 = (te8Var2.a[3] & e38.d4) + 1;
                oz6Var.Z = i17;
                int[] iArr3 = oz6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                oz6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - oz6Var.c0) - 4;
                    int i19 = oz6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = oz6Var.Z - 1;
                        iArr = oz6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            oz6Var.n(pg3Var, i9);
                            int i23 = te8Var2.a[i22] & 255;
                            int[] iArr4 = oz6Var.a0;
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
                    iArr[i8] = ((i2 - oz6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw we8.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = oz6Var.Z - 1;
                        int[] iArr5 = oz6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - oz6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        oz6Var.n(pg3Var, i28);
                        if (te8Var2.a[i26] == 0) {
                            throw we8.a("No valid varint length mask found", null);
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
                            if ((te8Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                oz6Var.n(pg3Var, i7);
                                b2 = b3;
                                j = te8Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (te8Var2.a[i28] & 255);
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
                        int[] iArr6 = oz6Var.a0;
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
            byte[] bArr8 = te8Var2.a;
            oz6Var.W = oz6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + oz6Var.T;
            oz6Var.d0 = (nz6Var3.f == 1 || (i == 163 && (te8Var2.a[b] & 128) == 128)) ? 1 : i4;
            oz6Var.V = b;
            oz6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = oz6Var.Y;
                if (i32 >= oz6Var.Z) {
                    oz6Var.V = (byte) 0;
                    return;
                } else {
                    oz6Var.i(nz6Var3, ((oz6Var.Y * nz6Var3.g) / 1000) + oz6Var.W, oz6Var.d0, oz6Var.r(pg3Var, nz6Var3, oz6Var.a0[i32], false), 0);
                    oz6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = oz6Var.Y;
                if (i33 >= oz6Var.Z) {
                    return;
                }
                int[] iArr7 = oz6Var.a0;
                iArr7[i33] = oz6Var.r(pg3Var, nz6Var3, iArr7[i33], true);
                oz6Var.Y++;
            }
        }
    }

    @Override // nme
    public final void l0() {
        u07 u07Var = (u07) this.b;
        if (u07Var.y1 != null) {
            u07Var.Y0(0, 1);
        }
    }

    public final String m(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            o96 o96Var = (o96) this.b;
            u96 u96Var = new u96(stringWriter, o96Var.a, o96Var.b, o96Var.c, o96Var.d);
            u96Var.h(obj);
            u96Var.j();
            u96Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final void n(int i, long j) {
        oz6 oz6Var = (oz6) this.b;
        if (i == 136) {
            oz6Var.h(i);
            oz6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            oz6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            oz6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            oz6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (oz6Var.C) {
                return;
            }
            oz6Var.g(i);
            if (oz6Var.K == -1) {
                oz6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (oz6Var.C) {
                return;
            }
            oz6Var.g(i);
            if (oz6Var.J == -1) {
                oz6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw we8.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw we8.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            oz6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            oz6Var.h(i);
            oz6Var.B.e = j;
            return;
        }
        switch (i) {
            case e38.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    oz6Var.h(i);
                    oz6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    oz6Var.h(i);
                    oz6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    oz6Var.h(i);
                    oz6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    oz6Var.h(i);
                    oz6Var.B.f = -1;
                    return;
                } else {
                    oz6Var.h(i);
                    oz6Var.B.f = 5;
                    return;
                }
            case e38.h2 /* 152 */:
                oz6Var.k(i).d = j == 1;
                return;
            case e38.k2 /* 155 */:
                oz6Var.X = oz6Var.p(j);
                return;
            case e38.o2 /* 159 */:
                oz6Var.h(i);
                oz6Var.B.Q = (int) j;
                return;
            case e38.F2 /* 176 */:
                oz6Var.h(i);
                oz6Var.B.o = (int) j;
                return;
            case e38.I2 /* 179 */:
                if (oz6Var.C) {
                    return;
                }
                oz6Var.g(i);
                oz6Var.H = oz6Var.p(j);
                return;
            case e38.P2 /* 186 */:
                oz6Var.h(i);
                oz6Var.B.p = (int) j;
                return;
            case 215:
                oz6Var.h(i);
                oz6Var.B.d = (int) j;
                return;
            case e38.H3 /* 231 */:
                oz6Var.T = oz6Var.p(j);
                return;
            case e38.N3 /* 238 */:
                oz6Var.e0 = (int) j;
                return;
            case e38.V3 /* 247 */:
                if (oz6Var.C) {
                    return;
                }
                oz6Var.g(i);
                oz6Var.I = (int) j;
                return;
            case e38.Z3 /* 251 */:
                oz6Var.f0 = true;
                return;
            case 16871:
                oz6Var.h(i);
                oz6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw we8.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw we8.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw we8.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw we8.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw we8.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                oz6Var.E = j + oz6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                oz6Var.h(i);
                if (i3 == 0) {
                    oz6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    oz6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    oz6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        oz6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                oz6Var.h(i);
                oz6Var.B.r = (int) j;
                return;
            case 21682:
                oz6Var.h(i);
                oz6Var.B.t = (int) j;
                return;
            case 21690:
                oz6Var.h(i);
                oz6Var.B.s = (int) j;
                return;
            case 21930:
                oz6Var.h(i);
                oz6Var.B.a0 = j == 1;
                return;
            case 21938:
                oz6Var.h(i);
                oz6Var.B.q = (int) j;
                return;
            case 21998:
                oz6Var.h(i);
                oz6Var.B.h = (int) j;
                return;
            case 22186:
                oz6Var.h(i);
                oz6Var.B.U = j;
                return;
            case 22203:
                oz6Var.h(i);
                oz6Var.B.V = j;
                return;
            case 25188:
                oz6Var.h(i);
                oz6Var.B.R = (int) j;
                return;
            case 30114:
                oz6Var.g0 = j;
                return;
            case 30321:
                oz6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    oz6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    oz6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    oz6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        oz6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                oz6Var.h(i);
                oz6Var.B.g = (int) j;
                return;
            case 2807729:
                oz6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        oz6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            oz6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                oz6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        oz6Var.h(i);
                        int j2 = lq2.j((int) j);
                        if (j2 != -1) {
                            oz6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        oz6Var.h(i);
                        int i6 = lq2.i((int) j);
                        if (i6 != -1) {
                            oz6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        oz6Var.h(i);
                        oz6Var.B.D = (int) j;
                        return;
                    case 21949:
                        oz6Var.h(i);
                        oz6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // uga
    public final void o(boolean z, float f) {
        switch (this.a) {
            case 4:
                zt4 zt4Var = (zt4) this.b;
                float f2 = zt4Var.b;
                float z2 = kl4.z(zt4Var.c, f2, f, f2);
                zt4Var.d = z2;
                if (z) {
                    rp rpVar = zt4Var.e;
                    rpVar.getClass();
                    rpVar.c(null, z2);
                }
                zt4Var.invalidate();
                break;
            default:
                ol6 ol6Var = (ol6) this.b;
                ql6 ql6Var = ol6Var.H;
                int round = Math.round(f * 100.0f);
                if (round != il6.c()) {
                    il6.g = x0h.b(round, 0, 100);
                    il6.k();
                    il6.d(false);
                    ql6Var.l0();
                    ArrayList arrayList = ql6Var.s;
                    if (arrayList.isEmpty()) {
                        ql6Var.k0();
                    } else if (arrayList.size() >= 2) {
                        arrayList.set(1, new kl6(2, 0, 0, 0, il6.c() <= 0 ? qo6.M0(2131748510, null) : il6.c() >= 100 ? qo6.M0(2131748509, null) : qo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(il6.c())))));
                        ql6Var.d.g(1);
                    }
                    if (round <= 0 || round >= 100) {
                        try {
                            ol6Var.performHapticFeedback(3, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // nme
    public final void onFirstFrameRendered() {
        u07 u07Var = (u07) this.b;
        Surface surface = u07Var.y1;
        if (surface != null) {
            u07Var.f1.C(surface);
            u07Var.B1 = true;
        }
    }

    @Override // kn2
    public final boolean q() {
        return false;
    }

    @Override // df1
    public final void r(boolean z) {
        bvb bvbVar = ((qub) this.b).M1;
        if (bvbVar != null) {
            bvbVar.x(-8713, z);
        }
    }

    @Override // jw4
    public final Cursor s(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override // rwa
    public final boolean s0() {
        ((fn8) this.b).C0();
        return true;
    }

    @Override // nme
    public final void t0(pme pmeVar) {
        u07 u07Var = (u07) this.b;
        u07Var.Q0 = u07Var.e(pmeVar, pmeVar.a, false, 7001);
    }

    @Override // nme
    public final void u0() {
        xd4 xd4Var = ((u07) this.b).b0;
        if (xd4Var != null) {
            xd4Var.a();
        }
    }

    @Override // va4
    public final db4 v() {
        return ((bt8) this.b).w0;
    }

    @Override // df1
    public final long v0() {
        urb urbVar = ((qub) this.b).R1;
        if (urbVar == null) {
            return 0L;
        }
        return (long) (urbVar.Z * urbVar.h0);
    }

    @Override // uga
    public final void x() {
        byte b = this.a;
    }

    public final void y(mu6 mu6Var) {
        wu6 wu6Var = (wu6) this.b;
        boolean z = true;
        wu6Var.R = true;
        xu6 xu6Var = wu6Var.m0;
        xu6Var.N = false;
        xu6Var.R1(0, false);
        if (an.P1()) {
            boolean z2 = xu6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = xu6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || xu6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || xu6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            uu6 uu6Var = wu6Var.a;
            if (uu6Var != null && "888".equals(uu6Var.getText().toString())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (xu6Var.w) {
                xu6Var.r.clear();
                if (!z2) {
                    xu6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    xu6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    xu6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    xu6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!xu6Var.r.isEmpty()) {
                    SharedPreferences g1 = kq7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !xu6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !xu6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            xu6Var.getParentActivity().requestPermissions((String[]) xu6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                    alertDialog$Builder.j(qo6.M0(2131751694, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    df dfVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        dfVar.X = qo6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        dfVar.X = qo6.M0(2131754228, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        dfVar.X = qo6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = ord.F5;
                    alertDialog$Builder.l(i2, 46, ord.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    xu6Var.h = xu6Var.showDialog(dfVar);
                    wu6Var.R = true;
                    return;
                }
            }
            z = true;
        }
        vu6 vu6Var = new vu6((byte) 0, this, mu6Var);
        int i4 = mu6.J;
        mu6Var.h.b.a(z, z);
        an.i3(vu6Var, 400L);
    }

    @Override // df1
    public final void y0(jf1 jf1Var) {
        ((qub) this.b).U(jf1Var);
    }

    private final void M() {
    }

    private final void O() {
    }

    @Override // q7
    public final void d() {
    }

    @Override // id1
    public final void onDismiss() {
    }

    @Override // kn2
    public final void u() {
    }

    @Override // kn2
    public final void w() {
    }

    @Override // rwa
    public final void z() {
    }

    @Override // nme
    public final void b(rme rmeVar) {
    }

    @Override // id1
    public final void t(String str) {
    }

    @Override // kn2
    public final void g(float f, float f2) {
    }

    @Override // kn2
    public final void p(float f, float f2) {
    }

    public /* synthetic */ bl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ bl3(byte b, boolean z) {
        this.a = b;
    }

    public bl3(TextView textView) {
        this.a = (byte) 2;
        this.b = new w54(textView);
    }

    public bl3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public bl3(Context context, m45 m45Var) {
        this.a = (byte) 7;
        this.b = new l45(context, m45Var);
    }

    public bl3(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 21;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        ta7.B(bundle);
    }
}
