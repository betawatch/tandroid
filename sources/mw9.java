// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class mw9 implements azb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public mw9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // azb
    public final Layout a() {
        return this.a;
    }

    @Override // azb
    public final Rect c() {
        return null;
    }

    @Override // azb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // azb
    public final int getRow() {
        return this.d;
    }

    @Override // azb
    public final CharSequence getText() {
        return pvb.h(this.e);
    }

    @Override // azb
    public final int getX() {
        return this.b;
    }

    @Override // azb
    public final int getY() {
        return this.c;
    }
}
