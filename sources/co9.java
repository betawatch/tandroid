// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class co9 implements rwb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ eo9 d;

    public co9(eo9 eo9Var, Layout layout, int i, int i2) {
        this.d = eo9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // rwb
    public final Layout a() {
        return this.a;
    }

    @Override // rwb
    public final Rect c() {
        return null;
    }

    @Override // rwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // rwb
    public final int getRow() {
        return 0;
    }

    @Override // rwb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        wl0 V0 = this.d.c.V0();
        return (V0 == null || (pageBlock = V0.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : iv9.r(richText, null, true);
    }

    @Override // rwb
    public final int getX() {
        return this.b;
    }

    @Override // rwb
    public final int getY() {
        return this.c;
    }
}
