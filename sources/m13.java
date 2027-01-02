// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m13 {
    public final Context a;

    public m13(xy6 xy6Var) {
        this.a = (Context) xy6Var.b;
    }

    public static j74 c(wo4 wo4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String wo4Var2 = wo4Var.toString();
        String str2 = wo4Var.t;
        str2.getClass();
        return j74.c(illegalArgumentException, 3003, new s24(wo4Var2, (String) null, ch7.m(str2), true));
    }

    public final ba3 a(MediaFormat mediaFormat, wo4 wo4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        wo4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(vo6.g(wo4Var, false, false));
            Collections.sort(arrayList, new l01(new qo6(context, wo4Var, (byte) 1), (byte) 7));
            if (arrayList.isEmpty()) {
                throw c(wo4Var, "No decoders for format");
            }
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    mo6 mo6Var = (mo6) arrayList.get(i);
                    if (!mo6Var.g) {
                        arrayList2.add(mo6Var);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList = arrayList2;
                }
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31 && ((mo6) arrayList.get(0)).c.equals("video/dolby-vision")) {
                mediaFormat.setInteger("color-transfer-request", 7);
            }
            if (i2 >= 35 && logSessionId != null) {
                qz.B(mediaFormat, logSessionId);
            }
            ArrayList arrayList3 = new ArrayList();
            Context context2 = this.a;
            for (mo6 mo6Var2 : arrayList.subList(0, 1)) {
                mediaFormat.setString("mime", mo6Var2.c);
                try {
                    ba3 ba3Var = new ba3(context2, wo4Var, mediaFormat, mo6Var2.a, true, surface);
                    ba3Var.c();
                    return ba3Var;
                } catch (j74 e) {
                    arrayList3.add(e);
                }
            }
            throw ((j74) arrayList3.get(0));
        } catch (so6 e2) {
            dog.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw c(wo4Var, "Querying codecs failed");
        }
    }

    public final Object b(Context context, y03 y03Var, z28 z28Var) {
        rb1 rb1Var = new rb1(1, f1i.a(z28Var));
        rb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        rb1Var.u(new k13(cancellationSignal, (byte) 0));
        mm9 mm9Var = new mm9((Object) rb1Var, (byte) 27);
        mc mcVar = new mc((byte) 1);
        context.getClass();
        p13 b = b23.b(new b23(this.a), y03Var);
        if (b == null) {
            mm9Var.B(new b03("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            mm9Var.B(new b03("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, y03Var, cancellationSignal, mcVar, mm9Var);
        }
        return rb1Var.q();
    }

    public final void d(Context context, jw4 jw4Var, CancellationSignal cancellationSignal, Executor executor, l13 l13Var) {
        executor.getClass();
        p13 b = b23.b(new b23(context), jw4Var);
        if (b == null) {
            l13Var.B(new gw4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, jw4Var, cancellationSignal, executor, l13Var);
        }
    }

    public final PackageInfo e(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public m13(Context context) {
        context.getClass();
        this.a = context;
    }

    public /* synthetic */ m13(Context context, boolean z) {
        this.a = context;
    }
}
