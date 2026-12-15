// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
