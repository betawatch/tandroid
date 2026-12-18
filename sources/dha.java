// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dha extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ iia c;

    public dha(iia iiaVar, Integer num) {
        this.c = iiaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        iia iiaVar = this.c;
        byte b = iiaVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + cm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = iiaVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (iiaVar.e1 * width)) + view.getPaddingLeft()), (int) nk4.z(1.0f, iiaVar.f1, cm.M(b), nk4.z(1.0f, iiaVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * iiaVar.e1) + view.getPaddingLeft() + width), (int) nk4.z(1.0f, iiaVar.f1, cm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (iiaVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * iiaVar.e1) + view.getPaddingLeft() + width), (int) ((height * iiaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, cm.M(12.0f));
    }
}
