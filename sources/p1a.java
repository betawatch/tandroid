// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class p1a implements u4c {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public p1a(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // u4c, cv7
    public final Layout a() {
        return this.a;
    }

    @Override // u4c
    public final Rect c() {
        return null;
    }

    @Override // u4c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // u4c
    public final int getRow() {
        return this.d;
    }

    @Override // u4c
    public final CharSequence getText() {
        return k1c.h(this.e);
    }

    @Override // u4c
    public final int getX() {
        return this.b;
    }

    @Override // u4c
    public final int getY() {
        return this.c;
    }
}
