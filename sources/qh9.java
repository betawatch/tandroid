// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class qh9 implements apb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ sh9 d;

    public qh9(sh9 sh9Var, Layout layout, int i, int i2) {
        this.d = sh9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // apb
    public final Layout a() {
        return this.a;
    }

    @Override // apb
    public final Rect c() {
        return null;
    }

    @Override // apb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // apb
    public final int getRow() {
        return 0;
    }

    @Override // apb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        mk0 X0 = this.d.c.X0();
        return (X0 == null || (pageBlock = X0.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : uo9.r(richText, null, true);
    }

    @Override // apb
    public final int getX() {
        return this.b;
    }

    @Override // apb
    public final int getY() {
        return this.c;
    }
}
