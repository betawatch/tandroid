// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tw5 implements uw5 {
    public final InputContentInfo a;

    public tw5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // uw5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // uw5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // uw5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // uw5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // uw5
    public final Object j() {
        return this.a;
    }

    @Override // uw5
    public final void n() {
        this.a.releasePermission();
    }

    public tw5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
