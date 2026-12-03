// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class j50 implements ilb {
    public final /* synthetic */ byte a;

    public /* synthetic */ j50(byte b) {
        this.a = b;
    }

    @Override // ilb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(hic.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof fl7) {
                    return (fl7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new il7((ScheduledExecutorService) newSingleThreadExecutor) : new fl7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                ne3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new ee3(new ag0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, ye9.h);
            case 4:
                String J = hic.J("ro.vendor.api_level");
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
                    cqa.k(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
