// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class pu9 implements rwb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public pu9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // rwb
    public final Layout a() {
        return this.a;
    }

    @Override // rwb
    public final Rect c() {
        return null;
    }

    @Override // rwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // rwb
    public final int getRow() {
        return this.d;
    }

    @Override // rwb
    public final CharSequence getText() {
        return gtb.h(this.e);
    }

    @Override // rwb
    public final int getX() {
        return this.b;
    }

    @Override // rwb
    public final int getY() {
        return this.c;
    }
}
