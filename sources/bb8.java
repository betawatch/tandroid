// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb8 implements ed, gj, b99, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb8 b;

    public /* synthetic */ bb8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override // b99
    public final boolean e(int i, View view) {
        jb8 jb8Var = this.b;
        if (jb8Var.Z) {
            jb8Var.d0(view, jb8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof ba8)) {
            return false;
        }
        ra9 ra9Var = jb8Var.W;
        boolean z = !((ba8) view).a();
        jb8Var.Y = z;
        ra9Var.d(i, view, z);
        return false;
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
        jb8 jb8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (jb8Var = this.b).n0) != null && m8Var.isShowing()) {
            jb8Var.n0.d(true);
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        jb8 jb8Var = this.b;
        ib8 ib8Var = jb8Var.u0;
        if (ib8Var != null) {
            ib8Var.b();
        } else {
            jb8Var.a0();
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 1:
                jb8Var.h0(i, z);
                break;
            default:
                jb8Var.h0(i, z);
                break;
        }
    }
}
