// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
