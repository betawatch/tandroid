// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ss9 implements dub {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public ss9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // dub
    public final Layout a() {
        return this.a;
    }

    @Override // dub
    public final Rect c() {
        return null;
    }

    @Override // dub
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // dub
    public final int getRow() {
        return this.d;
    }

    @Override // dub
    public final CharSequence getText() {
        return sqb.h(this.e);
    }

    @Override // dub
    public final int getX() {
        return this.b;
    }

    @Override // dub
    public final int getY() {
        return this.c;
    }
}
