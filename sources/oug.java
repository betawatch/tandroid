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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oug extends rb5 {
    public final ExecutorService F;
    public final ez8 G;
    public final ez8 H;
    public final ez8 I;
    public final ez8 J;
    public final ez8 K;
    public final ez8 L;
    public final ez8 M;
    public final ez8 N;
    public final ez8 O;
    public final ez8 P;
    public final yvg Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oug(sl4 sl4Var, xb5 xb5Var, yb5 yb5Var, Context context, Looper looper) {
        super(14, sl4Var, xb5Var, yb5Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        yvg a = yvg.a(context);
        this.G = new ez8((byte) 1);
        this.H = new ez8((byte) 1);
        this.I = new ez8((byte) 1);
        this.J = new ez8((byte) 1);
        this.K = new ez8((byte) 1);
        this.L = new ez8((byte) 1);
        this.M = new ez8((byte) 1);
        this.N = new ez8((byte) 1);
        this.O = new ez8((byte) 1);
        this.P = new ez8((byte) 1);
        t2h.h(unconfigurableExecutorService);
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

    @Override // aj0
    public final void a(yi0 yi0Var) {
        amf amfVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, nxf.a);
                    t2h.i(yi0Var, "Connection progress callbacks cannot be null.");
                    this.o = yi0Var;
                    amfVar.sendMessage(amfVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                t2h.i(yi0Var, "Connection progress callbacks cannot be null.");
                this.o = yi0Var;
                amfVar.sendMessage(amfVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(yi0Var);
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof t9g ? (t9g) queryLocalInterface : new t9g(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // aj0
    public final hg4[] f() {
        return puf.a;
    }

    @Override // aj0
    public final int i() {
        return 8600000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // aj0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // aj0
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

    @Override // aj0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
