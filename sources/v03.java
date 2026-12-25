// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v03 implements w03 {
    public final ContentInfo a;

    public v03(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // w03
    public final int a() {
        return this.a.getFlags();
    }

    @Override // w03
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // w03
    public final ContentInfo e() {
        return this.a;
    }

    @Override // w03
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
