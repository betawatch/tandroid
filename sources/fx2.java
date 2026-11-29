// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fx2 implements gx2 {
    public final ContentInfo a;

    public fx2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // gx2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // gx2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // gx2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // gx2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
