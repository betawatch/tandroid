// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ao9 implements apb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fo9 d;

    public ao9(fo9 fo9Var, Layout layout, int i, int i2) {
        this.d = fo9Var;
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
        TL_iv.RichText richText;
        mk0 mk0Var = this.d.a;
        if (mk0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = mk0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : uo9.r(richText, null, true);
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
