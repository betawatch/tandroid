// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j56 b;

    public /* synthetic */ n46(j56 j56Var, byte b) {
        this.a = b;
        this.b = j56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j56 j56Var = this.b;
        switch (b) {
            case 0:
                lxb lxbVar = j56Var.B0;
                if (lxbVar != null) {
                    j56Var.B0 = null;
                    j56Var.removeView(lxbVar);
                    break;
                }
                break;
            case 1:
                if (j56Var.f0 != null) {
                    j56Var.h0.postRunnable(new n46(j56Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                u58 u58Var = j56Var.M0;
                if (u58Var != null) {
                    u58Var.invalidate();
                    break;
                }
                break;
            case 3:
                u58 u58Var2 = j56Var.M0;
                if (u58Var2 != null) {
                    u58Var2.invalidate();
                    break;
                }
                break;
            case 4:
                j56Var.e0();
                break;
            default:
                boolean z = qf8.e(j56Var.q1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        d21 d21Var = (d21) list.get(i);
                        int l = z ? d21Var.l() : d21Var.d();
                        String m = d21Var.m();
                        vc5 vc5Var = new vc5(j56Var, d21Var, l, (byte) 3);
                        h56 h56Var = new h56(j56Var, j56Var.getContext());
                        h56Var.setIcon(l);
                        h56Var.setText(m);
                        h56Var.setSelected(false);
                        h56Var.setOnClickListener(new qg5(vc5Var, (byte) 18));
                        h56Var.setOnLongClickListener(new yt(j56Var, (byte) 5));
                        j56Var.t1.a(h56Var, h3f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
