// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ip9 implements iqb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ np9 d;

    public ip9(np9 np9Var, Layout layout, int i, int i2) {
        this.d = np9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // iqb
    public final Layout a() {
        return this.a;
    }

    @Override // iqb
    public final Rect c() {
        return null;
    }

    @Override // iqb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // iqb
    public final int getRow() {
        return 0;
    }

    @Override // iqb
    public final CharSequence getText() {
        TL_iv.RichText richText;
        mk0 mk0Var = this.d.a;
        if (mk0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = mk0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : cq9.r(richText, null, true);
    }

    @Override // iqb
    public final int getX() {
        return this.b;
    }

    @Override // iqb
    public final int getY() {
        return this.c;
    }
}
