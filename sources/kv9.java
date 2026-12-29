// default package

import android.graphics.Rect;
import android.text.Layout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class kv9 implements ike {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ikc e;

    public kv9(Layout layout, int i, int i2, int i3, ikc ikcVar) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = ikcVar;
    }

    @Override // ike
    public final Layout a() {
        return this.a;
    }

    @Override // ike
    public final Rect c() {
        return null;
    }

    @Override // ike
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // ike
    public final int getRow() {
        return this.d;
    }

    @Override // ike
    public final CharSequence getText() {
        return dhe.h(this.e);
    }

    @Override // ike
    public final int getX() {
        return this.b;
    }

    @Override // ike
    public final int getY() {
        return this.c;
    }
}
