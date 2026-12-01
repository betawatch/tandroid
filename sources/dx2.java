// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
