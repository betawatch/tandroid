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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kaf extends oa5 {
    public final ExecutorService F;
    public final zh4 G;
    public final zh4 H;
    public final zh4 I;
    public final zh4 J;
    public final zh4 K;
    public final zh4 L;
    public final zh4 M;
    public final zh4 N;
    public final zh4 O;
    public final zh4 P;
    public final ubf Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kaf(wk4 wk4Var, wa5 wa5Var, xa5 xa5Var, Context context, Looper looper) {
        super(14, wk4Var, wa5Var, xa5Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        ubf a = ubf.a(context);
        this.G = new zh4((byte) 1);
        this.H = new zh4((byte) 1);
        this.I = new zh4((byte) 1);
        this.J = new zh4((byte) 1);
        this.K = new zh4((byte) 1);
        this.L = new zh4((byte) 1);
        this.M = new zh4((byte) 1);
        this.N = new zh4((byte) 1);
        this.O = new zh4((byte) 1);
        this.P = new zh4((byte) 1);
        mif.h(unconfigurableExecutorService);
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

    @Override // di0
    public final void a(bi0 bi0Var) {
        u1e u1eVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, fde.a);
                    mif.i(bi0Var, "Connection progress callbacks cannot be null.");
                    this.o = bi0Var;
                    u1eVar.sendMessage(u1eVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                mif.i(bi0Var, "Connection progress callbacks cannot be null.");
                this.o = bi0Var;
                u1eVar.sendMessage(u1eVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(bi0Var);
    }

    @Override // di0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof mpe ? (mpe) queryLocalInterface : new mpe(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // di0
    public final lf4[] f() {
        return q7e.a;
    }

    @Override // di0
    public final int i() {
        return 8600000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // di0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // di0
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

    @Override // di0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // di0
    public final boolean x() {
        return true;
    }
}
