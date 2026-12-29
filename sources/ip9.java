// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ip9 implements ike {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kp9 d;

    public ip9(kp9 kp9Var, Layout layout, int i, int i2) {
        this.d = kp9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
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
        return 0;
    }

    @Override // ike
    public final CharSequence getText() {
        nm0 nm0Var = this.d.f;
        if (nm0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = nm0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? dw9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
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
