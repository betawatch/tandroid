// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ax2 implements bx2 {
    public final ContentInfo.Builder a;

    public ax2(ClipData clipData, int i) {
        this.a = zw2.a(clipData, i);
    }

    @Override // bx2
    public final fx2 build() {
        return new fx2(new dx2(this.a.build()));
    }

    @Override // bx2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // bx2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // bx2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
