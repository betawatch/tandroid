// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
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
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j75 implements n97, ia7, gx0, v8a, ok, v08, q22, hmb, ae1, hoe, j97, oj5, ul4, SuccessContinuation, fr4 {
    public static volatile j75 c;
    public static volatile j75 e;
    public final /* synthetic */ byte a;
    public Object b;
    public static final Object d = new Object();
    public static final k9g f = new k9g(3);

    public j75(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ConcurrentHashMap();
                break;
            case 2:
                egh eghVar = egh.c;
                ovf ovfVar = new ovf((Object) new heh[]{fm5.f, f}, (byte) 11);
                Charset charset = f9h.a;
                this.b = ovfVar;
                break;
            case 10:
                this.b = new CopyOnWriteArrayList();
                break;
            case 13:
                this.b = new LongSparseArray();
                break;
            case 24:
                this.b = new LinkedHashMap();
                break;
            case 27:
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public static j75 A() {
        if (e == null) {
            synchronized (d) {
                if (e == null) {
                    e = new j75((byte) 1);
                }
            }
        }
        j75 j75Var = e;
        ryh.h(j75Var);
        return j75Var;
    }

    public final Set B() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.b)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.b);
        }
        return unmodifiableSet;
    }

    @Override // q22
    public final void B0() {
        byte b = this.a;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        nm.i3(new xe((Object) this, i, (byte) 7), 50L);
    }

    public final nj2 D() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (nj2 nj2Var : ((LinkedHashMap) this.b).values()) {
            arrayList.add(nj2Var.b);
            arrayList2.add(nj2Var.c);
            arrayList3.add(nj2Var.d);
            arrayList4.add(nj2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        wyh.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new nj2(iArr3, yuh.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), yuh.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), yuh.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // v08
    public final void G0(Object obj) {
        zk0 zk0Var = (zk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (zk0Var.S()) {
                zk0Var.X(zk0Var.q(R.string.fingerprint_not_recognized));
            }
            kl0 kl0Var = zk0Var.p0;
            if (kl0Var.l) {
                Executor executor = kl0Var.b;
                if (executor == null) {
                    executor = new xk0((byte) 1);
                }
                executor.execute(new qk0(zk0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            kl0 kl0Var2 = zk0Var.p0;
            mr7 mr7Var = kl0Var2.s;
            if (mr7Var == null) {
                mr7Var = new mr7();
                kl0Var2.s = mr7Var;
            }
            kl0.f(mr7Var, Boolean.FALSE);
        }
    }

    public final void J(long j, long j2, long j3, Object obj) {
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

    public final Object K(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override // q22
    public final void K0(Object obj) {
        switch (this.a) {
            case 15:
                break;
            default:
                ag2 ag2Var = new ag2(obj, null, true, (byte) 3);
                ig2 ig2Var = (ig2) this.b;
                ag2Var.a2 = ig2Var.X1;
                ag2Var.p1(ig2Var.t1.a());
                ag2Var.N1 = new cg2(this, 1 == true ? 1 : 0);
                ig2Var.M0(ag2Var);
                break;
        }
    }

    @Override // q22
    public final boolean L1() {
        switch (this.a) {
            case 15:
                return false;
            default:
                System.currentTimeMillis();
                return true;
        }
    }

    public final void N() {
        ((dz0) this.b).q0 = false;
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b = this.a;
    }

    public final void O(um1 um1Var) {
        ((dz0) this.b).J0 = um1Var;
    }

    public final void P() {
        ((dz0) this.b).show();
    }

    public final void Q(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        if ((serviceConnection instanceof cbi) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    public final boolean R(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((v4g.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof cbi) {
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

    @Override // j97
    public final Paint.FontMetricsInt S() {
        return ((w22) this.b).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // q22
    public final void V(k2d k2dVar) {
        byte b = this.a;
    }

    @Override // q22
    public final boolean Z() {
        byte b = this.a;
        return false;
    }

    @Override // hoe
    public final boolean a() {
        ule uleVar;
        ule uleVar2;
        kj1 kj1Var = (kj1) this.b;
        uleVar = ((e) kj1Var).resourceProvider;
        if (uleVar == null) {
            return yle.I.o();
        }
        uleVar2 = ((e) kj1Var).resourceProvider;
        return uleVar2.a();
    }

    @Override // ul4
    public final boolean b(ol4 ol4Var) {
        return false;
    }

    @Override // oj5
    public final void d(pj5 pj5Var, long j) {
        ec2 ec2Var = (ec2) this.b;
        ec2Var.l0(ec2Var.getMessagesController().O0(Long.valueOf(j)), pj5Var);
    }

    @Override // ia7
    public final void e(p97 p97Var, boolean z) {
        mq mqVar;
        nq nqVar = (nq) this.b;
        p97 k = p97Var.k();
        int i = 0;
        boolean z2 = k != p97Var;
        if (z2) {
            p97Var = k;
        }
        mq[] mqVarArr = nqVar.Y;
        int length = mqVarArr != null ? mqVarArr.length : 0;
        while (true) {
            if (i < length) {
                mqVar = mqVarArr[i];
                if (mqVar != null && mqVar.h == p97Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                mqVar = null;
                break;
            }
        }
        if (mqVar != null) {
            if (!z2) {
                nqVar.h(mqVar, z);
            } else {
                nqVar.f(mqVar.a, mqVar, k);
                nqVar.h(mqVar, true);
            }
        }
    }

    @Override // fr4
    public final Object f(gr4 gr4Var, wy2 wy2Var) {
        Object f2 = ((ey3) this.b).f(new aa3(gr4Var, (byte) 0), wy2Var);
        return f2 == sz2.a ? f2 : a8f.a;
    }

    @Override // v8a
    public final int f0() {
        return 0;
    }

    @Override // v8a
    public final CharSequence getContentDescription() {
        j40 j40Var = (j40) this.b;
        return fj6.a0("AccDescrPlayerDuration", null, 2131754801, fj6.G(j40Var.v2 / 60, "Minutes", new Object[0]) + ' ' + fj6.G(j40Var.v2 % 60, "Seconds", new Object[0]), fj6.G(j40Var.w2 / 60, "Minutes", new Object[0]) + ' ' + fj6.G(j40Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override // hmb
    public final boolean h(long j, int i, int i2, int i3, imb imbVar) {
        ea1 ea1Var = (ea1) this.b;
        if (ea1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= ea1Var.b.getChildCount()) {
                    break;
                }
                View childAt = ea1Var.b.getChildAt(i4);
                if (childAt instanceof ba1) {
                    ba1 ba1Var = (ba1) childAt;
                    if (ba1Var.n != null) {
                        for (int i5 = 0; i5 < ba1Var.n.size(); i5++) {
                            ArrayList arrayList = ((ca1) ba1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = ba1Var.n.keyAt(i5);
                                ea1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) ba1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    imbVar.c = imageReceiver;
                                    ag0 ag0Var = ea1Var.m0;
                                    if (ag0Var == null) {
                                        ag0Var = new ag0(this, (byte) 27);
                                        ea1Var.m0 = ag0Var;
                                    }
                                    imbVar.e = ag0Var;
                                    imbVar.a = ba1Var;
                                    imbVar.g = ea1Var.fragmentView;
                                    imbVar.h = nm.M(36.0f);
                                    imbVar.i = ea1Var.fragmentView.getBottom();
                                    imbVar.b = null;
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

    @Override // n97
    public final boolean j(p97 p97Var, MenuItem menuItem) {
        f9 f9Var = ((ActionMenuView) this.b).T;
        if (f9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((q8b) f9Var).b).d0.c).iterator();
        while (it.hasNext()) {
            if (((vu4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // q22
    public final void k(o1 o1Var) {
        int i;
        switch (this.a) {
            case 15:
                i = ((e) ((y51) this.b)).currentAccount;
                ex7.f(i).d(o1Var);
                break;
            default:
                o1Var.run();
                break;
        }
    }

    @Override // ul4
    public final void m(dc7 dc7Var) {
        uq2 uq2Var = (uq2) this.b;
        uq2Var.s1.presentFragment(l7a.M(uq2Var.a, dc7Var));
        uq2Var.dismiss();
    }

    @Override // n97
    public final void n(p97 p97Var) {
        whe wheVar = ((ActionMenuView) this.b).O;
        if (wheVar != null) {
            wheVar.n(p97Var);
        }
    }

    @Override // v8a
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f2);
        }
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var == null || !dc7Var.W3()) {
            return;
        }
        ((j40) this.b).S0(dc7Var, false);
    }

    @Override // q22
    public final void o0() {
        byte b = this.a;
    }

    @Override // hoe
    public final boolean p() {
        return false;
    }

    @Override // ul4
    public final boolean q() {
        return false;
    }

    public final void r(nj2 nj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        long[] jArr = nj2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(nj2Var.e[0]), nj2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        switch (this.a) {
            case 15:
                break;
            default:
                ig2 ig2Var = (ig2) this.b;
                try {
                    HashMap<Object, Object> selectedPhotos = ig2Var.Q1.s1.getSelectedPhotos();
                    if (!selectedPhotos.isEmpty()) {
                        bw6 bw6Var = (bw6) selectedPhotos.values().iterator().next();
                        String str = bw6Var.h;
                        if (str == null) {
                            str = bw6Var.I;
                        }
                        if (str != null) {
                            File file = new File(pg4.B(4), Utilities.b.nextInt() + ".jpg");
                            Point f1 = nm.f1();
                            Bitmap H = zt5.H(str, null, (float) f1.x, (float) f1.y, true);
                            H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                            ag2 ag2Var = new ag2(new nxf(file, file, ""), H, false, (byte) 2);
                            ag2Var.a2 = ig2Var.X1;
                            ag2Var.q1(false, false, 0.2f);
                            ag2Var.p1(ig2Var.t1.a());
                            ag2Var.N1 = new cg2(this, 0 == true ? 1 : 0);
                            ig2Var.M0(ag2Var);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
                break;
        }
    }

    @Override // hmb
    public final void s(long j, int i, dg8 dg8Var) {
        ea1 ea1Var = (ea1) this.b;
        if (ea1Var.b == null) {
            dg8Var.run();
        }
        ea1Var.b.post(dg8Var);
    }

    @Override // hoe
    public final void t(boolean z) {
        ule uleVar;
        ule uleVar2;
        kj1 kj1Var = (kj1) this.b;
        uleVar = ((e) kj1Var).resourceProvider;
        if (uleVar instanceof jj1) {
            uleVar2 = ((e) kj1Var).resourceProvider;
            kj1 kj1Var2 = ((jj1) uleVar2).a;
            kj1Var2.N = !kj1Var2.N;
            kj1Var2.s1();
            kj1Var2.o1(false);
        }
        kj1Var.j1(a(), false);
        kj1Var.o1(false);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        ila ilaVar = (ila) obj;
        u03 u03Var = ((s03) this.b).e;
        if (ilaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        p03 p03Var = u03.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{u03Var.h(), u03Var.m.h((e23) u03Var.e.b, null)});
    }

    public final void u(gl0 gl0Var, fl0 fl0Var) {
        dv4 dv4Var = (dv4) this.b;
        if (dv4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (dv4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        dv4 dv4Var2 = (dv4) this.b;
        zk0 zk0Var = (zk0) dv4Var2.D("androidx.biometric.BiometricFragment");
        if (zk0Var == null) {
            zk0Var = new zk0();
            jf0 jf0Var = new jf0(dv4Var2);
            jf0Var.f(0, zk0Var, "androidx.biometric.BiometricFragment");
            jf0Var.e(true, true);
            dv4Var2.A(true);
            dv4Var2.E();
        }
        du4 k = zk0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        zk0Var.p0.d = gl0Var;
        int a = lug.a(gl0Var, fl0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && fl0Var == null) {
            zk0Var.p0.e = mjh.a();
        } else {
            zk0Var.p0.e = fl0Var;
        }
        boolean R = zk0Var.R();
        kl0 kl0Var = zk0Var.p0;
        if (R) {
            kl0Var.i = zk0Var.q(R.string.confirm_device_credential_password);
        } else {
            kl0Var.i = null;
        }
        if (zk0Var.R() && new dl0(new cl0(k)).a(ex7.d4) != 0) {
            zk0Var.p0.l = true;
            zk0Var.T();
        } else if (zk0Var.p0.n) {
            zk0Var.o0.postDelayed(new yk0(zk0Var), 600L);
        } else {
            zk0Var.Y();
        }
    }

    @Override // j97
    public final void x0(int i, int i2, CharSequence charSequence, boolean z) {
        w22 w22Var = (w22) this.b;
        if (w22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                oz3.l(spannableStringBuilder, w22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            w22Var.j0().setText(spannableStringBuilder);
            w22Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final LongSparseArray z(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // ia7
    public final boolean z0(p97 p97Var) {
        Window.Callback callback;
        nq nqVar = (nq) this.b;
        if (p97Var != p97Var.k() || !nqVar.S || (callback = nqVar.f.getCallback()) == null || nqVar.d0) {
            return true;
        }
        callback.onMenuOpened(ex7.s1, p97Var);
        return true;
    }

    private final void E() {
    }

    private final void F() {
    }

    private final void H() {
    }

    private final void I() {
    }

    @Override // ul4
    public final void g() {
    }

    @Override // v8a
    public final void y() {
    }

    private final void G(Object obj) {
    }

    private final void w(k2d k2dVar) {
    }

    private final void x(k2d k2dVar) {
    }

    @Override // j97
    public final void H0(String str) {
    }

    @Override // hmb
    public final void c(boolean z) {
    }

    @Override // j97
    public final void g0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // ul4
    public final void i(dc7 dc7Var, View view, int i) {
    }

    @Override // j97
    public final void t0(ntb ntbVar, boolean z, int i) {
    }

    public /* synthetic */ j75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public j75(s03 s03Var, String str) {
        this.a = (byte) 26;
        this.b = s03Var;
    }

    public j75(LaunchActivity launchActivity, Executor executor, nvg nvgVar) {
        this.a = (byte) 12;
        if (launchActivity == null) {
            ej6.j("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            dv4 s = launchActivity.s();
            kl0 kl0Var = (kl0) new hj8(launchActivity).L1(kl0.class);
            this.b = s;
            kl0Var.b = executor;
            kl0Var.c = nvgVar;
            return;
        }
        ej6.j("Executor must not be null.");
        throw null;
    }

    public j75(Context context, ule uleVar) {
        this.a = (byte) 14;
        dz0 dz0Var = new dz0(1, uleVar, context, false);
        this.b = dz0Var;
        dz0Var.D();
    }

    private final void L(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void M(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void v(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
