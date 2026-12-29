// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class maa extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ qba c;

    public maa(qba qbaVar, Integer num) {
        this.c = qbaVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        qba qbaVar = this.c;
        byte b = qbaVar.h1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + nm.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean l = qbaVar.l();
        Rect rect = this.a;
        if (l) {
            rect.set((int) ((width - (qbaVar.e1 * width)) + view.getPaddingLeft()), (int) sh4.z(1.0f, qbaVar.f1, nm.M(b), sh4.z(1.0f, qbaVar.f1, height, view.getPaddingTop())), (int) (((width2 - width) * qbaVar.e1) + view.getPaddingLeft() + width), (int) sh4.z(1.0f, qbaVar.f1, nm.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (qbaVar.e1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * qbaVar.e1) + view.getPaddingLeft() + width), (int) ((height * qbaVar.f1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, nm.M(12.0f));
    }
}
