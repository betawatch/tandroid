// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke implements st7, qna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ ke(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        q5d q5dVar = t5dVar.a;
        if (i >= 30) {
            gs5 f = q5dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(q5dVar.i().a, q5dVar.i().b, q5dVar.i().c, q5dVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + hm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return t5dVar;
    }

    @Override // qna
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                u99 u99Var = (u99) recyclerView;
                ul0.a(u99Var, canvas, rectF, u99Var, frameLayout);
                break;
            default:
                u99 u99Var2 = (u99) recyclerView;
                ul0.a(u99Var2, canvas, rectF, u99Var2, frameLayout);
                break;
        }
    }
}
