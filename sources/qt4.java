// default package

import android.app.Application;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public qt4(zv5 zv5Var, wv5 wv5Var, int i) {
        this.a = (byte) 8;
        this.c = zv5Var;
        this.b = wv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable d;
        d37 d37Var;
        Exception exc;
        FileOutputStream w0;
        boolean z;
        hk5 hk5Var;
        hk5 iriVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        byte b = this.a;
        FileOutputStream fileOutputStream = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pt4 pt4Var = (pt4) obj;
                f96 f96Var = (f96) obj2;
                if ((f96Var instanceof u2) && (d = ((u2) f96Var).d()) != null) {
                    pt4Var.m0(d);
                    return;
                }
                try {
                    pt4Var.onSuccess(fyh.a(f96Var));
                    return;
                } catch (ExecutionException e) {
                    pt4Var.m0(e.getCause());
                    return;
                } catch (Throwable th) {
                    pt4Var.m0(th);
                    return;
                }
            case 1:
                b9 b9Var = (b9) obj2;
                e9 e9Var = (e9) obj;
                f37 f37Var = e9Var.c;
                if (f37Var != null && (d37Var = f37Var.e) != null) {
                    d37Var.z(f37Var);
                }
                View view = (View) e9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!b9Var.b()) {
                        if (b9Var.e != null) {
                            b9Var.d(0, 0, false, false);
                        }
                    }
                    e9Var.M = b9Var;
                }
                e9Var.O = null;
                return;
            case 2:
                ((Application) obj2).unregisterActivityLifecycleCallbacks((r9) obj);
                return;
            case 3:
                cl0 cl0Var = ((sk0) obj).p0;
                b3h b3hVar = cl0Var.c;
                if (b3hVar == null) {
                    b3hVar = new zk0();
                    cl0Var.c = b3hVar;
                }
                b3hVar.c((wk0) obj2);
                return;
            case 4:
                ku1 ku1Var = (ku1) ((pe) obj).c;
                if (this == ku1Var.g6) {
                    ku1Var.Fb((CharSequence) obj2, false);
                    ku1Var.g6 = null;
                    return;
                }
                return;
            case 5:
                zre zreVar = (zre) obj2;
                boolean z9 = zreVar.d.h;
                zreVar.setChecked(!z9);
                nf2 nf2Var = ((jf2) obj).d;
                mlb mlbVar = nf2Var.H;
                mlbVar.send_media = z9;
                mlbVar.send_gifs = z9;
                mlbVar.send_inline = z9;
                mlbVar.send_games = z9;
                mlbVar.send_photos = z9;
                mlbVar.send_videos = z9;
                mlbVar.send_stickers = z9;
                mlbVar.send_audios = z9;
                mlbVar.send_docs = z9;
                mlbVar.send_voices = z9;
                mlbVar.send_roundvideos = z9;
                mlbVar.embed_links = z9;
                mlbVar.send_polls = z9;
                mlbVar.send_reactions = z9;
                pm.a4(nf2Var.c);
                hf2 I0 = nf2Var.I0();
                nf2Var.N0();
                nf2Var.L0(I0);
                return;
            case 6:
                wb3 wb3Var = (wb3) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ub3 ub3Var = (ub3) obj3;
                    wb3Var.B(ub3Var);
                    wb3Var.x.add(ub3Var);
                }
                arrayList.clear();
                wb3Var.v.remove(arrayList);
                return;
            case 7:
                ((w31) obj2).j();
                ((pw3) obj).I = null;
                return;
            case 8:
                wv5 wv5Var = (wv5) obj2;
                z89 z89Var = wv5Var.e;
                zv5 zv5Var = (zv5) obj;
                RecyclerView recyclerView = zv5Var.L;
                if (recyclerView == null || !recyclerView.K || wv5Var.w || z89Var.b() == -1) {
                    return;
                }
                i89 itemAnimator = zv5Var.L.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = zv5Var.J;
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (((wv5) arrayList2.get(i2)).x) {
                        }
                    }
                    zv5Var.y.r(z89Var);
                    return;
                }
                zv5Var.L.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) obj2;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((ae2) arrayList3.get(i3)).a != null) {
                        ((ae2) arrayList3.get(i3)).a.n(0);
                    }
                }
                pm.h3(new hh6((Object) this, (Object) arrayList3, (byte) 26));
                return;
            case 10:
                ((ko4) obj2).accept(obj);
                return;
            case 11:
                m64 m64Var = (m64) obj;
                js5 js5Var = (js5) obj2;
                js5Var.removeCallbacks(this);
                if (bp9.n0 == this) {
                    bp9.n0 = null;
                }
                m64Var.T0(js5Var);
                m64Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) obj;
                ArrayList arrayList4 = (ArrayList) obj2;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                yy6 yy6Var = new yy6(file);
                File file2 = (File) yy6Var.c;
                try {
                    w0 = yy6Var.w0();
                } catch (Exception e2) {
                    exc = e2;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(w0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        zai.e(newSerializer, (gia) obj4);
                    }
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    w0.flush();
                    try {
                        w0.getFD().sync();
                        z = true;
                    } catch (IOException unused) {
                        z = false;
                    }
                    if (!z) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        w0.close();
                    } catch (IOException e3) {
                        Log.e("AtomicFile", "Failed to close file output stream", e3);
                    }
                    yy6.j0(file2, file);
                    return;
                } catch (Exception e4) {
                    exc = e4;
                    fileOutputStream = w0;
                    Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.getFD().sync();
                        } catch (IOException unused2) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            Log.e("AtomicFile", "Failed to close file output stream", e5);
                        }
                        if (!file2.delete()) {
                            Log.e("AtomicFile", "Failed to delete new file " + file2);
                        }
                    }
                    bl9.d("Failed to write to file ", file, exc);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) obj;
                cu cuVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) obj2);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    cuVar.putAll(zai.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(cuVar.values()));
                    return;
                } catch (Exception e6) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e6);
                    return;
                }
            case 14:
                Bitmap bitmap = (Bitmap) obj2;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    ld6.l("path is empty");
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
                } catch (IOException | OutOfMemoryError | RuntimeException e7) {
                    Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e7);
                    o7f.g(b50.i("Unable to write bitmap to file ", str), e7);
                    return;
                }
            case 15:
                ks2 ks2Var = (ks2) obj2;
                mfg mfgVar = (mfg) obj;
                j35 j35Var = mfgVar.f;
                a35 a35Var = mfgVar.a;
                kfg kfgVar = (kfg) j35Var.s.get(mfgVar.b);
                if (kfgVar != null) {
                    if (!ks2Var.d()) {
                        kfgVar.l(ks2Var, null);
                        return;
                    }
                    mfgVar.e = true;
                    if (a35Var.w()) {
                        if (!mfgVar.e || (hk5Var = mfgVar.c) == null) {
                            return;
                        }
                        a35Var.j(hk5Var, mfgVar.d);
                        return;
                    }
                    try {
                        a35Var.j(null, a35Var.w() ? a35Var.E : Collections.EMPTY_SET);
                        return;
                    } catch (SecurityException e8) {
                        Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                        a35Var.d("Failed to get service from broker.");
                        kfgVar.l(new ks2(10, null, null), null);
                        return;
                    }
                }
                return;
            case 16:
                yfg yfgVar = (yfg) obj;
                sgg sggVar = (sgg) obj2;
                ks2 ks2Var2 = sggVar.b;
                if (ks2Var2.d()) {
                    bhg bhgVar = sggVar.c;
                    c7i.h(bhgVar);
                    ks2 ks2Var3 = bhgVar.c;
                    if (!ks2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(ks2Var3)), new Exception());
                        yfgVar.k.b(ks2Var3);
                        yfgVar.j.c();
                        return;
                    }
                    mfg mfgVar2 = yfgVar.k;
                    IBinder iBinder = bhgVar.b;
                    if (iBinder == null) {
                        iriVar = null;
                    } else {
                        int i5 = h5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        iriVar = queryLocalInterface instanceof hk5 ? (hk5) queryLocalInterface : new iri(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                    }
                    Set set = yfgVar.f;
                    mfgVar2.getClass();
                    if (iriVar == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        mfgVar2.b(new ks2(4, null, null));
                    } else {
                        mfgVar2.c = iriVar;
                        mfgVar2.d = set;
                        if (mfgVar2.e) {
                            mfgVar2.a.j(iriVar, set);
                        }
                    }
                } else {
                    yfgVar.k.b(ks2Var2);
                }
                yfgVar.j.c();
                return;
            case 17:
                Future future = (Future) obj2;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) obj;
                future.cancel(true);
                fug.h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                yj0 yj0Var = xwg.i;
                ((nj0) obj2).x(24, 7, yj0Var);
                asg asgVar = msg.b;
                ((uj0) ((tf0) obj).b).d(yj0Var, vug.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) obj2;
                while (!((Set) obj).isEmpty()) {
                    try {
                        o0h o0hVar = (o0h) referenceQueue.remove();
                        if (o0hVar.a.remove(o0hVar)) {
                            o0hVar.clear();
                            o0hVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                isg isgVar = ((bsg) obj2).c;
                bjg bjgVar = (bjg) obj;
                dg6 dg6Var = isg.H;
                kt ktVar = bjgVar.d;
                ong ongVar = bjgVar.f;
                kt ktVar2 = isgVar.u;
                sui suiVar = isgVar.E;
                if (!me1.d(ktVar, ktVar2)) {
                    isgVar.u = ktVar;
                    suiVar.c();
                }
                double d2 = bjgVar.a;
                if (Double.isNaN(d2) || Math.abs(d2 - isgVar.w) <= 1.0E-7d) {
                    z2 = false;
                } else {
                    isgVar.w = d2;
                    z2 = true;
                }
                boolean z10 = bjgVar.b;
                if (z10 != isgVar.x) {
                    isgVar.x = z10;
                    z2 = true;
                }
                dg6 dg6Var2 = isg.H;
                dg6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(isgVar.n));
                if (suiVar != null && (z2 || isgVar.n)) {
                    suiVar.f();
                }
                Double.isNaN(bjgVar.h);
                int i6 = bjgVar.c;
                if (i6 != isgVar.y) {
                    isgVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                dg6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(isgVar.n));
                if (suiVar != null && (z3 || isgVar.n)) {
                    suiVar.a();
                }
                int i7 = bjgVar.e;
                if (i7 != isgVar.z) {
                    isgVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                dg6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(isgVar.n));
                if (suiVar != null && (z4 || isgVar.n)) {
                    suiVar.e();
                }
                if (!me1.d(isgVar.A, ongVar)) {
                    isgVar.A = ongVar;
                }
                isgVar.n = false;
                return;
            case 21:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((Callable) obj2).call());
                    return;
                } catch (jh7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new jh7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                kq2 kq2Var = (kq2) obj2;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj;
                int decrementAndGet = ((AtomicInteger) kq2Var.b).decrementAndGet();
                c7i.k(decrementAndGet >= 0);
                if (decrementAndGet == 0) {
                    kq2Var.m();
                    ((AtomicBoolean) kq2Var.c).set(false);
                }
                dpi.a.clear();
                zqi.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                xah xahVar = (xah) obj;
                ((mih) obj2).getClass();
                try {
                    xahVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(xahVar.c);
                    int i8 = jug.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    try {
                        xahVar.b.transact(1, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
            case 24:
                wti wtiVar = (wti) obj2;
                bjg bjgVar2 = (bjg) obj;
                dg6 dg6Var3 = wti.X;
                kt ktVar3 = bjgVar2.d;
                ong ongVar2 = bjgVar2.f;
                kt ktVar4 = wtiVar.F;
                sui suiVar2 = wtiVar.H;
                if (!me1.d(ktVar3, ktVar4)) {
                    wtiVar.F = ktVar3;
                    suiVar2.c();
                }
                double d3 = bjgVar2.a;
                if (Double.isNaN(d3) || Math.abs(d3 - wtiVar.P) <= 1.0E-7d) {
                    z5 = false;
                } else {
                    wtiVar.P = d3;
                    z5 = true;
                }
                boolean z11 = bjgVar2.b;
                if (z11 != wtiVar.M) {
                    wtiVar.M = z11;
                    z5 = true;
                }
                Double.isNaN(bjgVar2.h);
                dg6 dg6Var4 = wti.X;
                dg6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(wtiVar.O));
                if (suiVar2 != null && (z5 || wtiVar.O)) {
                    suiVar2.f();
                }
                int i9 = bjgVar2.c;
                if (i9 != wtiVar.R) {
                    wtiVar.R = i9;
                    z6 = true;
                } else {
                    z6 = false;
                }
                dg6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(wtiVar.O));
                if (suiVar2 != null && (z6 || wtiVar.O)) {
                    suiVar2.a();
                }
                int i10 = bjgVar2.e;
                if (i10 != wtiVar.S) {
                    wtiVar.S = i10;
                    z7 = true;
                } else {
                    z7 = false;
                }
                dg6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(wtiVar.O));
                if (suiVar2 != null && (z7 || wtiVar.O)) {
                    suiVar2.e();
                }
                if (!me1.d(wtiVar.Q, ongVar2)) {
                    wtiVar.Q = ongVar2;
                }
                wtiVar.O = false;
                return;
            default:
                wti wtiVar2 = (wti) obj2;
                dg6 dg6Var5 = wti.X;
                String str2 = ((pig) obj).a;
                if (me1.d(str2, wtiVar2.L)) {
                    z8 = false;
                } else {
                    wtiVar2.L = str2;
                    z8 = true;
                }
                wti.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(wtiVar2.N));
                sui suiVar3 = wtiVar2.H;
                if (suiVar3 != null && (z8 || wtiVar2.N)) {
                    suiVar3.d();
                }
                wtiVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                lu6 lu6Var = new lu6(qt4.class.getSimpleName(), (byte) 7);
                pt4 pt4Var = (pt4) this.c;
                cu3 cu3Var = new cu3((byte) 23, false);
                ((cu3) lu6Var.d).c = cu3Var;
                lu6Var.d = cu3Var;
                cu3Var.b = pt4Var;
                return lu6Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ qt4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ qt4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ qt4(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
