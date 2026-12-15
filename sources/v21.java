// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v21 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ e41 b;

    public v21(e41 e41Var, boolean z) {
        this.b = e41Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        a31 a31Var;
        e41 e41Var = this.b;
        i31 i31Var = e41Var.e;
        i31Var.removeOnLayoutChangeListener(this);
        if (e41Var.m) {
            i31Var.onShow();
            e eVar = e41Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof isc)) {
                eVar = ((isc) eVar).d0();
            }
            FrameLayout frameLayout = e41Var.h;
            if (eVar == null || (a31Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof a31) {
                        a31Var = (a31) tag;
                    }
                }
                a31Var = null;
            }
            e41Var.q = a31Var;
            byte b = 1;
            if (a31Var == null && eVar != null) {
                a31Var = new ih0(eVar, b);
                e41Var.q = a31Var;
            }
            jza jzaVar = e41Var.d;
            if (jzaVar == null || !jzaVar.f) {
                e41Var.p = a31Var != null ? a31Var.e(e41Var.a) : 0;
            }
            a31 a31Var2 = e41Var.q;
            if (a31Var2 != null) {
                a31Var2.g(e41Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(e41Var);
            }
            if (ij7.e1().getBoolean("view_animations", true) && !e41Var.t) {
                if (i31Var != null && e41Var.r == null) {
                    e41Var.r = i31Var.createTransition();
                }
                i31Var.transitionRunningEnter = true;
                i31Var.delegate = e41Var.q;
                i31Var.invalidate();
                h31 h31Var = e41Var.r;
                Objects.requireNonNull(i31Var);
                h31Var.j(i31Var, new s21(i31Var, (byte) 1), new ct0(this, (byte) 12), new p62((byte) 2, this, z));
                return;
            }
            a31 a31Var3 = e41Var.q;
            i31Var.delegate = a31Var3;
            if (a31Var3 != null && !z) {
                a31Var3.b(i31Var.getHeight());
            }
            e41Var.l();
            i31Var.onEnterTransitionStart();
            i31Var.onEnterTransitionEnd();
            if (e41Var.v) {
                e41Var.i(true);
            }
        }
    }
}
