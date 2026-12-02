// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gt5 implements ht5 {
    public final InputContentInfo a;

    public gt5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // ht5
    public final Uri f() {
        return this.a.getContentUri();
    }

    @Override // ht5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // ht5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // ht5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // ht5
    public final Object k() {
        return this.a;
    }

    @Override // ht5
    public final void n() {
        this.a.releasePermission();
    }

    public gt5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
