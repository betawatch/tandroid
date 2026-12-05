// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
