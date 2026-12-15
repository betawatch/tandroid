// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j9a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ paa c;

    public j9a(paa paaVar, Integer num) {
        this.c = paaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        paa paaVar = this.c;
        byte b = paaVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + bm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = paaVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (paaVar.b1 * width)) + view.getPaddingLeft()), (int) jo4.z(1.0f, paaVar.c1, bm.M(b), jo4.z(1.0f, paaVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * paaVar.b1) + view.getPaddingLeft() + width), (int) jo4.z(1.0f, paaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (paaVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * paaVar.b1) + view.getPaddingLeft() + width), (int) ((height * paaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
