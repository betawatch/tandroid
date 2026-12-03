// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class qk9 implements isb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ sk9 d;

    public qk9(sk9 sk9Var, Layout layout, int i, int i2) {
        this.d = sk9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // isb
    public final Layout a() {
        return this.a;
    }

    @Override // isb
    public final Rect c() {
        return null;
    }

    @Override // isb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // isb
    public final int getRow() {
        return 0;
    }

    @Override // isb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        jl0 Y0 = this.d.c.Y0();
        return (Y0 == null || (pageBlock = Y0.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : vr9.r(richText, null, true);
    }

    @Override // isb
    public final int getX() {
        return this.b;
    }

    @Override // isb
    public final int getY() {
        return this.c;
    }
}
