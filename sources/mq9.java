// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class mq9 implements orb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public mq9(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // orb
    public final Layout a() {
        return this.a;
    }

    @Override // orb
    public final Rect c() {
        return null;
    }

    @Override // orb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // orb
    public final int getRow() {
        return this.d;
    }

    @Override // orb
    public final CharSequence getText() {
        return dob.h(this.e);
    }

    @Override // orb
    public final int getX() {
        return this.b;
    }

    @Override // orb
    public final int getY() {
        return this.c;
    }
}
