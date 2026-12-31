// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l4a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ q5a c;

    public l4a(q5a q5aVar, Integer num) {
        this.c = q5aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        q5a q5aVar = this.c;
        byte b = q5aVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + pm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = q5aVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (q5aVar.e1 * width)) + view.getPaddingLeft()), (int) of4.A(1.0f, q5aVar.f1, pm.M(b), of4.A(1.0f, q5aVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * q5aVar.e1) + view.getPaddingLeft() + width), (int) of4.A(1.0f, q5aVar.f1, pm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (q5aVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * q5aVar.e1) + view.getPaddingLeft() + width), (int) ((height * q5aVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, pm.M(12.0f));
    }
}
