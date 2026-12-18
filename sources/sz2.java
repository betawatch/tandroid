// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sz2 implements tz2 {
    public final ContentInfo.Builder a;

    public sz2(ClipData clipData, int i) {
        this.a = rz2.a(clipData, i);
    }

    @Override // tz2
    public final xz2 build() {
        return new xz2(new vz2(this.a.build()));
    }

    @Override // tz2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // tz2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // tz2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
