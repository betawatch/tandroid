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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sxh extends w45 {
    public final ExecutorService F;
    public final le9 G;
    public final le9 H;
    public final le9 I;
    public final le9 J;
    public final le9 K;
    public final le9 L;
    public final le9 M;
    public final le9 N;
    public final le9 O;
    public final le9 P;
    public final czh Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sxh(xf4 xf4Var, c55 c55Var, d55 d55Var, Context context, Looper looper) {
        super(14, xf4Var, c55Var, d55Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        czh a = czh.a(context);
        this.G = new le9((byte) 3);
        this.H = new le9((byte) 3);
        this.I = new le9((byte) 3);
        this.J = new le9((byte) 3);
        this.K = new le9((byte) 3);
        this.L = new le9((byte) 3);
        this.M = new le9((byte) 3);
        this.N = new le9((byte) 3);
        this.O = new le9((byte) 3);
        this.P = new le9((byte) 3);
        z6i.h(unconfigurableExecutorService);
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

    @Override // bi0
    public final void a(zh0 zh0Var) {
        gpg gpgVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, r0h.a);
                    z6i.i(zh0Var, "Connection progress callbacks cannot be null.");
                    this.o = zh0Var;
                    gpgVar.sendMessage(gpgVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                z6i.i(zh0Var, "Connection progress callbacks cannot be null.");
                this.o = zh0Var;
                gpgVar.sendMessage(gpgVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(zh0Var);
    }

    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof xch ? (xch) queryLocalInterface : new xch(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // bi0
    public final sa4[] f() {
        return txg.a;
    }

    @Override // bi0
    public final int i() {
        return 8600000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // bi0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // bi0
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.c(iBinder);
            this.H.c(iBinder);
            this.I.c(iBinder);
            this.K.c(iBinder);
            this.L.c(iBinder);
            this.M.c(iBinder);
            this.N.c(iBinder);
            this.O.c(iBinder);
            this.P.c(iBinder);
            this.J.c(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override // bi0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // bi0
    public final boolean x() {
        return true;
    }
}
