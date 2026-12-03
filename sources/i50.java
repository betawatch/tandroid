// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class i50 implements hlb {
    public final /* synthetic */ byte a;

    public /* synthetic */ i50(byte b) {
        this.a = b;
    }

    @Override // hlb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(gic.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof el7) {
                    return (el7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new hl7((ScheduledExecutorService) newSingleThreadExecutor) : new el7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                me3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new de3(new zf0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, xe9.h);
            case 4:
                String J = gic.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return twe.f(J);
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
                    bqa.k(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
