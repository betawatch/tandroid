// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
