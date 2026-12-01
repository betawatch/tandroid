// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ik9 implements orb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kk9 d;

    public ik9(kk9 kk9Var, Layout layout, int i, int i2) {
        this.d = kk9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // orb
    public final Layout a() {
        return this.a;
    }

    @Override // orb
    public final Rect c() {
        return null;
    }

    @Override // orb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // orb
    public final int getRow() {
        return 0;
    }

    @Override // orb
    public final CharSequence getText() {
        xk0 xk0Var = this.d.f;
        if (xk0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = xk0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? fr9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
    }

    @Override // orb
    public final int getX() {
        return this.b;
    }

    @Override // orb
    public final int getY() {
        return this.c;
    }
}
