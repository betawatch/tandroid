// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m56 b;

    public /* synthetic */ q46(m56 m56Var, byte b) {
        this.a = b;
        this.b = m56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m56 m56Var = this.b;
        switch (b) {
            case 0:
                pxb pxbVar = m56Var.B0;
                if (pxbVar != null) {
                    m56Var.B0 = null;
                    m56Var.removeView(pxbVar);
                    break;
                }
                break;
            case 1:
                if (m56Var.f0 != null) {
                    m56Var.h0.postRunnable(new q46(m56Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                x58 x58Var = m56Var.M0;
                if (x58Var != null) {
                    x58Var.invalidate();
                    break;
                }
                break;
            case 3:
                x58 x58Var2 = m56Var.M0;
                if (x58Var2 != null) {
                    x58Var2.invalidate();
                    break;
                }
                break;
            case 4:
                m56Var.e0();
                break;
            default:
                boolean z = tf8.e(m56Var.q1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        d21 d21Var = (d21) list.get(i);
                        int l = z ? d21Var.l() : d21Var.d();
                        String m = d21Var.m();
                        yc5 yc5Var = new yc5(m56Var, d21Var, l, (byte) 3);
                        k56 k56Var = new k56(m56Var, m56Var.getContext());
                        k56Var.setIcon(l);
                        k56Var.setText(m);
                        k56Var.setSelected(false);
                        k56Var.setOnClickListener(new tg5(yc5Var, (byte) 18));
                        k56Var.setOnLongClickListener(new yt(m56Var, (byte) 5));
                        m56Var.t1.a(k56Var, l3f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
