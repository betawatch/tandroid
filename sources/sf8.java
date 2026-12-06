// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf8 implements td, vj, sd9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf8 b;

    public /* synthetic */ sf8(zf8 zf8Var, byte b) {
        this.a = b;
        this.b = zf8Var;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        zf8 zf8Var = this.b;
        switch (b) {
            case 1:
                zf8Var.j0(i, z);
                break;
            default:
                zf8Var.j0(i, z);
                break;
        }
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        zf8 zf8Var = this.b;
        if (zf8Var.Z) {
            zf8Var.f0(view, zf8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof se8)) {
            return false;
        }
        if9 if9Var = zf8Var.W;
        boolean z = !((se8) view).b();
        zf8Var.Y = z;
        if9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        zf8 zf8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (zf8Var = this.b).n0) != null && o8Var.isShowing()) {
            zf8Var.n0.d(true);
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        zf8 zf8Var = this.b;
        yf8 yf8Var = zf8Var.u0;
        if (yf8Var != null) {
            yf8Var.e();
        } else {
            zf8Var.c0();
        }
    }
}
