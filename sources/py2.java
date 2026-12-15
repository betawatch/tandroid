// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class py2 implements qy2 {
    public final ContentInfo a;

    public py2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // qy2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // qy2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // qy2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // qy2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
