// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee implements ty7, usa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ ee(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        hbd hbdVar = kbdVar.a;
        if (i >= 30) {
            xv5 f = hbdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(hbdVar.i().a, hbdVar.i().b, hbdVar.i().c, hbdVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + am.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return kbdVar;
    }

    @Override // usa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ye9 ye9Var = (ye9) recyclerView;
                em0.a(ye9Var, canvas, rectF, ye9Var, frameLayout);
                break;
            default:
                ye9 ye9Var2 = (ye9) recyclerView;
                em0.a(ye9Var2, canvas, rectF, ye9Var2, frameLayout);
                break;
        }
    }
}
