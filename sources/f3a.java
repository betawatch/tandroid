// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class f3a implements w6c {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public f3a(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // w6c, nw7
    public final Layout a() {
        return this.a;
    }

    @Override // w6c
    public final Rect c() {
        return null;
    }

    @Override // w6c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // w6c
    public final int getRow() {
        return this.d;
    }

    @Override // w6c
    public final CharSequence getText() {
        return l3c.h(this.e);
    }

    @Override // w6c
    public final int getX() {
        return this.b;
    }

    @Override // w6c
    public final int getY() {
        return this.c;
    }
}
