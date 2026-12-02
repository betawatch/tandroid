// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class dx2 implements ex2 {
    public final ContentInfo a;

    public dx2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // ex2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // ex2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // ex2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // ex2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
