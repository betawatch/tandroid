// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class d2a implements p5c {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ i2a d;

    public d2a(i2a i2aVar, Layout layout, int i, int i2) {
        this.d = i2aVar;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // p5c, zv7
    public final Layout a() {
        return this.a;
    }

    @Override // p5c
    public final Rect c() {
        return null;
    }

    @Override // p5c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // p5c
    public final int getRow() {
        return 0;
    }

    @Override // p5c
    public final CharSequence getText() {
        TL_iv.RichText richText;
        mn0 mn0Var = this.d.a;
        if (mn0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = mn0Var.b;
        return (!(pageBlock instanceof TL_iv.pageBlockTable) || (richText = ((TL_iv.pageBlockTable) pageBlock).title) == null) ? "" : x2a.r(richText, null, true);
    }

    @Override // p5c
    public final int getX() {
        return this.b;
    }

    @Override // p5c
    public final int getY() {
        return this.c;
    }
}
