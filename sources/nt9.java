// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class nt9 implements zub {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public nt9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // zub
    public final Layout a() {
        return this.a;
    }

    @Override // zub
    public final Rect c() {
        return null;
    }

    @Override // zub
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // zub
    public final int getRow() {
        return this.d;
    }

    @Override // zub
    public final CharSequence getText() {
        return orb.h(this.e);
    }

    @Override // zub
    public final int getX() {
        return this.b;
    }

    @Override // zub
    public final int getY() {
        return this.c;
    }
}
