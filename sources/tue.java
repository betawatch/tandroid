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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tue extends s25 {
    public final ExecutorService F;
    public final zed G;
    public final zed H;
    public final zed I;
    public final zed J;
    public final zed K;
    public final zed L;
    public final zed M;
    public final zed N;
    public final zed O;
    public final zed P;
    public final dwe Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tue(df4 df4Var, z25 z25Var, a35 a35Var, Context context, Looper looper) {
        super(14, df4Var, z25Var, a35Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        dwe a = dwe.a(context);
        this.G = new zed((byte) 4);
        this.H = new zed((byte) 4);
        this.I = new zed((byte) 4);
        this.J = new zed((byte) 4);
        this.K = new zed((byte) 4);
        this.L = new zed((byte) 4);
        this.M = new zed((byte) 4);
        this.N = new zed((byte) 4);
        this.O = new zed((byte) 4);
        this.P = new zed((byte) 4);
        x1f.h(unconfigurableExecutorService);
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

    @Override // sg0
    public final void a(qg0 qg0Var) {
        bmd bmdVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, pxd.a);
                    x1f.i(qg0Var, "Connection progress callbacks cannot be null.");
                    this.o = qg0Var;
                    bmdVar.sendMessage(bmdVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                x1f.i(qg0Var, "Connection progress callbacks cannot be null.");
                this.o = qg0Var;
                bmdVar.sendMessage(bmdVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(qg0Var);
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof v9e ? (v9e) queryLocalInterface : new v9e(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // sg0
    public final ga4[] f() {
        return ipd.a;
    }

    @Override // sg0
    public final int i() {
        return 8600000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // sg0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // sg0
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.e(iBinder);
            this.H.e(iBinder);
            this.I.e(iBinder);
            this.K.e(iBinder);
            this.L.e(iBinder);
            this.M.e(iBinder);
            this.N.e(iBinder);
            this.O.e(iBinder);
            this.P.e(iBinder);
            this.J.e(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override // sg0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
