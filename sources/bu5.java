// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
