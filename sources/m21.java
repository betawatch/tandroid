// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m21 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ v31 b;

    public m21(v31 v31Var, boolean z) {
        this.b = v31Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        r21 r21Var;
        v31 v31Var = this.b;
        z21 z21Var = v31Var.e;
        z21Var.removeOnLayoutChangeListener(this);
        if (v31Var.m) {
            z21Var.onShow();
            e eVar = v31Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof klc)) {
                eVar = ((klc) eVar).c0();
            }
            FrameLayout frameLayout = v31Var.h;
            if (eVar == null || (r21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof r21) {
                        r21Var = (r21) tag;
                    }
                }
                r21Var = null;
            }
            v31Var.q = r21Var;
            byte b = 1;
            if (r21Var == null && eVar != null) {
                r21Var = new ah0(eVar, b);
                v31Var.q = r21Var;
            }
            qsa qsaVar = v31Var.d;
            if (qsaVar == null || !qsaVar.f) {
                v31Var.p = r21Var != null ? r21Var.e(v31Var.a) : 0;
            }
            r21 r21Var2 = v31Var.q;
            if (r21Var2 != null) {
                r21Var2.g(v31Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(v31Var);
            }
            if (ye7.f1().getBoolean("view_animations", true) && !v31Var.t) {
                if (z21Var != null && v31Var.r == null) {
                    v31Var.r = z21Var.createTransition();
                }
                z21Var.transitionRunningEnter = true;
                z21Var.delegate = v31Var.q;
                z21Var.invalidate();
                y21 y21Var = v31Var.r;
                Objects.requireNonNull(z21Var);
                y21Var.p(z21Var, new j21(z21Var, (byte) 1), new vs0(this, (byte) 11), new z52((byte) 2, this, z));
                return;
            }
            r21 r21Var3 = v31Var.q;
            z21Var.delegate = r21Var3;
            if (r21Var3 != null && !z) {
                r21Var3.b(z21Var.getHeight());
            }
            v31Var.l();
            z21Var.onEnterTransitionStart();
            z21Var.onEnterTransitionEnd();
            if (v31Var.v) {
                v31Var.i(true);
            }
        }
    }
}
