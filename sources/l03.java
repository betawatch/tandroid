// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l03 implements m03 {
    public final ContentInfo.Builder a;

    public l03(ClipData clipData, int i) {
        this.a = k03.a(clipData, i);
    }

    @Override // m03
    public final q03 build() {
        return new q03(new o03(this.a.build()));
    }

    @Override // m03
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // m03
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // m03
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
