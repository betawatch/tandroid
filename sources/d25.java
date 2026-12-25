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
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d25 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public d25(j76 j76Var, f76 f76Var, int i) {
        this.a = (byte) 8;
        this.c = j76Var;
        this.b = f76Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ze7 ze7Var;
        Exception exc;
        FileOutputStream D0;
        boolean z;
        dv5 dv5Var;
        dv5 n5gVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Throwable th = null;
        FileOutputStream fileOutputStream = null;
        th = null;
        switch (this.a) {
            case 0:
                c25 c25Var = (c25) this.c;
                bl6 bl6Var = (bl6) this.b;
                if (bl6Var instanceof t2) {
                    t2 t2Var = (t2) bl6Var;
                    if (t2Var instanceof o2) {
                        Object obj = t2Var.a;
                        if (obj instanceof j2) {
                            th = ((j2) obj).a;
                        }
                    }
                    if (th != null) {
                        c25Var.g(th);
                        return;
                    }
                }
                try {
                    c25Var.onSuccess(vaf.a(bl6Var));
                    return;
                } catch (ExecutionException e) {
                    c25Var.g(e.getCause());
                    return;
                } catch (Throwable th2) {
                    c25Var.g(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                bf7 bf7Var = e9Var.c;
                if (bf7Var != null && (ze7Var = bf7Var.e) != null) {
                    ze7Var.P1(bf7Var);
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
                ((Application) this.b).unregisterActivityLifecycleCallbacks((r9) this.c);
                return;
            case 3:
                hm0 hm0Var = ((wl0) this.c).p0;
                gge ggeVar = hm0Var.c;
                if (ggeVar == null) {
                    ggeVar = new em0();
                    hm0Var.c = ggeVar;
                }
                ggeVar.c((bm0) this.b);
                return;
            case 4:
                wx1 wx1Var = ((gw1) this.c).b;
                if (this == wx1Var.f6) {
                    wx1Var.Cb((CharSequence) this.b, false);
                    wx1Var.f6 = null;
                    return;
                }
                return;
            case 5:
                z3c z3cVar = (z3c) this.b;
                boolean z9 = z3cVar.d.h;
                z3cVar.setChecked(!z9);
                ok2 ok2Var = ((kk2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ok2Var.H;
                tL_chatBannedRights.send_media = z9;
                tL_chatBannedRights.send_gifs = z9;
                tL_chatBannedRights.send_inline = z9;
                tL_chatBannedRights.send_games = z9;
                tL_chatBannedRights.send_photos = z9;
                tL_chatBannedRights.send_videos = z9;
                tL_chatBannedRights.send_stickers = z9;
                tL_chatBannedRights.send_audios = z9;
                tL_chatBannedRights.send_docs = z9;
                tL_chatBannedRights.send_voices = z9;
                tL_chatBannedRights.send_roundvideos = z9;
                tL_chatBannedRights.embed_links = z9;
                tL_chatBannedRights.send_polls = z9;
                tL_chatBannedRights.send_reactions = z9;
                cn.Z3(ok2Var.c);
                ik2 I0 = ok2Var.I0();
                ok2Var.N0();
                ok2Var.L0(I0);
                return;
            case 6:
                rh3 rh3Var = (rh3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ph3 ph3Var = (ph3) obj2;
                    rh3Var.B(ph3Var);
                    rh3Var.x.add(ph3Var);
                }
                arrayList.clear();
                rh3Var.v.remove(arrayList);
                return;
            case 7:
                ((u51) this.b).j();
                ((w24) this.c).I = null;
                return;
            case 8:
                f76 f76Var = (f76) this.b;
                vo9 vo9Var = f76Var.e;
                j76 j76Var = (j76) this.c;
                RecyclerView recyclerView = j76Var.L;
                if (recyclerView == null || !recyclerView.K || f76Var.w || vo9Var.b() == -1) {
                    return;
                }
                eo9 itemAnimator = j76Var.L.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = j76Var.J;
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (((f76) arrayList2.get(i2)).x) {
                        }
                    }
                    j76Var.y.r(vo9Var);
                    return;
                }
                j76Var.L.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((zi2) arrayList3.get(i3)).a != null) {
                        ((zi2) arrayList3.get(i3)).a.n(0);
                    }
                }
                cn.g3(new ht6((Object) this, (Object) arrayList3, (byte) 23));
                return;
            case 10:
                ((uw4) this.b).accept(this.c);
                return;
            case 11:
                yd4 yd4Var = (yd4) this.c;
                l36 l36Var = (l36) this.b;
                l36Var.removeCallbacks(this);
                if (f6a.n0 == this) {
                    f6a.n0 = null;
                }
                yd4Var.T0(l36Var);
                yd4Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                ma7 ma7Var = new ma7(file);
                File file2 = (File) ma7Var.c;
                try {
                    D0 = ma7Var.D0();
                } catch (Exception e2) {
                    exc = e2;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(D0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList4.get(i4);
                        i4++;
                        gmf.e(newSerializer, (h2b) obj3);
                    }
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    D0.flush();
                    try {
                        D0.getFD().sync();
                        z = true;
                    } catch (IOException unused) {
                        z = false;
                    }
                    if (!z) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        D0.close();
                    } catch (IOException e3) {
                        Log.e("AtomicFile", "Failed to close file output stream", e3);
                    }
                    ma7.p0(file2, file);
                    return;
                } catch (Exception e4) {
                    exc = e4;
                    fileOutputStream = D0;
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
                    ou9.f("Failed to write to file ", file, exc);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                ru ruVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    ruVar.putAll(gmf.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(ruVar.values()));
                    return;
                } catch (Exception e6) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e6);
                    return;
                }
            case 14:
                Bitmap bitmap = (Bitmap) this.b;
                String str = (String) this.c;
                if (TextUtils.isEmpty(str)) {
                    to6.k("path is empty");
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
                    qac.h(y50.i("Unable to write bitmap to file ", str), e7);
                    return;
                }
            case 15:
                tx2 tx2Var = (tx2) this.b;
                htd htdVar = (htd) this.c;
                ec5 ec5Var = htdVar.f;
                vb5 vb5Var = htdVar.a;
                ftd ftdVar = (ftd) ec5Var.s.get(htdVar.b);
                if (ftdVar != null) {
                    if (!tx2Var.d()) {
                        ftdVar.l(tx2Var, null);
                        return;
                    }
                    htdVar.e = true;
                    if (vb5Var.w()) {
                        if (!htdVar.e || (dv5Var = htdVar.c) == null) {
                            return;
                        }
                        vb5Var.j(dv5Var, htdVar.d);
                        return;
                    }
                    try {
                        vb5Var.j(null, vb5Var.w() ? vb5Var.E : Collections.EMPTY_SET);
                        return;
                    } catch (SecurityException e8) {
                        Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                        vb5Var.d("Failed to get service from broker.");
                        ftdVar.l(new tx2(10, null, null), null);
                        return;
                    }
                }
                return;
            case 16:
                ttd ttdVar = (ttd) this.c;
                nud nudVar = (nud) this.b;
                tx2 tx2Var2 = nudVar.b;
                if (tx2Var2.d()) {
                    yud yudVar = nudVar.c;
                    rjf.h(yudVar);
                    tx2 tx2Var3 = yudVar.c;
                    if (!tx2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(tx2Var3)), new Exception());
                        ttdVar.k.b(tx2Var3);
                        ttdVar.j.c();
                        return;
                    }
                    htd htdVar2 = ttdVar.k;
                    IBinder iBinder = yudVar.b;
                    if (iBinder == null) {
                        n5gVar = null;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        n5gVar = queryLocalInterface instanceof dv5 ? (dv5) queryLocalInterface : new n5g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                    }
                    Set set = ttdVar.f;
                    htdVar2.getClass();
                    if (n5gVar == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        htdVar2.b(new tx2(4, null, null));
                    } else {
                        htdVar2.c = n5gVar;
                        htdVar2.d = set;
                        if (htdVar2.e) {
                            htdVar2.a.j(n5gVar, set);
                        }
                    }
                } else {
                    ttdVar.k.b(tx2Var2);
                }
                ttdVar.j.c();
                return;
            case 17:
                Future future = (Future) this.b;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.c;
                future.cancel(true);
                f8e.h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                qk0 qk0Var = (qk0) this.b;
                wg0 wg0Var = (wg0) this.c;
                bl0 bl0Var = zae.i;
                qk0Var.x(24, 7, bl0Var);
                a6e a6eVar = m6e.b;
                ((xk0) wg0Var.b).b(bl0Var, v8e.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        ree reeVar = (ree) referenceQueue.remove();
                        if (reeVar.a.remove(reeVar)) {
                            reeVar.clear();
                            reeVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                i6e i6eVar = ((b6e) this.b).c;
                bxd bxdVar = (bxd) this.c;
                pr6 pr6Var = i6e.H;
                xt xtVar = bxdVar.d;
                m1e m1eVar = bxdVar.f;
                xt xtVar2 = i6eVar.u;
                x8g x8gVar = i6eVar.E;
                if (!tg1.d(xtVar, xtVar2)) {
                    i6eVar.u = xtVar;
                    x8gVar.c();
                }
                double d = bxdVar.a;
                if (Double.isNaN(d) || Math.abs(d - i6eVar.w) <= 1.0E-7d) {
                    z2 = false;
                } else {
                    i6eVar.w = d;
                    z2 = true;
                }
                boolean z10 = bxdVar.b;
                if (z10 != i6eVar.x) {
                    i6eVar.x = z10;
                    z2 = true;
                }
                pr6 pr6Var2 = i6e.H;
                pr6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(i6eVar.n));
                if (x8gVar != null && (z2 || i6eVar.n)) {
                    x8gVar.f();
                }
                Double.isNaN(bxdVar.h);
                int i6 = bxdVar.c;
                if (i6 != i6eVar.y) {
                    i6eVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                pr6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(i6eVar.n));
                if (x8gVar != null && (z3 || i6eVar.n)) {
                    x8gVar.a();
                }
                int i7 = bxdVar.e;
                if (i7 != i6eVar.z) {
                    i6eVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                pr6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(i6eVar.n));
                if (x8gVar != null && (z4 || i6eVar.n)) {
                    x8gVar.e();
                }
                if (!tg1.d(i6eVar.A, m1eVar)) {
                    i6eVar.A = m1eVar;
                }
                i6eVar.n = false;
                return;
            case 21:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (st7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new st7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                qv2 qv2Var = (qv2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) qv2Var.b).decrementAndGet();
                rjf.k(decrementAndGet >= 0);
                if (decrementAndGet == 0) {
                    qv2Var.l();
                    ((AtomicBoolean) qv2Var.c).set(false);
                }
                i3g.a.clear();
                e5g.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                owe oweVar = (owe) this.b;
                zoe zoeVar = (zoe) this.c;
                oweVar.getClass();
                try {
                    zoeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(zoeVar.c);
                    int i8 = j8e.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    try {
                        zoeVar.b.transact(1, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th3) {
                        obtain.recycle();
                        throw th3;
                    }
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
            case 24:
                b8g b8gVar = (b8g) this.b;
                bxd bxdVar2 = (bxd) this.c;
                pr6 pr6Var3 = b8g.X;
                xt xtVar3 = bxdVar2.d;
                m1e m1eVar2 = bxdVar2.f;
                xt xtVar4 = b8gVar.F;
                x8g x8gVar2 = b8gVar.H;
                if (!tg1.d(xtVar3, xtVar4)) {
                    b8gVar.F = xtVar3;
                    x8gVar2.c();
                }
                double d2 = bxdVar2.a;
                if (Double.isNaN(d2) || Math.abs(d2 - b8gVar.P) <= 1.0E-7d) {
                    z5 = false;
                } else {
                    b8gVar.P = d2;
                    z5 = true;
                }
                boolean z11 = bxdVar2.b;
                if (z11 != b8gVar.M) {
                    b8gVar.M = z11;
                    z5 = true;
                }
                Double.isNaN(bxdVar2.h);
                pr6 pr6Var4 = b8g.X;
                pr6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(b8gVar.O));
                if (x8gVar2 != null && (z5 || b8gVar.O)) {
                    x8gVar2.f();
                }
                int i9 = bxdVar2.c;
                if (i9 != b8gVar.R) {
                    b8gVar.R = i9;
                    z6 = true;
                } else {
                    z6 = false;
                }
                pr6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(b8gVar.O));
                if (x8gVar2 != null && (z6 || b8gVar.O)) {
                    x8gVar2.a();
                }
                int i10 = bxdVar2.e;
                if (i10 != b8gVar.S) {
                    b8gVar.S = i10;
                    z7 = true;
                } else {
                    z7 = false;
                }
                pr6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(b8gVar.O));
                if (x8gVar2 != null && (z7 || b8gVar.O)) {
                    x8gVar2.e();
                }
                if (!tg1.d(b8gVar.Q, m1eVar2)) {
                    b8gVar.Q = m1eVar2;
                }
                b8gVar.O = false;
                return;
            default:
                b8g b8gVar2 = (b8g) this.b;
                pwd pwdVar = (pwd) this.c;
                pr6 pr6Var5 = b8g.X;
                String str2 = pwdVar.a;
                if (tg1.d(str2, b8gVar2.L)) {
                    z8 = false;
                } else {
                    b8gVar2.L = str2;
                    z8 = true;
                }
                b8g.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(b8gVar2.N));
                x8g x8gVar3 = b8gVar2.H;
                if (x8gVar3 != null && (z8 || b8gVar2.N)) {
                    x8gVar3.d();
                }
                b8gVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                z63 z63Var = new z63(d25.class.getSimpleName());
                c25 c25Var = (c25) this.c;
                yi4 yi4Var = new yi4((byte) 15, false);
                ((yi4) z63Var.d).c = yi4Var;
                z63Var.d = yi4Var;
                yi4Var.b = c25Var;
                return z63Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ d25(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ d25(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ d25(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
