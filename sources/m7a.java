// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m7a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ r8a c;

    public m7a(r8a r8aVar, Integer num) {
        this.c = r8aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        r8a r8aVar = this.c;
        byte b = r8aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + ul.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = r8aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (r8aVar.b1 * width)) + view.getPaddingLeft()), (int) xg4.A(1.0f, r8aVar.c1, ul.M(b), xg4.A(1.0f, r8aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * r8aVar.b1) + view.getPaddingLeft() + width), (int) xg4.A(1.0f, r8aVar.c1, ul.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (r8aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * r8aVar.b1) + view.getPaddingLeft() + width), (int) ((height * r8aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, ul.M(12.0f));
    }
}
