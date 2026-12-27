// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class mw9 implements aqd {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ow9 d;

    public mw9(ow9 ow9Var, Layout layout, int i, int i2) {
        this.d = ow9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // aqd
    public final Layout a() {
        return this.a;
    }

    @Override // aqd
    public final Rect c() {
        return null;
    }

    @Override // aqd
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // aqd
    public final int getRow() {
        return 0;
    }

    @Override // aqd
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        k6c k6cVar;
        TL_iv.RichText richText;
        jn0 c1 = this.d.c.c1();
        return (c1 == null || (pageBlock = c1.b) == null || (k6cVar = pageBlock.caption) == null || (richText = k6cVar.text) == null) ? "" : r3a.r(richText, null, true);
    }

    @Override // aqd
    public final int getX() {
        return this.b;
    }

    @Override // aqd
    public final int getY() {
        return this.c;
    }
}
