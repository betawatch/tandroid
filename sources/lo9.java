// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class lo9 implements mpb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public lo9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // mpb, xk7
    public final Layout a() {
        return this.a;
    }

    @Override // mpb
    public final Rect c() {
        return null;
    }

    @Override // mpb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // mpb
    public final int getRow() {
        return this.d;
    }

    @Override // mpb
    public final CharSequence getText() {
        return amb.h(this.e);
    }

    @Override // mpb
    public final int getX() {
        return this.b;
    }

    @Override // mpb
    public final int getY() {
        return this.c;
    }
}
