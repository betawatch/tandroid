// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dy2 implements ey2 {
    public final ContentInfo a;

    public dy2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // ey2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // ey2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // ey2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // ey2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
