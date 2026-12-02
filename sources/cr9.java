// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class cr9 implements jsb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ hr9 d;

    public cr9(hr9 hr9Var, Layout layout, int i, int i2) {
        this.d = hr9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // jsb
    public final Layout a() {
        return this.a;
    }

    @Override // jsb
    public final Rect c() {
        return null;
    }

    @Override // jsb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // jsb
    public final int getRow() {
        return 0;
    }

    @Override // jsb
    public final CharSequence getText() {
        TL_iv.RichText richText;
        jl0 jl0Var = this.d.a;
        if (jl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = jl0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : wr9.r(richText, null, true);
    }

    @Override // jsb
    public final int getX() {
        return this.b;
    }

    @Override // jsb
    public final int getY() {
        return this.c;
    }
}
