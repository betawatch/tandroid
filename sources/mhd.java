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
import java.util.HashMap;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mhd implements qb1, jc6, wx2, uk8, qx7, dsa, xj7, x67, d2a, qu1, ke8, sj1, vj, hb9, SuccessContinuation, p8a, bf6 {
    public static mhd b;
    public static final ey4 c;
    public static final vrf d;
    public final Object a;

    static {
        byte b2 = 1;
        c = new ey4(b2);
        d = new vrf(b2);
    }

    public mhd(byte b2) {
        ftf ftfVar;
        w87 w87Var;
        switch (b2) {
            case 2:
                try {
                    ftfVar = (ftf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    ftfVar = d;
                }
                ctf ctfVar = new ctf(vrf.b, ftfVar);
                Charset charset = gsf.a;
                this.a = ctfVar;
                break;
            case 7:
                this.a = new AtomicInteger(0);
                break;
            case 9:
                this.a = new CopyOnWriteArrayList();
                break;
            case 12:
                this.a = new LongSparseArray();
                break;
            case 24:
                this.a = new HashMap();
                break;
            case 29:
                this.a = new z7b(kgc.b);
                break;
            default:
                o39 o39Var = o39.c;
                try {
                    w87Var = (w87) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    w87Var = c;
                }
                w87[] w87VarArr = {ey4.b, w87Var};
                uo6 uo6Var = new uo6();
                uo6Var.a = w87VarArr;
                Charset charset2 = yv5.a;
                this.a = uo6Var;
                break;
        }
    }

    public static synchronized mhd M(Context context) {
        mhd O;
        synchronized (mhd.class) {
            O = O(context.getApplicationContext());
        }
        return O;
    }

    public static synchronized mhd O(Context context) {
        mhd mhdVar;
        synchronized (mhd.class) {
            mhdVar = b;
            if (mhdVar == null) {
                mhdVar = new mhd(context);
                b = mhdVar;
            }
        }
        return mhdVar;
    }

    @Override // sj1
    public final void A(RectF rectF) {
        ((vvc) this.a).l(rectF);
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        o92 o92Var = (o92) this.a;
        o92Var.W(z, i, i2, 0L, false);
        kb7 kb7Var = o92Var.l0;
        if (kb7Var != null) {
            kb7Var.g();
            o92Var.l0 = null;
        }
    }

    @Override // qb1
    public final void C(String str) {
        w8 w8Var = (w8) this.a;
        w8Var.finishFragment(false);
        c64 c64Var = w8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) c64Var.b;
        w8 w8Var2 = (w8) c64Var.c;
        String str2 = LaunchActivity.C1;
        wd wdVar = new wd(3, null, launchActivity);
        wdVar.j0 = false;
        wdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new vy3(wdVar, w8Var2, (byte) 13));
    }

    @Override // jc6
    public final void D(int i, int i2) {
        ((ie9) this.a).n(i, i2, null);
    }

    @Override // hb9
    public final boolean E() {
        return false;
    }

    @Override // ke8
    public final void F() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((gw1) this.a).startActivityForResult(createChooser, 1);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final x7b G() {
        Object objectVolatile = wx.a.getObjectVolatile((z7b) this.a, z7b.e);
        if (objectVolatile == xod.a) {
            objectVolatile = null;
        }
        return (x7b) objectVolatile;
    }

    @Override // sj1
    public final View H() {
        return (vvc) this.a;
    }

    public final void I(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.a;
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

    public final Object J(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.a).get(j);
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
    public final void K(x7b x7bVar) {
        Object obj;
        Object obj2;
        x7bVar.getClass();
        z7b z7bVar = (z7b) this.a;
        do {
            Object objectVolatile = wx.a.getObjectVolatile(z7bVar, z7b.e);
            obj = xod.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            x7b x7bVar2 = (x7b) obj2;
            if (!(x7bVar2 instanceof ac9 ? true : dw5.a(x7bVar2, kgc.b))) {
                if (!(x7bVar2 instanceof o83)) {
                    if (!(x7bVar2 instanceof al4)) {
                        throw new ur2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (x7bVar2 != null) {
                    obj = x7bVar2;
                }
            }
            x7bVar2 = x7bVar;
            if (obj2 == null) {
            }
            if (x7bVar2 != null) {
            }
        } while (!z7bVar.d(obj2, obj));
    }

    @Override // bf6
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        w48 w48Var = (w48) ef6Var;
        m83 m83Var = (m83) this.a;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        if (i != 0) {
            q9b q9bVar = w48Var.d;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        m83Var.r.v(new ze6(ye6Var), w48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // qb1
    public final boolean L(String str, jb1 jb1Var) {
        return false;
    }

    public final synchronized void N() {
        qcb qcbVar = (qcb) this.a;
        ReentrantLock reentrantLock = qcbVar.a;
        reentrantLock.lock();
        try {
            qcbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // d2a
    public final boolean U(int i, View view) {
        return false;
    }

    @Override // qx7
    public final void W(Object obj) {
        fk0 fk0Var = (fk0) this.a;
        if (((Boolean) obj).booleanValue()) {
            if (fk0Var.S()) {
                fk0Var.X(fk0Var.q(R.string.fingerprint_not_recognized));
            }
            qk0 qk0Var = fk0Var.m0;
            if (qk0Var.l) {
                Executor executor = qk0Var.b;
                if (executor == null) {
                    executor = new dk0((byte) 1);
                }
                executor.execute(new wj0(fk0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            qk0 qk0Var2 = fk0Var.m0;
            jo7 jo7Var = qk0Var2.s;
            if (jo7Var == null) {
                jo7Var = new jo7();
                qk0Var2.s = jo7Var;
            }
            qk0.f(jo7Var, Boolean.FALSE);
        }
    }

    @Override // uk8
    public final void b(k97 k97Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.N0(true);
        }
    }

    @Override // bf6
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        ng6 ng6Var;
        w48 w48Var = (w48) ef6Var;
        m83 m83Var = (m83) this.a;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        rd rdVar = new rd((Object) iOException, i, (byte) 8);
        synchronized (m83Var.u) {
            size = m83Var.B.size();
            ws5 listIterator = m83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) m83Var.A.get(((ng6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        we6 we6Var = new we6(false, size, i2, 1, 0);
        m83Var.n.getClass();
        xe6 t3 = lff.t3(we6Var, rdVar);
        if (t3 != null && t3.a == 1) {
            Uri uri = w48Var.b.a;
            synchronized (m83Var.u) {
                ws5 listIterator2 = m83Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        ng6Var = null;
                        break;
                    }
                    ng6Var = (ng6) listIterator2.next();
                    if (uri.equals(ng6Var.a)) {
                        break;
                    }
                }
                if (ng6Var != null) {
                    m83Var.A.put(ng6Var.b, Long.valueOf(t3.b + j));
                }
            }
            if (ng6Var != null) {
                m83Var.I.postDelayed(m83Var.w, 0L);
                m83Var.r.t(ze6Var, w48Var.c, iOException, true);
                m83Var.n.getClass();
                return f27.y;
            }
        }
        m83Var.n.getClass();
        long v3 = lff.v3(rdVar);
        cf6 cf6Var = v3 == -9223372036854775807L ? f27.E : new cf6(0, v3);
        boolean a = cf6Var.a();
        m83Var.r.t(ze6Var, w48Var.c, iOException, !a);
        if (!a) {
            m83Var.n.getClass();
        }
        return cf6Var;
    }

    @Override // d2a
    public final void c(int i, boolean z) {
        ai1 ai1Var = ((yh1) this.a).f;
        ai1Var.E = i;
        ai1Var.d(true);
    }

    @Override // qb1
    public final String c0() {
        return null;
    }

    @Override // x67
    public final void e(u67 u67Var, y67 y67Var) {
        ((le1) this.a).f.removeCallbacksAndMessages(u67Var);
    }

    @Override // bf6
    public final void e0(ef6 ef6Var, long j, long j2) {
        long j3;
        w48 w48Var = (w48) ef6Var;
        m83 m83Var = (m83) this.a;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        m83Var.n.getClass();
        m83Var.r.p(ze6Var, w48Var.c);
        d83 d83Var = (d83) w48Var.f;
        d83 d83Var2 = m83Var.J;
        int size = d83Var2 == null ? 0 : d83Var2.l.size();
        long j4 = d83Var.b(0).b;
        int i = 0;
        while (i < size && m83Var.J.b(i).b < j4) {
            i++;
        }
        if (d83Var.d) {
            if (size - i > d83Var.l.size()) {
                vnd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = m83Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || d83Var.h * 1000 > j5) {
                    m83Var.O = 0;
                } else {
                    vnd.f("DashMediaSource", "Loaded stale dynamic manifest: " + d83Var.h + ", " + m83Var.P);
                }
            }
            int i2 = m83Var.O;
            m83Var.O = i2 + 1;
            if (i2 < m83Var.n.u3(w48Var.c)) {
                m83Var.I.postDelayed(m83Var.w, Math.min((m83Var.O - 1) * 1000, 5000));
                return;
            } else {
                m83Var.H = new rm2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        m83Var.J = d83Var;
        m83Var.K &= d83Var.d;
        m83Var.L = j - j2;
        m83Var.M = j;
        m83Var.Q += i;
        Uri uri = w48Var.b.a;
        synchronized (m83Var.u) {
            ws5 listIterator = m83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((ng6) listIterator.next()).a)) {
                    if (d83Var.m.isEmpty()) {
                        m83Var.B = ys5.u(new ng6(u4e.a(w48Var.d.c)));
                    } else {
                        m83Var.B = d83Var.m;
                    }
                }
            }
        }
        d83 d83Var3 = m83Var.J;
        if (!d83Var3.d || m83Var.N != j3) {
            m83Var.z(true);
            return;
        }
        j5 j5Var = d83Var3.i;
        if (j5Var == null) {
            m83Var.w();
            return;
        }
        String str = j5Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                m83Var.N = dkc.W(j5Var.c) - m83Var.M;
                m83Var.z(true);
                return;
            } catch (u48 e) {
                m83Var.y(e);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            m83Var.A(j5Var, new l83());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            m83Var.A(j5Var, new grf((byte) 16));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            m83Var.w();
        } else {
            m83Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // jc6
    public final void f(int i, int i2) {
        ((ie9) this.a).j(i, i2);
    }

    @Override // xj7
    public final void i(boolean z) {
        fp5 fp5Var;
        fp5 fp5Var2;
        fp5 fp5Var3;
        fp5 fp5Var4;
        p91 p91Var = (p91) this.a;
        p91Var.finishFragment();
        fp5Var = ((e) p91Var).parentLayout;
        if (fp5Var != null) {
            fp5Var2 = ((e) p91Var).parentLayout;
            if (fp5Var2.getFragmentStack().size() >= 2) {
                fp5Var3 = ((e) p91Var).parentLayout;
                List fragmentStack = fp5Var3.getFragmentStack();
                fp5Var4 = ((e) p91Var).parentLayout;
                e eVar = (e) fragmentStack.get(fp5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof gw1) {
                    ((gw1) eVar).k6(p91Var.Q, p91Var.R + 86400, z);
                    return;
                }
                return;
            }
        }
        gw1 gw1Var = p91Var.O;
        if (gw1Var != null) {
            gw1Var.k6(p91Var.Q, p91Var.R + 86400, z);
        }
    }

    @Override // qu1
    public final void j(String str) {
        ((gw1) ((eo0) this.a).c).sa(str, false);
    }

    @Override // uk8
    public final TextureView k() {
        return null;
    }

    @Override // jc6
    public final void l(int i, int i2) {
        ((ie9) this.a).p(i, i2);
    }

    @Override // dsa
    public final float l0() {
        return f10.d(9.66f, hh0.h(((d81) this.a).Q), 0);
    }

    @Override // x67
    public final void n(u67 u67Var, y67 y67Var) {
        le1 le1Var = (le1) this.a;
        Handler handler = le1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = le1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (u67Var == ((ke1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new je1(this, i2 < arrayList.size() ? (ke1) arrayList.get(i2) : null, y67Var, u67Var), u67Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // hb9
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        rf2 rf2Var = (rf2) this.a;
        rf2Var.a.wb(null, rf2Var.e, rf2Var.b, view, 0.0f, 0.0f, wb9Var, false, z, z2, false);
        ul.e3(new ge2(this, (byte) 2));
    }

    @Override // dsa
    public final int p0() {
        return ((d81) this.a).R;
    }

    public final void q(mk0 mk0Var, lk0 lk0Var) {
        Object obj = this.a;
        qt4 qt4Var = (qt4) obj;
        if (qt4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (qt4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        qt4 qt4Var2 = (qt4) obj;
        fk0 fk0Var = (fk0) qt4Var2.D("androidx.biometric.BiometricFragment");
        if (fk0Var == null) {
            fk0Var = new fk0();
            ne0 ne0Var = new ne0(qt4Var2);
            ne0Var.f(0, fk0Var, "androidx.biometric.BiometricFragment");
            ne0Var.e(true, true);
            qt4Var2.A(true);
            qt4Var2.E();
        }
        ns4 k = fk0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        fk0Var.m0.d = mk0Var;
        int a = x0e.a(mk0Var, lk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && lk0Var == null) {
            fk0Var.m0.e = noe.a();
        } else {
            fk0Var.m0.e = lk0Var;
        }
        boolean R = fk0Var.R();
        qk0 qk0Var = fk0Var.m0;
        if (R) {
            qk0Var.i = fk0Var.q(R.string.confirm_device_credential_password);
        } else {
            qk0Var.i = null;
        }
        if (fk0Var.R() && new jk0(new ik0(k, (byte) 0)).a(yt7.d4) != 0) {
            fk0Var.m0.l = true;
            fk0Var.T();
        } else if (fk0Var.m0.n) {
            fk0Var.l0.postDelayed(new ek0(fk0Var), 600L);
        } else {
            fk0Var.Y();
        }
    }

    @Override // hb9
    public final boolean r() {
        return true;
    }

    @Override // hb9
    public final boolean s() {
        return false;
    }

    @Override // jc6
    public final void t(int i, int i2) {
        ((ie9) this.a).q(i, i2);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        mia miaVar = (mia) obj;
        fj2 fj2Var = (fj2) this.a;
        if (miaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        z03 z03Var = (z03) fj2Var.c;
        u03 u03Var = z03.r;
        z03Var.h();
        z03Var.m.h((j23) z03Var.e.b, null);
        z03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // sj1
    public final void u(boolean z) {
        ((vvc) this.a).setEditPillHidden(z);
    }

    @Override // bf6
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        ((m83) this.a).x((w48) ef6Var, j, j2);
    }

    public final LongSparseArray x(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.a).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // dsa
    public final void y(boolean z) {
        in0 in0Var = ((d81) this.a).U;
        if (in0Var == null || in0Var.f == z) {
            return;
        }
        in0Var.a(z, true);
    }

    @Override // d2a
    public final void d() {
    }

    @Override // qb1
    public final void onDismiss() {
    }

    @Override // hb9
    public final void z() {
    }

    @Override // d2a
    public final void a(float f) {
    }

    @Override // ke8
    public final void h(ArrayList arrayList) {
    }

    @Override // uk8
    public final void m(k97 k97Var) {
    }

    @Override // qu1
    public final void o(int i) {
    }

    @Override // qb1
    public final void w0(ym7 ym7Var) {
    }

    @Override // qu1
    public final void g(boolean z, boolean z2) {
    }

    public mhd(Context context) {
        String e;
        qcb a = qcb.a(context);
        this.a = a;
        a.b();
        String e2 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e2) || (e = a.e(qcb.f("googleSignInOptions", e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e);
        } catch (JSONException unused) {
        }
    }

    public /* synthetic */ mhd(Object obj) {
        this.a = obj;
    }

    public mhd(LaunchActivity launchActivity, Executor executor, q1e q1eVar) {
        if (launchActivity == null) {
            eg6.i("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            qt4 t = launchActivity.t();
            qk0 qk0Var = (qk0) new sg9(launchActivity).i(qk0.class);
            this.a = t;
            qk0Var.b = executor;
            qk0Var.c = q1eVar;
            return;
        }
        eg6.i("Executor must not be null.");
        throw null;
    }

    @Override // hb9
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
