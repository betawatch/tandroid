// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class tw9 implements w6c {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ vw9 d;

    public tw9(vw9 vw9Var, Layout layout, int i, int i2) {
        this.d = vw9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // w6c, nw7
    public final Layout a() {
        return this.a;
    }

    @Override // w6c
    public final Rect c() {
        return null;
    }

    @Override // w6c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // w6c
    public final int getRow() {
        return 0;
    }

    @Override // w6c
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        nn0 a1 = this.d.c.a1();
        return (a1 == null || (pageBlock = a1.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : y3a.r(richText, null, true);
    }

    @Override // w6c
    public final int getX() {
        return this.b;
    }

    @Override // w6c
    public final int getY() {
        return this.c;
    }
}
