// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p21 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ w31 b;

    public p21(w31 w31Var, boolean z) {
        this.b = w31Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        u21 u21Var;
        w31 w31Var = this.b;
        c31 c31Var = w31Var.e;
        c31Var.removeOnLayoutChangeListener(this);
        if (w31Var.m) {
            c31Var.onShow();
            e eVar = w31Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof dl6)) {
                eVar = ((dl6) eVar).u0();
            }
            FrameLayout frameLayout = w31Var.h;
            if (eVar == null || (u21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof u21) {
                        u21Var = (u21) tag;
                    }
                }
                u21Var = null;
            }
            w31Var.q = u21Var;
            byte b = 1;
            if (u21Var == null && eVar != null) {
                u21Var = new rh0(eVar, b);
                w31Var.q = u21Var;
            }
            eoa eoaVar = w31Var.d;
            if (eoaVar == null || !eoaVar.f) {
                w31Var.p = u21Var != null ? u21Var.e(w31Var.a) : 0;
            }
            u21 u21Var2 = w31Var.q;
            if (u21Var2 != null) {
                u21Var2.g(w31Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(w31Var);
            }
            if (rd7.g1().getBoolean("view_animations", true) && !w31Var.t) {
                if (c31Var != null && w31Var.r == null) {
                    w31Var.r = c31Var.createTransition();
                }
                c31Var.transitionRunningEnter = true;
                c31Var.delegate = w31Var.q;
                c31Var.invalidate();
                b31 b31Var = w31Var.r;
                Objects.requireNonNull(c31Var);
                b31Var.g(c31Var, new m21(c31Var, (byte) 1), new zs0(this, (byte) 13), new r42(this, z, (byte) 2));
                return;
            }
            u21 u21Var3 = w31Var.q;
            c31Var.delegate = u21Var3;
            if (u21Var3 != null && !z) {
                u21Var3.b(c31Var.getHeight());
            }
            w31Var.l();
            c31Var.onEnterTransitionStart();
            c31Var.onEnterTransitionEnd();
            if (w31Var.v) {
                w31Var.i(true);
            }
        }
    }
}
