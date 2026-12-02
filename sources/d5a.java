// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class d5a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ i6a c;

    public d5a(i6a i6aVar, Integer num) {
        this.c = i6aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        i6a i6aVar = this.c;
        byte b = i6aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + gl.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = i6aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (i6aVar.b1 * width)) + view.getPaddingLeft()), (int) nf4.A(1.0f, i6aVar.c1, gl.M(b), nf4.A(1.0f, i6aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * i6aVar.b1) + view.getPaddingLeft() + width), (int) nf4.A(1.0f, i6aVar.c1, gl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (i6aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * i6aVar.b1) + view.getPaddingLeft() + width), (int) ((height * i6aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, gl.M(12.0f));
    }
}
