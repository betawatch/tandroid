// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class nq9 implements qrb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public nq9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // qrb
    public final Layout a() {
        return this.a;
    }

    @Override // qrb
    public final Rect c() {
        return null;
    }

    @Override // qrb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // qrb
    public final int getRow() {
        return this.d;
    }

    @Override // qrb
    public final CharSequence getText() {
        return eob.h(this.e);
    }

    @Override // qrb
    public final int getX() {
        return this.b;
    }

    @Override // qrb
    public final int getY() {
        return this.c;
    }
}
