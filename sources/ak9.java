// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ak9 implements orb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ck9 d;

    public ak9(ck9 ck9Var, Layout layout, int i, int i2) {
        this.d = ck9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // orb
    public final Layout a() {
        return this.a;
    }

    @Override // orb
    public final Rect c() {
        return null;
    }

    @Override // orb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // orb
    public final int getRow() {
        return 0;
    }

    @Override // orb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        xk0 d1 = this.d.c.d1();
        return (d1 == null || (pageBlock = d1.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : fr9.r(richText, null, true);
    }

    @Override // orb
    public final int getX() {
        return this.b;
    }

    @Override // orb
    public final int getY() {
        return this.c;
    }
}
