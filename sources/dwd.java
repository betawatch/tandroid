// default package

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dwd implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ dwd(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream y0;
        int i;
        xl5 xl5Var;
        xl5 rofVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        FileOutputStream fileOutputStream = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                c28 c28Var = (c28) this.c;
                hxd hxdVar = (hxd) this.b;
                if ((hxdVar instanceof kud) && (d = ((kud) hxdVar).d()) != null) {
                    c28Var.b(d);
                    return;
                }
                try {
                    if (!hxdVar.isDone()) {
                        throw new IllegalStateException(taf.a("Future was expected to be done: %s", hxdVar));
                    }
                    boolean z8 = false;
                    while (true) {
                        try {
                            Object obj = hxdVar.get();
                            if (z8) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            vsd vsdVar = (vsd) c28Var.d;
                            if (intValue <= 0) {
                                ((Runnable) c28Var.c).run();
                                return;
                            }
                            byte b = c28Var.a;
                            ri0 a = aud.a(num.intValue(), "Billing override value was set by a license tester.");
                            vsdVar.F(93, b, a);
                            ((su2) c28Var.b).accept(a);
                            return;
                        } catch (InterruptedException unused) {
                            z8 = true;
                        } catch (Throwable th) {
                            if (z8) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    c28Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    c28Var.b(th2);
                    return;
                }
                break;
            case 1:
                ((o9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = p9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        p9.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 3:
                ((hq) ((ic9) this.b).b).k((Typeface) this.c);
                return;
            case 4:
                cc2 cc2Var = (cc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    cc2Var.B((dd3) obj4);
                }
                arrayList.clear();
                cc2Var.v.remove(arrayList);
                return;
            case 5:
                ((jb1) this.b).C((lh5) this.c);
                return;
            case 6:
                q76 q76Var = (q76) this.c;
                ty2 ty2Var = q76Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        ake.a(d44.a, th4);
                    }
                    Runnable f = q76Var.f();
                    if (f == null) {
                        return;
                    }
                    this.b = f;
                    i2++;
                    if (i2 >= 16 && ty2Var.d(q76Var)) {
                        ty2Var.c(q76Var, this);
                        return;
                    }
                }
                break;
            case 7:
                mx mxVar = (mx) this.c;
                Object obj5 = this.b;
                boolean z9 = mxVar.c.get();
                eed eedVar = mxVar.e;
                if (z9) {
                    if (eedVar.h == mxVar) {
                        SystemClock.uptimeMillis();
                        eedVar.h = null;
                        eedVar.a();
                    }
                } else if (eedVar.g != mxVar) {
                    if (eedVar.h == mxVar) {
                        SystemClock.uptimeMillis();
                        eedVar.h = null;
                        eedVar.a();
                    }
                } else if (!eedVar.c) {
                    SystemClock.uptimeMillis();
                    eedVar.g = null;
                    yd6 yd6Var = eedVar.a;
                    if (yd6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            yd6Var.i(obj5);
                        } else {
                            yd6Var.g(obj5);
                        }
                    }
                }
                mxVar.b = 3;
                return;
            case 8:
                ((jb1) this.c).C((w64) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                v07 v07Var = new v07(file);
                File file2 = (File) v07Var.c;
                try {
                    y0 = v07Var.y0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(y0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        s4f.e(newSerializer, (npa) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    y0.flush();
                    try {
                        y0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        y0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    v07.l0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = y0;
                    Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.getFD().sync();
                        } catch (IOException unused3) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            Log.e("AtomicFile", "Failed to close file output stream", e6);
                        }
                        if (!file2.delete()) {
                            Log.e("AtomicFile", "Failed to delete new file " + file2);
                        }
                    }
                    dw9.g("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                os osVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    osVar.putAll(s4f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(osVar.values()));
                    return;
                } catch (Exception e7) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e7);
                    return;
                }
            case 11:
                Bitmap bitmap = (Bitmap) this.b;
                String str = (String) this.c;
                if (TextUtils.isEmpty(str)) {
                    ue6.j("path is empty");
                    return;
                }
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str));
                    try {
                        if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2)) {
                            fileOutputStream2.close();
                            return;
                        }
                        Log.wtf("ShortcutInfoCompatSaver", "Unable to compress bitmap");
                        throw new RuntimeException("Unable to compress bitmap for saving " + str);
                    } finally {
                    }
                } catch (IOException | OutOfMemoryError | RuntimeException e8) {
                    Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e8);
                    kic.g(m00.i("Unable to write bitmap to file ", str), e8);
                    return;
                }
            case 12:
                zt2 zt2Var = (zt2) this.b;
                fcd fcdVar = (fcd) this.c;
                d35 d35Var = fcdVar.f;
                t25 t25Var = fcdVar.a;
                dcd dcdVar = (dcd) d35Var.s.get(fcdVar.b);
                if (dcdVar != null) {
                    if (!zt2Var.c()) {
                        dcdVar.l(zt2Var, null);
                        return;
                    }
                    fcdVar.e = true;
                    if (t25Var.w()) {
                        if (!fcdVar.e || (xl5Var = fcdVar.c) == null) {
                            return;
                        }
                        t25Var.j(xl5Var, fcdVar.d);
                        return;
                    }
                    try {
                        t25Var.j(null, t25Var.w() ? t25Var.E : Collections.EMPTY_SET);
                        return;
                    } catch (SecurityException e9) {
                        Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                        t25Var.d("Failed to get service from broker.");
                        dcdVar.l(new zt2(10, null, null), null);
                        return;
                    }
                }
                return;
            case 13:
                rcd rcdVar = (rcd) this.c;
                ldd lddVar = (ldd) this.b;
                zt2 zt2Var2 = lddVar.b;
                if (zt2Var2.c()) {
                    udd uddVar = lddVar.c;
                    w1f.h(uddVar);
                    zt2 zt2Var3 = uddVar.c;
                    if (!zt2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(zt2Var3)), new Exception());
                        rcdVar.k.b(zt2Var3);
                        rcdVar.j.c();
                        return;
                    }
                    fcd fcdVar2 = rcdVar.k;
                    IBinder iBinder = uddVar.b;
                    if (iBinder == null) {
                        rofVar = null;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        rofVar = queryLocalInterface instanceof xl5 ? (xl5) queryLocalInterface : new rof(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                    }
                    Set set = rcdVar.f;
                    fcdVar2.getClass();
                    if (rofVar == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        fcdVar2.b(new zt2(4, null, null));
                    } else {
                        fcdVar2.c = rofVar;
                        fcdVar2.d = set;
                        if (fcdVar2.e) {
                            fcdVar2.a.j(rofVar, set);
                        }
                    }
                } else {
                    rcdVar.k.b(zt2Var2);
                }
                rcdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.c;
                future.cancel(true);
                grd.h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                fi0 fi0Var = (fi0) this.b;
                ng0 ng0Var = (ng0) this.c;
                ri0 ri0Var = aud.i;
                fi0Var.y(24, 7, ri0Var);
                cpd cpdVar = opd.b;
                ((mi0) ng0Var.b).b(ri0Var, wrd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        sxd sxdVar = (sxd) referenceQueue.remove();
                        if (sxdVar.a.remove(sxdVar)) {
                            sxdVar.clear();
                            sxdVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                kpd kpdVar = ((dpd) this.b).c;
                xfd xfdVar = (xfd) this.c;
                ph6 ph6Var = kpd.H;
                vr vrVar = xfdVar.d;
                mkd mkdVar = xfdVar.f;
                vr vrVar2 = kpdVar.u;
                bsf bsfVar = kpdVar.E;
                if (!ee1.d(vrVar, vrVar2)) {
                    kpdVar.u = vrVar;
                    bsfVar.c();
                }
                double d2 = xfdVar.a;
                if (Double.isNaN(d2) || Math.abs(d2 - kpdVar.w) <= 1.0E-7d) {
                    z = false;
                } else {
                    kpdVar.w = d2;
                    z = true;
                }
                boolean z10 = xfdVar.b;
                if (z10 != kpdVar.x) {
                    kpdVar.x = z10;
                    z = true;
                }
                ph6 ph6Var2 = kpd.H;
                ph6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(kpdVar.n));
                if (bsfVar != null && (z || kpdVar.n)) {
                    bsfVar.f();
                }
                Double.isNaN(xfdVar.h);
                int i6 = xfdVar.c;
                if (i6 != kpdVar.y) {
                    kpdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                ph6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(kpdVar.n));
                if (bsfVar != null && (z2 || kpdVar.n)) {
                    bsfVar.a();
                }
                int i7 = xfdVar.e;
                if (i7 != kpdVar.z) {
                    kpdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                ph6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(kpdVar.n));
                if (bsfVar != null && (z3 || kpdVar.n)) {
                    bsfVar.e();
                }
                if (!ee1.d(kpdVar.A, mkdVar)) {
                    kpdVar.A = mkdVar;
                }
                kpdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (wj7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new wj7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                ek7 ek7Var = (ek7) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ek7Var.b.decrementAndGet();
                w1f.k(decrementAndGet >= 0);
                if (decrementAndGet == 0) {
                    ek7Var.c();
                    ek7Var.c.set(false);
                }
                mmf.a.clear();
                iof.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                qfe qfeVar = (qfe) this.b;
                b8e b8eVar = (b8e) this.c;
                qfeVar.getClass();
                try {
                    b8eVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(b8eVar.c);
                    int i8 = krd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    try {
                        b8eVar.b.transact(1, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th5) {
                        obtain.recycle();
                        throw th5;
                    }
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                frf frfVar = (frf) this.b;
                xfd xfdVar2 = (xfd) this.c;
                ph6 ph6Var3 = frf.X;
                vr vrVar3 = xfdVar2.d;
                mkd mkdVar2 = xfdVar2.f;
                vr vrVar4 = frfVar.F;
                bsf bsfVar2 = frfVar.H;
                if (!ee1.d(vrVar3, vrVar4)) {
                    frfVar.F = vrVar3;
                    bsfVar2.c();
                }
                double d3 = xfdVar2.a;
                if (Double.isNaN(d3) || Math.abs(d3 - frfVar.P) <= 1.0E-7d) {
                    z4 = false;
                } else {
                    frfVar.P = d3;
                    z4 = true;
                }
                boolean z11 = xfdVar2.b;
                if (z11 != frfVar.M) {
                    frfVar.M = z11;
                    z4 = true;
                }
                Double.isNaN(xfdVar2.h);
                ph6 ph6Var4 = frf.X;
                ph6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(frfVar.O));
                if (bsfVar2 != null && (z4 || frfVar.O)) {
                    bsfVar2.f();
                }
                int i9 = xfdVar2.c;
                if (i9 != frfVar.R) {
                    frfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                ph6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(frfVar.O));
                if (bsfVar2 != null && (z5 || frfVar.O)) {
                    bsfVar2.a();
                }
                int i10 = xfdVar2.e;
                if (i10 != frfVar.S) {
                    frfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                ph6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(frfVar.O));
                if (bsfVar2 != null && (z6 || frfVar.O)) {
                    bsfVar2.e();
                }
                if (!ee1.d(frfVar.Q, mkdVar2)) {
                    frfVar.Q = mkdVar2;
                }
                frfVar.O = false;
                return;
            default:
                frf frfVar2 = (frf) this.b;
                lfd lfdVar = (lfd) this.c;
                ph6 ph6Var5 = frf.X;
                String str2 = lfdVar.a;
                if (ee1.d(str2, frfVar2.L)) {
                    z7 = false;
                } else {
                    frfVar2.L = str2;
                    z7 = true;
                }
                frf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(frfVar2.N));
                bsf bsfVar3 = frfVar2.H;
                if (bsfVar3 != null && (z7 || frfVar2.N)) {
                    bsfVar3.d();
                }
                frfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                gs9 gs9Var = new gs9(dwd.class.getSimpleName(), (byte) 23);
                c28 c28Var = (c28) this.c;
                whb whbVar = new whb((byte) 14, false);
                ((whb) gs9Var.d).c = whbVar;
                gs9Var.d = whbVar;
                whbVar.b = c28Var;
                return gs9Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ dwd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ dwd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
