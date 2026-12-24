// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class my2 implements ny2 {
    public final ContentInfo a;

    public my2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // ny2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // ny2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // ny2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // ny2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
