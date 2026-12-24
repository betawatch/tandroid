// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class sa6 {
    public final View a;
    public View b;
    public final kyc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final vn1 i;
    public final qg5 j;
    public int k;
    public int l;

    public sa6(View view, boolean z, kyc kycVar) {
        vn1 vn1Var = new vn1(this, (byte) 7);
        this.i = vn1Var;
        qg5 qg5Var = new qg5(this, (byte) 1);
        this.j = qg5Var;
        this.a = view;
        this.c = kycVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(qg5Var);
            view.addOnLayoutChangeListener(vn1Var);
        }
        view.addOnAttachStateChangeListener(new ra6(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < cn.M(20.0f) + cn.n) {
                return;
            } else {
                this.e = false;
            }
        }
        kyc kycVar = this.c;
        if (kycVar != null) {
            kycVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > cn.M(20.0f) + cn.n || this.e;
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
            WeakHashMap weakHashMap = m4d.a;
            rqd a = f4d.a(view);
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
            height = Math.max(0, height - cn.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
