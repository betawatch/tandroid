// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class au5 implements bu5 {
    public final InputContentInfo a;

    public au5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // bu5
    public final Uri f() {
        return this.a.getContentUri();
    }

    @Override // bu5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // bu5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // bu5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // bu5
    public final Object l() {
        return this.a;
    }

    @Override // bu5
    public final void n() {
        this.a.releasePermission();
    }

    public au5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
