// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz7 b;

    public /* synthetic */ oy7(mz7 mz7Var, byte b) {
        this.a = b;
        this.b = mz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                pz7 pz7Var = mz7Var.T0;
                if (pz7Var != null) {
                    pz7Var.invalidate();
                    break;
                }
                break;
            case 1:
                new jn8((e) new qv0(mz7Var, (byte) 8), 14, true).show();
                break;
            case 2:
                pz7 pz7Var2 = mz7Var.T0;
                if (pz7Var2 != null) {
                    pz7Var2.invalidate();
                    break;
                }
                break;
            case 3:
                mz7Var.y0(false);
                break;
            default:
                boolean z = j98.e(mz7Var.v1).k;
                int i = 0;
                while (true) {
                    List list = u11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        u11 u11Var = (u11) list.get(i);
                        int l = z ? u11Var.l() : u11Var.d();
                        String m = u11Var.m();
                        d85 d85Var = new d85(mz7Var, u11Var, l, (byte) 20);
                        kz7 kz7Var = new kz7(mz7Var, mz7Var.getContext());
                        kz7Var.setIcon(l);
                        kz7Var.setText(m);
                        kz7Var.setSelected(false);
                        kz7Var.setOnClickListener(new b97(d85Var, (byte) 4));
                        kz7Var.setOnLongClickListener(new zt(mz7Var, (byte) 6));
                        mz7Var.y1.a(kz7Var, dve.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
