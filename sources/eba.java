// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class eba extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ jca c;

    public eba(jca jcaVar, Integer num) {
        this.c = jcaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        jca jcaVar = this.c;
        byte b = jcaVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + bm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = jcaVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (jcaVar.b1 * width)) + view.getPaddingLeft()), (int) ho4.z(1.0f, jcaVar.c1, bm.M(b), ho4.z(1.0f, jcaVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * jcaVar.b1) + view.getPaddingLeft() + width), (int) ho4.z(1.0f, jcaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (jcaVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * jcaVar.b1) + view.getPaddingLeft() + width), (int) ((height * jcaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
