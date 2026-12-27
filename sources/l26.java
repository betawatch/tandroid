// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l26 implements m26 {
    public final InputContentInfo a;

    public l26(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // m26
    public final Uri c() {
        return this.a.getContentUri();
    }

    @Override // m26
    public final void d() {
        this.a.requestPermission();
    }

    @Override // m26
    public final Uri e() {
        return this.a.getLinkUri();
    }

    @Override // m26
    public final Object f() {
        return this.a;
    }

    @Override // m26
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // m26
    public final void h() {
        this.a.releasePermission();
    }

    public l26(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
