// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class cu5 implements du5 {
    public final InputContentInfo a;

    public cu5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // du5
    public final Uri f() {
        return this.a.getContentUri();
    }

    @Override // du5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // du5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // du5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // du5
    public final Object l() {
        return this.a;
    }

    @Override // du5
    public final void n() {
        this.a.releasePermission();
    }

    public cu5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
