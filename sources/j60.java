// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import j$.util.Objects;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class j60 implements nib {
    public final /* synthetic */ byte a;

    public /* synthetic */ j60(byte b) {
        this.a = b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // nib
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(pjf.L("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                return j4i.a(Executors.newSingleThreadExecutor());
            case 2:
                byte[] bArr = new byte[12];
                pd3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new fd3(new vg0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, be9.h);
            case 4:
                String L = pjf.L("ro.vendor.api_level");
                if (L == null) {
                    L = "";
                }
                return h1i.g(L);
            case 5:
                Resources system = Resources.getSystem();
                int i = system.getDisplayMetrics().widthPixels;
                try {
                    i = system.getDimensionPixelSize(system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
                } catch (Resources.NotFoundException unused) {
                }
                return Integer.valueOf(i);
            default:
                return DefaultVideoFrameProcessor$Factory$Builder.class;
        }
    }
}
