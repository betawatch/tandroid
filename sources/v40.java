// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class v40 implements okb {
    public final /* synthetic */ byte a;

    public /* synthetic */ v40(byte b) {
        this.a = b;
    }

    @Override // okb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(jhc.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof mk7) {
                    return (mk7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new pk7((ScheduledExecutorService) newSingleThreadExecutor) : new mk7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                td3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new kd3(new mf0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, he9.h);
            case 4:
                String J = jhc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return vve.f(J);
            case 5:
                Resources system = Resources.getSystem();
                int i = system.getDisplayMetrics().widthPixels;
                try {
                    i = system.getDimensionPixelSize(system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
                } catch (Resources.NotFoundException unused) {
                }
                return Integer.valueOf(i);
            case 6:
                try {
                    return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                } catch (Exception e) {
                    vka.k(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
