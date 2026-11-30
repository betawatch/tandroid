// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kw2 implements lw2 {
    public final ContentInfo a;

    public kw2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // lw2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // lw2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // lw2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // lw2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
