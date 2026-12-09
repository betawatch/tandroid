// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dy2 implements ey2 {
    public final ContentInfo.Builder a;

    public dy2(ClipData clipData, int i) {
        this.a = cy2.a(clipData, i);
    }

    @Override // ey2
    public final iy2 build() {
        return new iy2(new gy2(this.a.build()));
    }

    @Override // ey2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // ey2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // ey2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
