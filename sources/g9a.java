// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g9a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ maa c;

    public g9a(maa maaVar, Integer num) {
        this.c = maaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        maa maaVar = this.c;
        byte b = maaVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + bm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = maaVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (maaVar.b1 * width)) + view.getPaddingLeft()), (int) io4.z(1.0f, maaVar.c1, bm.M(b), io4.z(1.0f, maaVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * maaVar.b1) + view.getPaddingLeft() + width), (int) io4.z(1.0f, maaVar.c1, bm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (maaVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * maaVar.b1) + view.getPaddingLeft() + width), (int) ((height * maaVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, bm.M(12.0f));
    }
}
