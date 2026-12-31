// default package

import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lh3 implements ow7, zo3, sj8, xp4, u9, srf, an5, hn5, kre, u2a, ym5, bf9, s50, rz9, gd1, mb1 {
    public final /* synthetic */ byte a;
    public Object b;

    public lh3(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = vr5.p();
                break;
            default:
                this.b = new h48(10);
                break;
        }
    }

    public static void C0(String str, TreeMap treeMap) {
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

    @Override // gd1
    public final md1 A() {
        c38 c38Var = ((sdb) this.b).v0;
        for (int i = 0; i < c38Var.getChildCount(); i++) {
            if (c38Var.getChildAt(i) instanceof md1) {
                return (md1) c38Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // s50
    public final void A0(ojh ojhVar) {
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new j50(e17Var, ojhVar, (byte) 1));
        }
    }

    @Override // sj8
    public final boolean B(boolean z, float f, d3a d3aVar) {
        return false;
    }

    public final ClipDescription B0() {
        return ((qt5) this.b).getDescription();
    }

    @Override // bf9
    public final void B1() {
        nh8 nh8Var = (nh8) this.b;
        nh8Var.b.a.p();
        nh8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = nh8Var.O;
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.h2(true, true);
    }

    @Override // bf9
    public final void C1() {
        ((nh8) this.b).x.setViewHidden(true);
    }

    @Override // sj8
    public final boolean D() {
        return false;
    }

    @Override // mb1
    public final void D1(sl7 sl7Var) {
        x68 x68Var = (x68) this.b;
        if (!TextUtils.isEmpty(sl7Var.b)) {
            x68Var.c0[0].setText(sl7Var.b);
        }
        if (!TextUtils.isEmpty(sl7Var.d)) {
            x68Var.c0[1].setText(sl7Var.d);
        }
        if (!TextUtils.isEmpty(sl7Var.c)) {
            x68Var.c0[2].setText(sl7Var.c);
        }
        int i = sl7Var.n;
        if (i != 0) {
            if (i == 1) {
                x68Var.x = "male";
                x68Var.c0[4].setText(rf6.M0(2131747040, null));
            } else if (i == 2) {
                x68Var.x = "female";
                x68Var.c0[4].setText(rf6.M0(2131747101, null));
            }
        }
        if (!TextUtils.isEmpty(sl7Var.m)) {
            String str = sl7Var.m;
            x68Var.s = str;
            String str2 = (String) x68Var.c1.get(str);
            if (str2 != null) {
                x68Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(sl7Var.l)) {
            String str3 = sl7Var.l;
            x68Var.w = str3;
            String str4 = (String) x68Var.c1.get(str3);
            if (str4 != null) {
                x68Var.c0[6].setText(str4);
            }
        }
        int i2 = sl7Var.k;
        if (i2 <= 0 || sl7Var.j <= 0 || sl7Var.i <= 0) {
            return;
        }
        x68Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(sl7Var.j), Integer.valueOf(sl7Var.i)));
    }

    @Override // s50
    public final void E() {
        ((pq6) this.b).q1 = true;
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
    
        if ((r17.i() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        log.g("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.f(r6, 10, r9, false);
        r6 = new ep5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ij7 E0(ec3 ec3Var, cp5 cp5Var, int i) {
        int i2;
        long j = ec3Var.c;
        h48 h48Var = (h48) this.b;
        int i3 = 0;
        ij7 ij7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = h48Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    ec3Var.f(h48Var.a, i6 - i7, i7, false);
                    h48Var.N(i5);
                    h48Var.M(i6);
                    if (h48Var.a() < 3) {
                        c85.l("position=", h48Var.b, ", limit=", h48Var.c);
                        return null;
                    }
                    int D = h48Var.D();
                    h48Var.b -= 3;
                    if (D != 4801587) {
                        if (tog.a(h48Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        h48Var.O(3);
                        int A = h48Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        h48Var.c(20);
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
        ec3Var.f = 0;
        ec3Var.a(i3, false);
        return ij7Var;
    }

    public final void F0(am5 am5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((x7g) this.b).c) {
        }
        throw new vz7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), am5Var);
    }

    @Override // gd1
    public final long G() {
        deb debVar = ((sdb) this.b).M1;
        if (debVar != null) {
            return debVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // sj8
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override // s50
    public final void H0() {
        ((pq6) this.b).u();
    }

    @Override // s50
    public final void I() {
        i84 i84Var = ((pq6) this.b).b0;
        if (i84Var != null) {
            i84Var.a.m0 = true;
        }
    }

    @Override // sj8
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override // sj8
    public final boolean M() {
        return false;
    }

    @Override // sj8
    public final View O() {
        return ((px3) this.b).M1;
    }

    @Override // mb1
    public final String O0() {
        return null;
    }

    @Override // sj8
    public final boolean P() {
        return false;
    }

    @Override // srf
    public final boolean Q(int i) {
        return false;
    }

    @Override // sj8
    public final int S() {
        return 0;
    }

    @Override // gd1
    public final FrameLayout T() {
        return (sdb) this.b;
    }

    @Override // rz9
    public final bm6 V() {
        return null;
    }

    @Override // s50
    public final void V0(Exception exc) {
        log.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new g50(e17Var, exc, (byte) 1));
        }
    }

    @Override // s50
    public final void V1() {
        i84 i84Var = ((pq6) this.b).b0;
        if (i84Var != null) {
            i84Var.a();
        }
    }

    @Override // gd1
    public final long W() {
        bbb bbbVar = ((sdb) this.b).R1;
        if (bbbVar == null) {
            return 0L;
        }
        return (long) (bbbVar.a0 * bbbVar.h0);
    }

    @Override // sj8
    public final int X() {
        return ((px3) this.b).N1;
    }

    @Override // sj8
    public final boolean Z() {
        return false;
    }

    @Override // mb1
    public final boolean a0(String str, fb1 fb1Var) {
        return false;
    }

    @Override // srf
    public final void b(int i, boolean z) {
        d25 d25Var = (d25) this.b;
        if (d25Var.k2 == i) {
            return;
        }
        d25Var.n2 = true;
        d25Var.k2 = i;
        d25Var.c2.g();
        d25Var.S1.O(true);
    }

    @Override // xp4
    public final Cursor b0(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override // srf
    public final boolean c() {
        return true;
    }

    @Override // sj8
    public final boolean c0() {
        return false;
    }

    @Override // xp4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // s50
    public final void d(int i) {
        hm6 hm6Var;
        pq6 pq6Var = (pq6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (hm6Var = pq6Var.g1) != null) {
            hm6Var.d(i);
        }
        e17 e17Var = pq6Var.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new ze((Object) e17Var, i, (byte) 5));
        }
    }

    @Override // sj8
    public final nl8 d0() {
        return null;
    }

    @Override // sj8
    public final void e() {
        n7g n7gVar = ((px3) this.b).l1;
        if (n7gVar == null || !n7gVar.x) {
            return;
        }
        n7gVar.a.f0();
        n7gVar.n();
        n7gVar.j0.d(true, true);
    }

    @Override // sj8
    public final boolean e0() {
        return false;
    }

    @Override // sj8
    public final void f0() {
        px3 px3Var = (px3) this.b;
        px3Var.L1 = null;
        px3Var.z0();
    }

    @Override // s50
    public final void f2(long j, int i, long j2) {
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new i50((Object) e17Var, i, j, j2, (byte) 0));
        }
    }

    @Override // sj8
    public final boolean g() {
        return false;
    }

    @Override // bf9
    public final boolean g0() {
        return true;
    }

    @Override // u2a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // sj8
    public final long getDuration() {
        return 0L;
    }

    @Override // s50
    public final void h(boolean z) {
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new yhf(e17Var, z, (byte) 3));
        }
    }

    @Override // u2a
    public final int h0() {
        return 0;
    }

    @Override // s50
    public final void j(long j) {
        pq6 pq6Var = (pq6) this.b;
        pq6Var.r1 = true;
        e17 e17Var = pq6Var.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new uu((Object) e17Var, j, (byte) 2));
        }
    }

    @Override // gd1
    public final long j0() {
        bbb bbbVar = ((sdb) this.b).R1;
        if (bbbVar == null) {
            return 0L;
        }
        return (long) (bbbVar.Z * bbbVar.h0);
    }

    @Override // sj8
    public final long k() {
        return 0L;
    }

    @Override // sj8
    public final void k0() {
        ((px3) this.b).A0();
    }

    @Override // rz9
    public final boolean k1(int i) {
        return true;
    }

    @Override // gd1
    public final void l0(md1 md1Var) {
        ((sdb) this.b).U(md1Var);
    }

    @Override // s50
    public final void l1() {
        ((pq6) this.b).o1 = true;
    }

    @Override // sj8
    public final int m() {
        return 0;
    }

    @Override // sj8
    public final int m0() {
        return ((px3) this.b).O1;
    }

    @Override // u2a
    public final void n(boolean z, float f) {
        yb6 yb6Var = (yb6) this.b;
        ac6 ac6Var = yb6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != a3i.c()) {
            a3i.g = o3i.b(round, 0, 100);
            a3i.k();
            a3i.d(false);
            ac6Var.k0();
            ArrayList arrayList = ac6Var.s;
            if (arrayList.isEmpty()) {
                ac6Var.j0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ub6(2, 0, 0, 0, a3i.c() <= 0 ? rf6.M0(2131748507, null) : a3i.c() >= 100 ? rf6.M0(2131748506, null) : rf6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(a3i.c())))));
                ac6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    yb6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // gd1
    public final void o(boolean z) {
        deb debVar = ((sdb) this.b).M1;
        if (debVar != null) {
            debVar.x(-8713, z);
        }
    }

    @Override // rz9
    public final bm6 o0() {
        return null;
    }

    @Override // ym5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ih6) this.b).m(location);
    }

    @Override // sj8
    public final ts9 p0() {
        return null;
    }

    @Override // rz9
    public final void p1(ArrayList arrayList) {
        d57 d57Var = (d57) this.b;
        String str = d57Var.d0;
        if (str != null) {
            d57Var.U(str, d57Var.g0, d57Var.h0, d57Var.f0, d57Var.e0);
        }
    }

    @Override // sj8
    public final float q0() {
        return 0.0f;
    }

    @Override // rz9
    public final void r(int i) {
        ((d57) this.b).f();
    }

    @Override // gd1
    public final FrameLayout s() {
        return ((sdb) this.b).s1;
    }

    @Override // gd1
    public final void s0(long j) {
        e84 e84Var;
        deb debVar = ((sdb) this.b).M1;
        if (debVar != null) {
            bof bofVar = debVar.e;
            if (bofVar == null || ((e84Var = bofVar.d) != null && e84Var.c0())) {
                debVar.m(j);
            }
        }
    }

    @Override // sj8
    public final boolean t() {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 15:
                ufb ufbVar = ufb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 24:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // gd1
    public final wue u() {
        return ((sdb) this.b).m1;
    }

    @Override // sj8
    public final boolean u0() {
        return false;
    }

    @Override // u9
    public final void v(Object obj) {
        t9 t9Var = (t9) obj;
        os4 os4Var = (os4) this.b;
        ks4 ks4Var = (ks4) os4Var.F.pollLast();
        if (ks4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = ks4Var.a;
        int i = ks4Var.b;
        mr4 s = os4Var.c.s(str);
        if (s != null) {
            s.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // gd1
    public final void v0(p54 p54Var) {
        ((sdb) this.b).v0(p54Var);
    }

    @Override // gd1
    public final md1 w() {
        sdb sdbVar = (sdb) this.b;
        sdbVar.V1 = true;
        return sdbVar.Y();
    }

    @Override // sj8
    public final boolean w0() {
        return true;
    }

    @Override // sj8
    public final boolean x() {
        px3 px3Var = (px3) this.b;
        return (px3Var.M1 == px3Var.k1 && px3Var.w1 && "inapp".equals((String) gg7.w1(px3Var.a).r4.a1.g)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if (r2 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
    
        if (r2 == 3) goto L20;
     */
    @Override // ow7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0(Object obj) {
        switch (this.a) {
            case 0:
                w66 w66Var = (w66) obj;
                nh3 nh3Var = (nh3) this.b;
                if (w66Var != null && nh3Var.v0) {
                    tk4.f(nh3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    break;
                }
                break;
            default:
                Integer num = (Integer) obj;
                jk4 jk4Var = (jk4) this.b;
                Handler handler = jk4Var.E0;
                bt3 bt3Var = jk4Var.F0;
                handler.removeCallbacks(bt3Var);
                int intValue = num.intValue();
                if (jk4Var.J0 != null) {
                    int i = jk4Var.G0.w;
                    Context n = jk4Var.n();
                    Drawable drawable = null;
                    if (n == null) {
                        Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                    } else {
                        int i2 = R.drawable.fingerprint_dialog_fp_icon;
                        if (i != 0 || intValue != 1) {
                            if (i != 1 || intValue != 2) {
                                if (i == 2) {
                                }
                                if (i == 1) {
                                    break;
                                }
                            } else {
                                i2 = R.drawable.fingerprint_dialog_error;
                            }
                        }
                        drawable = n.getDrawable(i2);
                    }
                    if (drawable != null) {
                        jk4Var.J0.setImageDrawable(drawable);
                        if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                            hk4.a(drawable);
                        }
                        jk4Var.G0.w = intValue;
                    }
                }
                int intValue2 = num.intValue();
                TextView textView = jk4Var.K0;
                if (textView != null) {
                    textView.setTextColor(intValue2 == 2 ? jk4Var.H0 : jk4Var.I0);
                }
                handler.postDelayed(bt3Var, 2000L);
                break;
        }
    }

    @Override // sj8
    public final boolean y0() {
        return false;
    }

    @Override // bf9
    public final void z() {
        nh8 nh8Var = (nh8) this.b;
        nh8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new c76(nh8Var, (byte) 7)).setInterpolator(t43.h);
    }

    @Override // s50
    public final void z1(ojh ojhVar) {
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new j50(e17Var, ojhVar, (byte) 0));
        }
    }

    @Override // srf
    public final void D0() {
    }

    @Override // bf9
    public final void F() {
    }

    @Override // bf9
    public final void L() {
    }

    @Override // sj8
    public final void U() {
    }

    @Override // sj8
    public final void i() {
    }

    @Override // mb1
    public final void onDismiss() {
    }

    @Override // srf
    public final void p() {
    }

    @Override // u2a
    public final void y() {
    }

    public /* synthetic */ lh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mb1
    public final void C(String str) {
    }

    @Override // sj8
    public final void K(View view) {
    }

    @Override // sj8
    public final void N(View view) {
    }

    @Override // sj8
    public final void R(wj8 wj8Var) {
    }

    @Override // sj8
    public final void Y(float f) {
    }

    @Override // srf
    public final void a(float f) {
    }

    @Override // sj8
    public final void f(long j) {
    }

    @Override // sj8
    public final void i0(View view) {
    }

    @Override // sj8
    public final void l(View view) {
    }

    @Override // srf
    public final void n0(ArrayList arrayList) {
    }

    @Override // sj8
    public final void z0(int i) {
    }

    public /* synthetic */ lh3(byte b, boolean z) {
        this.a = b;
    }

    public lh3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 7;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public lh3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 13;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new pt5(uri, clipDescription, uri2);
        } else {
            this.b = new oh2((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 24);
        }
    }

    public lh3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override // sj8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // sj8
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override // sj8
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
