// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class jv9 implements ike {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ov9 d;

    public jv9(ov9 ov9Var, Layout layout, int i, int i2) {
        this.d = ov9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // ike
    public final Layout a() {
        return this.a;
    }

    @Override // ike
    public final Rect c() {
        return null;
    }

    @Override // ike
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // ike
    public final int getRow() {
        return 0;
    }

    @Override // ike
    public final CharSequence getText() {
        TL_iv.RichText richText;
        nm0 nm0Var = this.d.a;
        if (nm0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = nm0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : dw9.r(richText, null, true);
    }

    @Override // ike
    public final int getX() {
        return this.b;
    }

    @Override // ike
    public final int getY() {
        return this.c;
    }
}
