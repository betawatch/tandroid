// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf implements x78, r3b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ gf(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        oqd oqdVar = rqdVar.a;
        if (i >= 30) {
            b36 f = oqdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(oqdVar.i().a, oqdVar.i().b, oqdVar.i().c, oqdVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + cn.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return rqdVar;
    }

    @Override // r3b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                uo9 uo9Var = (uo9) recyclerView;
                vn0.a(uo9Var, canvas, rectF, uo9Var, frameLayout);
                break;
            default:
                uo9 uo9Var2 = (uo9) recyclerView;
                vn0.a(uo9Var2, canvas, rectF, uo9Var2, frameLayout);
                break;
        }
    }
}
