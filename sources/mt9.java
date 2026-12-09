// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mt9 implements zub {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rt9 d;

    public mt9(rt9 rt9Var, Layout layout, int i, int i2) {
        this.d = rt9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // zub
    public final Layout a() {
        return this.a;
    }

    @Override // zub
    public final Rect c() {
        return null;
    }

    @Override // zub
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // zub
    public final int getRow() {
        return 0;
    }

    @Override // zub
    public final CharSequence getText() {
        TL_iv.RichText richText;
        vl0 vl0Var = this.d.a;
        if (vl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = vl0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : hu9.r(richText, null, true);
    }

    @Override // zub
    public final int getX() {
        return this.b;
    }

    @Override // zub
    public final int getY() {
        return this.c;
    }
}
