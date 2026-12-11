// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ay2 implements by2 {
    public final ContentInfo.Builder a;

    public ay2(ClipData clipData, int i) {
        this.a = zx2.a(clipData, i);
    }

    @Override // by2
    public final fy2 build() {
        return new fy2(new dy2(this.a.build()));
    }

    @Override // by2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // by2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // by2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
