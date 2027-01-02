// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ul implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ul(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        VideoFrame.I420Buffer lambda$toI420$1;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (Boolean) ((zl) obj).run();
                } catch (Exception e) {
                    xc4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                fy2 fy2Var = (fy2) ((vd1) obj).f;
                fy2Var.getClass();
                yy6.s();
                yg2 yg2Var = fy2Var.c;
                ee4 ee4Var = (ee4) yg2Var.c;
                String str = (String) yg2Var.b;
                if (new File((File) ee4Var.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((ee4) yg2Var.c).c, str).delete();
                } else if (fy2Var.e() == null || !fy2Var.j.c()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return new tw5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                e09 e09Var = (e09) ((lq8) obj).c;
                qc3 qc3Var = (qc3) e09Var.f;
                fba fbaVar = (fba) e09Var.c;
                String str2 = qc3Var.a;
                yy6.z();
                try {
                    HashMap b2 = qc3.b(fbaVar);
                    qg2 qg2Var = new qg2(str2, b2);
                    qg2Var.z("User-Agent", "Crashlytics Android SDK/20.1.1");
                    qg2Var.z("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    qc3.a(qg2Var, fbaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return qc3Var.c(qg2Var.n());
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e2);
                    return null;
                }
            default:
                lambda$toI420$1 = ((TextureBufferImpl) obj).lambda$toI420$1();
                return lambda$toI420$1;
        }
    }
}
