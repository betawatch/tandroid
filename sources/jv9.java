// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class jv9 implements u4c {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ lv9 d;

    public jv9(lv9 lv9Var, Layout layout, int i, int i2) {
        this.d = lv9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // u4c, cv7
    public final Layout a() {
        return this.a;
    }

    @Override // u4c
    public final Rect c() {
        return null;
    }

    @Override // u4c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // u4c
    public final int getRow() {
        return 0;
    }

    @Override // u4c
    public final CharSequence getText() {
        mm0 mm0Var = this.d.f;
        if (mm0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = mm0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? i2a.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
    }

    @Override // u4c
    public final int getX() {
        return this.b;
    }

    @Override // u4c
    public final int getY() {
        return this.c;
    }
}
