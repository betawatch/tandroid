// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ux2 implements vx2 {
    public final ContentInfo.Builder a;

    public ux2(ClipData clipData, int i) {
        this.a = tx2.a(clipData, i);
    }

    @Override // vx2
    public final zx2 build() {
        return new zx2(new xx2(this.a.build()));
    }

    @Override // vx2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // vx2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // vx2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
