// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gt5 implements ht5 {
    public final InputContentInfo a;

    public gt5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // ht5
    public final Uri f() {
        return this.a.getContentUri();
    }

    @Override // ht5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // ht5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // ht5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // ht5
    public final Object k() {
        return this.a;
    }

    @Override // ht5
    public final void n() {
        this.a.releasePermission();
    }

    public gt5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
