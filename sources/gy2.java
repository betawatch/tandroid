// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gy2 implements hy2 {
    public final ContentInfo a;

    public gy2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // hy2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // hy2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // hy2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // hy2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
