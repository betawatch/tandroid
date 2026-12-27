// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class uw9 implements aqd {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ww9 d;

    public uw9(ww9 ww9Var, Layout layout, int i, int i2) {
        this.d = ww9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // aqd
    public final Layout a() {
        return this.a;
    }

    @Override // aqd
    public final Rect c() {
        return null;
    }

    @Override // aqd
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // aqd
    public final int getRow() {
        return 0;
    }

    @Override // aqd
    public final CharSequence getText() {
        jn0 jn0Var = this.d.f;
        if (jn0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = jn0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? r3a.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
    }

    @Override // aqd
    public final int getX() {
        return this.b;
    }

    @Override // aqd
    public final int getY() {
        return this.c;
    }
}
