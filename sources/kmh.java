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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kmh extends p75 {
    public final ExecutorService F;
    public final di9 G;
    public final di9 H;
    public final di9 I;
    public final di9 J;
    public final di9 K;
    public final di9 L;
    public final di9 M;
    public final di9 N;
    public final di9 O;
    public final di9 P;
    public final unh Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmh(ai4 ai4Var, w75 w75Var, x75 x75Var, Context context, Looper looper) {
        super(14, ai4Var, w75Var, x75Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        unh a = unh.a(context);
        this.G = new di9((byte) 3);
        this.H = new di9((byte) 3);
        this.I = new di9((byte) 3);
        this.J = new di9((byte) 3);
        this.K = new di9((byte) 3);
        this.L = new di9((byte) 3);
        this.M = new di9((byte) 3);
        this.N = new di9((byte) 3);
        this.O = new di9((byte) 3);
        this.P = new di9((byte) 3);
        dvh.h(unconfigurableExecutorService);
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

    @Override // hi0
    public final void a(fi0 fi0Var) {
        xdg xdgVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, jpg.a);
                    dvh.i(fi0Var, "Connection progress callbacks cannot be null.");
                    this.o = fi0Var;
                    xdgVar.sendMessage(xdgVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                dvh.i(fi0Var, "Connection progress callbacks cannot be null.");
                this.o = fi0Var;
                xdgVar.sendMessage(xdgVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(fi0Var);
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof p1h ? (p1h) queryLocalInterface : new p1h(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // hi0
    public final sc4[] f() {
        return lmg.a;
    }

    @Override // hi0
    public final int i() {
        return 8600000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // hi0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // hi0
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

    @Override // hi0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
