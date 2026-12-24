// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v26 implements w26 {
    public final InputContentInfo a;

    public v26(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // w26
    public final Uri b() {
        return this.a.getContentUri();
    }

    @Override // w26
    public final void c() {
        this.a.requestPermission();
    }

    @Override // w26
    public final Uri d() {
        return this.a.getLinkUri();
    }

    @Override // w26
    public final Object e() {
        return this.a;
    }

    @Override // w26
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // w26
    public final void h() {
        this.a.releasePermission();
    }

    public v26(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
