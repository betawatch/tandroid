// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                    lk4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                m33 m33Var = (m33) ((xf1) obj).f;
                m33Var.getClass();
                fa7.t();
                ea7 ea7Var = m33Var.c;
                sl4 sl4Var = (sl4) ea7Var.c;
                String str = (String) ea7Var.b;
                if (new File((File) sl4Var.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((sl4) ea7Var.c).c, str).delete();
                } else if (m33Var.e() == null || !m33Var.j.c()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return new v76((JsReplyProxyBoundaryInterface) obj);
            case 3:
                ef1 ef1Var = (ef1) ((si4) obj).c;
                ei3 ei3Var = (ei3) ef1Var.a;
                rta rtaVar = (rta) ef1Var.c;
                String str2 = ei3Var.b;
                fa7.w();
                try {
                    HashMap d = ei3.d(rtaVar);
                    s63 s63Var = new s63(str2, d);
                    s63Var.w("User-Agent", "Crashlytics Android SDK/20.1.1");
                    s63Var.w("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    ei3.c(s63Var, rtaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + d;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return ei3Var.e(s63Var.n());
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
