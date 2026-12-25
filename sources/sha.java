// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sha extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ xia c;

    public sha(xia xiaVar, Integer num) {
        this.c = xiaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        xia xiaVar = this.c;
        byte b = xiaVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + cn.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = xiaVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (xiaVar.e1 * width)) + view.getPaddingLeft()), (int) pl4.z(1.0f, xiaVar.f1, cn.M(b), pl4.z(1.0f, xiaVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * xiaVar.e1) + view.getPaddingLeft() + width), (int) pl4.z(1.0f, xiaVar.f1, cn.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (xiaVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * xiaVar.e1) + view.getPaddingLeft() + width), (int) ((height * xiaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, cn.M(12.0f));
    }
}
