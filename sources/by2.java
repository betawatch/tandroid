// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class by2 implements cy2 {
    public final ContentInfo a;

    public by2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // cy2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // cy2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // cy2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // cy2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
