// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s03 implements t03 {
    public final ContentInfo.Builder a;

    public s03(ClipData clipData, int i) {
        this.a = r03.a(clipData, i);
    }

    @Override // t03
    public final x03 build() {
        return new x03(new v03(this.a.build()));
    }

    @Override // t03
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // t03
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // t03
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
