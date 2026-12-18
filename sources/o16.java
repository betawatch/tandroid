// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o16 implements p16 {
    public final InputContentInfo a;

    public o16(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // p16
    public final Uri d() {
        return this.a.getContentUri();
    }

    @Override // p16
    public final void e() {
        this.a.requestPermission();
    }

    @Override // p16
    public final Uri f() {
        return this.a.getLinkUri();
    }

    @Override // p16
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // p16
    public final Object h() {
        return this.a;
    }

    @Override // p16
    public final void j() {
        this.a.releasePermission();
    }

    public o16(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
