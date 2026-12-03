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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rve extends n35 {
    public final ExecutorService F;
    public final fd4 G;
    public final fd4 H;
    public final fd4 I;
    public final fd4 J;
    public final fd4 K;
    public final fd4 L;
    public final fd4 M;
    public final fd4 N;
    public final fd4 O;
    public final fd4 P;
    public final bxe Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rve(zf4 zf4Var, u35 u35Var, v35 v35Var, Context context, Looper looper) {
        super(14, zf4Var, u35Var, v35Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        bxe a = bxe.a(context);
        this.G = new fd4((byte) 1);
        this.H = new fd4((byte) 1);
        this.I = new fd4((byte) 1);
        this.J = new fd4((byte) 1);
        this.K = new fd4((byte) 1);
        this.L = new fd4((byte) 1);
        this.M = new fd4((byte) 1);
        this.N = new fd4((byte) 1);
        this.O = new fd4((byte) 1);
        this.P = new fd4((byte) 1);
        v2f.h(unconfigurableExecutorService);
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

    @Override // fh0
    public final void a(dh0 dh0Var) {
        bnd bndVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, pyd.a);
                    v2f.i(dh0Var, "Connection progress callbacks cannot be null.");
                    this.o = dh0Var;
                    bndVar.sendMessage(bndVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                v2f.i(dh0Var, "Connection progress callbacks cannot be null.");
                this.o = dh0Var;
                bndVar.sendMessage(bndVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(dh0Var);
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof uae ? (uae) queryLocalInterface : new uae(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // fh0
    public final bb4[] f() {
        return iqd.a;
    }

    @Override // fh0
    public final int i() {
        return 8600000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // fh0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // fh0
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

    @Override // fh0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // fh0
    public final boolean x() {
        return true;
    }
}
