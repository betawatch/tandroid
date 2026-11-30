// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jp9 implements iqb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public jp9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // iqb
    public final Layout a() {
        return this.a;
    }

    @Override // iqb
    public final Rect c() {
        return null;
    }

    @Override // iqb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // iqb
    public final int getRow() {
        return this.d;
    }

    @Override // iqb
    public final CharSequence getText() {
        return xmb.h(this.e);
    }

    @Override // iqb
    public final int getX() {
        return this.b;
    }

    @Override // iqb
    public final int getY() {
        return this.c;
    }
}
