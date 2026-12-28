// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class pn9 implements mhe {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rn9 d;

    public pn9(rn9 rn9Var, Layout layout, int i, int i2) {
        this.d = rn9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // mhe
    public final Layout a() {
        return this.a;
    }

    @Override // mhe
    public final Rect c() {
        return null;
    }

    @Override // mhe
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // mhe
    public final int getRow() {
        return 0;
    }

    @Override // mhe
    public final CharSequence getText() {
        nm0 nm0Var = this.d.f;
        if (nm0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = nm0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? ju9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
    }

    @Override // mhe
    public final int getX() {
        return this.b;
    }

    @Override // mhe
    public final int getY() {
        return this.c;
    }
}
