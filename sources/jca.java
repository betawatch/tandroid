// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jca implements j15, vu7, m8, k15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lda b;

    public /* synthetic */ jca(lda ldaVar, byte b) {
        this.a = b;
        this.b = ldaVar;
    }

    @Override // k15
    public final int j() {
        return eve.u0(eve.X5, this.b.K0);
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        lda ldaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = ldaVar.D2) != null && o8Var.isShowing()) {
                    ldaVar.D2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = ldaVar.D2) != null && o8Var2.isShowing()) {
                    ldaVar.D2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        WindowInsets g = mbgVar.g();
        lda ldaVar = this.b;
        ldaVar.n0(g);
        wr5 f = mbgVar.a.f(519);
        if (!ldaVar.A2.equals(f)) {
            ldaVar.A2 = f;
            ldaVar.c.requestLayout();
        }
        return mbg.b;
    }

    @Override // j15
    public final void s(int i) {
        lda ldaVar = this.b;
        kr3 kr3Var = ldaVar.I2;
        if (Build.VERSION.SDK_INT < 31 || kr3Var == null) {
            return;
        }
        if (h3h.a(i, 4)) {
            kr3Var.h(ldaVar.Y0.e());
        }
        kr3Var.e(ldaVar.N2, ldaVar.b.getWidth(), ldaVar.b.getHeight());
    }
}
