// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bu5 implements cu5 {
    public final InputContentInfo a;

    public bu5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // cu5
    public final Uri f() {
        return this.a.getContentUri();
    }

    @Override // cu5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // cu5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // cu5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // cu5
    public final Object l() {
        return this.a;
    }

    @Override // cu5
    public final void n() {
        this.a.releasePermission();
    }

    public bu5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
