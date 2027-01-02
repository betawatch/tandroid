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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lxh extends a35 {
    public final ExecutorService F;
    public final cla G;
    public final cla H;
    public final cla I;
    public final cla J;
    public final cla K;
    public final cla L;
    public final cla M;
    public final cla N;
    public final cla O;
    public final cla P;
    public final vyh Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lxh(ee4 ee4Var, g35 g35Var, h35 h35Var, Context context, Looper looper) {
        super(14, ee4Var, g35Var, h35Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        vyh a = vyh.a(context);
        this.G = new cla((byte) 21);
        this.H = new cla((byte) 21);
        this.I = new cla((byte) 21);
        this.J = new cla((byte) 21);
        this.K = new cla((byte) 21);
        this.L = new cla((byte) 21);
        this.M = new cla((byte) 21);
        this.N = new cla((byte) 21);
        this.O = new cla((byte) 21);
        this.P = new cla((byte) 21);
        c7i.h(unconfigurableExecutorService);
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

    @Override // ai0
    public final void a(yh0 yh0Var) {
        bpg bpgVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, k0h.a);
                    c7i.i(yh0Var, "Connection progress callbacks cannot be null.");
                    this.o = yh0Var;
                    bpgVar.sendMessage(bpgVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                c7i.i(yh0Var, "Connection progress callbacks cannot be null.");
                this.o = yh0Var;
                bpgVar.sendMessage(bpgVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(yh0Var);
    }

    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof qch ? (qch) queryLocalInterface : new qch(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // ai0
    public final a94[] f() {
        return mxg.a;
    }

    @Override // ai0
    public final int i() {
        return 8600000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // ai0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // ai0
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.G(iBinder);
            this.H.G(iBinder);
            this.I.G(iBinder);
            this.K.G(iBinder);
            this.L.G(iBinder);
            this.M.G(iBinder);
            this.N.G(iBinder);
            this.O.G(iBinder);
            this.P.G(iBinder);
            this.J.G(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override // ai0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // ai0
    public final boolean x() {
        return true;
    }
}
