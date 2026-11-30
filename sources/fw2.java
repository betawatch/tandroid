// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fw2 implements gw2 {
    public final ContentInfo.Builder a;

    public fw2(ClipData clipData, int i) {
        this.a = ew2.a(clipData, i);
    }

    @Override // gw2
    public final kw2 build() {
        return new kw2(new iw2(this.a.build()));
    }

    @Override // gw2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // gw2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // gw2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
