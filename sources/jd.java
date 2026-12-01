// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd implements uv7, vpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ jd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // vpa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                tb9 tb9Var = (tb9) recyclerView;
                fl0.a(tb9Var, canvas, rectF, tb9Var, frameLayout);
                break;
            default:
                tb9 tb9Var2 = (tb9) recyclerView;
                fl0.a(tb9Var2, canvas, rectF, tb9Var2, frameLayout);
                break;
        }
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        b8d b8dVar = e8dVar.a;
        if (i >= 30) {
            lt5 f = b8dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(b8dVar.i().a, b8dVar.i().b, b8dVar.i().c, b8dVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + gl.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return e8dVar;
    }
}
