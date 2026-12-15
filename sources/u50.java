// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class u50 implements tpb {
    public final /* synthetic */ byte a;

    public /* synthetic */ u50(byte b) {
        this.a = b;
    }

    @Override // tpb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(smc.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof sn7) {
                    return (sn7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new vn7((ScheduledExecutorService) newSingleThreadExecutor) : new sn7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                jf3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new af3(new lg0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, qi9.h);
            case 4:
                String J = smc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return j1f.f(J);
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
                    mja.l(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
