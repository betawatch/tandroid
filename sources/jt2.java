// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jt2 implements n57, i67, vw0, u2a, qk, ow7, m12, afb, ld1, gxe, iw3, uc9, SuccessContinuation, o5a, wd6 {
    public static volatile jt2 d;
    public final /* synthetic */ byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final ojf e = new ojf(4);

    public jt2(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                tnh tnhVar = tnh.c;
                w6b w6bVar = new w6b((Object) new vlh[]{bj5.f, e}, (byte) 19);
                Charset charset = tgh.a;
                this.b = w6bVar;
                break;
            case 9:
                this.b = new CopyOnWriteArrayList();
                break;
            case 12:
                this.b = new LongSparseArray();
                break;
            case 25:
                this.b = new HashMap();
                break;
            default:
                this.b = new ConcurrentHashMap();
                break;
        }
    }

    public static jt2 m() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new jt2((byte) 0);
                }
            }
        }
        jt2 jt2Var = d;
        z6i.h(jt2Var);
        return jt2Var;
    }

    @Override // wd6
    public final void A(zd6 zd6Var, long j, long j2) {
        long j3;
        m48 m48Var = (m48) zd6Var;
        u63 u63Var = (u63) this.b;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        u63Var.n.getClass();
        u63Var.r.r(ud6Var, m48Var.c);
        l63 l63Var = (l63) m48Var.f;
        l63 l63Var2 = u63Var.J;
        int size = l63Var2 == null ? 0 : l63Var2.l.size();
        long j4 = l63Var.b(0).b;
        int i = 0;
        while (i < size && u63Var.J.b(i).b < j4) {
            i++;
        }
        if (l63Var.d) {
            if (size - i > l63Var.l.size()) {
                log.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = u63Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || l63Var.h * 1000 > j5) {
                    u63Var.O = 0;
                } else {
                    log.g("DashMediaSource", "Loaded stale dynamic manifest: " + l63Var.h + ", " + u63Var.P);
                }
            }
            int i2 = u63Var.O;
            u63Var.O = i2 + 1;
            if (i2 < u63Var.n.e(m48Var.c)) {
                u63Var.I.postDelayed(u63Var.w, Math.min((u63Var.O - 1) * 1000, 5000));
                return;
            } else {
                u63Var.H = new el2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        u63Var.J = l63Var;
        u63Var.K &= l63Var.d;
        u63Var.L = j - j2;
        u63Var.M = j;
        u63Var.Q += i;
        Uri uri = m48Var.b.a;
        synchronized (u63Var.u) {
            mp4 listIterator = u63Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((zf6) listIterator.next()).a)) {
                    if (l63Var.m.isEmpty()) {
                        u63Var.B = vr5.u(new zf6(cnh.a(m48Var.d.c)));
                    } else {
                        u63Var.B = l63Var.m;
                    }
                }
            }
        }
        l63 l63Var3 = u63Var.J;
        if (!l63Var3.d || u63Var.N != j3) {
            u63Var.z(true);
            return;
        }
        i13 i13Var = l63Var3.i;
        if (i13Var == null) {
            u63Var.w();
            return;
        }
        String str = i13Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                u63Var.N = pjf.a0(i13Var.c) - u63Var.M;
                u63Var.z(true);
                return;
            } catch (k48 e2) {
                u63Var.y(e2);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            u63Var.A(i13Var, new t63());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            u63Var.A(i13Var, new qci((byte) 17));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            u63Var.w();
        } else {
            u63Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 8:
                pm.i3(new ze((Object) this, i, (byte) 7), 50L);
                break;
            default:
                ((cw1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
                break;
        }
    }

    @Override // uc9
    public final void C(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).c0 && (view instanceof id8)) {
            id8 id8Var = (id8) view;
            id8Var.y.C(id8Var);
        }
    }

    @Override // m12
    public final boolean G1() {
        return false;
    }

    @Override // wd6
    public final void Q(zd6 zd6Var, long j, long j2, int i) {
        m48 m48Var = (m48) zd6Var;
        u63 u63Var = (u63) this.b;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        if (i != 0) {
            w4b w4bVar = m48Var.d;
            td6Var.d = w4bVar.c;
            td6Var.e = w4bVar.d;
            td6Var.f = j2;
            td6Var.g = w4bVar.b;
        }
        u63Var.r.w(new ud6(td6Var), m48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // m12
    public final boolean Z() {
        return false;
    }

    @Override // gxe
    public final boolean a() {
        wue wueVar;
        wue wueVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ti1 ti1Var = (ti1) obj;
                wueVar = ((e) ti1Var).resourceProvider;
                if (wueVar == null) {
                    return ave.I.o();
                }
                wueVar2 = ((e) ti1Var).resourceProvider;
                return wueVar2.a();
            default:
                return ((we2) obj).F1;
        }
    }

    public final void b(al0 al0Var, zk0 zk0Var) {
        Object obj = this.b;
        ps4 ps4Var = (ps4) obj;
        if (ps4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (ps4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        ps4 ps4Var2 = (ps4) obj;
        tk0 tk0Var = (tk0) ps4Var2.D("androidx.biometric.BiometricFragment");
        if (tk0Var == null) {
            tk0Var = new tk0();
            df0 df0Var = new df0(ps4Var2);
            df0Var.f(0, tk0Var, "androidx.biometric.BiometricFragment");
            df0Var.e(true, true);
            ps4Var2.A(true);
            ps4Var2.E();
        }
        pr4 k = tk0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        tk0Var.p0.d = al0Var;
        int a = a2h.a(al0Var, zk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && zk0Var == null) {
            tk0Var.p0.e = trh.a();
        } else {
            tk0Var.p0.e = zk0Var;
        }
        boolean R = tk0Var.R();
        el0 el0Var = tk0Var.p0;
        if (R) {
            el0Var.i = tk0Var.q(R.string.confirm_device_credential_password);
        } else {
            el0Var.i = null;
        }
        if (tk0Var.R() && new xk0(new wk0(k, (byte) 0)).a(ws7.d4) != 0) {
            tk0Var.p0.l = true;
            tk0Var.T();
        } else if (tk0Var.p0.n) {
            tk0Var.o0.postDelayed(new sk0(tk0Var), 600L);
        } else {
            tk0Var.Y();
        }
    }

    @Override // i67
    public final void d(p57 p57Var, boolean z) {
        oq oqVar;
        pq pqVar = (pq) this.b;
        p57 k = p57Var.k();
        int i = 0;
        boolean z2 = k != p57Var;
        if (z2) {
            p57Var = k;
        }
        oq[] oqVarArr = pqVar.Y;
        int length = oqVarArr != null ? oqVarArr.length : 0;
        while (true) {
            if (i < length) {
                oqVar = oqVarArr[i];
                if (oqVar != null && oqVar.h == p57Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                oqVar = null;
                break;
            }
        }
        if (oqVar != null) {
            if (!z2) {
                pqVar.i(oqVar, z);
            } else {
                pqVar.g(oqVar.a, oqVar, k);
                pqVar.i(oqVar, true);
            }
        }
    }

    @Override // uc9
    public final void e(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override // n57
    public final boolean f(p57 p57Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.b).T;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((ina) h9Var).b).d0.c).iterator();
        while (it.hasNext()) {
            if (((hs4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // afb
    public final boolean g(long j, int i, int i2, int i3, bfb bfbVar) {
        q91 q91Var = (q91) this.b;
        if (q91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= q91Var.b.getChildCount()) {
                    break;
                }
                View childAt = q91Var.b.getChildAt(i4);
                if (childAt instanceof n91) {
                    n91 n91Var = (n91) childAt;
                    if (n91Var.n != null) {
                        for (int i5 = 0; i5 < n91Var.n.size(); i5++) {
                            ArrayList arrayList = ((o91) n91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = n91Var.n.keyAt(i5);
                                q91Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) n91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    bfbVar.c = imageReceiver;
                                    uf0 uf0Var = q91Var.m0;
                                    if (uf0Var == null) {
                                        uf0Var = new uf0(this, (byte) 27);
                                        q91Var.m0 = uf0Var;
                                    }
                                    bfbVar.e = uf0Var;
                                    bfbVar.a = n91Var;
                                    bfbVar.g = q91Var.fragmentView;
                                    bfbVar.h = pm.M(36.0f);
                                    bfbVar.i = q91Var.fragmentView.getBottom();
                                    bfbVar.b = null;
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override // wd6
    public final xd6 g0(zd6 zd6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        zf6 zf6Var;
        m48 m48Var = (m48) zd6Var;
        u63 u63Var = (u63) this.b;
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        ud6 ud6Var = new ud6(td6Var);
        pe peVar = new pe((Object) iOException, i, (byte) 8);
        synchronized (u63Var.u) {
            size = u63Var.B.size();
            mp4 listIterator = u63Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) u63Var.A.get(((zf6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        rd6 rd6Var = new rd6(false, size, i2, 1, 0);
        u63Var.n.getClass();
        sd6 d2 = rfi.d(rd6Var, peVar);
        if (d2 != null && d2.a == 1) {
            Uri uri = m48Var.b.a;
            synchronized (u63Var.u) {
                mp4 listIterator2 = u63Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        zf6Var = null;
                        break;
                    }
                    zf6Var = (zf6) listIterator2.next();
                    if (uri.equals(zf6Var.a)) {
                        break;
                    }
                }
                if (zf6Var != null) {
                    u63Var.A.put(zf6Var.b, Long.valueOf(d2.b + j));
                }
            }
            if (zf6Var != null) {
                u63Var.I.postDelayed(u63Var.w, 0L);
                u63Var.r.u(ud6Var, m48Var.c, iOException, true);
                u63Var.n.getClass();
                return f17.y;
            }
        }
        u63Var.n.getClass();
        long f = rfi.f(peVar);
        xd6 xd6Var = f == -9223372036854775807L ? f17.H : new xd6(0, f);
        boolean a = xd6Var.a();
        u63Var.r.u(ud6Var, m48Var.c, iOException, !a);
        if (!a) {
            u63Var.n.getClass();
        }
        return xd6Var;
    }

    @Override // u2a
    public final CharSequence getContentDescription() {
        e40 e40Var = (e40) this.b;
        return rf6.a0("AccDescrPlayerDuration", null, 2131754801, rf6.G(e40Var.v2 / 60, "Minutes", new Object[0]) + ' ' + rf6.G(e40Var.v2 % 60, "Seconds", new Object[0]), rf6.G(e40Var.w2 / 60, "Minutes", new Object[0]) + ' ' + rf6.G(e40Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override // gxe
    public final boolean h() {
        switch (this.a) {
            case 18:
                return false;
            default:
                return true;
        }
    }

    @Override // u2a
    public final int h0() {
        return 0;
    }

    @Override // gxe
    public final void i(boolean z) {
        wue wueVar;
        wue wueVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ti1 ti1Var = (ti1) obj;
                wueVar = ((e) ti1Var).resourceProvider;
                if (wueVar instanceof si1) {
                    wueVar2 = ((e) ti1Var).resourceProvider;
                    ti1 ti1Var2 = ((si1) wueVar2).a;
                    ti1Var2.N = !ti1Var2.N;
                    ti1Var2.s1();
                    ti1Var2.o1(false);
                }
                ti1Var.j1(a(), false);
                ti1Var.o1(false);
                break;
            default:
                we2 we2Var = (we2) obj;
                wu1 wu1Var = we2Var.t1;
                we2Var.F1 = !we2Var.F1;
                if (we2Var.E1 != null) {
                    we2Var.H1 = true;
                    wu1Var.B7 = true;
                    ibd ibdVar = we2Var.E0() ? null : we2Var.q1.g;
                    e14 e14Var = we2Var.E1.a;
                    boolean z2 = e14Var.a;
                    uu1 uu1Var = we2Var.q1;
                    if (z2) {
                        uu1Var.s(null, ibdVar, z, Boolean.valueOf(we2Var.F1), false);
                    } else {
                        uu1Var.s(e14Var, ibdVar, z, Boolean.valueOf(we2Var.F1), false);
                    }
                    wu1Var.B7 = false;
                    break;
                }
                break;
        }
    }

    @Override // uc9
    public final boolean j(int i) {
        return ((ChatAttachAlertPhotoLayout) this.b).V.d(i) == 0;
    }

    public final LongSparseArray k(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    public final int l(boolean z) {
        s12 s12Var = (s12) this.b;
        int i = s12Var.o() ? s12Var.F3 : s12Var.E3;
        if (i <= 0) {
            i = gg7.f1().getInt(s12Var.o() ? "kbd_height_land3" : "kbd_height", pm.M(200.0f));
        }
        int i2 = i + s12Var.W.e;
        if (z) {
            i2 += pm.M(200.0f);
        }
        int i3 = s12Var.k0;
        if (i3 <= 0) {
            return i2;
        }
        jw3 i0 = s12Var.i0();
        return Math.max(pm.M(100.0f), Math.min(i2, ((i3 - s12Var.W.c) - s12Var.N0()) - (i0 != null ? i0.getMeasuredHeight() : 0)));
    }

    @Override // i67
    public final boolean l0(p57 p57Var) {
        Window.Callback callback;
        pq pqVar = (pq) this.b;
        if (p57Var != p57Var.k() || !pqVar.S || (callback = pqVar.f.getCallback()) == null || pqVar.d0) {
            return true;
        }
        callback.onMenuOpened(ws7.s1, p57Var);
        return true;
    }

    @Override // u2a
    public final void n(boolean z, float f) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f);
        }
        z77 z77Var = MediaController.x().y0;
        if (z77Var == null || !z77Var.W3()) {
            return;
        }
        ((e40) this.b).S0(z77Var, false);
    }

    public final void o(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    @Override // uc9
    public final boolean o0(int i) {
        ds6 N = ((ChatAttachAlertPhotoLayout) this.b).V.N(i);
        return N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C));
    }

    @Override // n57
    public final void p(p57 p57Var) {
        m59 m59Var = ((ActionMenuView) this.b).O;
        if (m59Var != null) {
            m59Var.p(p57Var);
        }
    }

    public final Object q(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    public final void r() {
        ((sy0) this.b).q0 = false;
    }

    public final void s(bm1 bm1Var) {
        ((sy0) this.b).J0 = bm1Var;
    }

    @Override // wd6
    public final void t(zd6 zd6Var, long j, long j2, boolean z) {
        ((u63) this.b).x((m48) zd6Var, j, j2);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        xea xeaVar = (xea) obj;
        uh2 uh2Var = (uh2) this.b;
        if (xeaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        fz2 fz2Var = (fz2) uh2Var.c;
        az2 az2Var = fz2.r;
        fz2Var.h();
        fz2Var.m.h((p03) fz2Var.e.b, null);
        fz2Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final void u() {
        ((sy0) this.b).show();
    }

    public final void v(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        if ((serviceConnection instanceof pii) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    public final boolean w(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((kcg.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof pii) {
            return context.bindService(intent, serviceConnection, i);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean bindService = context.bindService(intent, serviceConnection, i);
            if (bindService) {
                return bindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    @Override // m12
    public final void x(o1 o1Var) {
        int i;
        i = ((e) ((m51) this.b)).currentAccount;
        ws7.f(i).d(o1Var);
    }

    @Override // ow7
    public final void x0(Object obj) {
        tk0 tk0Var = (tk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (tk0Var.S()) {
                tk0Var.X(tk0Var.q(R.string.fingerprint_not_recognized));
            }
            el0 el0Var = tk0Var.p0;
            if (el0Var.l) {
                Executor executor = el0Var.b;
                if (executor == null) {
                    executor = new rk0((byte) 1);
                }
                executor.execute(new kk0(tk0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            el0 el0Var2 = tk0Var.p0;
            hn7 hn7Var = el0Var2.s;
            if (hn7Var == null) {
                hn7Var = new hn7();
                el0Var2.s = hn7Var;
            }
            el0.f(hn7Var, Boolean.FALSE);
        }
    }

    @Override // afb
    public final void z(long j, int i, hb8 hb8Var) {
        q91 q91Var = (q91) this.b;
        if (q91Var.b == null) {
            hb8Var.run();
        }
        q91Var.b.post(hb8Var);
    }

    @Override // m12
    public final void A0() {
    }

    @Override // m12
    public final void n0() {
    }

    @Override // u2a
    public final void y() {
    }

    @Override // m12
    public final void I0(Object obj) {
    }

    @Override // m12
    public final void V(s8d s8dVar) {
    }

    @Override // afb
    public final void c(boolean z) {
    }

    public /* synthetic */ jt2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public jt2(LaunchActivity launchActivity, Executor executor, i3h i3hVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            qf6.j("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            ps4 s = launchActivity.s();
            el0 el0Var = (el0) new w6b(launchActivity).b(el0.class);
            this.b = s;
            el0Var.b = executor;
            el0Var.c = i3hVar;
            return;
        }
        qf6.j("Executor must not be null.");
        throw null;
    }

    public jt2(Context context, wue wueVar) {
        this.a = (byte) 13;
        sy0 sy0Var = new sy0(1, wueVar, context, false);
        this.b = sy0Var;
        sy0Var.D();
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
