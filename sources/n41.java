// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n41 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ w51 b;

    public n41(w51 w51Var, boolean z) {
        this.b = w51Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        s41 s41Var;
        w51 w51Var = this.b;
        a51 a51Var = w51Var.e;
        a51Var.removeOnLayoutChangeListener(this);
        if (w51Var.m) {
            a51Var.onShow();
            e eVar = w51Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof m5d)) {
                eVar = ((m5d) eVar).j0();
            }
            FrameLayout frameLayout = w51Var.h;
            if (eVar == null || (s41Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof s41) {
                        s41Var = (s41) tag;
                    }
                }
                s41Var = null;
            }
            w51Var.q = s41Var;
            byte b = 1;
            if (s41Var == null && eVar != null) {
                s41Var = new ui0(eVar, b);
                w51Var.q = s41Var;
            }
            g9b g9bVar = w51Var.d;
            if (g9bVar == null || !g9bVar.f) {
                w51Var.p = s41Var != null ? s41Var.e(w51Var.a) : 0;
            }
            s41 s41Var2 = w51Var.q;
            if (s41Var2 != null) {
                s41Var2.g(w51Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(w51Var);
            }
            if (pq7.f1().getBoolean("view_animations", true) && !w51Var.t) {
                if (a51Var != null && w51Var.r == null) {
                    w51Var.r = a51Var.createTransition();
                }
                a51Var.transitionRunningEnter = true;
                a51Var.delegate = w51Var.q;
                a51Var.invalidate();
                z41 z41Var = w51Var.r;
                Objects.requireNonNull(a51Var);
                z41Var.g(a51Var, new k41(a51Var, (byte) 1), new qu0(this, (byte) 13), new o82((byte) 2, this, z));
                return;
            }
            s41 s41Var3 = w51Var.q;
            a51Var.delegate = s41Var3;
            if (s41Var3 != null && !z) {
                s41Var3.b(a51Var.getHeight());
            }
            w51Var.l();
            a51Var.onEnterTransitionStart();
            a51Var.onEnterTransitionEnd();
            if (w51Var.v) {
                w51Var.i(true);
            }
        }
    }
}
