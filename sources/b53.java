// default package

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b53 implements bt6, h04 {
    public final Context a;

    public b53(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context;
                break;
            case 2:
                this.a = context.getApplicationContext();
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

    @Override // bt6
    public final ct6 a(eq eqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new in7((byte) 27).a(eqVar);
        }
        int h = um7.h(((is4) eqVar.c).t);
        lqd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(pmc.K(h)));
        oy oyVar = new oy(new ny(h, (byte) 0), new ny(h, (byte) 1));
        oyVar.b = true;
        return oyVar.a(eqVar);
    }

    @Override // h04
    public final void b(hve hveVar) {
        bu2 bu2Var = new bu2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), bu2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new g33(this, hveVar, threadPoolExecutor, (byte) 18));
    }

    public final Object c(Context context, m43 m43Var, e88 e88Var) {
        jc1 jc1Var = new jc1(1, f1f.a(e88Var));
        jc1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        jc1Var.u(new z43(cancellationSignal, (byte) 0));
        ckd ckdVar = new ckd(jc1Var);
        tc tcVar = new tc((byte) 1);
        context.getClass();
        e53 a = q53.a(new q53(this.a, (byte) 0), m43Var);
        if (a == null) {
            ckdVar.M(new n33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            ckdVar.M(new n33("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, m43Var, cancellationSignal, tcVar, ckdVar);
        }
        return jc1Var.q();
    }

    public final void d(Context context, rz4 rz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var) {
        executor.getClass();
        e53 a = q53.a(new q53(context, (byte) 0), rz4Var);
        if (a == null) {
            a53Var.M(new oz4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, rz4Var, cancellationSignal, executor, a53Var);
        }
    }
}
