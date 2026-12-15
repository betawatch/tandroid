// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    cg4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                o13 o13Var = (o13) ((ne1) obj).f;
                o13Var.getClass();
                w37.v();
                v37 v37Var = o13Var.c;
                hh4 hh4Var = (hh4) v37Var.c;
                String str = (String) v37Var.b;
                if (new File((File) hh4Var.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((hh4) v37Var.c).c, str).delete();
                } else if (o13Var.e() == null || !o13Var.j.c()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return new q16((JsReplyProxyBoundaryInterface) obj);
            case 3:
                ud1 ud1Var = (ud1) ((rq4) obj).c;
                pv2 pv2Var = (pv2) ud1Var.e;
                ila ilaVar = (ila) ud1Var.b;
                String str2 = (String) pv2Var.a;
                w37.w();
                try {
                    HashMap U = pv2.U(ilaVar);
                    lp3 lp3Var = new lp3(str2, U);
                    lp3Var.z("User-Agent", "Crashlytics Android SDK/20.1.1");
                    lp3Var.z("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    pv2.P(lp3Var, ilaVar);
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
