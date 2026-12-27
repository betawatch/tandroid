// default package

import android.content.Context;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class om0 implements e44 {
    public final Context a;

    public om0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            case 2:
            default:
                context.getClass();
                this.a = context;
                break;
            case 3:
                this.a = context.getApplicationContext();
                break;
        }
    }

    public static qe4 d(cx4 cx4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String cx4Var2 = cx4Var.toString();
        String str2 = cx4Var.t;
        str2.getClass();
        return qe4.c(illegalArgumentException, 3003, new x94(cx4Var2, (String) null, vt7.m(str2), true));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(cx4 cx4Var) {
        String str = cx4Var.t;
        if (str == null || !vt7.k(str)) {
            return de9.b(0, 0, 0, 0);
        }
        String str2 = cx4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return de9.b(4, 0, 0, 0);
        }
        return de9.b(1, 0, 0, 0);
    }

    @Override // e44
    public final void a(yrg yrgVar) {
        cw2 cw2Var = new cw2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), cw2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new p33(this, yrgVar, threadPoolExecutor, (byte) 19));
    }

    public final rf3 b(MediaFormat mediaFormat, cx4 cx4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        cx4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(p07.g(cx4Var, false, false));
            Collections.sort(arrayList, new c21(new k07(context, cx4Var, (byte) 1), (byte) 7));
            if (arrayList.isEmpty()) {
                throw d(cx4Var, "No decoders for format");
            }
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    g07 g07Var = (g07) arrayList.get(i);
                    if (!g07Var.g) {
                        arrayList2.add(g07Var);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList = arrayList2;
                }
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31 && ((g07) arrayList.get(0)).c.equals("video/dolby-vision")) {
                mediaFormat.setInteger("color-transfer-request", 7);
            }
            if (i2 >= 35 && logSessionId != null) {
                k00.B(mediaFormat, logSessionId);
            }
            ArrayList arrayList3 = new ArrayList();
            Context context2 = this.a;
            for (g07 g07Var2 : arrayList.subList(0, 1)) {
                mediaFormat.setString("mime", g07Var2.c);
                try {
                    rf3 rf3Var = new rf3(context2, cx4Var, mediaFormat, g07Var2.a, true, surface);
                    rf3Var.c();
                    return rf3Var;
                } catch (qe4 e) {
                    arrayList3.add(e);
                }
            }
            throw ((qe4) arrayList3.get(0));
        } catch (m07 e2) {
            rmf.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw d(cx4Var, "Querying codecs failed");
        }
    }

    public final Object c(Context context, l63 l63Var, eg8 eg8Var) {
        td1 td1Var = new td1(1, uxg.a(eg8Var));
        td1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        td1Var.u(new z63(cancellationSignal, (byte) 0));
        kb5 kb5Var = new kb5(td1Var);
        oc ocVar = new oc((byte) 1);
        context.getClass();
        d73 a = wl0.a(new wl0(this.a, (byte) 1), l63Var);
        if (a == null) {
            kb5Var.v(new m53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            kb5Var.v(new m53("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, l63Var, cancellationSignal, ocVar, kb5Var);
        }
        return td1Var.q();
    }

    public final void e(Context context, t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var) {
        executor.getClass();
        d73 a = wl0.a(new wl0(context, (byte) 1), t45Var);
        if (a == null) {
            a73Var.v(new q45("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, t45Var, cancellationSignal, executor, a73Var);
        }
    }

    public om0(sl2 sl2Var) {
        this.a = (Context) sl2Var.b;
    }
}
