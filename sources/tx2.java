// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tx2 implements ux2 {
    public final ContentInfo.Builder a;

    public tx2(ClipData clipData, int i) {
        this.a = sx2.a(clipData, i);
    }

    @Override // ux2
    public final yx2 build() {
        return new yx2(new wx2(this.a.build()));
    }

    @Override // ux2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // ux2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // ux2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
