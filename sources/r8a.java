// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r8a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ v9a c;

    public r8a(v9a v9aVar, Integer num) {
        this.c = v9aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        v9a v9aVar = this.c;
        byte b = v9aVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + nm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = v9aVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (v9aVar.e1 * width)) + view.getPaddingLeft()), (int) rh4.z(1.0f, v9aVar.f1, nm.M(b), rh4.z(1.0f, v9aVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * v9aVar.e1) + view.getPaddingLeft() + width), (int) rh4.z(1.0f, v9aVar.f1, nm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (v9aVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * v9aVar.e1) + view.getPaddingLeft() + width), (int) ((height * v9aVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, nm.M(12.0f));
    }
}
