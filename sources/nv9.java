// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nv9 implements rod {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ pv9 d;

    public nv9(pv9 pv9Var, Layout layout, int i, int i2) {
        this.d = pv9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // rod
    public final Layout a() {
        return this.a;
    }

    @Override // rod
    public final Rect c() {
        return null;
    }

    @Override // rod
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // rod
    public final int getRow() {
        return 0;
    }

    @Override // rod
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        c5c c5cVar;
        TL_iv.RichText richText;
        jn0 b1 = this.d.c.b1();
        return (b1 == null || (pageBlock = b1.b) == null || (c5cVar = pageBlock.caption) == null || (richText = c5cVar.text) == null) ? "" : s2a.r(richText, null, true);
    }

    @Override // rod
    public final int getX() {
        return this.b;
    }

    @Override // rod
    public final int getY() {
        return this.c;
    }
}
