// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public class h36 {
    public final View a;
    public View b;
    public final glc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final bm1 i;
    public final x95 j;
    public int k;
    public int l;

    public h36(View view, boolean z, glc glcVar) {
        bm1 bm1Var = new bm1(this, (byte) 6);
        this.i = bm1Var;
        x95 x95Var = new x95(this, (byte) 1);
        this.j = x95Var;
        this.a = view;
        this.c = glcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(x95Var);
            view.addOnLayoutChangeListener(bm1Var);
        }
        view.addOnAttachStateChangeListener(new g36(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < bm.M(20.0f) + bm.n) {
                return;
            } else {
                this.e = false;
            }
        }
        glc glcVar = this.c;
        if (glcVar != null) {
            glcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > bm.M(20.0f) + bm.n || this.e;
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
            WeakHashMap weakHashMap = aqc.a;
            sbd a = tpc.a(view);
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
            height = Math.max(0, height - bm.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
