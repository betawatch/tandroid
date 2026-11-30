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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qte extends v15 {
    public final ExecutorService F;
    public final nd9 G;
    public final nd9 H;
    public final nd9 I;
    public final nd9 J;
    public final nd9 K;
    public final nd9 L;
    public final nd9 M;
    public final nd9 N;
    public final nd9 O;
    public final nd9 P;
    public final ave Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qte(ie4 ie4Var, b25 b25Var, c25 c25Var, Context context, Looper looper) {
        super(14, ie4Var, b25Var, c25Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        ave a = ave.a(context);
        this.G = new nd9((byte) 2);
        this.H = new nd9((byte) 2);
        this.I = new nd9((byte) 2);
        this.J = new nd9((byte) 2);
        this.K = new nd9((byte) 2);
        this.L = new nd9((byte) 2);
        this.M = new nd9((byte) 2);
        this.N = new nd9((byte) 2);
        this.O = new nd9((byte) 2);
        this.P = new nd9((byte) 2);
        r0f.h(unconfigurableExecutorService);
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

    @Override // hg0
    public final void a(fg0 fg0Var) {
        xkd xkdVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, lwd.a);
                    r0f.i(fg0Var, "Connection progress callbacks cannot be null.");
                    this.o = fg0Var;
                    xkdVar.sendMessage(xkdVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                r0f.i(fg0Var, "Connection progress callbacks cannot be null.");
                this.o = fg0Var;
                xkdVar.sendMessage(xkdVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(fg0Var);
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof s8e ? (s8e) queryLocalInterface : new s8e(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // hg0
    public final l94[] f() {
        return dod.a;
    }

    @Override // hg0
    public final int i() {
        return 8600000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // hg0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // hg0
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

    @Override // hg0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
