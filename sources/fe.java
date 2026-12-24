// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements l18, awa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ fe(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        ygd ygdVar = bhdVar.a;
        if (i >= 30) {
            hx5 f = ygdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(ygdVar.i().a, ygdVar.i().b, ygdVar.i().c, ygdVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + bm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return bhdVar;
    }

    @Override // awa
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                bi9 bi9Var = (bi9) recyclerView;
                dm0.a(bi9Var, canvas, rectF, bi9Var, frameLayout);
                break;
            default:
                bi9 bi9Var2 = (bi9) recyclerView;
                dm0.a(bi9Var2, canvas, rectF, bi9Var2, frameLayout);
                break;
        }
    }
}
