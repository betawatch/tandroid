// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import j$.util.Objects;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class d70 implements ozb {
    public final /* synthetic */ byte a;

    public /* synthetic */ d70(byte b) {
        this.a = b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // ozb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(ghe.L("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                return v1h.a(Executors.newSingleThreadExecutor());
            case 2:
                byte[] bArr = new byte[12];
                ai3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new qh3(new uh0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, yq9.h);
            case 4:
                String L = ghe.L("ro.vendor.api_level");
                if (L == null) {
                    L = "";
                }
                return wxg.g(L);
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
