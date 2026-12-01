// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c5a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ h6a c;

    public c5a(h6a h6aVar, Integer num) {
        this.c = h6aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        h6a h6aVar = this.c;
        byte b = h6aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + gl.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = h6aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (h6aVar.b1 * width)) + view.getPaddingLeft()), (int) of4.A(1.0f, h6aVar.c1, gl.M(b), of4.A(1.0f, h6aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * h6aVar.b1) + view.getPaddingLeft() + width), (int) of4.A(1.0f, h6aVar.c1, gl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (h6aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * h6aVar.b1) + view.getPaddingLeft() + width), (int) ((height * h6aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, gl.M(12.0f));
    }
}
