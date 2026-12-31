// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk6 b;

    public /* synthetic */ lk6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vk2[] vk2VarArr;
        byte b = this.a;
        int i = 0;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                d79 d79Var = yk6Var.K;
                byte b2 = yk6Var.l0;
                ik2 ik2Var = yk6Var.f;
                tl6 tl6Var = yk6Var.y0;
                if (tl6Var.I1()) {
                    pm.x1(yk6Var);
                } else if (b2 != 3 && (vk2VarArr = ik2Var.f) != null) {
                    for (int length = vk2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || ik2Var.f[length].length() != 0) {
                            ik2Var.f[length].requestFocus();
                            vk2 vk2Var = ik2Var.f[length];
                            vk2Var.setSelection(vk2Var.length());
                            tl6Var.d2(ik2Var.f[length]);
                        }
                    }
                }
                a79 a79Var = yk6Var.a;
                if (a79Var != null) {
                    a79Var.start();
                }
                if (b2 == 15) {
                    d79Var.getAnimatedDrawable().J(0, false, false);
                    d79Var.getAnimatedDrawable().start();
                    break;
                }
                break;
            case 1:
                pm.h3(new lk6(yk6Var, (byte) 5));
                break;
            case 2:
                dj6 dj6Var = yk6Var.x;
                yk6Var.w0 = false;
                while (true) {
                    vk2[] vk2VarArr2 = yk6Var.f.f;
                    if (i < vk2VarArr2.length) {
                        vk2VarArr2[i].B(0.0f);
                        i++;
                    } else if (dj6Var.getCurrentView() != (yk6Var.l0 == 15 ? yk6Var.J : yk6Var.H)) {
                        dj6Var.showNext();
                        break;
                    }
                }
                break;
            case 3:
                pm.h3(new lk6(yk6Var, (byte) 4));
                break;
            case 4:
                d79 d79Var2 = yk6Var.s;
                d79Var2.setAutoRepeat(true);
                a79 a79Var2 = yk6Var.U;
                a79Var2.J(0, false, false);
                a79Var2.G(1);
                d79Var2.setAnimation(a79Var2);
                d79Var2.d();
                break;
            case 5:
                a79 a79Var3 = yk6Var.V;
                a79Var3.v0 = new lk6(yk6Var, (byte) 8);
                d79 d79Var3 = yk6Var.s;
                d79Var3.setAutoRepeat(false);
                a79Var3.J(0, false, false);
                d79Var3.setAnimation(a79Var3);
                d79Var3.d();
                break;
            case 6:
                byte b3 = 2;
                try {
                    yk6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getContext());
                String M0 = rf6.M0(2131742107, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.a0(null, null, 2131752477, loa.m(new StringBuilder("+"), yk6Var.d, oc8.g()));
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                bfVar.setOnDismissListener(new uk6(yk6Var, b3));
                alertDialog$Builder.o();
                break;
            case 7:
                yk6Var.postDelayed(new lk6(yk6Var, (byte) 9), 150L);
                break;
            case 8:
                pm.h3(new lk6(yk6Var, (byte) 10));
                break;
            case 9:
                ik2 ik2Var2 = yk6Var.f;
                ik2Var2.e = false;
                ik2Var2.f[0].requestFocus();
                while (true) {
                    vk2[] vk2VarArr3 = ik2Var2.f;
                    if (i >= vk2VarArr3.length) {
                        break;
                    } else {
                        vk2VarArr3[i].B(0.0f);
                        i++;
                    }
                }
            default:
                d79 d79Var4 = yk6Var.s;
                d79Var4.setAutoRepeat(false);
                d79Var4.setAnimation(yk6Var.a);
                break;
        }
    }
}
