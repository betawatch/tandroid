// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a4a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ f5a c;

    public a4a(f5a f5aVar, Integer num) {
        this.c = f5aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        f5a f5aVar = this.c;
        byte b = f5aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + hl.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = f5aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (f5aVar.b1 * width)) + view.getPaddingLeft()), (int) se4.A(1.0f, f5aVar.c1, hl.M(b), se4.A(1.0f, f5aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * f5aVar.b1) + view.getPaddingLeft() + width), (int) se4.A(1.0f, f5aVar.c1, hl.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (f5aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * f5aVar.b1) + view.getPaddingLeft() + width), (int) ((height * f5aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, hl.M(12.0f));
    }
}
