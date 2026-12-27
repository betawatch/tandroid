// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public class ia6 {
    public final View a;
    public View b;
    public final ege c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final on1 i;
    public final gg5 j;
    public int k;
    public int l;

    public ia6(View view, boolean z, ege egeVar) {
        on1 on1Var = new on1(this, (byte) 7);
        this.i = on1Var;
        gg5 gg5Var = new gg5(this, (byte) 1);
        this.j = gg5Var;
        this.a = view;
        this.c = egeVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(gg5Var);
            view.addOnLayoutChangeListener(on1Var);
        }
        view.addOnAttachStateChangeListener(new ha6(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < an.M(20.0f) + an.n) {
                return;
            } else {
                this.e = false;
            }
        }
        ege egeVar = this.c;
        if (egeVar != null) {
            egeVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > an.M(20.0f) + an.n || this.e;
    }

    public final void d() {
        int height;
        if (this.d) {
            return;
        }
        boolean z = this.f;
        View view = this.a;
        if (z) {
            View view2 = this.b;
            if (view2 != null) {
                view = view2;
            }
            WeakHashMap weakHashMap = dme.a;
            h8f a = wle.a(view);
            height = a != null ? a.a.f(8).d : 0;
            this.l = height;
        } else {
            Rect rect = this.h;
            view.getWindowVisibleDisplayFrame(rect);
            View view3 = this.b;
            if (view3 != null) {
                view = view3;
            }
            height = view.getHeight() - rect.bottom;
            this.l = height;
        }
        if (this.g) {
            height = Math.max(0, height - an.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
