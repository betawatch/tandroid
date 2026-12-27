// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class m03 implements n03 {
    public final ContentInfo.Builder a;

    public m03(ClipData clipData, int i) {
        this.a = l03.a(clipData, i);
    }

    @Override // n03
    public final r03 build() {
        return new r03(new p03(this.a.build()));
    }

    @Override // n03
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // n03
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // n03
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
