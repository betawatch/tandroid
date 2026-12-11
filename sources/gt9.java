// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class gt9 implements vub {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public gt9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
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
        return this.d;
    }

    @Override // vub
    public final CharSequence getText() {
        return krb.h(this.e);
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
