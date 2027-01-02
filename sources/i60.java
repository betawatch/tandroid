// default package

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import j$.util.Objects;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i60 implements fdb {
    public final /* synthetic */ byte a;

    public /* synthetic */ i60(byte b) {
        this.a = b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // fdb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(ojf.L("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                return p4i.a(Executors.newSingleThreadExecutor());
            case 2:
                byte[] bArr = new byte[12];
                lc3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new bc3(new ug0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, ia9.h);
            case 4:
                String L = ojf.L("ro.vendor.api_level");
                if (L == null) {
                    L = "";
                }
                return k1i.g(L);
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
