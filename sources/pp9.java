// default package

import android.graphics.Rect;
import android.text.Layout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class pp9 implements kte {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ kmc e;

    public pp9(Layout layout, int i, int i2, int i3, kmc kmcVar) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = kmcVar;
    }

    @Override // kte
    public final Layout a() {
        return this.a;
    }

    @Override // kte
    public final Rect c() {
        return null;
    }

    @Override // kte
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // kte
    public final int getRow() {
        return this.d;
    }

    @Override // kte
    public final CharSequence getText() {
        return gqe.h(this.e);
    }

    @Override // kte
    public final int getX() {
        return this.b;
    }

    @Override // kte
    public final int getY() {
        return this.c;
    }
}
