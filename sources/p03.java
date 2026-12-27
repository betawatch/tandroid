// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p03 implements q03 {
    public final ContentInfo a;

    public p03(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // q03
    public final int a() {
        return this.a.getFlags();
    }

    @Override // q03
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // q03
    public final ContentInfo e() {
        return this.a;
    }

    @Override // q03
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
