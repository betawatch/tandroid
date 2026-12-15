// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gl implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gl(Object obj, byte b) {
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
                    return (Boolean) ((ll) obj).run();
                } catch (Exception e) {
                    bg4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                o13 o13Var = (o13) ((ne1) obj).f;
                o13Var.getClass();
                v37.v();
                u37 u37Var = o13Var.c;
                gh4 gh4Var = (gh4) u37Var.c;
                String str = (String) u37Var.b;
                if (new File((File) gh4Var.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((gh4) u37Var.c).c, str).delete();
                } else if (o13Var.e() == null || !o13Var.j.c()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return new p16((JsReplyProxyBoundaryInterface) obj);
            case 3:
                ud1 ud1Var = (ud1) ((qq4) obj).c;
                pv2 pv2Var = (pv2) ud1Var.e;
                hla hlaVar = (hla) ud1Var.b;
                String str2 = (String) pv2Var.a;
                v37.w();
                try {
                    HashMap U = pv2.U(hlaVar);
                    lp3 lp3Var = new lp3(str2, U);
                    lp3Var.z("User-Agent", "Crashlytics Android SDK/20.1.1");
                    lp3Var.z("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    pv2.P(lp3Var, hlaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + U;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return pv2Var.V(lp3Var.r());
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
