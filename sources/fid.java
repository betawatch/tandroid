// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fid implements vb1, by2, bm8, vy7, zsa, dl7, b87, y2a, uu1, pf8, xj1, bk, mc9, SuccessContinuation, k9a, gg6 {
    public static fid c;
    public static final iy4 d;
    public static final osf e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new iy4(b);
        e = new osf(b);
    }

    public fid(byte b) {
        ytf ytfVar;
        ba7 ba7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    ytfVar = (ytf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    ytfVar = e;
                }
                vtf vtfVar = new vtf(osf.b, ytfVar);
                Charset charset = zsf.a;
                this.b = vtfVar;
                break;
            case 6:
                this.b = new AtomicInteger(0);
                break;
            case 8:
                this.b = new CopyOnWriteArrayList();
                break;
            case 11:
                this.b = new LongSparseArray();
                break;
            case 27:
                this.b = new v8b(ehc.b);
                break;
            default:
                z49 z49Var = z49.c;
                try {
                    ba7Var = (ba7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    ba7Var = d;
                }
                ba7[] ba7VarArr = {iy4.b, ba7Var};
                bq6 bq6Var = new bq6();
                bq6Var.a = ba7VarArr;
                Charset charset2 = cx5.a;
                this.b = bq6Var;
                break;
        }
    }

    public static synchronized fid H(Context context) {
        fid J;
        synchronized (fid.class) {
            J = J(context.getApplicationContext());
        }
        return J;
    }

    public static synchronized fid J(Context context) {
        fid fidVar;
        synchronized (fid.class) {
            fidVar = c;
            if (fidVar == null) {
                fidVar = new fid(context);
                c = fidVar;
            }
        }
        return fidVar;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        s92 s92Var = (s92) this.b;
        s92Var.W(z, i, i2, 0L, false);
        pc7 pc7Var = s92Var.l0;
        if (pc7Var != null) {
            pc7Var.g();
            s92Var.l0 = null;
        }
    }

    @Override // vy7
    public final void B(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                kk0 kk0Var = (kk0) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (kk0Var.S()) {
                        kk0Var.X(kk0Var.q(R.string.fingerprint_not_recognized));
                    }
                    vk0 vk0Var = kk0Var.m0;
                    if (vk0Var.l) {
                        Executor executor = vk0Var.b;
                        if (executor == null) {
                            executor = new ik0((byte) 1);
                        }
                        executor.execute(new bk0(kk0Var, (byte) 0));
                    } else {
                        Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                    }
                    vk0 vk0Var2 = kk0Var.m0;
                    qp7 qp7Var = vk0Var2.s;
                    if (qp7Var == null) {
                        qp7Var = new qp7();
                        vk0Var2.s = qp7Var;
                    }
                    vk0.f(qp7Var, Boolean.FALSE);
                    break;
                }
                break;
            default:
                di3 di3Var = (di3) obj2;
                if (((b96) obj) != null && di3Var.s0) {
                    ul4.g(di3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    break;
                }
                break;
        }
    }

    @Override // vb1
    public final void C(String str) {
        w8 w8Var = (w8) this.b;
        w8Var.finishFragment(false);
        g64 g64Var = w8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) g64Var.b;
        w8 w8Var2 = (w8) g64Var.c;
        String str2 = LaunchActivity.C1;
        de deVar = new de(3, null, launchActivity);
        deVar.j0 = false;
        deVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new zy3(deVar, w8Var2, (byte) 13));
    }

    public final t8b D() {
        Object objectVolatile = cy.a.getObjectVolatile((v8b) this.b, v8b.e);
        if (objectVolatile == qpd.a) {
            objectVolatile = null;
        }
        return (t8b) objectVolatile;
    }

    public final void E(long j, long j2, long j3, Object obj) {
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

    public final Object F(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(t8b t8bVar) {
        Object obj;
        Object obj2;
        t8bVar.getClass();
        v8b v8bVar = (v8b) this.b;
        do {
            Object objectVolatile = cy.a.getObjectVolatile(v8bVar, v8b.e);
            obj = qpd.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            t8b t8bVar2 = (t8b) obj2;
            if (!(t8bVar2 instanceof fd9 ? true : hx5.a(t8bVar2, ehc.b))) {
                if (!(t8bVar2 instanceof t83)) {
                    if (!(t8bVar2 instanceof el4)) {
                        throw new zr2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (t8bVar2 != null) {
                    obj = t8bVar2;
                }
            }
            t8bVar2 = t8bVar;
            if (obj2 == null) {
            }
            if (t8bVar2 != null) {
            }
        } while (!v8bVar.d(obj2, obj));
    }

    public final synchronized void I() {
        ndb ndbVar = (ndb) this.b;
        ReentrantLock reentrantLock = ndbVar.a;
        reentrantLock.lock();
        try {
            ndbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // vb1
    public final boolean L(String str, ob1 ob1Var) {
        return false;
    }

    @Override // pf8
    public final void N() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((kw1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override // gg6
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        e68 e68Var = (e68) jg6Var;
        r83 r83Var = (r83) this.b;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        if (i != 0) {
            mab mabVar = e68Var.d;
            dg6Var.d = mabVar.c;
            dg6Var.e = mabVar.d;
            dg6Var.f = j2;
            dg6Var.g = mabVar.b;
        }
        r83Var.r.v(new eg6(dg6Var), e68Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // y2a
    public final boolean U(int i, View view) {
        return false;
    }

    @Override // bm8
    public final void b(pa7 pa7Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.N0(true);
        }
    }

    @Override // y2a
    public final void c(int i, boolean z) {
        ei1 ei1Var = ((ci1) this.b).f;
        ei1Var.E = i;
        ei1Var.d(true);
    }

    @Override // vb1
    public final String c0() {
        return null;
    }

    @Override // gg6
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        sh6 sh6Var;
        e68 e68Var = (e68) jg6Var;
        r83 r83Var = (r83) this.b;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        qd qdVar = new qd((Object) iOException, i, (byte) 8);
        synchronized (r83Var.u) {
            size = r83Var.B.size();
            au5 listIterator = r83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) r83Var.A.get(((sh6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        bg6 bg6Var = new bg6(false, size, i2, 1, 0);
        r83Var.n.getClass();
        cg6 t3 = egf.t3(bg6Var, qdVar);
        if (t3 != null && t3.a == 1) {
            Uri uri = e68Var.b.a;
            synchronized (r83Var.u) {
                au5 listIterator2 = r83Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        sh6Var = null;
                        break;
                    }
                    sh6Var = (sh6) listIterator2.next();
                    if (uri.equals(sh6Var.a)) {
                        break;
                    }
                }
                if (sh6Var != null) {
                    r83Var.A.put(sh6Var.b, Long.valueOf(t3.b + j));
                }
            }
            if (sh6Var != null) {
                r83Var.I.postDelayed(r83Var.w, 0L);
                r83Var.r.t(eg6Var, e68Var.c, iOException, true);
                r83Var.n.getClass();
                return j37.y;
            }
        }
        r83Var.n.getClass();
        long v3 = egf.v3(qdVar);
        hg6 hg6Var = v3 == -9223372036854775807L ? j37.E : new hg6(0, v3);
        boolean a = hg6Var.a();
        r83Var.r.t(eg6Var, e68Var.c, iOException, !a);
        if (!a) {
            r83Var.n.getClass();
        }
        return hg6Var;
    }

    @Override // b87
    public final void e(y77 y77Var, c87 c87Var) {
        ((qe1) this.b).f.removeCallbacksAndMessages(y77Var);
    }

    @Override // gg6
    public final void f0(jg6 jg6Var, long j, long j2) {
        long j3;
        e68 e68Var = (e68) jg6Var;
        r83 r83Var = (r83) this.b;
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        eg6 eg6Var = new eg6(dg6Var);
        r83Var.n.getClass();
        r83Var.r.p(eg6Var, e68Var.c);
        i83 i83Var = (i83) e68Var.f;
        i83 i83Var2 = r83Var.J;
        int size = i83Var2 == null ? 0 : i83Var2.l.size();
        long j4 = i83Var.b(0).b;
        int i = 0;
        while (i < size && r83Var.J.b(i).b < j4) {
            i++;
        }
        if (i83Var.d) {
            if (size - i > i83Var.l.size()) {
                ood.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = r83Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || i83Var.h * 1000 > j5) {
                    r83Var.O = 0;
                } else {
                    ood.f("DashMediaSource", "Loaded stale dynamic manifest: " + i83Var.h + ", " + r83Var.P);
                }
            }
            int i2 = r83Var.O;
            r83Var.O = i2 + 1;
            if (i2 < r83Var.n.u3(e68Var.c)) {
                r83Var.I.postDelayed(r83Var.w, Math.min((r83Var.O - 1) * 1000, 5000));
                return;
            } else {
                r83Var.H = new wm2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        r83Var.J = i83Var;
        r83Var.K &= i83Var.d;
        r83Var.L = j - j2;
        r83Var.M = j;
        r83Var.Q += i;
        Uri uri = e68Var.b.a;
        synchronized (r83Var.u) {
            au5 listIterator = r83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((sh6) listIterator.next()).a)) {
                    if (i83Var.m.isEmpty()) {
                        r83Var.B = cu5.u(new sh6(n5e.a(e68Var.d.c)));
                    } else {
                        r83Var.B = i83Var.m;
                    }
                }
            }
        }
        i83 i83Var3 = r83Var.J;
        if (!i83Var3.d || r83Var.N != j3) {
            r83Var.z(true);
            return;
        }
        j5 j5Var = i83Var3.i;
        if (j5Var == null) {
            r83Var.w();
            return;
        }
        String str = j5Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                r83Var.N = wkc.W(j5Var.c) - r83Var.M;
                r83Var.z(true);
                return;
            } catch (c68 e2) {
                r83Var.y(e2);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            r83Var.A(j5Var, new q83());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            r83Var.A(j5Var, new zrf((byte) 16));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            r83Var.w();
        } else {
            r83Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // dl7
    public final void g(boolean z) {
        jq5 jq5Var;
        jq5 jq5Var2;
        jq5 jq5Var3;
        jq5 jq5Var4;
        v91 v91Var = (v91) this.b;
        v91Var.finishFragment();
        jq5Var = ((e) v91Var).parentLayout;
        if (jq5Var != null) {
            jq5Var2 = ((e) v91Var).parentLayout;
            if (jq5Var2.getFragmentStack().size() >= 2) {
                jq5Var3 = ((e) v91Var).parentLayout;
                List fragmentStack = jq5Var3.getFragmentStack();
                jq5Var4 = ((e) v91Var).parentLayout;
                e eVar = (e) fragmentStack.get(jq5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof kw1) {
                    ((kw1) eVar).k6(v91Var.Q, v91Var.R + 86400, z);
                    return;
                }
                return;
            }
        }
        kw1 kw1Var = v91Var.O;
        if (kw1Var != null) {
            kw1Var.k6(v91Var.Q, v91Var.R + 86400, z);
        }
    }

    @Override // gg6
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        ((r83) this.b).x((e68) jg6Var, j, j2);
    }

    @Override // bm8
    public final TextureView j() {
        return null;
    }

    @Override // uu1
    public final void k(String str) {
        ((kw1) ((jo0) this.b).c).sa(str, false);
    }

    @Override // zsa
    public final float l0() {
        return k10.d(9.66f, nh0.h(((i81) this.b).Q), 0);
    }

    @Override // mc9
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        vf2 vf2Var = (vf2) this.b;
        vf2Var.a.wb(null, vf2Var.e, vf2Var.b, view, 0.0f, 0.0f, bd9Var, false, z, z2, false);
        bm.f3(new ab2(this, (byte) 4));
    }

    @Override // mc9
    public final boolean n() {
        return true;
    }

    @Override // mc9
    public final boolean o() {
        return false;
    }

    @Override // zsa
    public final int o0() {
        return ((i81) this.b).R;
    }

    @Override // b87
    public final void q(y77 y77Var, c87 c87Var) {
        qe1 qe1Var = (qe1) this.b;
        Handler handler = qe1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = qe1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (y77Var == ((pe1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new oe1(this, i2 < arrayList.size() ? (pe1) arrayList.get(i2) : null, c87Var, y77Var), y77Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // mc9
    public final boolean t() {
        return false;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        hja hjaVar = (hja) obj;
        jj2 jj2Var = (jj2) this.b;
        if (hjaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        e13 e13Var = (e13) jj2Var.c;
        z03 z03Var = e13.r;
        e13Var.h();
        e13Var.m.h((o23) e13Var.e.b, null);
        e13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // xj1
    public final void u(boolean z) {
        ((pwc) this.b).setEditPillHidden(z);
    }

    @Override // xj1
    public final void v(RectF rectF) {
        ((pwc) this.b).l(rectF);
    }

    public final void w(rk0 rk0Var, qk0 qk0Var) {
        Object obj = this.b;
        vt4 vt4Var = (vt4) obj;
        if (vt4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (vt4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        vt4 vt4Var2 = (vt4) obj;
        kk0 kk0Var = (kk0) vt4Var2.D("androidx.biometric.BiometricFragment");
        if (kk0Var == null) {
            kk0Var = new kk0();
            se0 se0Var = new se0(vt4Var2);
            se0Var.f(0, kk0Var, "androidx.biometric.BiometricFragment");
            se0Var.e(true, true);
            vt4Var2.A(true);
            vt4Var2.E();
        }
        ts4 k = kk0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        kk0Var.m0.d = rk0Var;
        int a = q1e.a(rk0Var, qk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && qk0Var == null) {
            kk0Var.m0.e = gpe.a();
        } else {
            kk0Var.m0.e = qk0Var;
        }
        boolean R = kk0Var.R();
        vk0 vk0Var = kk0Var.m0;
        if (R) {
            vk0Var.i = kk0Var.q(R.string.confirm_device_credential_password);
        } else {
            vk0Var.i = null;
        }
        if (kk0Var.R() && new ok0(new nk0((Context) k, (byte) 0)).a(dv7.d4) != 0) {
            kk0Var.m0.l = true;
            kk0Var.T();
        } else if (kk0Var.m0.n) {
            kk0Var.l0.postDelayed(new jk0(kk0Var), 600L);
        } else {
            kk0Var.Y();
        }
    }

    @Override // zsa
    public final void x(boolean z) {
        nn0 nn0Var = ((i81) this.b).U;
        if (nn0Var == null || nn0Var.f == z) {
            return;
        }
        nn0Var.a(z, true);
    }

    public final LongSparseArray y(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // xj1
    public final View z() {
        return (pwc) this.b;
    }

    @Override // y2a
    public final void d() {
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // mc9
    public final void s() {
    }

    @Override // y2a
    public final void a(float f) {
    }

    @Override // pf8
    public final void i(ArrayList arrayList) {
    }

    @Override // bm8
    public final void l(pa7 pa7Var) {
    }

    @Override // uu1
    public final void p(int i) {
    }

    @Override // vb1
    public final void w0(eo7 eo7Var) {
    }

    @Override // uu1
    public final void f(boolean z, boolean z2) {
    }

    public fid(Context context) {
        String e2;
        this.a = (byte) 0;
        ndb a = ndb.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(ndb.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public /* synthetic */ fid(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fid(LaunchActivity launchActivity, Executor executor, j2e j2eVar) {
        this.a = (byte) 10;
        if (launchActivity == null) {
            jh6.j("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            vt4 t = launchActivity.t();
            vk0 vk0Var = (vk0) new dk9(launchActivity).k(vk0.class);
            this.b = t;
            vk0Var.b = executor;
            vk0Var.c = j2eVar;
            return;
        }
        jh6.j("Executor must not be null.");
        throw null;
    }

    @Override // mc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
