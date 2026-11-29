// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class l50 implements mib {
    public final /* synthetic */ byte a;

    public /* synthetic */ l50(byte b) {
        this.a = b;
    }

    @Override // mib
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(ifc.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof ej7) {
                    return (ej7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new hj7((ScheduledExecutorService) newSingleThreadExecutor) : new ej7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                vd3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new md3(new cg0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, gc9.h);
            case 4:
                String J = ifc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return ite.f(J);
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
                    ou9.i(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
