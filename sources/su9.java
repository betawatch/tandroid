// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class su9 implements twb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public su9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // twb
    public final Layout a() {
        return this.a;
    }

    @Override // twb
    public final Rect c() {
        return null;
    }

    @Override // twb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // twb
    public final int getRow() {
        return this.d;
    }

    @Override // twb
    public final CharSequence getText() {
        return jtb.h(this.e);
    }

    @Override // twb
    public final int getX() {
        return this.b;
    }

    @Override // twb
    public final int getY() {
        return this.c;
    }
}
