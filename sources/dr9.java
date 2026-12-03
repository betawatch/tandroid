// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class dr9 implements jsb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public dr9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // jsb
    public final Layout a() {
        return this.a;
    }

    @Override // jsb
    public final Rect c() {
        return null;
    }

    @Override // jsb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // jsb
    public final int getRow() {
        return this.d;
    }

    @Override // jsb
    public final CharSequence getText() {
        return xob.h(this.e);
    }

    @Override // jsb
    public final int getX() {
        return this.b;
    }

    @Override // jsb
    public final int getY() {
        return this.c;
    }
}
