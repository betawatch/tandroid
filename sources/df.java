// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class df implements lx7, nna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ df(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        nbg nbgVar = qbgVar.a;
        if (i >= 30) {
            ut5 f = nbgVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(nbgVar.i().a, nbgVar.i().b, nbgVar.i().c, nbgVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + pm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return qbgVar;
    }

    @Override // nna
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                rb9 rb9Var = (rb9) recyclerView;
                pm0.a(rb9Var, canvas, rectF, rb9Var, frameLayout);
                break;
            default:
                rb9 rb9Var2 = (rb9) recyclerView;
                pm0.a(rb9Var2, canvas, rectF, rb9Var2, frameLayout);
                break;
        }
    }
}
