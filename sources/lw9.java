// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class lw9 implements azb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qw9 d;

    public lw9(qw9 qw9Var, Layout layout, int i, int i2) {
        this.d = qw9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // azb
    public final Layout a() {
        return this.a;
    }

    @Override // azb
    public final Rect c() {
        return null;
    }

    @Override // azb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // azb
    public final int getRow() {
        return 0;
    }

    @Override // azb
    public final CharSequence getText() {
        TL_iv.RichText richText;
        vl0 vl0Var = this.d.a;
        if (vl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = vl0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : fx9.r(richText, null, true);
    }

    @Override // azb
    public final int getX() {
        return this.b;
    }

    @Override // azb
    public final int getY() {
        return this.c;
    }
}
