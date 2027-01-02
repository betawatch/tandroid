// default package

import android.content.ClipData;
import android.view.ContentInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kv2 implements lv2 {
    public final ContentInfo a;

    public kv2(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // lv2
    public final int a() {
        return this.a.getFlags();
    }

    @Override // lv2
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // lv2
    public final ContentInfo e() {
        return this.a;
    }

    @Override // lv2
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
