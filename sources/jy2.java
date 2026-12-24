// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jy2 implements ky2 {
    public final ContentInfo.Builder a;

    public jy2(ClipData clipData, int i) {
        this.a = iy2.a(clipData, i);
    }

    @Override // ky2
    public final oy2 build() {
        return new oy2(new my2(this.a.build()));
    }

    @Override // ky2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // ky2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // ky2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
