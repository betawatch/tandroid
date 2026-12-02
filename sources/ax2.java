// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
