// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
