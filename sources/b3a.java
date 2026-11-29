// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b3a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ g4a c;

    public b3a(g4a g4aVar, Integer num) {
        this.c = g4aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        g4a g4aVar = this.c;
        byte b = g4aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + hm.L(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = g4aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (g4aVar.b1 * width)) + view.getPaddingLeft()), (int) te4.A(1.0f, g4aVar.c1, hm.L(b), te4.A(1.0f, g4aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * g4aVar.b1) + view.getPaddingLeft() + width), (int) te4.A(1.0f, g4aVar.c1, hm.L(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (g4aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * g4aVar.b1) + view.getPaddingLeft() + width), (int) ((height * g4aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, hm.L(12.0f));
    }
}
