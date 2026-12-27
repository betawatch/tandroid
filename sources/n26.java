// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n26 implements o26 {
    public final InputContentInfo a;

    public n26(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // o26
    public final Uri c() {
        return this.a.getContentUri();
    }

    @Override // o26
    public final void d() {
        this.a.requestPermission();
    }

    @Override // o26
    public final Uri e() {
        return this.a.getLinkUri();
    }

    @Override // o26
    public final Object f() {
        return this.a;
    }

    @Override // o26
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // o26
    public final void h() {
        this.a.releasePermission();
    }

    public n26(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
