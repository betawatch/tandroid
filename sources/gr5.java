// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gr5 implements hr5 {
    public final InputContentInfo a;

    public gr5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // hr5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // hr5
    public final void g() {
        this.a.requestPermission();
    }

    @Override // hr5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // hr5
    public final Uri h() {
        return this.a.getLinkUri();
    }

    @Override // hr5
    public final Object j() {
        return this.a;
    }

    @Override // hr5
    public final void n() {
        this.a.releasePermission();
    }

    public gr5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
