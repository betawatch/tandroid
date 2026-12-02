// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class bk9 implements qrb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ dk9 d;

    public bk9(dk9 dk9Var, Layout layout, int i, int i2) {
        this.d = dk9Var;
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
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        xk0 d1 = this.d.c.d1();
        return (d1 == null || (pageBlock = d1.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : gr9.r(richText, null, true);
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
