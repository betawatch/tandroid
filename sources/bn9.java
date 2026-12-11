// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bn9 implements vub {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ dn9 d;

    public bn9(dn9 dn9Var, Layout layout, int i, int i2) {
        this.d = dn9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // vub
    public final Layout a() {
        return this.a;
    }

    @Override // vub
    public final Rect c() {
        return null;
    }

    @Override // vub
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // vub
    public final int getRow() {
        return 0;
    }

    @Override // vub
    public final CharSequence getText() {
        wl0 wl0Var = this.d.f;
        if (wl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = wl0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? zt9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
    }

    @Override // vub
    public final int getX() {
        return this.b;
    }

    @Override // vub
    public final int getY() {
        return this.c;
    }
}
