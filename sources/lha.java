// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lha extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ pia c;

    public lha(pia piaVar, Integer num) {
        this.c = piaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        pia piaVar = this.c;
        byte b = piaVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + an.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = piaVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (piaVar.e1 * width)) + view.getPaddingLeft()), (int) jl4.z(1.0f, piaVar.f1, an.M(b), jl4.z(1.0f, piaVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * piaVar.e1) + view.getPaddingLeft() + width), (int) jl4.z(1.0f, piaVar.f1, an.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (piaVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * piaVar.e1) + view.getPaddingLeft() + width), (int) ((height * piaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, an.M(12.0f));
    }
}
