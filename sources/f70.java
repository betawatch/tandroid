// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import j$.util.Objects;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class f70 implements oyb {
    public final /* synthetic */ byte a;

    public /* synthetic */ f70(byte b) {
        this.a = b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // oyb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(swc.L("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                return ghf.a(Executors.newSingleThreadExecutor());
            case 2:
                byte[] bArr = new byte[12];
                hi3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new wh3(new xh0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, eq9.h);
            case 4:
                String L = swc.L("ro.vendor.api_level");
                if (L == null) {
                    L = "";
                }
                return hdf.g(L);
            case 5:
                Resources system = Resources.getSystem();
                int i = system.getDisplayMetrics().widthPixels;
                try {
                    i = system.getDimensionPixelSize(system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
                } catch (Resources.NotFoundException unused) {
                }
                return Integer.valueOf(i);
            case 6:
                return DefaultVideoFrameProcessor$Factory$Builder.class;
            default:
                throw new IllegalStateException();
        }
    }
}
