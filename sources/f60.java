// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import j$.util.Objects;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f60 implements sxb {
    public final /* synthetic */ byte a;

    public /* synthetic */ f60(byte b) {
        this.a = b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // sxb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(ovc.L("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                return bgf.a(Executors.newSingleThreadExecutor());
            case 2:
                byte[] bArr = new byte[12];
                fh3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new ug3(new wg0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, mp9.h);
            case 4:
                String L = ovc.L("ro.vendor.api_level");
                if (L == null) {
                    L = "";
                }
                return bcf.g(L);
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
