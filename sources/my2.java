// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class my2 implements ny2 {
    public final ContentInfo.Builder a;

    public my2(ClipData clipData, int i) {
        this.a = ly2.a(clipData, i);
    }

    @Override // ny2
    public final ry2 build() {
        return new ry2(new py2(this.a.build()));
    }

    @Override // ny2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // ny2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // ny2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
