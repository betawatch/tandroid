// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qu5 implements ru5 {
    public final InputContentInfo a;

    public qu5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // ru5
    public final Uri e() {
        return this.a.getContentUri();
    }

    @Override // ru5
    public final void g() {
        this.a.requestPermission();
    }

    @Override // ru5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // ru5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // ru5
    public final Object l() {
        return this.a;
    }

    @Override // ru5
    public final void n() {
        this.a.releasePermission();
    }

    public qu5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
