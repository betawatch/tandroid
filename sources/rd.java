// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd implements lw7, mqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ rd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // mqa
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                mc9 mc9Var = (mc9) recyclerView;
                rl0.a(mc9Var, canvas, rectF, mc9Var, frameLayout);
                break;
            default:
                mc9 mc9Var2 = (mc9) recyclerView;
                rl0.a(mc9Var2, canvas, rectF, mc9Var2, frameLayout);
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        b9d b9dVar = e9dVar.a;
        if (i >= 30) {
            fu5 f = b9dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(b9dVar.i().a, b9dVar.i().b, b9dVar.i().c, b9dVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + ol.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return e9dVar;
    }
}
