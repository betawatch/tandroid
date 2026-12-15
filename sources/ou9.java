// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ou9 implements pwb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public ou9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // pwb
    public final Layout a() {
        return this.a;
    }

    @Override // pwb
    public final Rect c() {
        return null;
    }

    @Override // pwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // pwb
    public final int getRow() {
        return this.d;
    }

    @Override // pwb
    public final CharSequence getText() {
        return dtb.h(this.e);
    }

    @Override // pwb
    public final int getX() {
        return this.b;
    }

    @Override // pwb
    public final int getY() {
        return this.c;
    }
}
