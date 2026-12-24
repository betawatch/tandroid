// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dx5 implements ex5 {
    public final InputContentInfo a;

    public dx5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // ex5
    public final Uri f() {
        return this.a.getContentUri();
    }

    @Override // ex5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // ex5
    public final void h() {
        this.a.requestPermission();
    }

    @Override // ex5
    public final Uri i() {
        return this.a.getLinkUri();
    }

    @Override // ex5
    public final Object k() {
        return this.a;
    }

    @Override // ex5
    public final void n() {
        this.a.releasePermission();
    }

    public dx5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
