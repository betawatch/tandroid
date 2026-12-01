// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ht5 implements it5 {
    public final InputContentInfo a;

    public ht5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // it5
    public final Uri g() {
        return this.a.getContentUri();
    }

    @Override // it5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // it5
    public final void i() {
        this.a.requestPermission();
    }

    @Override // it5
    public final Uri j() {
        return this.a.getLinkUri();
    }

    @Override // it5
    public final Object l() {
        return this.a;
    }

    @Override // it5
    public final void n() {
        this.a.releasePermission();
    }

    public ht5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
