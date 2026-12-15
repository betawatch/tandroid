// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qw5 implements rw5 {
    public final InputContentInfo a;

    public qw5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // rw5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // rw5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // rw5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // rw5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // rw5
    public final Object j() {
        return this.a;
    }

    @Override // rw5
    public final void n() {
        this.a.releasePermission();
    }

    public qw5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
