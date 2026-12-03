// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s5a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ x6a c;

    public s5a(x6a x6aVar, Integer num) {
        this.c = x6aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        x6a x6aVar = this.c;
        byte b = x6aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + ol.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = x6aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (x6aVar.b1 * width)) + view.getPaddingLeft()), (int) ig4.A(1.0f, x6aVar.c1, ol.M(b), ig4.A(1.0f, x6aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * x6aVar.b1) + view.getPaddingLeft() + width), (int) ig4.A(1.0f, x6aVar.c1, ol.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (x6aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * x6aVar.b1) + view.getPaddingLeft() + width), (int) ((height * x6aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, ol.M(12.0f));
    }
}
