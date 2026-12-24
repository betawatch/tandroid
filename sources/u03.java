// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u03 implements v03 {
    public final ContentInfo.Builder a;

    public u03(ClipData clipData, int i) {
        this.a = t03.a(clipData, i);
    }

    @Override // v03
    public final z03 build() {
        return new z03(new x03(this.a.build()));
    }

    @Override // v03
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // v03
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // v03
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
