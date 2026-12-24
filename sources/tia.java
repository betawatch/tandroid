// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tia extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ xja c;

    public tia(xja xjaVar, Integer num) {
        this.c = xjaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        xja xjaVar = this.c;
        byte b = xjaVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + cn.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = xjaVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (xjaVar.e1 * width)) + view.getPaddingLeft()), (int) rl4.z(1.0f, xjaVar.f1, cn.M(b), rl4.z(1.0f, xjaVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * xjaVar.e1) + view.getPaddingLeft() + width), (int) rl4.z(1.0f, xjaVar.f1, cn.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (xjaVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * xjaVar.e1) + view.getPaddingLeft() + width), (int) ((height * xjaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, cn.M(12.0f));
    }
}
