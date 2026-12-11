// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class t50 implements vnb {
    public final /* synthetic */ byte a;

    public /* synthetic */ t50(byte b) {
        this.a = b;
    }

    @Override // vnb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(nkc.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof pm7) {
                    return (pm7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new sm7((ScheduledExecutorService) newSingleThreadExecutor) : new pm7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                ve3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new me3(new kg0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, ih9.h);
            case 4:
                String J = nkc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return aze.f(J);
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
                    sma.l(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
