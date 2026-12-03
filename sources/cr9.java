// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class cr9 implements isb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public cr9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // isb
    public final Layout a() {
        return this.a;
    }

    @Override // isb
    public final Rect c() {
        return null;
    }

    @Override // isb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // isb
    public final int getRow() {
        return this.d;
    }

    @Override // isb
    public final CharSequence getText() {
        return wob.h(this.e);
    }

    @Override // isb
    public final int getX() {
        return this.b;
    }

    @Override // isb
    public final int getY() {
        return this.c;
    }
}
