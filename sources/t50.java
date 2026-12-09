// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class t50 implements znb {
    public final /* synthetic */ byte a;

    public /* synthetic */ t50(byte b) {
        this.a = b;
    }

    @Override // znb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(wkc.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof cn7) {
                    return (cn7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new fn7((ScheduledExecutorService) newSingleThreadExecutor) : new cn7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                xe3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new oe3(new kg0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, rh9.h);
            case 4:
                String J = wkc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return jze.f(J);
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
                    zma.k(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
