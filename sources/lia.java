// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lia extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ pja c;

    public lia(pja pjaVar, Integer num) {
        this.c = pjaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        pja pjaVar = this.c;
        byte b = pjaVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + an.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = pjaVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (pjaVar.e1 * width)) + view.getPaddingLeft()), (int) kl4.z(1.0f, pjaVar.f1, an.M(b), kl4.z(1.0f, pjaVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * pjaVar.e1) + view.getPaddingLeft() + width), (int) kl4.z(1.0f, pjaVar.f1, an.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (pjaVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * pjaVar.e1) + view.getPaddingLeft() + width), (int) ((height * pjaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, an.M(12.0f));
    }
}
