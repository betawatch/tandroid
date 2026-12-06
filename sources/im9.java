// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class im9 implements dub {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ km9 d;

    public im9(km9 km9Var, Layout layout, int i, int i2) {
        this.d = km9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // dub
    public final Layout a() {
        return this.a;
    }

    @Override // dub
    public final Rect c() {
        return null;
    }

    @Override // dub
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // dub
    public final int getRow() {
        return 0;
    }

    @Override // dub
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        ql0 U0 = this.d.c.U0();
        return (U0 == null || (pageBlock = U0.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : mt9.r(richText, null, true);
    }

    @Override // dub
    public final int getX() {
        return this.b;
    }

    @Override // dub
    public final int getY() {
        return this.c;
    }
}
