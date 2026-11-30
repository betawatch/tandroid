// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t2a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ y3a c;

    public t2a(y3a y3aVar, Integer num) {
        this.c = y3aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        y3a y3aVar = this.c;
        byte b = y3aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + gl.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = y3aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (y3aVar.b1 * width)) + view.getPaddingLeft()), (int) me4.A(1.0f, y3aVar.c1, gl.M(b), me4.A(1.0f, y3aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * y3aVar.b1) + view.getPaddingLeft() + width), (int) me4.A(1.0f, y3aVar.c1, gl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (y3aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * y3aVar.b1) + view.getPaddingLeft() + width), (int) ((height * y3aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, gl.M(12.0f));
    }
}
