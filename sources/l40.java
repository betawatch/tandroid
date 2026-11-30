// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l40 implements jjb {
    public final /* synthetic */ byte a;

    public /* synthetic */ l40(byte b) {
        this.a = b;
    }

    @Override // jjb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(egc.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof lj7) {
                    return (lj7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new oj7((ScheduledExecutorService) newSingleThreadExecutor) : new lj7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                zc3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new qc3(new cf0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, dd9.h);
            case 4:
                String J = egc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return que.f(J);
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
                    qja.k(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
