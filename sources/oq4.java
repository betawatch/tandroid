// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oq4 implements hq4, v22, bw5, a0b, b55, v59, i89, ld6, uo9, kpc, SuccessContinuation, jhb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public oq4(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 29;
        this.c = attributes;
        String k = bqb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new zpb(k));
            return;
        }
        String k2 = bqb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                zpb zpbVar = (zpb) hashMap.get(str.trim());
                if (zpbVar != null) {
                    ((ArrayList) this.b).add(zpbVar);
                }
            }
        }
    }

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    public final void B() {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            u1f u1fVar = (u1f) hk2Var.a;
            u1fVar.V(u1fVar.R(), 1);
            ((q65) this.c).c.remove(hk2Var);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override // ld6
    public final void C() {
        ((sj9) this.b).d((tj9) this.c);
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = (b32) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            qu6 qu6Var = (qu6) selectedPhotos.values().iterator().next();
            String str = qu6Var.h;
            if (str == null) {
                str = qu6Var.I;
            }
            h56 h56Var = (h56) this.c;
            h56Var.U(h56Var.X(str, true));
            b32Var.dismiss();
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    public final void D(int i) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            u1f u1fVar = (u1f) hk2Var.a;
            Parcel R = u1fVar.R();
            R.writeInt(i);
            u1fVar.V(R, 11);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void E(double d) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            u1f u1fVar = (u1f) hk2Var.a;
            Parcel R = u1fVar.R();
            R.writeDouble(d);
            u1fVar.V(R, 5);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void F(int i) {
        hk2 hk2Var = (hk2) this.b;
        hk2Var.getClass();
        try {
            u1f u1fVar = (u1f) hk2Var.a;
            Parcel R = u1fVar.R();
            R.writeInt(i);
            u1fVar.V(R, 9);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override // uo9
    public final void F1(vo9 vo9Var) {
        ((zn9) this.b).p();
    }

    public final List G(CharSequence charSequence) {
        charSequence.getClass();
        tya tyaVar = new tya((o89) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (tyaVar.hasNext()) {
            arrayList.add((String) tyaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // uo9
    public final void I(vo9 vo9Var, int i, int i2) {
        yvb E0;
        zn9 zn9Var = (zn9) this.b;
        if (((ao9) this.c).d || i == i2 || (E0 = zn9Var.E0()) == null) {
            return;
        }
        if (E0.w() && E0.W == zn9Var.P0()) {
            return;
        }
        vo9Var.post(new r01(this, vo9Var, i2, E0, zn9Var, i));
    }

    @Override // b55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        rt8 rt8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(vxb.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            rt8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, rt8Var.f);
        }
    }

    @Override // uo9
    public final boolean O1(boolean z) {
        return false;
    }

    @Override // uo9
    public final boolean U(vo9 vo9Var) {
        return false;
    }

    @Override // uo9
    public final void U0(CharSequence charSequence) {
        ((zn9) this.b).L0(charSequence);
    }

    @Override // v22
    public final boolean U1() {
        System.currentTimeMillis();
        return true;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // i89
    public final void a(String str) {
        ((qmc) this.b).a(str);
    }

    @Override // i89
    public final void b(j89 j89Var) {
        bm.E2(j89Var);
        ((Runnable) this.c).run();
    }

    public final void c() {
        this.b = null;
        this.c = null;
    }

    @Override // uo9
    public final void d(vo9 vo9Var) {
        ((zn9) this.b).d(vo9Var);
    }

    @Override // ld6
    public final void e() {
        ((sj9) this.b).e();
    }

    @Override // jhb
    public final String f() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // hq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(iq4 iq4Var, qz2 qz2Var) {
        nq4 nq4Var;
        int i;
        Throwable th;
        a1a a1aVar;
        oq4 oq4Var;
        hq4 hq4Var;
        byte b = this.a;
        fjc fjcVar = fjc.a;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                if (qz2Var instanceof nq4) {
                    nq4Var = (nq4) qz2Var;
                    int i2 = nq4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        nq4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = nq4Var.a;
                        i = nq4Var.b;
                        if (i != 0) {
                            q8f.b(obj);
                            a1a a1aVar2 = new a1a(iq4Var, nq4Var.getContext());
                            try {
                                pa3 pa3Var = (pa3) this.b;
                                try {
                                    nq4Var.d = this;
                                    nq4Var.e = iq4Var;
                                    nq4Var.f = a1aVar2;
                                    nq4Var.b = 1;
                                    if (pa3Var.invoke(a1aVar2, nq4Var) != m03Var) {
                                        oq4Var = this;
                                        a1aVar = a1aVar2;
                                    }
                                    return m03Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    a1aVar = a1aVar2;
                                    a1aVar.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    q8f.b(obj);
                                    return fjcVar;
                                }
                                irb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            a1aVar = nq4Var.f;
                            iq4Var = nq4Var.e;
                            oq4Var = nq4Var.d;
                            try {
                                q8f.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                a1aVar.releaseIntercepted();
                                throw th;
                            }
                        }
                        a1aVar.releaseIntercepted();
                        hq4Var = (hq4) oq4Var.c;
                        nq4Var.d = null;
                        nq4Var.e = null;
                        nq4Var.f = null;
                        nq4Var.b = 2;
                        if (hq4Var.g(iq4Var, nq4Var) != m03Var) {
                            return fjcVar;
                        }
                        return m03Var;
                    }
                }
                nq4Var = new nq4(this, qz2Var);
                Object obj2 = nq4Var.a;
                i = nq4Var.b;
                if (i != 0) {
                }
                a1aVar.releaseIntercepted();
                hq4Var = (hq4) oq4Var.c;
                nq4Var.d = null;
                nq4Var.e = null;
                nq4Var.f = null;
                nq4Var.b = 2;
                if (hq4Var.g(iq4Var, nq4Var) != m03Var) {
                }
                return m03Var;
            default:
                Object g = ((r37) this.b).g(new uq4(new ih9(), iq4Var, (ra3) this.c), qz2Var);
                return g == m03Var ? g : fjcVar;
        }
    }

    @Override // w59
    public final Object get() {
        switch (this.a) {
            case 17:
                return new cx8((Context) ((vw5) this.b).a, (wmc) ((v59) this.c).get());
            default:
                return new bja((s1c) ((v59) this.b).get(), (wmc) ((v59) this.c).get());
        }
    }

    public final void h(String str, PrintWriter printWriter) {
        jh6 jh6Var = (jh6) this.c;
        if (jh6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            xxa xxaVar = jh6Var.b;
            if (i >= xxaVar.c) {
                return;
            }
            ih6 ih6Var = (ih6) xxaVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(jh6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(ih6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(ih6Var.l);
            ejd ejdVar = ih6Var.l;
            String concat2 = concat.concat("  ");
            ejdVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(ejdVar.a);
            if (ejdVar.b || ejdVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(ejdVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(ejdVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (ejdVar.c || ejdVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(ejdVar.c);
                printWriter.print(" mReset=");
                printWriter.println(ejdVar.d);
            }
            if (ejdVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(ejdVar.g);
                printWriter.print(" waiting=");
                ejdVar.g.getClass();
                printWriter.println(false);
            }
            if (ejdVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(ejdVar.h);
                printWriter.print(" waiting=");
                ejdVar.h.getClass();
                printWriter.println(false);
            }
            if (ih6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(ih6Var.n);
                w41 w41Var = ih6Var.n;
                String concat3 = concat.concat("  ");
                w41Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(w41Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            ejd ejdVar2 = ih6Var.l;
            Object obj = ih6Var.e;
            Object obj2 = obj != zp7.k ? obj : null;
            ejdVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(concat);
            printWriter.print("mStarted=");
            printWriter.println(ih6Var.c > 0);
            i++;
        }
    }

    @Override // ld6
    public final boolean j() {
        return false;
    }

    @Override // a0b
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        a0b[] a0bVarArr = (a0b[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            a0b a0bVar = a0bVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = a0bVar.k(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((en7) this.c).k(stackTraceElementArr2) : stackTraceElementArr2;
    }

    @Override // uo9
    public final boolean l() {
        return ((zn9) this.b).Y0();
    }

    @Override // uo9
    public final void l1(Editable editable) {
        ((ao9) this.c).i();
        ((zn9) this.b).m1();
    }

    @Override // jhb
    public final Closeable n(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void o(int[] iArr, int i) {
        zy4 zy4Var = (zy4) this.b;
        if (i == 0) {
            ei6.j("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            ei6.j("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            az4 az4Var = (az4) o40.h(1, arrayList);
            for (int size = arrayList.size(); size <= i; size++) {
                az4Var = az4Var.g(new az4(zy4Var, new int[]{1, zy4Var.a[(size - 1) + (zy4Var.g ? 1 : 0)]}));
                arrayList.add(az4Var);
            }
        }
        az4 az4Var2 = (az4) arrayList.get(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            fd8.h();
            return;
        }
        if (length > 1 && iArr2[0] == 0) {
            int i2 = 1;
            while (i2 < length && iArr2[i2] == 0) {
                i2++;
            }
            if (i2 == length) {
                iArr2 = new int[]{0};
            } else {
                int i3 = length - i2;
                int[] iArr3 = new int[i3];
                System.arraycopy(iArr2, i2, iArr3, 0, i3);
                iArr2 = iArr3;
            }
        }
        if (i < 0) {
            fd8.h();
            return;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr4[i4] = zy4Var.c(iArr2[i4], 1);
        }
        az4 az4Var3 = new az4(zy4Var, iArr4);
        if (!zy4Var.equals(az4Var2.a)) {
            ei6.j("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (az4Var2.e()) {
            ei6.j("Divide by 0");
            return;
        }
        az4 az4Var4 = zy4Var.c;
        int b = zy4Var.b(az4Var2.c(az4Var2.d()));
        while (az4Var3.d() >= az4Var2.d() && !az4Var3.e()) {
            int d = az4Var3.d() - az4Var2.d();
            int c = zy4Var.c(az4Var3.c(az4Var3.d()), b);
            az4 h = az4Var2.h(d, c);
            az4Var4 = az4Var4.a(zy4Var.a(d, c));
            az4Var3 = az4Var3.a(h);
        }
        int[] iArr5 = new az4[]{az4Var4, az4Var3}[1].b;
        int length3 = i - iArr5.length;
        for (int i5 = 0; i5 < length3; i5++) {
            iArr[length + i5] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }

    @Override // kpc
    public final void onError(mpc mpcVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.a0;
        if (i <= 0) {
            zf4.g(exc, true);
        } else {
            secretMediaViewer.a0 = i - 1;
            bm.g3(new ty9((Object) this, this.b, (byte) 11), 100L);
        }
    }

    @Override // kpc
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.b0) {
            return;
        }
        secretMediaViewer.b0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // kpc
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        q6a q6aVar = secretMediaViewer.h1;
        if (secretMediaViewer.E == null || secretMediaViewer.g0 == null) {
            return;
        }
        bm.r(q6aVar);
        bm.f3(q6aVar);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
            secretMediaViewer.x.setVisibility(0);
        }
        if (secretMediaViewer.E.c0() && i != 4) {
            if (secretMediaViewer.F) {
                return;
            }
            secretMediaViewer.F = true;
        } else if (secretMediaViewer.F) {
            secretMediaViewer.F = false;
            if (i == 4) {
                secretMediaViewer.I = true;
                if (secretMediaViewer.J) {
                    secretMediaViewer.c(true, !secretMediaViewer.p1);
                } else {
                    secretMediaViewer.E.p0(0L, false);
                    secretMediaViewer.E.g0();
                }
            }
        }
    }

    @Override // kpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // kpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gy gyVar = ((SecretMediaViewer) this.c).x;
        if (gyVar != null) {
            gyVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    @Override // ld6
    public final boolean p(float f) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory q(String str) {
        Bundle bundle;
        PackageManager packageManager;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.c = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public final String s(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((zpb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? bqb.k(str, (Attributes) this.c) : str2;
    }

    @Override // uo9
    public final boolean s0(vo9 vo9Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.FileWriter, java.io.Writer] */
    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        ud1 ud1Var = (ud1) this.c;
        JSONObject jSONObject = (JSONObject) ((y23) ((s37) this.b).d).a.submit(new gl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            kka N2 = ((fv8) ud1Var.c).N2(jSONObject);
            ui9 ui9Var = (ui9) ud1Var.d;
            long j = N2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) ui9Var.a);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        up2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    up2.b(closeable, "Failed to close settings writer.");
                    ud1.f("Loaded settings: ", jSONObject);
                    String str = ((ela) ud1Var.b).f;
                    SharedPreferences.Editor edit = ((Context) ud1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) ud1Var.g).set(N2);
                    ((TaskCompletionSource) ((AtomicReference) ud1Var.h).get()).trySetResult(N2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                up2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            up2.b(closeable, "Failed to close settings writer.");
            ud1.f("Loaded settings: ", jSONObject);
            String str2 = ((ela) ud1Var.b).f;
            SharedPreferences.Editor edit2 = ((Context) ud1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) ud1Var.g).set(N2);
            ((TaskCompletionSource) ((AtomicReference) ud1Var.h).get()).trySetResult(N2);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((v96) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final File u() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((gm4) this.c).d() + ".json";
                    gm4 gm4Var = (gm4) this.c;
                    gm4Var.a();
                    File file = new File(gm4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    gm4 gm4Var2 = (gm4) this.c;
                    gm4Var2.a();
                    File file2 = new File(gm4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer v(String str) {
        String s = s(str);
        if (s == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(s.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = bqb.a;
            String lowerCase = s.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -734239628:
                    if (lowerCase.equals("yellow")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 112785:
                    break;
                case 3027034:
                    if (lowerCase.equals("blue")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3068707:
                    if (lowerCase.equals("cyan")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3181155:
                    if (lowerCase.equals("gray")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 93818879:
                    if (lowerCase.equals("black")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 98619139:
                    if (lowerCase.equals("green")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 113101865:
                    if (lowerCase.equals("white")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 828922025:
                    if (lowerCase.equals("magenta")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return -256;
                case 1:
                    return -65536;
                case 2:
                    return -16776961;
                case 3:
                    return -16711681;
                case 4:
                    return -7829368;
                case 5:
                    return -16777216;
                case 6:
                    return -16711936;
                case 7:
                    return -1;
                case '\b':
                    return -65281;
                default:
                    return null;
            }
        }
    }

    @Override // bw5
    public final aw5 v1(vt4 vt4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) vt4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new wr6(vt4Var, (ArrayList) this.b, arrayList);
    }

    public final void w(rb0 rb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", rb0Var.a);
            jSONObject.put("Status", zs8.F(rb0Var.b));
            jSONObject.put("AuthToken", rb0Var.c);
            jSONObject.put("RefreshToken", rb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", rb0Var.f);
            jSONObject.put("ExpiresInSecs", rb0Var.e);
            jSONObject.put("FisError", rb0Var.g);
            gm4 gm4Var = (gm4) this.c;
            gm4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", gm4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(u())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean x(v47 v47Var, String str) {
        int i = v47Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, v47Var.a) == 0 : context.checkPermission(str, i, v47Var.c) == 0;
    }

    public final rb0 y() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(u());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, TLObject.FLAG_14);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = rb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = zs8.G(5)[optInt];
        if (i2 == 0) {
            oad.f("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new rb0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        irb.b(zu2.m("Missing required properties:", sb));
        return null;
    }

    @Override // uo9
    public final void z(int i, int i2) {
        ((zn9) this.b).d1(i, i2);
    }

    @Override // kpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void M0() {
    }

    @Override // ld6
    public final void r() {
    }

    @Override // uo9
    public final void v0() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // ld6
    public final void i(boolean z) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // kpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // kpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // kpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ oq4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ oq4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public oq4() {
        this.a = (byte) 12;
        this.b = new AtomicInteger();
        this.c = new AtomicInteger();
    }

    public oq4(a0b[] a0bVarArr) {
        this.a = (byte) 11;
        this.b = a0bVarArr;
        this.c = new en7((byte) 22);
    }

    public oq4(zy4 zy4Var) {
        this.a = (byte) 19;
        this.b = zy4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new az4(zy4Var, new int[]{1}));
    }

    public oq4(v96 v96Var, src srcVar) {
        this.a = (byte) 6;
        this.b = v96Var;
        this.c = (jh6) new hx8(srcVar, jh6.d).g(jh6.class);
    }

    public oq4(byte[] bArr) {
        this.a = (byte) 8;
        this.b = bArr;
    }

    public oq4(gm4 gm4Var) {
        this.a = (byte) 15;
        this.c = gm4Var;
    }

    public oq4(Context context) {
        this.a = (byte) 10;
        this.c = null;
        this.b = context;
    }

    public oq4(o89 o89Var) {
        this.a = (byte) 26;
        ll1 ll1Var = ll1.f;
        this.c = o89Var;
        this.b = ll1Var;
    }

    public oq4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 16;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public /* synthetic */ oq4(byte b) {
        this.a = b;
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
