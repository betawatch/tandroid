// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class t5a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ y6a c;

    public t5a(y6a y6aVar, Integer num) {
        this.c = y6aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        y6a y6aVar = this.c;
        byte b = y6aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + pl.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = y6aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (y6aVar.b1 * width)) + view.getPaddingLeft()), (int) en4.z(1.0f, y6aVar.c1, pl.M(b), en4.z(1.0f, y6aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * y6aVar.b1) + view.getPaddingLeft() + width), (int) en4.z(1.0f, y6aVar.c1, pl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (y6aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * y6aVar.b1) + view.getPaddingLeft() + width), (int) ((height * y6aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, pl.M(12.0f));
    }
}
