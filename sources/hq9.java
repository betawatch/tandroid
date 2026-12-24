// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class hq9 implements azb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ jq9 d;

    public hq9(jq9 jq9Var, Layout layout, int i, int i2) {
        this.d = jq9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // azb
    public final Layout a() {
        return this.a;
    }

    @Override // azb
    public final Rect c() {
        return null;
    }

    @Override // azb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // azb
    public final int getRow() {
        return 0;
    }

    @Override // azb
    public final CharSequence getText() {
        vl0 vl0Var = this.d.f;
        if (vl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = vl0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? fx9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
    }

    @Override // azb
    public final int getX() {
        return this.b;
    }

    @Override // azb
    public final int getY() {
        return this.c;
    }
}
