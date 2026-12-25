// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r26 implements s26 {
    public final InputContentInfo a;

    public r26(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // s26
    public final Uri b() {
        return this.a.getContentUri();
    }

    @Override // s26
    public final void c() {
        this.a.requestPermission();
    }

    @Override // s26
    public final Uri d() {
        return this.a.getLinkUri();
    }

    @Override // s26
    public final Object e() {
        return this.a;
    }

    @Override // s26
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // s26
    public final void h() {
        this.a.releasePermission();
    }

    public r26(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
