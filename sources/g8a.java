// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g8a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ m9a c;

    public g8a(m9a m9aVar, Integer num) {
        this.c = m9aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        m9a m9aVar = this.c;
        byte b = m9aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + bm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = m9aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (m9aVar.b1 * width)) + view.getPaddingLeft()), (int) bh4.A(1.0f, m9aVar.c1, bm.M(b), bh4.A(1.0f, m9aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * m9aVar.b1) + view.getPaddingLeft() + width), (int) bh4.A(1.0f, m9aVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (m9aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * m9aVar.b1) + view.getPaddingLeft() + width), (int) ((height * m9aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
