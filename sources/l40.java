// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class l40 implements cib {
    public final /* synthetic */ byte a;

    public /* synthetic */ l40(byte b) {
        this.a = b;
    }

    @Override // cib
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(xec.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof ii7) {
                    return (ii7) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new li7((ScheduledExecutorService) newSingleThreadExecutor) : new ii7(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                wc3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new nc3(new cf0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, wb9.h);
            case 4:
                String J = xec.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return vse.f(J);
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
                    eu9.l(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
