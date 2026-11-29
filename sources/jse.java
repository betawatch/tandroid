// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jse extends w15 {
    public final ExecutorService F;
    public final qc9 G;
    public final qc9 H;
    public final qc9 I;
    public final qc9 J;
    public final qc9 K;
    public final qc9 L;
    public final qc9 M;
    public final qc9 N;
    public final qc9 O;
    public final qc9 P;
    public final tte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jse(c25 c25Var, d25 d25Var, q0c q0cVar, Context context, Looper looper) {
        super(14, c25Var, d25Var, q0cVar, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        tte a = tte.a(context);
        this.G = new qc9((byte) 2);
        this.H = new qc9((byte) 2);
        this.I = new qc9((byte) 2);
        this.J = new qc9((byte) 2);
        this.K = new qc9((byte) 2);
        this.L = new qc9((byte) 2);
        this.M = new qc9((byte) 2);
        this.N = new qc9((byte) 2);
        this.O = new qc9((byte) 2);
        this.P = new qc9((byte) 2);
        hze.h(unconfigurableExecutorService);
        this.F = unconfigurableExecutorService;
        this.Q = a;
        File file = new File(new File(context.getFilesDir(), "wearos_assets"), "streamtmp");
        file.mkdirs();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                file2.delete();
            }
        }
    }

    @Override // ih0
    public final void a(gh0 gh0Var) {
        rjd rjdVar = this.k;
        AtomicInteger atomicInteger = this.C;
        Context context = this.h;
        if (!v()) {
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo("com.google.android.wearable.app.cn", 128).metaData;
                int i = bundle != null ? bundle.getInt("com.google.android.wearable.api.version", 0) : 0;
                if (i < 8600000) {
                    Log.w("WearableClient", "The Wear OS app is out of date. Requires API version 8600000 but found " + i);
                    Intent intent = new Intent("com.google.android.wearable.app.cn.UPDATE_ANDROID_WEAR").setPackage("com.google.android.wearable.app.cn");
                    if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                        intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.wearable.app.cn").build());
                    }
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, fvd.a);
                    hze.i(gh0Var, "Connection progress callbacks cannot be null.");
                    this.o = gh0Var;
                    rjdVar.sendMessage(rjdVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                hze.i(gh0Var, "Connection progress callbacks cannot be null.");
                this.o = gh0Var;
                rjdVar.sendMessage(rjdVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(gh0Var);
    }

    @Override // ih0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof m7e ? (m7e) queryLocalInterface : new m7e(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // ih0
    public final da4[] f() {
        return wmd.a;
    }

    @Override // ih0
    public final int i() {
        return 8600000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // ih0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // ih0
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.a(iBinder);
            this.H.a(iBinder);
            this.I.a(iBinder);
            this.K.a(iBinder);
            this.L.a(iBinder);
            this.M.a(iBinder);
            this.N.a(iBinder);
            this.O.a(iBinder);
            this.P.a(iBinder);
            this.J.a(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override // ih0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // ih0
    public final boolean x() {
        return true;
    }
}
