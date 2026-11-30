// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ks5 implements ls5 {
    public final InputContentInfo a;

    public ks5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // ls5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // ls5
    public final void g() {
        this.a.requestPermission();
    }

    @Override // ls5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // ls5
    public final Uri h() {
        return this.a.getLinkUri();
    }

    @Override // ls5
    public final Object k() {
        return this.a;
    }

    @Override // ls5
    public final void n() {
        this.a.releasePermission();
    }

    public ks5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
