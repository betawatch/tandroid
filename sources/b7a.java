// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b7a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ g8a c;

    public b7a(g8a g8aVar, Integer num) {
        this.c = g8aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        g8a g8aVar = this.c;
        byte b = g8aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + pl.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = g8aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (g8aVar.b1 * width)) + view.getPaddingLeft()), (int) tg4.A(1.0f, g8aVar.c1, pl.M(b), tg4.A(1.0f, g8aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * g8aVar.b1) + view.getPaddingLeft() + width), (int) tg4.A(1.0f, g8aVar.c1, pl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (g8aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * g8aVar.b1) + view.getPaddingLeft() + width), (int) ((height * g8aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, pl.M(12.0f));
    }
}
