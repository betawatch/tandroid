// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fm implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fm(Object obj, byte b) {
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
                    return (Boolean) ((km) obj).run();
                } catch (Exception e) {
                    mk4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                n33 n33Var = (n33) ((yf1) obj).f;
                n33Var.getClass();
                ta7.t();
                sa7 sa7Var = n33Var.c;
                tl4 tl4Var = (tl4) sa7Var.c;
                String str = (String) sa7Var.b;
                if (new File((File) tl4Var.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((tl4) sa7Var.c).c, str).delete();
                } else if (n33Var.e() == null || !n33Var.j.c()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return new x76((JsReplyProxyBoundaryInterface) obj);
            case 3:
                ff1 ff1Var = (ff1) ((ti4) obj).c;
                fi3 fi3Var = (fi3) ff1Var.a;
                rua ruaVar = (rua) ff1Var.c;
                String str2 = fi3Var.b;
                ta7.w();
                try {
                    HashMap d = fi3.d(ruaVar);
                    t63 t63Var = new t63(str2, d);
                    t63Var.w("User-Agent", "Crashlytics Android SDK/20.1.1");
                    t63Var.w("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    fi3.c(t63Var, ruaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + d;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return fi3Var.e(t63Var.n());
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
