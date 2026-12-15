// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class bo9 implements pwb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ do9 d;

    public bo9(do9 do9Var, Layout layout, int i, int i2) {
        this.d = do9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // pwb
    public final Layout a() {
        return this.a;
    }

    @Override // pwb
    public final Rect c() {
        return null;
    }

    @Override // pwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // pwb
    public final int getRow() {
        return 0;
    }

    @Override // pwb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        wl0 V0 = this.d.c.V0();
        return (V0 == null || (pageBlock = V0.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : hv9.r(richText, null, true);
    }

    @Override // pwb
    public final int getX() {
        return this.b;
    }

    @Override // pwb
    public final int getY() {
        return this.c;
    }
}
