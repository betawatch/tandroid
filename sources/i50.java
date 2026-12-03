// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class i50 implements ilb {
    public final /* synthetic */ byte a;

    public /* synthetic */ i50(byte b) {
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
                me3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new de3(new zf0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, ye9.h);
            case 4:
                String J = hic.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return uwe.f(J);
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
