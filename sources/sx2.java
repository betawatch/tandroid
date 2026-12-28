// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sx2 implements tx2 {
    public final ContentInfo.Builder a;

    public sx2(ClipData clipData, int i) {
        this.a = rx2.a(clipData, i);
    }

    @Override // tx2
    public final xx2 build() {
        return new xx2(new vx2(this.a.build()));
    }

    @Override // tx2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // tx2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // tx2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
