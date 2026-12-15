// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class my2 implements ny2 {
    public final ContentInfo.Builder a;

    public my2(ClipData clipData, int i) {
        this.a = ly2.a(clipData, i);
    }

    @Override // ny2
    public final ry2 build() {
        return new ry2(new py2(this.a.build()));
    }

    @Override // ny2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // ny2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // ny2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
