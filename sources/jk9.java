// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class jk9 implements qrb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ lk9 d;

    public jk9(lk9 lk9Var, Layout layout, int i, int i2) {
        this.d = lk9Var;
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
        xk0 xk0Var = this.d.f;
        if (xk0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = xk0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? gr9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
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
