// default package

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hv2 implements iv2 {
    public final ContentInfo.Builder a;

    public hv2(ClipData clipData, int i) {
        this.a = gv2.a(clipData, i);
    }

    @Override // iv2
    public final mv2 build() {
        return new mv2(new kv2(this.a.build()));
    }

    @Override // iv2
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // iv2
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // iv2
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
