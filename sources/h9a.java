// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h9a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ naa c;

    public h9a(naa naaVar, Integer num) {
        this.c = naaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        naa naaVar = this.c;
        byte b = naaVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + bm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = naaVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (naaVar.b1 * width)) + view.getPaddingLeft()), (int) jo4.z(1.0f, naaVar.c1, bm.M(b), jo4.z(1.0f, naaVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * naaVar.b1) + view.getPaddingLeft() + width), (int) jo4.z(1.0f, naaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (naaVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * naaVar.b1) + view.getPaddingLeft() + width), (int) ((height * naaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
