// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hs9 implements wtb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public hs9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // wtb
    public final Layout a() {
        return this.a;
    }

    @Override // wtb
    public final Rect c() {
        return null;
    }

    @Override // wtb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // wtb
    public final int getRow() {
        return this.d;
    }

    @Override // wtb
    public final CharSequence getText() {
        return kqb.h(this.e);
    }

    @Override // wtb
    public final int getX() {
        return this.b;
    }

    @Override // wtb
    public final int getY() {
        return this.c;
    }
}
