// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ow5 implements pw5 {
    public final InputContentInfo a;

    public ow5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // pw5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // pw5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // pw5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // pw5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // pw5
    public final Object l() {
        return this.a;
    }

    @Override // pw5
    public final void n() {
        this.a.releasePermission();
    }

    public ow5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
