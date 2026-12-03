// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class br9 implements isb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ gr9 d;

    public br9(gr9 gr9Var, Layout layout, int i, int i2) {
        this.d = gr9Var;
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
        TL_iv.RichText richText;
        jl0 jl0Var = this.d.a;
        if (jl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = jl0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : vr9.r(richText, null, true);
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
