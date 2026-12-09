// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uv5 implements vv5 {
    public final InputContentInfo a;

    public uv5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // vv5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // vv5
    public final void g() {
        this.a.requestPermission();
    }

    @Override // vv5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // vv5
    public final Uri h() {
        return this.a.getLinkUri();
    }

    @Override // vv5
    public final Object l() {
        return this.a;
    }

    @Override // vv5
    public final void n() {
        this.a.releasePermission();
    }

    public uv5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
