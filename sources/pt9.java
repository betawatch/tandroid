// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class pt9 implements mhe {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ut9 d;

    public pt9(ut9 ut9Var, Layout layout, int i, int i2) {
        this.d = ut9Var;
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
        TL_iv.RichText richText;
        nm0 nm0Var = this.d.a;
        if (nm0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = nm0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : ju9.r(richText, null, true);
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
