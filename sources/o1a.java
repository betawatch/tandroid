// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class o1a implements u4c {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ t1a d;

    public o1a(t1a t1aVar, Layout layout, int i, int i2) {
        this.d = t1aVar;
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
        TL_iv.RichText richText;
        mm0 mm0Var = this.d.a;
        if (mm0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = mm0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : i2a.r(richText, null, true);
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
