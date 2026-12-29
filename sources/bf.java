// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements t18, eua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ bf(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // eua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ch9 ch9Var = (ch9) recyclerView;
                vm0.a(ch9Var, canvas, rectF, ch9Var, frameLayout);
                break;
            default:
                ch9 ch9Var2 = (ch9) recyclerView;
                vm0.a(ch9Var2, canvas, rectF, ch9Var2, frameLayout);
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        y3g y3gVar = b4gVar.a;
        if (i >= 30) {
            ex5 f = y3gVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(y3gVar.i().a, y3gVar.i().b, y3gVar.i().c, y3gVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + nm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return b4gVar;
    }
}
