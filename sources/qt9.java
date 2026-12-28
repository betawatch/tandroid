// default package

import android.graphics.Rect;
import android.text.Layout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qt9 implements mhe {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ qhc e;

    public qt9(Layout layout, int i, int i2, int i3, qhc qhcVar) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = qhcVar;
    }

    @Override // mhe
    public final Layout a() {
        return this.a;
    }

    @Override // mhe
    public final Rect c() {
        return null;
    }

    @Override // mhe
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // mhe
    public final int getRow() {
        return this.d;
    }

    @Override // mhe
    public final CharSequence getText() {
        return hee.h(this.e);
    }

    @Override // mhe
    public final int getX() {
        return this.b;
    }

    @Override // mhe
    public final int getY() {
        return this.c;
    }
}
