// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class nu9 implements pwb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ su9 d;

    public nu9(su9 su9Var, Layout layout, int i, int i2) {
        this.d = su9Var;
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
        TL_iv.RichText richText;
        wl0 wl0Var = this.d.a;
        if (wl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = wl0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : hv9.r(richText, null, true);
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
