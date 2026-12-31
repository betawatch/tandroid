// default package

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pt5 implements qt5 {
    public final InputContentInfo a;

    public pt5(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // qt5
    public final Uri a() {
        return this.a.getContentUri();
    }

    @Override // qt5
    public final void b() {
        this.a.requestPermission();
    }

    @Override // qt5
    public final Uri c() {
        return this.a.getLinkUri();
    }

    @Override // qt5
    public final Object d() {
        return this.a;
    }

    @Override // qt5
    public final void e() {
        this.a.releasePermission();
    }

    @Override // qt5
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    public pt5(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
