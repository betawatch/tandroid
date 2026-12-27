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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class om0 implements d44 {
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

    public static pe4 d(bx4 bx4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String bx4Var2 = bx4Var.toString();
        String str2 = bx4Var.t;
        str2.getClass();
        return pe4.c(illegalArgumentException, 3003, new w94(bx4Var2, (String) null, ht7.m(str2), true));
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
    public static int f(bx4 bx4Var) {
        String str = bx4Var.t;
        if (str == null || !ht7.k(str)) {
            return dd9.b(0, 0, 0, 0);
        }
        String str2 = bx4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return dd9.b(4, 0, 0, 0);
        }
        return dd9.b(1, 0, 0, 0);
    }

    @Override // d44
    public final void a(nqg nqgVar) {
        bw2 bw2Var = new bw2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), bw2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new o33(this, nqgVar, threadPoolExecutor, (byte) 19));
    }

    public final qf3 b(MediaFormat mediaFormat, bx4 bx4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        bx4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(b07.g(bx4Var, false, false));
            Collections.sort(arrayList, new b21(new wz6(context, bx4Var, (byte) 1), (byte) 7));
            if (arrayList.isEmpty()) {
                throw d(bx4Var, "No decoders for format");
            }
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    sz6 sz6Var = (sz6) arrayList.get(i);
                    if (!sz6Var.g) {
                        arrayList2.add(sz6Var);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList = arrayList2;
                }
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31 && ((sz6) arrayList.get(0)).c.equals("video/dolby-vision")) {
                mediaFormat.setInteger("color-transfer-request", 7);
            }
            if (i2 >= 35 && logSessionId != null) {
                k00.B(mediaFormat, logSessionId);
            }
            ArrayList arrayList3 = new ArrayList();
            Context context2 = this.a;
            for (sz6 sz6Var2 : arrayList.subList(0, 1)) {
                mediaFormat.setString("mime", sz6Var2.c);
                try {
                    qf3 qf3Var = new qf3(context2, bx4Var, mediaFormat, sz6Var2.a, true, surface);
                    qf3Var.c();
                    return qf3Var;
                } catch (pe4 e) {
                    arrayList3.add(e);
                }
            }
            throw ((pe4) arrayList3.get(0));
        } catch (yz6 e2) {
            flf.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw d(bx4Var, "Querying codecs failed");
        }
    }

    public final Object c(Context context, k63 k63Var, ef8 ef8Var) {
        sd1 sd1Var = new sd1(1, hwg.a(ef8Var));
        sd1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        sd1Var.u(new y63(cancellationSignal, (byte) 0));
        jb5 jb5Var = new jb5(sd1Var);
        oc ocVar = new oc((byte) 1);
        context.getClass();
        c73 a = wl0.a(new wl0(this.a, (byte) 1), k63Var);
        if (a == null) {
            jb5Var.v(new l53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            jb5Var.v(new l53("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, k63Var, cancellationSignal, ocVar, jb5Var);
        }
        return sd1Var.q();
    }

    public final void e(Context context, s45 s45Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        executor.getClass();
        c73 a = wl0.a(new wl0(context, (byte) 1), s45Var);
        if (a == null) {
            z63Var.v(new p45("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, s45Var, cancellationSignal, executor, z63Var);
        }
    }

    public om0(rl2 rl2Var) {
        this.a = (Context) rl2Var.b;
    }
}
