// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import j$.util.Objects;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class o60 implements qnb {
    public final /* synthetic */ byte a;

    public /* synthetic */ o60(byte b) {
        this.a = b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // qnb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(t7f.L("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                return msh.a(Executors.newSingleThreadExecutor());
            case 2:
                byte[] bArr = new byte[12];
                gf3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new ve3(new bh0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, th9.h);
            case 4:
                String L = t7f.L("ro.vendor.api_level");
                if (L == null) {
                    L = "";
                }
                return eph.g(L);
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
