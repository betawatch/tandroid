// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class k21 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ t31 b;

    public k21(t31 t31Var, boolean z) {
        this.b = t31Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        p21 p21Var;
        t31 t31Var = this.b;
        x21 x21Var = t31Var.e;
        x21Var.removeOnLayoutChangeListener(this);
        if (t31Var.m) {
            x21Var.onShow();
            e eVar = t31Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof joc)) {
                eVar = ((joc) eVar).c0();
            }
            FrameLayout frameLayout = t31Var.h;
            if (eVar == null || (p21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof p21) {
                        p21Var = (p21) tag;
                    }
                }
                p21Var = null;
            }
            t31Var.q = p21Var;
            byte b = 1;
            if (p21Var == null && eVar != null) {
                p21Var = new wg0(eVar, b);
                t31Var.q = p21Var;
            }
            nva nvaVar = t31Var.d;
            if (nvaVar == null || !nvaVar.f) {
                t31Var.p = p21Var != null ? p21Var.e(t31Var.a) : 0;
            }
            p21 p21Var2 = t31Var.q;
            if (p21Var2 != null) {
                p21Var2.g(t31Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(t31Var);
            }
            if (zg7.e1().getBoolean("view_animations", true) && !t31Var.t) {
                if (x21Var != null && t31Var.r == null) {
                    t31Var.r = x21Var.createTransition();
                }
                x21Var.transitionRunningEnter = true;
                x21Var.delegate = t31Var.q;
                x21Var.invalidate();
                w21 w21Var = t31Var.r;
                Objects.requireNonNull(x21Var);
                w21Var.c(x21Var, new h21(x21Var, (byte) 1), new ss0(this, (byte) 11), new j62((byte) 2, this, z));
                return;
            }
            p21 p21Var3 = t31Var.q;
            x21Var.delegate = p21Var3;
            if (p21Var3 != null && !z) {
                p21Var3.b(x21Var.getHeight());
            }
            t31Var.l();
            x21Var.onEnterTransitionStart();
            x21Var.onEnterTransitionEnd();
            if (t31Var.v) {
                t31Var.i(true);
            }
        }
    }
}
