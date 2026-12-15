// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ru9 implements twb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ wu9 d;

    public ru9(wu9 wu9Var, Layout layout, int i, int i2) {
        this.d = wu9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // twb
    public final Layout a() {
        return this.a;
    }

    @Override // twb
    public final Rect c() {
        return null;
    }

    @Override // twb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // twb
    public final int getRow() {
        return 0;
    }

    @Override // twb
    public final CharSequence getText() {
        TL_iv.RichText richText;
        wl0 wl0Var = this.d.a;
        if (wl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = wl0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : lv9.r(richText, null, true);
    }

    @Override // twb
    public final int getX() {
        return this.b;
    }

    @Override // twb
    public final int getY() {
        return this.c;
    }
}
