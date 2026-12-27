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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class al3 implements oca, i68, vfa, iw4, u9, tv5, oje, ua4, jn2, yke, cf1, hd1, rva, q7, ap8 {
    public final /* synthetic */ byte a;
    public Object b;

    public al3(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new td8(10);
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

    @Override // cf1
    public final FrameLayout A() {
        return ((rtb) this.b).s1;
    }

    @Override // cf1
    public final bqd B() {
        return ((rtb) this.b).m1;
    }

    @Override // hd1
    public final void B0(jv7 jv7Var) {
        rg8 rg8Var = (rg8) this.b;
        if (!TextUtils.isEmpty(jv7Var.b)) {
            rg8Var.c0[0].setText(jv7Var.b);
        }
        if (!TextUtils.isEmpty(jv7Var.d)) {
            rg8Var.c0[1].setText(jv7Var.d);
        }
        if (!TextUtils.isEmpty(jv7Var.c)) {
            rg8Var.c0[2].setText(jv7Var.c);
        }
        int i = jv7Var.n;
        if (i != 0) {
            if (i == 1) {
                rg8Var.x = "male";
                rg8Var.c0[4].setText(oo6.M0(2131747073, null));
            } else if (i == 2) {
                rg8Var.x = "female";
                rg8Var.c0[4].setText(oo6.M0(2131747134, null));
            }
        }
        if (!TextUtils.isEmpty(jv7Var.m)) {
            String str = jv7Var.m;
            rg8Var.s = str;
            String str2 = (String) rg8Var.c1.get(str);
            if (str2 != null) {
                rg8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(jv7Var.l)) {
            String str3 = jv7Var.l;
            rg8Var.w = str3;
            String str4 = (String) rg8Var.c1.get(str3);
            if (str4 != null) {
                rg8Var.c0[6].setText(str4);
            }
        }
        int i2 = jv7Var.k;
        if (i2 <= 0 || jv7Var.j <= 0 || jv7Var.i <= 0) {
            return;
        }
        rg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(jv7Var.j), Integer.valueOf(jv7Var.i)));
    }

    @Override // hd1
    public final boolean C(String str, ad1 ad1Var) {
        return false;
    }

    public final void D(o87 o87Var, t77 t77Var, ArrayList arrayList) {
        ob5 ob5Var = (ob5) this.b;
        if (o87Var != ob5Var.y || t77Var == null) {
            if (o87Var == ob5Var.e) {
                if (t77Var != null) {
                    ob5Var.n(ob5Var.d, t77Var);
                }
                ob5Var.d.n(arrayList);
                return;
            }
            return;
        }
        w87 w87Var = ob5Var.x.a;
        String d = t77Var.d();
        x87 x87Var = new x87(w87Var, d, ob5Var.b(w87Var, d), false);
        x87Var.i(t77Var);
        if (ob5Var.d != x87Var) {
            ob5Var.h(ob5Var, x87Var, ob5Var.y, 3, ob5Var.x, arrayList);
            ob5Var.x = null;
            ob5Var.y = null;
        }
    }

    @Override // cf1
    public final if1 E() {
        rtb rtbVar = (rtb) this.b;
        rtbVar.V1 = true;
        return rtbVar.Y();
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    @Override // jn2
    public final boolean G(float f, float f2) {
        lw6 lw6Var = (lw6) this.b;
        View view = null;
        lw6Var.S = null;
        int childCount = lw6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = lw6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || lw6Var.T.contains(view)) ? false : true;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // jn2
    public final boolean I(View view, float f, float f2) {
        lw6 lw6Var = (lw6) this.b;
        lw6.n(view, f, f2);
        an.r(lw6Var.L);
        lw6Var.setSkipDrawSelector(true);
        lw6Var.m(true, false, f);
        lw6Var.invalidate();
        lw6Var.U.a(true, true);
        return true;
    }

    @Override // cf1
    public final void I0(long j) {
        sd4 sd4Var;
        cub cubVar = ((rtb) this.b).M1;
        if (cubVar != null) {
            cke ckeVar = cubVar.e;
            if (ckeVar == null || ((sd4Var = ckeVar.d) != null && sd4Var.c0())) {
                cubVar.m(j);
            }
        }
    }

    @Override // oca
    public final boolean J(int i) {
        return i == ((eea) this.b).h0;
    }

    @Override // cf1
    public final void J0(cb4 cb4Var) {
        ((rtb) this.b).v0(cb4Var);
    }

    @Override // jn2
    public final void K(View view, float f, float f2) {
        lw6 lw6Var = (lw6) this.b;
        lw6.n(view, f, f2);
        lw6Var.m(false, false, f);
        lw6Var.invalidate();
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
        eea eeaVar = (eea) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            eeaVar.N.add(((nca) arrayList.get(i)).a);
        }
        hp3 hp3Var = eeaVar.Y;
        if (hp3Var != null) {
            hp3Var.d(eeaVar.H0 > 0, false);
        }
        eeaVar.f();
    }

    @Override // cf1
    public final if1 N() {
        oc8 oc8Var = ((rtb) this.b).v0;
        for (int i = 0; i < oc8Var.getChildCount(); i++) {
            if (oc8Var.getChildAt(i) instanceof if1) {
                return (if1) oc8Var.getChildAt(i);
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
        l45 l45Var;
        boolean z2;
        k45 k45Var = (k45) this.b;
        int i = k45.w;
        l45 l45Var2 = k45Var.f;
        c1 c1Var = k45Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = k45Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            k45Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & q28.d4;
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
            if (k45Var.g != null && l45Var2.a()) {
                boolean hasMessages = c1Var.hasMessages(3);
                if (hasMessages) {
                    c1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = k45Var.m;
                if (motionEvent4 != null && (motionEvent3 = k45Var.n) != null && hasMessages && k45Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < k45Var.b) {
                        k45Var.o = true;
                        z = k45Var.g.onDoubleTap(k45Var.m) | k45Var.g.onDoubleTapEvent(motionEvent);
                        k45Var.p = f4;
                        k45Var.r = f4;
                        k45Var.q = f5;
                        k45Var.s = f5;
                        motionEvent2 = k45Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        k45Var.m = MotionEvent.obtain(motionEvent);
                        k45Var.k = true;
                        k45Var.l = true;
                        k45Var.h = true;
                        k45Var.j = false;
                        k45Var.i = false;
                        if (k45Var.t) {
                            c1Var.removeMessages(2);
                            c1Var.sendEmptyMessageAtTime(2, k45Var.m.getDownTime() + i + k45Var.u);
                        }
                        c1Var.sendEmptyMessageAtTime(1, k45Var.m.getDownTime() + i);
                        return z | l45Var2.onDown(motionEvent);
                    }
                }
                c1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            k45Var.p = f4;
            k45Var.r = f4;
            k45Var.q = f5;
            k45Var.s = f5;
            motionEvent2 = k45Var.m;
            if (motionEvent2 != null) {
            }
            k45Var.m = MotionEvent.obtain(motionEvent);
            k45Var.k = true;
            k45Var.l = true;
            k45Var.h = true;
            k45Var.j = false;
            k45Var.i = false;
            if (k45Var.t) {
            }
            c1Var.sendEmptyMessageAtTime(1, k45Var.m.getDownTime() + i);
            return z | l45Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            k45Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (k45Var.o) {
                onFling = k45Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (k45Var.j) {
                    c1Var.removeMessages(3);
                    k45Var.j = false;
                } else if (k45Var.k) {
                    boolean onSingleTapUp = l45Var2.onSingleTapUp(motionEvent);
                    if (k45Var.i && (l45Var = k45Var.g) != null) {
                        l45Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = k45Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, k45Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > k45Var.c || Math.abs(xVelocity) > k45Var.c) {
                        onFling = l45Var2.onFling(k45Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = k45Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            k45Var.n = obtain;
            VelocityTracker velocityTracker3 = k45Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                k45Var.v = null;
            }
            k45Var.o = false;
            k45Var.i = false;
            c1Var.removeMessages(1);
            c1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                k45Var.v.recycle();
                k45Var.v = null;
                k45Var.o = false;
                k45Var.h = false;
                k45Var.k = false;
                k45Var.l = false;
                k45Var.i = false;
                if (k45Var.j) {
                    k45Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                k45Var.p = f4;
                k45Var.r = f4;
                k45Var.q = f5;
                k45Var.s = f5;
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                k45Var.o = false;
                k45Var.k = false;
                k45Var.l = false;
                k45Var.i = false;
                if (k45Var.j) {
                    k45Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                k45Var.p = f4;
                k45Var.r = f4;
                k45Var.q = f5;
                k45Var.s = f5;
                k45Var.v.computeCurrentVelocity(1000, k45Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = k45Var.v.getXVelocity(pointerId2);
                float yVelocity2 = k45Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((k45Var.v.getYVelocity(pointerId3) * yVelocity2) + (k45Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            k45Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!k45Var.j) {
            float f6 = k45Var.p - f4;
            float f7 = k45Var.q - f5;
            if (k45Var.o) {
                return k45Var.g.onDoubleTapEvent(motionEvent);
            }
            if (k45Var.k) {
                int i5 = (int) (f4 - k45Var.r);
                int i6 = (int) (f5 - k45Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > k45Var.a) {
                    z2 = l45Var2.onScroll(k45Var.m, motionEvent, f6, f7);
                    k45Var.p = f4;
                    k45Var.q = f5;
                    k45Var.k = false;
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    c1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > k45Var.a) {
                    k45Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = l45Var2.onScroll(k45Var.m, motionEvent, f6, f7);
                k45Var.p = f4;
                k45Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // jn2
    public final boolean Q() {
        return true;
    }

    @Override // cf1
    public final long R() {
        cub cubVar = ((rtb) this.b).M1;
        if (cubVar != null) {
            return cubVar.getCurrentPosition();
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
    
        flf.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.e(r6, 10, r9, false);
        r6 = new wx5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ys7 T(og3 og3Var, ux5 ux5Var, int i) {
        int i2;
        long j = og3Var.c;
        td8 td8Var = (td8) this.b;
        int i3 = 0;
        ys7 ys7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = td8Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    og3Var.e(td8Var.a, i6 - i7, i7, false);
                    td8Var.N(i5);
                    td8Var.M(i6);
                    if (td8Var.a() < 3) {
                        we5.l("position=", td8Var.b, ", limit=", td8Var.c);
                        return null;
                    }
                    int D = td8Var.D();
                    td8Var.b -= 3;
                    if (D != 4801587) {
                        if (nlf.a(td8Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        td8Var.O(3);
                        int A = td8Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        td8Var.c(20);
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
        og3Var.f = 0;
        og3Var.a(i3, false);
        return ys7Var;
    }

    public final void U(String str, Bitmap bitmap) {
        pu puVar = MediaMetadataCompat.d;
        if (!puVar.containsKey(str) || ((Integer) puVar.get(str)).intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            no6.j(cz6.n("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // i68
    public final void U0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        oq4 oq4Var = (oq4) this.b;
        Handler handler = oq4Var.E0;
        t04 t04Var = oq4Var.F0;
        handler.removeCallbacks(t04Var);
        TextView textView = oq4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(t04Var, 2000L);
    }

    public final void V(long j) {
        pu puVar = MediaMetadataCompat.d;
        if (!puVar.containsKey("android.media.metadata.DURATION") || ((Integer) puVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        } else {
            no6.j("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    @Override // cf1
    public final FrameLayout W() {
        return (rtb) this.b;
    }

    @Override // hd1
    public final String X() {
        return null;
    }

    public final void Y(String str, String str2) {
        pu puVar = MediaMetadataCompat.d;
        if (!puVar.containsKey(str) || ((Integer) puVar.get(str)).intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            no6.j(cz6.n("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void Z() {
        h8a h8aVar = (h8a) this.b;
        h8aVar.getClass();
        try {
            qqf qqfVar = (qqf) h8aVar.b;
            Parcel R = qqfVar.R();
            int i = brf.a;
            R.writeInt(0);
            qqfVar.V(R, 2);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    @Override // ap8
    public final void a() {
        jp8 jp8Var = (jp8) this.b;
        jp8Var.a.k0();
        jp8Var.b.k0();
    }

    @Override // cf1
    public final long a0() {
        vqb vqbVar = ((rtb) this.b).R1;
        if (vqbVar == null) {
            return 0L;
        }
        return (long) (vqbVar.a0 * vqbVar.h0);
    }

    public final void b0() {
        h8a h8aVar = (h8a) this.b;
        h8aVar.getClass();
        try {
            qqf qqfVar = (qqf) h8aVar.b;
            Parcel R = qqfVar.R();
            int i = brf.a;
            R.writeInt(0);
            qqfVar.V(R, 3);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    @Override // jn2
    public final void c(View view, float f, float f2) {
        lw6 lw6Var = (lw6) this.b;
        lw6.n(view, f, f2);
        lw6Var.m(false, true, f);
        an.i3(lw6Var.L, 450L);
        View view2 = lw6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        lw6Var.S = null;
        lw6Var.invalidate();
        lw6Var.U.a(false, true);
    }

    public final void c0() {
        h8a h8aVar = (h8a) this.b;
        h8aVar.getClass();
        try {
            qqf qqfVar = (qqf) h8aVar.b;
            Parcel R = qqfVar.R();
            int i = brf.a;
            R.writeInt(0);
            qqfVar.V(R, 1);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iw4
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
        az6 az6Var = (az6) this.b;
        az6Var.q0.getClass();
        if (i == 128) {
            az6Var.k(i).h = null;
            az6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            az6Var.f0 = false;
            az6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            zy6 zy6Var = new zy6();
            zy6Var.o = -1;
            zy6Var.p = -1;
            zy6Var.q = -1;
            zy6Var.r = -1;
            zy6Var.s = -1;
            zy6Var.t = 0;
            zy6Var.u = -1;
            zy6Var.v = 0.0f;
            zy6Var.w = 0.0f;
            zy6Var.x = 0.0f;
            zy6Var.y = null;
            zy6Var.z = -1;
            zy6Var.A = -1;
            zy6Var.B = -1;
            zy6Var.C = -1;
            zy6Var.D = 1000;
            zy6Var.E = q28.d3;
            zy6Var.F = -1.0f;
            zy6Var.G = -1.0f;
            zy6Var.H = -1.0f;
            zy6Var.I = -1.0f;
            zy6Var.J = -1.0f;
            zy6Var.K = -1.0f;
            zy6Var.L = -1.0f;
            zy6Var.M = -1.0f;
            zy6Var.N = -1.0f;
            zy6Var.O = -1.0f;
            zy6Var.Q = 1;
            zy6Var.R = -1;
            zy6Var.S = -1;
            zy6Var.T = 8000;
            zy6Var.U = 0L;
            zy6Var.V = 0L;
            zy6Var.X = false;
            zy6Var.b0 = true;
            zy6Var.c0 = "eng";
            az6Var.B = zy6Var;
            zy6Var.a = az6Var.y;
            return;
        }
        if (i == 187) {
            if (az6Var.C) {
                return;
            }
            az6Var.g(i);
            az6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            az6Var.D = -1;
            az6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            az6Var.h(i);
            az6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = az6Var.u;
            if (j3 != -1 && j3 != j) {
                throw wd8.a("Multiple Segment elements not supported", null);
            }
            az6Var.u = j;
            az6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (az6Var.C) {
                return;
            }
            az6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (az6Var.P == -1 || az6Var.S) {
                az6Var.m();
                return;
            } else {
                az6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            wy6 wy6Var = new wy6();
            wy6Var.b = -9223372036854775807L;
            wy6Var.c = -9223372036854775807L;
            az6Var.A = wy6Var;
            return;
        }
        if (i != 183 || az6Var.C) {
            return;
        }
        az6Var.g(i);
        az6Var.I = -1;
        az6Var.J = -1L;
        az6Var.K = -1L;
    }

    @Override // ua4
    public final void e() {
        ((bs8) this.b).o0(null, true);
    }

    public final void e0(int i, String str) {
        az6 az6Var = (az6) this.b;
        if (i == 133) {
            az6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            az6Var.h(i);
            az6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                az6Var.y = str.equals("webm");
                return;
            }
            throw wd8.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            az6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            az6Var.h(i);
            az6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            az6Var.h(i);
            az6Var.B.c0 = str;
        }
    }

    @Override // q7
    public final void f() {
        bp8 bp8Var = (bp8) this.b;
        bp8Var.U.setText(oo6.M0(bp8Var.c0 ? 2131744902 : 2131744901, null));
        bp8Var.U.setIcon(bp8Var.c0 ? R.drawable.msg_media : R.drawable.msg_list);
    }

    public final void f0(pu5 pu5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((k4f) this.b).c) {
        }
        throw new g98(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), pu5Var);
    }

    @Override // vfa
    public final int g0() {
        byte b = this.a;
        return 0;
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 4:
                yt4 yt4Var = (yt4) this.b;
                float f = yt4Var.b;
                return String.valueOf(Math.round((yt4Var.a.getProgress() * (yt4Var.c - f)) + f));
            default:
                return " ";
        }
    }

    @Override // jn2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // jn2
    public final void h(View view, float f, float f2) {
        lw6 lw6Var = (lw6) this.b;
        lw6.n(view, f, f2);
        lw6Var.m(false, true, f);
        an.i3(lw6Var.L, 450L);
        lw6Var.S = null;
        lw6Var.invalidate();
        lw6Var.U.a(false, true);
    }

    @Override // ap8
    public final void i(String str) {
        ((jp8) this.b).u0(str);
    }

    @Override // u9
    public final void j(Object obj) {
        t9 t9Var = (t9) obj;
        az4 az4Var = (az4) this.b;
        wy4 wy4Var = (wy4) az4Var.F.pollFirst();
        if (wy4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = wy4Var.a;
        int i = wy4Var.b;
        xx4 q = az4Var.c.q(str);
        if (q != null) {
            q.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // oca
    public final void k(int i) {
        eea eeaVar = (eea) this.b;
        eeaVar.H0--;
        eeaVar.i0 = i;
        if (eeaVar.j0 != i) {
            eeaVar.s.clear();
        }
        if (eeaVar.k0 != i) {
            eeaVar.M.clear();
        }
        eeaVar.R = true;
        hp3 hp3Var = eeaVar.Y;
        if (hp3Var != null) {
            hp3Var.d(eeaVar.H0 > 0, true);
        }
        eeaVar.f();
        hp3 hp3Var2 = eeaVar.Y;
        if (hp3Var2 != null) {
            hp3Var2.c();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw wd8.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i, int i2, og3 og3Var) {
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
        az6 az6Var = (az6) this.b;
        rge rgeVar = az6Var.b;
        SparseArray sparseArray = az6Var.c;
        td8 td8Var = az6Var.m;
        td8 td8Var2 = az6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (az6Var.V == 2) {
                    zy6 zy6Var = (zy6) sparseArray.get(az6Var.b0);
                    int i12 = az6Var.e0;
                    td8 td8Var3 = az6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(zy6Var.c)) {
                        og3Var.j(i2, false);
                        return;
                    }
                    td8Var3.K(i2);
                    og3Var.d(td8Var3.a, 0, i2, false);
                    if (az6Var.f) {
                        return;
                    }
                    byte[] bArr = td8Var3.a;
                    byte[] bArr2 = zo2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        td8Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                az6Var.h(i);
                zy6 zy6Var2 = az6Var.B;
                int i14 = zy6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    og3Var.j(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                zy6Var2.P = bArr3;
                og3Var.d(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                az6Var.h(i);
                byte[] bArr4 = new byte[i2];
                az6Var.B.k = bArr4;
                og3Var.d(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                og3Var.d(bArr5, 0, i2, false);
                az6Var.h(i);
                az6Var.B.l = new l4e(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(td8Var.a, (byte) 0);
                og3Var.d(td8Var.a, 4 - i2, i2, false);
                td8Var.N(0);
                az6Var.D = (int) td8Var.C();
                return;
            }
            if (i == 25506) {
                az6Var.h(i);
                byte[] bArr6 = new byte[i2];
                az6Var.B.m = bArr6;
                og3Var.d(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw wd8.a("Unexpected id: " + i, null);
            }
            az6Var.h(i);
            byte[] bArr7 = new byte[i2];
            az6Var.B.y = bArr7;
            og3Var.d(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (az6Var.V == 0) {
            az6Var.b0 = (int) rgeVar.e(og3Var, false, true, 8);
            az6Var.c0 = rgeVar.b;
            az6Var.X = -9223372036854775807L;
            az6Var.V = (byte) 1;
            td8Var2.K(0);
        }
        zy6 zy6Var3 = (zy6) sparseArray.get(az6Var.b0);
        if (zy6Var3 == null) {
            og3Var.j(i2 - az6Var.c0, false);
            az6Var.V = (byte) 0;
            return;
        }
        zy6Var3.d0.getClass();
        if (az6Var.V == 1) {
            az6Var.n(og3Var, 3);
            int i16 = (td8Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                az6Var.Z = 1;
                int[] iArr2 = az6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                az6Var.a0 = iArr2;
                iArr2[0] = (i2 - az6Var.c0) - 3;
            } else {
                az6Var.n(og3Var, 4);
                int i17 = (td8Var2.a[3] & q28.d4) + 1;
                az6Var.Z = i17;
                int[] iArr3 = az6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                az6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - az6Var.c0) - 4;
                    int i19 = az6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = az6Var.Z - 1;
                        iArr = az6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            az6Var.n(og3Var, i9);
                            int i23 = td8Var2.a[i22] & 255;
                            int[] iArr4 = az6Var.a0;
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
                    iArr[i8] = ((i2 - az6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw wd8.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = az6Var.Z - 1;
                        int[] iArr5 = az6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - az6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        az6Var.n(og3Var, i28);
                        if (td8Var2.a[i26] == 0) {
                            throw wd8.a("No valid varint length mask found", null);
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
                            if ((td8Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                az6Var.n(og3Var, i7);
                                b2 = b3;
                                j = td8Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (td8Var2.a[i28] & 255);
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
                        int[] iArr6 = az6Var.a0;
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
            byte[] bArr8 = td8Var2.a;
            az6Var.W = az6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + az6Var.T;
            az6Var.d0 = (zy6Var3.f == 1 || (i == 163 && (td8Var2.a[b] & 128) == 128)) ? 1 : i4;
            az6Var.V = b;
            az6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = az6Var.Y;
                if (i32 >= az6Var.Z) {
                    az6Var.V = (byte) 0;
                    return;
                } else {
                    az6Var.i(zy6Var3, ((az6Var.Y * zy6Var3.g) / 1000) + az6Var.W, az6Var.d0, az6Var.r(og3Var, zy6Var3, az6Var.a0[i32], false), 0);
                    az6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = az6Var.Y;
                if (i33 >= az6Var.Z) {
                    return;
                }
                int[] iArr7 = az6Var.a0;
                iArr7[i33] = az6Var.r(og3Var, zy6Var3, iArr7[i33], true);
                az6Var.Y++;
            }
        }
    }

    public final String m(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            m96 m96Var = (m96) this.b;
            s96 s96Var = new s96(stringWriter, m96Var.a, m96Var.b, m96Var.c, m96Var.d);
            s96Var.h(obj);
            s96Var.j();
            s96Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // yke
    public final void m0() {
        g07 g07Var = (g07) this.b;
        if (g07Var.y1 != null) {
            g07Var.Y0(0, 1);
        }
    }

    public final void n(int i, long j) {
        az6 az6Var = (az6) this.b;
        if (i == 136) {
            az6Var.h(i);
            az6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            az6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            az6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            az6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (az6Var.C) {
                return;
            }
            az6Var.g(i);
            if (az6Var.K == -1) {
                az6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (az6Var.C) {
                return;
            }
            az6Var.g(i);
            if (az6Var.J == -1) {
                az6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw wd8.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw wd8.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            az6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            az6Var.h(i);
            az6Var.B.e = j;
            return;
        }
        switch (i) {
            case q28.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    az6Var.h(i);
                    az6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    az6Var.h(i);
                    az6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    az6Var.h(i);
                    az6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    az6Var.h(i);
                    az6Var.B.f = -1;
                    return;
                } else {
                    az6Var.h(i);
                    az6Var.B.f = 5;
                    return;
                }
            case q28.h2 /* 152 */:
                az6Var.k(i).d = j == 1;
                return;
            case q28.k2 /* 155 */:
                az6Var.X = az6Var.p(j);
                return;
            case q28.o2 /* 159 */:
                az6Var.h(i);
                az6Var.B.Q = (int) j;
                return;
            case q28.F2 /* 176 */:
                az6Var.h(i);
                az6Var.B.o = (int) j;
                return;
            case q28.I2 /* 179 */:
                if (az6Var.C) {
                    return;
                }
                az6Var.g(i);
                az6Var.H = az6Var.p(j);
                return;
            case q28.P2 /* 186 */:
                az6Var.h(i);
                az6Var.B.p = (int) j;
                return;
            case 215:
                az6Var.h(i);
                az6Var.B.d = (int) j;
                return;
            case q28.H3 /* 231 */:
                az6Var.T = az6Var.p(j);
                return;
            case q28.N3 /* 238 */:
                az6Var.e0 = (int) j;
                return;
            case q28.V3 /* 247 */:
                if (az6Var.C) {
                    return;
                }
                az6Var.g(i);
                az6Var.I = (int) j;
                return;
            case q28.Z3 /* 251 */:
                az6Var.f0 = true;
                return;
            case 16871:
                az6Var.h(i);
                az6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw wd8.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw wd8.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw wd8.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw wd8.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw wd8.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                az6Var.E = j + az6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                az6Var.h(i);
                if (i3 == 0) {
                    az6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    az6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    az6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        az6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                az6Var.h(i);
                az6Var.B.r = (int) j;
                return;
            case 21682:
                az6Var.h(i);
                az6Var.B.t = (int) j;
                return;
            case 21690:
                az6Var.h(i);
                az6Var.B.s = (int) j;
                return;
            case 21930:
                az6Var.h(i);
                az6Var.B.a0 = j == 1;
                return;
            case 21938:
                az6Var.h(i);
                az6Var.B.q = (int) j;
                return;
            case 21998:
                az6Var.h(i);
                az6Var.B.h = (int) j;
                return;
            case 22186:
                az6Var.h(i);
                az6Var.B.U = j;
                return;
            case 22203:
                az6Var.h(i);
                az6Var.B.V = j;
                return;
            case 25188:
                az6Var.h(i);
                az6Var.B.R = (int) j;
                return;
            case 30114:
                az6Var.g0 = j;
                return;
            case 30321:
                az6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    az6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    az6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    az6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        az6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                az6Var.h(i);
                az6Var.B.g = (int) j;
                return;
            case 2807729:
                az6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        az6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            az6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                az6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        az6Var.h(i);
                        int j2 = kq2.j((int) j);
                        if (j2 != -1) {
                            az6Var.B.B = j2;
                            return;
                        }
                        return;
                    case 21947:
                        az6Var.h(i);
                        int i6 = kq2.i((int) j);
                        if (i6 != -1) {
                            az6Var.B.A = i6;
                            return;
                        }
                        return;
                    case 21948:
                        az6Var.h(i);
                        az6Var.B.D = (int) j;
                        return;
                    case 21949:
                        az6Var.h(i);
                        az6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // vfa
    public final void o(boolean z, float f) {
        switch (this.a) {
            case 4:
                yt4 yt4Var = (yt4) this.b;
                float f2 = yt4Var.b;
                float z2 = jl4.z(yt4Var.c, f2, f, f2);
                yt4Var.d = z2;
                if (z) {
                    rp rpVar = yt4Var.e;
                    rpVar.getClass();
                    rpVar.c(null, z2);
                }
                yt4Var.invalidate();
                break;
            default:
                ml6 ml6Var = (ml6) this.b;
                ol6 ol6Var = ml6Var.H;
                int round = Math.round(f * 100.0f);
                if (round != gl6.c()) {
                    gl6.g = lzg.b(round, 0, 100);
                    gl6.k();
                    gl6.d(false);
                    ol6Var.l0();
                    ArrayList arrayList = ol6Var.s;
                    if (arrayList.isEmpty()) {
                        ol6Var.k0();
                    } else if (arrayList.size() >= 2) {
                        arrayList.set(1, new il6(2, 0, 0, 0, gl6.c() <= 0 ? oo6.M0(2131748510, null) : gl6.c() >= 100 ? oo6.M0(2131748509, null) : oo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(gl6.c())))));
                        ol6Var.d.g(1);
                    }
                    if (round <= 0 || round >= 100) {
                        try {
                            ml6Var.performHapticFeedback(3, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // yke
    public final void onFirstFrameRendered() {
        g07 g07Var = (g07) this.b;
        Surface surface = g07Var.y1;
        if (surface != null) {
            g07Var.f1.C(surface);
            g07Var.B1 = true;
        }
    }

    @Override // jn2
    public final boolean q() {
        return false;
    }

    @Override // cf1
    public final void r(boolean z) {
        cub cubVar = ((rtb) this.b).M1;
        if (cubVar != null) {
            cubVar.x(-8713, z);
        }
    }

    @Override // rva
    public final boolean r0() {
        ((fm8) this.b).C0();
        return true;
    }

    @Override // iw4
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

    @Override // yke
    public final void t0(ale aleVar) {
        g07 g07Var = (g07) this.b;
        g07Var.Q0 = g07Var.e(aleVar, aleVar.a, false, 7001);
    }

    @Override // yke
    public final void u0() {
        wd4 wd4Var = ((g07) this.b).b0;
        if (wd4Var != null) {
            wd4Var.a();
        }
    }

    @Override // ua4
    public final cb4 v() {
        return ((bs8) this.b).w0;
    }

    @Override // vfa
    public final void x() {
        byte b = this.a;
    }

    @Override // cf1
    public final long x0() {
        vqb vqbVar = ((rtb) this.b).R1;
        if (vqbVar == null) {
            return 0L;
        }
        return (long) (vqbVar.Z * vqbVar.h0);
    }

    public final void y(ku6 ku6Var) {
        uu6 uu6Var = (uu6) this.b;
        boolean z = true;
        uu6Var.R = true;
        vu6 vu6Var = uu6Var.m0;
        vu6Var.N = false;
        vu6Var.R1(0, false);
        if (an.P1()) {
            boolean z2 = vu6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = vu6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || vu6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || vu6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            su6 su6Var = uu6Var.a;
            if (su6Var != null && "888".equals(su6Var.getText().toString())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (vu6Var.w) {
                vu6Var.r.clear();
                if (!z2) {
                    vu6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    vu6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    vu6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    vu6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!vu6Var.r.isEmpty()) {
                    SharedPreferences g1 = wp7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !vu6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !vu6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            vu6Var.getParentActivity().requestPermissions((String[]) vu6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var.getParentActivity());
                    alertDialog$Builder.j(oo6.M0(2131751694, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    df dfVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        dfVar.X = oo6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        dfVar.X = oo6.M0(2131754228, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        dfVar.X = oo6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = fqd.F5;
                    alertDialog$Builder.l(i2, 46, fqd.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    vu6Var.h = vu6Var.showDialog(dfVar);
                    uu6Var.R = true;
                    return;
                }
            }
            z = true;
        }
        tu6 tu6Var = new tu6((byte) 0, this, ku6Var);
        int i4 = ku6.J;
        ku6Var.h.b.a(z, z);
        an.i3(tu6Var, 400L);
    }

    @Override // cf1
    public final void y0(if1 if1Var) {
        ((rtb) this.b).U(if1Var);
    }

    private final void M() {
    }

    private final void O() {
    }

    @Override // q7
    public final void d() {
    }

    @Override // hd1
    public final void onDismiss() {
    }

    @Override // jn2
    public final void u() {
    }

    @Override // jn2
    public final void w() {
    }

    @Override // rva
    public final void z() {
    }

    @Override // yke
    public final void b(cle cleVar) {
    }

    @Override // hd1
    public final void t(String str) {
    }

    @Override // jn2
    public final void g(float f, float f2) {
    }

    @Override // jn2
    public final void p(float f, float f2) {
    }

    public /* synthetic */ al3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ al3(byte b, boolean z) {
        this.a = b;
    }

    public al3(TextView textView) {
        this.a = (byte) 2;
        this.b = new v54(textView);
    }

    public al3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public al3(Context context, l45 l45Var) {
        this.a = (byte) 7;
        this.b = new k45(context, l45Var);
    }

    public al3(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 21;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        fa7.B(bundle);
    }
}
