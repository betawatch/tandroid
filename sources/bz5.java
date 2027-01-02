// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public class bz5 {
    public final View a;
    public View b;
    public final xjf c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final fl1 i;
    public final p75 j;
    public int k;
    public int l;

    public bz5(View view, boolean z, xjf xjfVar) {
        fl1 fl1Var = new fl1(this, (byte) 7);
        this.i = fl1Var;
        p75 p75Var = new p75(this, (byte) 1);
        this.j = p75Var;
        this.a = view;
        this.c = xjfVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(p75Var);
            view.addOnLayoutChangeListener(fl1Var);
        }
        view.addOnAttachStateChangeListener(new az5(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < pm.M(20.0f) + pm.n) {
                return;
            } else {
                this.e = false;
            }
        }
        xjf xjfVar = this.c;
        if (xjfVar != null) {
            xjfVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > pm.M(20.0f) + pm.n || this.e;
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
            WeakHashMap weakHashMap = eqf.a;
            mbg a = xpf.a(view);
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
            height = Math.max(0, height - pm.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
