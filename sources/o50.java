// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class o50 implements dnb {
    public final /* synthetic */ byte a;

    public /* synthetic */ o50(byte b) {
        this.a = b;
    }

    @Override // dnb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(dkc.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof wl7) {
                    return (wl7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new zl7((ScheduledExecutorService) newSingleThreadExecutor) : new wl7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                se3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new je3(new fg0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, ng9.h);
            case 4:
                String J = dkc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return oye.f(J);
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
                    dma.k(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
