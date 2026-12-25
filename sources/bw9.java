// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class bw9 implements p5c {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ dw9 d;

    public bw9(dw9 dw9Var, Layout layout, int i, int i2) {
        this.d = dw9Var;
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
        mn0 mn0Var = this.d.f;
        if (mn0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = mn0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? x2a.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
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
