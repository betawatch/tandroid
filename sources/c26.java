// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public class c26 {
    public final View a;
    public View b;
    public final mkc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final wl1 i;
    public final s85 j;
    public int k;
    public int l;

    public c26(View view, boolean z, mkc mkcVar) {
        wl1 wl1Var = new wl1(this, (byte) 6);
        this.i = wl1Var;
        s85 s85Var = new s85(this, (byte) 1);
        this.j = s85Var;
        this.a = view;
        this.c = mkcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(s85Var);
            view.addOnLayoutChangeListener(wl1Var);
        }
        view.addOnAttachStateChangeListener(new b26(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < ul.M(20.0f) + ul.n) {
                return;
            } else {
                this.e = false;
            }
        }
        mkc mkcVar = this.c;
        if (mkcVar != null) {
            mkcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > ul.M(20.0f) + ul.n || this.e;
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
            WeakHashMap weakHashMap = gpc.a;
            zad a = zoc.a(view);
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
            height = Math.max(0, height - ul.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
