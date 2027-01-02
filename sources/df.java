// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class df implements vu7, qia {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ df(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // qia
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                a89 a89Var = (a89) recyclerView;
                mm0.a(a89Var, canvas, rectF, a89Var, frameLayout);
                break;
            default:
                a89 a89Var2 = (a89) recyclerView;
                mm0.a(a89Var2, canvas, rectF, a89Var2, frameLayout);
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        jbg jbgVar = mbgVar.a;
        if (i >= 30) {
            wr5 f = jbgVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(jbgVar.i().a, jbgVar.i().b, jbgVar.i().c, jbgVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + pm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return mbgVar;
    }
}
