// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tv5 implements uv5 {
    public final InputContentInfo a;

    public tv5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // uv5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // uv5
    public final void g() {
        this.a.requestPermission();
    }

    @Override // uv5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // uv5
    public final Uri h() {
        return this.a.getLinkUri();
    }

    @Override // uv5
    public final Object l() {
        return this.a;
    }

    @Override // uv5
    public final void n() {
        this.a.releasePermission();
    }

    public tv5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
