// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f31 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ n41 b;

    public f31(n41 n41Var, boolean z) {
        this.b = n41Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        k31 k31Var;
        n41 n41Var = this.b;
        s31 s31Var = n41Var.e;
        s31Var.removeOnLayoutChangeListener(this);
        if (n41Var.m) {
            s31Var.onShow();
            e eVar = n41Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof gff)) {
                eVar = ((gff) eVar).k0();
            }
            FrameLayout frameLayout = n41Var.h;
            if (eVar == null || (k31Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof k31) {
                        k31Var = (k31) tag;
                    }
                }
                k31Var = null;
            }
            n41Var.q = k31Var;
            byte b = 1;
            if (k31Var == null && eVar != null) {
                k31Var = new yh0(eVar, b);
                n41Var.q = k31Var;
            }
            xxa xxaVar = n41Var.d;
            if (xxaVar == null || !xxaVar.f) {
                n41Var.p = k31Var != null ? k31Var.e(n41Var.a) : 0;
            }
            k31 k31Var2 = n41Var.q;
            if (k31Var2 != null) {
                k31Var2.g(n41Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(n41Var);
            }
            if (gj7.g1().getBoolean("view_animations", true) && !n41Var.t) {
                if (s31Var != null && n41Var.r == null) {
                    n41Var.r = s31Var.createTransition();
                }
                s31Var.transitionRunningEnter = true;
                s31Var.delegate = n41Var.q;
                s31Var.invalidate();
                r31 r31Var = n41Var.r;
                Objects.requireNonNull(s31Var);
                r31Var.d(s31Var, new c31(s31Var, (byte) 1), new nt0(this, (byte) 13), new h62(this, z, (byte) 2));
                return;
            }
            k31 k31Var3 = n41Var.q;
            s31Var.delegate = k31Var3;
            if (k31Var3 != null && !z) {
                k31Var3.b(s31Var.getHeight());
            }
            n41Var.l();
            s31Var.onEnterTransitionStart();
            s31Var.onEnterTransitionEnd();
            if (n41Var.v) {
                n41Var.i(true);
            }
        }
    }
}
