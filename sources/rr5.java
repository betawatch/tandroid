// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rr5 implements sr5 {
    public final InputContentInfo a;

    public rr5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // sr5
    public final Uri a() {
        return this.a.getContentUri();
    }

    @Override // sr5
    public final void b() {
        this.a.requestPermission();
    }

    @Override // sr5
    public final Uri c() {
        return this.a.getLinkUri();
    }

    @Override // sr5
    public final Object d() {
        return this.a;
    }

    @Override // sr5
    public final void e() {
        this.a.releasePermission();
    }

    @Override // sr5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    public rr5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
