// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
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
import java.io.FileInputStream;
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
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t25 implements d37, y37, rw0, ky9, qk, yt7, n59, z27, uu9, cj1, j22, i95, te5, z02, nh4, SuccessContinuation {
    public static volatile t25 b;
    public static volatile t25 d;
    public Object a;
    public static final Object c = new Object();
    public static final njf e = new njf(4);

    public t25(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                mnh mnhVar = mnh.c;
                pqf pqfVar = new pqf((Object) new olh[]{fh5.f, e}, (byte) 12);
                Charset charset = mgh.a;
                this.a = pqfVar;
                break;
            case 10:
                this.a = new CopyOnWriteArrayList();
                break;
            case 13:
                this.a = new LongSparseArray();
                break;
            case 26:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static t25 x() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new t25((byte) 1);
                }
            }
        }
        t25 t25Var = d;
        c7i.h(t25Var);
        return t25Var;
    }

    public final Set B() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final fh2 C() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (fh2 fh2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(fh2Var.b);
            arrayList2.add(fh2Var.c);
            arrayList3.add(fh2Var.d);
            arrayList4.add(fh2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        d7i.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new fh2(iArr3, h3i.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), h3i.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), h3i.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // z27
    public final Paint.FontMetricsInt D() {
        return ((kc1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // yt7
    public final void D1(Object obj) {
        sk0 sk0Var = (sk0) this.a;
        if (((Boolean) obj).booleanValue()) {
            if (sk0Var.S()) {
                sk0Var.X(sk0Var.q(R.string.fingerprint_not_recognized));
            }
            cl0 cl0Var = sk0Var.p0;
            if (cl0Var.l) {
                Executor executor = cl0Var.b;
                if (executor == null) {
                    executor = new qk0((byte) 1);
                }
                executor.execute(new jk0(sk0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            cl0 cl0Var2 = sk0Var.p0;
            sk7 sk7Var = cl0Var2.s;
            if (sk7Var == null) {
                sk7Var = new sk7();
                cl0Var2.s = sk7Var;
            }
            cl0.f(sk7Var, Boolean.FALSE);
        }
    }

    public final void E(long j, long j2, long j3, Object obj) {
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

    public final JSONObject F() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(vm2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        vm2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    vm2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            vm2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            vm2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public final Object G(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.a).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override // ky9
    public final int G0() {
        return 0;
    }

    public final void H() {
        ((ny0) this.a).q0 = false;
    }

    public final void I(ul1 ul1Var) {
        ((ny0) this.a).J0 = ul1Var;
    }

    @Override // z02
    public final void J(o1 o1Var) {
        o1Var.run();
    }

    public final void K() {
        ((ny0) this.a).show();
    }

    public final void L(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof jii) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    @Override // i95
    public final int N() {
        return pm.M(16.0f);
    }

    public final boolean O(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((hcg.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof jii) {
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

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        h31 h31Var = (h31) this.a;
        e eVar = h31Var.f;
        if (h31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof ku1) && ((ku1) eVar).a() == yhf.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < h31Var.e.size(); i2++) {
            int keyAt = h31Var.e.keyAt(i2);
            lgc lgcVar = new lgc();
            lgcVar.dialog_id = eVar.getUserConfig().e();
            lgcVar.id = keyAt;
            n57 n57Var = new n57(eVar.getCurrentAccount(), lgcVar, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(a69Var);
            eVar.getSendMessagesHelper().r0(n57Var, arrayList, a69Var, false, false, h31Var.f, null);
            i = lgcVar.id;
        }
        h31Var.j();
        w31.e();
        pm.i3(new g31(this, a69Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        be2 be2Var = (be2) this.a;
        try {
            HashMap<Object, Object> selectedPhotos = be2Var.Q1.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            vp6 vp6Var = (vp6) selectedPhotos.values().iterator().next();
            String str = vp6Var.h;
            if (str == null) {
                str = vp6Var.I;
            }
            if (str != null) {
                File file = new File(sc4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = pm.f1();
                Bitmap H = uo5.H(str, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                vd2 vd2Var = new vd2(new c5g(file, file, ""), H, false, (byte) 2);
                vd2Var.a2 = be2Var.X1;
                vd2Var.q1(false, false, 0.2f);
                vd2Var.p1(be2Var.t1.a());
                vd2Var.N1 = new xd2(this, 0 == true ? 1 : 0);
                be2Var.M0(vd2Var);
            }
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // i95
    public final void U(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.a).T.drawChild(canvas, view, j);
    }

    @Override // z27
    public final void Z(int i, int i2, CharSequence charSequence, boolean z) {
        fc1 fc1Var = ((kc1) this.a).f;
        if (fc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                lw3.l(spannableStringBuilder, fc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            fc1Var.setText(spannableStringBuilder);
            fc1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // nh4
    public final boolean a(jh4 jh4Var) {
        return false;
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // y37
    public final void b(f37 f37Var, boolean z) {
        oq oqVar;
        pq pqVar = (pq) this.a;
        f37 k = f37Var.k();
        int i = 0;
        boolean z2 = k != f37Var;
        if (z2) {
            f37Var = k;
        }
        oq[] oqVarArr = pqVar.Y;
        int length = oqVarArr != null ? oqVarArr.length : 0;
        while (true) {
            if (i < length) {
                oqVar = oqVarArr[i];
                if (oqVar != null && oqVar.h == f37Var) {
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
                pqVar.h(oqVar, z);
            } else {
                pqVar.f(oqVar.a, oqVar, k);
                pqVar.h(oqVar, true);
            }
        }
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    @Override // i95
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // te5
    public final void d(ue5 ue5Var, long j) {
        ba2 ba2Var = (ba2) this.a;
        ba2Var.j0(ba2Var.getMessagesController().O0(Long.valueOf(j)), ue5Var);
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // uu9
    public final void g(int i, boolean z) {
        mh1 mh1Var = ((kh1) this.a).f;
        mh1Var.H = i;
        mh1Var.d(true);
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        d40 d40Var = (d40) this.a;
        return md6.a0("AccDescrPlayerDuration", null, 2131754801, md6.G(d40Var.v2 / 60, "Minutes", new Object[0]) + ' ' + md6.G(d40Var.v2 % 60, "Seconds", new Object[0]), md6.G(d40Var.w2 / 60, "Minutes", new Object[0]) + ' ' + md6.G(d40Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override // d37
    public final boolean j(f37 f37Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((dk8) h9Var).b).d0.c).iterator();
        while (it.hasNext()) {
            if (((nq4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // j22
    public final void k(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((ku1) ((f12) this.a).n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override // z02
    public final void k1(Object obj) {
        vd2 vd2Var = new vd2(obj, null, true, (byte) 3);
        be2 be2Var = (be2) this.a;
        vd2Var.a2 = be2Var.X1;
        vd2Var.p1(be2Var.t1.a());
        vd2Var.N1 = new xd2(this, 1 == true ? 1 : 0);
        be2Var.M0(vd2Var);
    }

    @Override // nh4
    public final void l(n57 n57Var) {
        jo2 jo2Var = (jo2) this.a;
        jo2Var.s1.presentFragment(bx9.M(jo2Var.a, n57Var));
        jo2Var.dismiss();
    }

    @Override // i95
    public final int m() {
        return ((ChatAttachAlertPhotoLayout) this.a).d.i4;
    }

    @Override // ky9
    public final void n(boolean z, float f) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f);
        }
        n57 n57Var = MediaController.x().y0;
        if (n57Var == null || !n57Var.W3()) {
            return;
        }
        ((d40) this.a).S0(n57Var, false);
    }

    @Override // j22
    public final void o(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        ku1 ku1Var = (ku1) ((f12) this.a).n1;
        if (ku1Var.y5()) {
            s6a e2 = s6a.e(tL_userContact_old2, ku1Var.q6, ku1Var.K5, ku1Var.q4, null, null, z, i, 0);
            e2.K = ku1Var.h7();
            e2.Q = 0L;
            e2.L = false;
            e2.S = j;
            e2.T = ku1Var.t7();
            e2.V = ku1Var.D5;
            ku1Var.getSendMessagesHelper().q0(e2);
            ku1Var.K4();
        }
    }

    @Override // y37
    public final boolean o1(f37 f37Var) {
        Window.Callback callback;
        pq pqVar = (pq) this.a;
        if (f37Var != f37Var.k() || !pqVar.S || (callback = pqVar.f.getCallback()) == null || pqVar.d0) {
            return true;
        }
        callback.onMenuOpened(jq7.s1, f37Var);
        return true;
    }

    @Override // cj1
    public final void p(boolean z) {
        ((wwf) this.a).setEditPillHidden(z);
    }

    @Override // i95
    public final void q(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.a).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override // nh4
    public final boolean r() {
        return false;
    }

    @Override // cj1
    public final void s(RectF rectF) {
        ((wwf) this.a).l(rectF);
    }

    @Override // z02
    public final boolean s2() {
        System.currentTimeMillis();
        return true;
    }

    public final void t(fh2 fh2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = fh2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(fh2Var.e[0]), fh2Var);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        laa laaVar = (laa) obj;
        fy2 fy2Var = ((dy2) this.a).e;
        if (laaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        ay2 ay2Var = fy2.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{fy2Var.h(), fy2Var.m.h((pz2) fy2Var.e.b, null)});
    }

    public final void u(yk0 yk0Var, xk0 xk0Var) {
        vq4 vq4Var = (vq4) this.a;
        if (vq4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (vq4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        vq4 vq4Var2 = (vq4) this.a;
        sk0 sk0Var = (sk0) vq4Var2.D("androidx.biometric.BiometricFragment");
        if (sk0Var == null) {
            sk0Var = new sk0();
            cf0 cf0Var = new cf0(vq4Var2);
            cf0Var.f(0, sk0Var, "androidx.biometric.BiometricFragment");
            cf0Var.e(true, true);
            vq4Var2.A(true);
            vq4Var2.E();
        }
        vp4 k = sk0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        sk0Var.p0.d = yk0Var;
        int a = t1h.a(yk0Var, xk0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && xk0Var == null) {
            sk0Var.p0.e = srh.a();
        } else {
            sk0Var.p0.e = xk0Var;
        }
        boolean R = sk0Var.R();
        cl0 cl0Var = sk0Var.p0;
        if (R) {
            cl0Var.i = sk0Var.q(R.string.confirm_device_credential_password);
        } else {
            cl0Var.i = null;
        }
        if (sk0Var.R() && new vk0(new mm9(k)).a(jq7.d4) != 0) {
            sk0Var.p0.l = true;
            sk0Var.T();
        } else if (sk0Var.p0.n) {
            sk0Var.o0.postDelayed(new rk0(sk0Var), 600L);
        } else {
            sk0Var.Y();
        }
    }

    public final LongSparseArray v(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.a).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // cj1
    public final View w() {
        return (wwf) this.a;
    }

    @Override // uu9
    public final boolean w1(int i, View view) {
        return false;
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        pm.i3(new ze((Object) this, i, (byte) 7), 50L);
    }

    @Override // d37
    public final void z(f37 f37Var) {
        abb abbVar = ((ActionMenuView) this.a).O;
        if (abbVar != null) {
            abbVar.z(f37Var);
        }
    }

    @Override // n59
    public final void D0() {
    }

    @Override // ky9
    public final void M() {
    }

    @Override // z02
    public final void O0() {
    }

    @Override // z02
    public final void d1() {
    }

    @Override // nh4
    public final void f() {
    }

    @Override // uu9
    public final void i() {
    }

    @Override // z27
    public final void c0(String str) {
    }

    @Override // uu9
    public final void e(float f) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // z27
    public final void A(rsb rsbVar, String str, Object obj) {
    }

    @Override // z27
    public final void V(ghb ghbVar, boolean z, int i) {
    }

    @Override // nh4
    public final void h(n57 n57Var, View view, int i) {
    }

    public /* synthetic */ t25(Object obj) {
        this.a = obj;
    }

    public t25(LaunchActivity launchActivity, Executor executor, b3h b3hVar) {
        if (launchActivity == null) {
            ld6.l("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            vq4 t = launchActivity.t();
            cl0 cl0Var = (cl0) new pqf(launchActivity).a(cl0.class);
            this.a = t;
            cl0Var.b = executor;
            cl0Var.c = b3hVar;
            return;
        }
        ld6.l("Executor must not be null.");
        throw null;
    }

    public t25(Context context, ave aveVar) {
        ny0 ny0Var = new ny0(1, aveVar, context, false);
        this.a = ny0Var;
        ny0Var.D();
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
