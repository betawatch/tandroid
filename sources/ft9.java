// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ft9 implements vub {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kt9 d;

    public ft9(kt9 kt9Var, Layout layout, int i, int i2) {
        this.d = kt9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // vub
    public final Layout a() {
        return this.a;
    }

    @Override // vub
    public final Rect c() {
        return null;
    }

    @Override // vub
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // vub
    public final int getRow() {
        return 0;
    }

    @Override // vub
    public final CharSequence getText() {
        TL_iv.RichText richText;
        wl0 wl0Var = this.d.a;
        if (wl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = wl0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : zt9.r(richText, null, true);
    }

    @Override // vub
    public final int getX() {
        return this.b;
    }

    @Override // vub
    public final int getY() {
        return this.c;
    }
}
