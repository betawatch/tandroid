// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class lu9 implements iwb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public lu9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // iwb
    public final Layout a() {
        return this.a;
    }

    @Override // iwb
    public final Rect c() {
        return null;
    }

    @Override // iwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // iwb
    public final int getRow() {
        return this.d;
    }

    @Override // iwb
    public final CharSequence getText() {
        return wsb.h(this.e);
    }

    @Override // iwb
    public final int getX() {
        return this.b;
    }

    @Override // iwb
    public final int getY() {
        return this.c;
    }
}
