// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d9a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ jaa c;

    public d9a(jaa jaaVar, Integer num) {
        this.c = jaaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        jaa jaaVar = this.c;
        byte b = jaaVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + bm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = jaaVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (jaaVar.b1 * width)) + view.getPaddingLeft()), (int) go4.z(1.0f, jaaVar.c1, bm.M(b), go4.z(1.0f, jaaVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * jaaVar.b1) + view.getPaddingLeft() + width), (int) go4.z(1.0f, jaaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (jaaVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * jaaVar.b1) + view.getPaddingLeft() + width), (int) ((height * jaaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
