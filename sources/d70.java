// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import j$.util.Objects;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class d70 implements hyb {
    public final /* synthetic */ byte a;

    public /* synthetic */ d70(byte b) {
        this.a = b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // hyb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(ufe.L("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                return h0h.a(Executors.newSingleThreadExecutor());
            case 2:
                byte[] bArr = new byte[12];
                zh3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new ph3(new uh0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, zp9.h);
            case 4:
                String L = ufe.L("ro.vendor.api_level");
                if (L == null) {
                    L = "";
                }
                return lwg.g(L);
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
