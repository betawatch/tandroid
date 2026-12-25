// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class e2a implements p5c {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public e2a(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // p5c, zv7
    public final Layout a() {
        return this.a;
    }

    @Override // p5c
    public final Rect c() {
        return null;
    }

    @Override // p5c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // p5c
    public final int getRow() {
        return this.d;
    }

    @Override // p5c
    public final CharSequence getText() {
        return f2c.h(this.e);
    }

    @Override // p5c
    public final int getX() {
        return this.b;
    }

    @Override // p5c
    public final int getY() {
        return this.c;
    }
}
