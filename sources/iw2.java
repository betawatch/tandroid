// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iw2 implements jw2 {
    public final ContentInfo a;

    public iw2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // jw2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // jw2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // jw2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // jw2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
