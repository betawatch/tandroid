// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rw5 implements sw5 {
    public final InputContentInfo a;

    public rw5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // sw5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // sw5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // sw5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // sw5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // sw5
    public final Object j() {
        return this.a;
    }

    @Override // sw5
    public final void n() {
        this.a.releasePermission();
    }

    public rw5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
