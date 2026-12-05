// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ju5 implements ku5 {
    public final InputContentInfo a;

    public ju5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // ku5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // ku5
    public final void g() {
        this.a.requestPermission();
    }

    @Override // ku5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // ku5
    public final Uri h() {
        return this.a.getLinkUri();
    }

    @Override // ku5
    public final Object k() {
        return this.a;
    }

    @Override // ku5
    public final void m() {
        this.a.releasePermission();
    }

    public ju5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
