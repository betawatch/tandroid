// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a0a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ d1a c;

    public a0a(d1a d1aVar, Integer num) {
        this.c = d1aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        d1a d1aVar = this.c;
        byte b = d1aVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + pm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = d1aVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (d1aVar.e1 * width)) + view.getPaddingLeft()), (int) vd4.A(1.0f, d1aVar.f1, pm.M(b), vd4.A(1.0f, d1aVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * d1aVar.e1) + view.getPaddingLeft() + width), (int) vd4.A(1.0f, d1aVar.f1, pm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (d1aVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * d1aVar.e1) + view.getPaddingLeft() + width), (int) ((height * d1aVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, pm.M(12.0f));
    }
}
