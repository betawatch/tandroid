// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class mq9 implements qrb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rq9 d;

    public mq9(rq9 rq9Var, Layout layout, int i, int i2) {
        this.d = rq9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // qrb
    public final Layout a() {
        return this.a;
    }

    @Override // qrb
    public final Rect c() {
        return null;
    }

    @Override // qrb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // qrb
    public final int getRow() {
        return 0;
    }

    @Override // qrb
    public final CharSequence getText() {
        TL_iv.RichText richText;
        xk0 xk0Var = this.d.a;
        if (xk0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = xk0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : gr9.r(richText, null, true);
    }

    @Override // qrb
    public final int getX() {
        return this.b;
    }

    @Override // qrb
    public final int getY() {
        return this.c;
    }
}
