// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hw2 implements iw2 {
    public final ContentInfo.Builder a;

    public hw2(ClipData clipData, int i) {
        this.a = gw2.a(clipData, i);
    }

    @Override // iw2
    public final mw2 build() {
        return new mw2(new kw2(this.a.build()));
    }

    @Override // iw2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // iw2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // iw2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
