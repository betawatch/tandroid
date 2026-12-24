// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s21 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ b41 b;

    public s21(b41 b41Var, boolean z) {
        this.b = b41Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        x21 x21Var;
        b41 b41Var = this.b;
        f31 f31Var = b41Var.e;
        f31Var.removeOnLayoutChangeListener(this);
        if (b41Var.m) {
            f31Var.onShow();
            e eVar = b41Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof bwc)) {
                eVar = ((bwc) eVar).c0();
            }
            FrameLayout frameLayout = b41Var.h;
            if (eVar == null || (x21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof x21) {
                        x21Var = (x21) tag;
                    }
                }
                x21Var = null;
            }
            b41Var.q = x21Var;
            byte b = 1;
            if (x21Var == null && eVar != null) {
                x21Var = new ih0(eVar, b);
                b41Var.q = x21Var;
            }
            l1b l1bVar = b41Var.d;
            if (l1bVar == null || !l1bVar.f) {
                b41Var.p = x21Var != null ? x21Var.e(b41Var.a) : 0;
            }
            x21 x21Var2 = b41Var.q;
            if (x21Var2 != null) {
                x21Var2.g(b41Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(b41Var);
            }
            if (pk7.e1().getBoolean("view_animations", true) && !b41Var.t) {
                if (f31Var != null && b41Var.r == null) {
                    b41Var.r = f31Var.createTransition();
                }
                f31Var.transitionRunningEnter = true;
                f31Var.delegate = b41Var.q;
                f31Var.invalidate();
                e31 e31Var = b41Var.r;
                Objects.requireNonNull(f31Var);
                e31Var.e(f31Var, new p21(f31Var, (byte) 1), new ys0(this, (byte) 12), new j62((byte) 2, this, z));
                return;
            }
            x21 x21Var3 = b41Var.q;
            f31Var.delegate = x21Var3;
            if (x21Var3 != null && !z) {
                x21Var3.b(f31Var.getHeight());
            }
            b41Var.l();
            f31Var.onEnterTransitionStart();
            f31Var.onEnterTransitionEnd();
            if (b41Var.v) {
                b41Var.i(true);
            }
        }
    }
}
