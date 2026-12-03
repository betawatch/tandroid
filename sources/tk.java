// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class tk implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tk(Object obj, byte b) {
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
                    return (Boolean) ((yk) obj).run();
                } catch (Exception e) {
                    ve4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                u03 u03Var = (u03) ((zd1) obj).f;
                u03Var.getClass();
                o17.y();
                n17 n17Var = u03Var.c;
                zf4 zf4Var = (zf4) n17Var.c;
                String str = (String) n17Var.b;
                if (new File((File) zf4Var.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((zf4) n17Var.c).c, str).delete();
                } else if (u03Var.e() == null || !u03Var.j.c()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return new zy5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                gd1 gd1Var = (gd1) ((tp4) obj).c;
                re3 re3Var = (re3) gd1Var.a;
                oha ohaVar = (oha) gd1Var.c;
                String str2 = re3Var.a;
                o17.z();
                try {
                    HashMap c = re3.c(ohaVar);
                    no3 no3Var = new no3(str2, c);
                    no3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    no3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    re3.b(no3Var, ohaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + c;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return re3Var.d(no3Var.s());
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
