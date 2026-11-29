// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cs5 implements ds5 {
    public final InputContentInfo a;

    public cs5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // ds5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // ds5
    public final void g() {
        this.a.requestPermission();
    }

    @Override // ds5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // ds5
    public final Uri h() {
        return this.a.getLinkUri();
    }

    @Override // ds5
    public final Object k() {
        return this.a;
    }

    @Override // ds5
    public final void n() {
        this.a.releasePermission();
    }

    public cs5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
