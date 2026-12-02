// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class lk implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lk(Object obj, byte b) {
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
                    return (Boolean) ((qk) obj).run();
                } catch (Exception e) {
                    zd4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                b03 b03Var = (b03) ((nd1) obj).f;
                b03Var.getClass();
                u07.y();
                t07 t07Var = b03Var.c;
                df4 df4Var = (df4) t07Var.c;
                String str = (String) t07Var.b;
                if (new File((File) df4Var.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((df4) t07Var.c).c, str).delete();
                } else if (b03Var.e() == null || !b03Var.j.c()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return new ey5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                uc1 uc1Var = (uc1) ((zo4) obj).c;
                yd3 yd3Var = (yd3) uc1Var.a;
                zga zgaVar = (zga) uc1Var.c;
                String str2 = yd3Var.b;
                u07.z();
                try {
                    HashMap c = yd3.c(zgaVar);
                    un3 un3Var = new un3(str2, c);
                    un3Var.B("User-Agent", "Crashlytics Android SDK/20.1.1");
                    un3Var.B("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    yd3.b(un3Var, zgaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + c;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return yd3Var.d(un3Var.t());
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
