// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o03 implements p03 {
    public final ContentInfo a;

    public o03(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // p03
    public final int a() {
        return this.a.getFlags();
    }

    @Override // p03
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // p03
    public final ContentInfo e() {
        return this.a;
    }

    @Override // p03
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
