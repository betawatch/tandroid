// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cx2 implements dx2 {
    public final ContentInfo.Builder a;

    public cx2(ClipData clipData, int i) {
        this.a = bx2.a(clipData, i);
    }

    @Override // dx2
    public final hx2 build() {
        return new hx2(new fx2(this.a.build()));
    }

    @Override // dx2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // dx2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // dx2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
