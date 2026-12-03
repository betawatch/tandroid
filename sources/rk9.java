// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class rk9 implements jsb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ tk9 d;

    public rk9(tk9 tk9Var, Layout layout, int i, int i2) {
        this.d = tk9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // jsb
    public final Layout a() {
        return this.a;
    }

    @Override // jsb
    public final Rect c() {
        return null;
    }

    @Override // jsb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // jsb
    public final int getRow() {
        return 0;
    }

    @Override // jsb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        kl0 Y0 = this.d.c.Y0();
        return (Y0 == null || (pageBlock = Y0.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : wr9.r(richText, null, true);
    }

    @Override // jsb
    public final int getX() {
        return this.b;
    }

    @Override // jsb
    public final int getY() {
        return this.c;
    }
}
