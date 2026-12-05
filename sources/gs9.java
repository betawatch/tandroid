// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class gs9 implements wtb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ls9 d;

    public gs9(ls9 ls9Var, Layout layout, int i, int i2) {
        this.d = ls9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // wtb
    public final Layout a() {
        return this.a;
    }

    @Override // wtb
    public final Rect c() {
        return null;
    }

    @Override // wtb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // wtb
    public final int getRow() {
        return 0;
    }

    @Override // wtb
    public final CharSequence getText() {
        TL_iv.RichText richText;
        kl0 kl0Var = this.d.a;
        if (kl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = kl0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : bt9.r(richText, null, true);
    }

    @Override // wtb
    public final int getX() {
        return this.b;
    }

    @Override // wtb
    public final int getY() {
        return this.c;
    }
}
