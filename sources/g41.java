// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g41 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ p51 b;

    public g41(p51 p51Var, boolean z) {
        this.b = p51Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        l41 l41Var;
        p51 p51Var = this.b;
        t41 t41Var = p51Var.e;
        t41Var.removeOnLayoutChangeListener(this);
        if (p51Var.m) {
            t41Var.onShow();
            e eVar = p51Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof dne)) {
                eVar = ((dne) eVar).k0();
            }
            FrameLayout frameLayout = p51Var.h;
            if (eVar == null || (l41Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof l41) {
                        l41Var = (l41) tag;
                    }
                }
                l41Var = null;
            }
            p51Var.q = l41Var;
            byte b = 1;
            if (l41Var == null && eVar != null) {
                l41Var = new ri0(eVar, b);
                p51Var.q = l41Var;
            }
            a8b a8bVar = p51Var.d;
            if (a8bVar == null || !a8bVar.f) {
                p51Var.p = l41Var != null ? l41Var.e(p51Var.a) : 0;
            }
            l41 l41Var2 = p51Var.q;
            if (l41Var2 != null) {
                l41Var2.g(p51Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(p51Var);
            }
            if (wp7.g1().getBoolean("view_animations", true) && !p51Var.t) {
                if (t41Var != null && p51Var.r == null) {
                    p51Var.r = t41Var.createTransition();
                }
                t41Var.transitionRunningEnter = true;
                t41Var.delegate = p51Var.q;
                t41Var.invalidate();
                s41 s41Var = p51Var.r;
                Objects.requireNonNull(t41Var);
                s41Var.d(t41Var, new d41(t41Var, (byte) 1), new lu0(this, (byte) 13), new g82((byte) 2, this, z));
                return;
            }
            l41 l41Var3 = p51Var.q;
            t41Var.delegate = l41Var3;
            if (l41Var3 != null && !z) {
                l41Var3.b(t41Var.getHeight());
            }
            p51Var.l();
            t41Var.onEnterTransitionStart();
            t41Var.onEnterTransitionEnd();
            if (p51Var.v) {
                p51Var.i(true);
            }
        }
    }
}
