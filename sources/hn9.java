// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class hn9 implements mhe {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ jn9 d;

    public hn9(jn9 jn9Var, Layout layout, int i, int i2) {
        this.d = jn9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // mhe
    public final Layout a() {
        return this.a;
    }

    @Override // mhe
    public final Rect c() {
        return null;
    }

    @Override // mhe
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // mhe
    public final int getRow() {
        return 0;
    }

    @Override // mhe
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        ghc ghcVar;
        TL_iv.RichText richText;
        nm0 J0 = this.d.c.J0();
        return (J0 == null || (pageBlock = J0.b) == null || (ghcVar = pageBlock.caption) == null || (richText = ghcVar.text) == null) ? "" : ju9.r(richText, null, true);
    }

    @Override // mhe
    public final int getX() {
        return this.b;
    }

    @Override // mhe
    public final int getY() {
        return this.c;
    }
}
