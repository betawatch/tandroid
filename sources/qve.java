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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qve extends m35 {
    public final ExecutorService F;
    public final ed4 G;
    public final ed4 H;
    public final ed4 I;
    public final ed4 J;
    public final ed4 K;
    public final ed4 L;
    public final ed4 M;
    public final ed4 N;
    public final ed4 O;
    public final ed4 P;
    public final axe Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qve(yf4 yf4Var, t35 t35Var, u35 u35Var, Context context, Looper looper) {
        super(14, yf4Var, t35Var, u35Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        axe a = axe.a(context);
        this.G = new ed4((byte) 1);
        this.H = new ed4((byte) 1);
        this.I = new ed4((byte) 1);
        this.J = new ed4((byte) 1);
        this.K = new ed4((byte) 1);
        this.L = new ed4((byte) 1);
        this.M = new ed4((byte) 1);
        this.N = new ed4((byte) 1);
        this.O = new ed4((byte) 1);
        this.P = new ed4((byte) 1);
        u2f.h(unconfigurableExecutorService);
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
        and andVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, oyd.a);
                    u2f.i(dh0Var, "Connection progress callbacks cannot be null.");
                    this.o = dh0Var;
                    andVar.sendMessage(andVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                u2f.i(dh0Var, "Connection progress callbacks cannot be null.");
                this.o = dh0Var;
                andVar.sendMessage(andVar.obtainMessage(3, atomicInteger.get(), 16, null));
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
        return queryLocalInterface instanceof tae ? (tae) queryLocalInterface : new tae(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // fh0
    public final ab4[] f() {
        return hqd.a;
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
