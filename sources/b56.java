// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y56 b;

    public /* synthetic */ b56(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                wzb wzbVar = y56Var.B0;
                if (wzbVar != null) {
                    y56Var.B0 = null;
                    y56Var.removeView(wzbVar);
                    break;
                }
                break;
            case 1:
                if (y56Var.f0 != null) {
                    y56Var.h0.postRunnable(new b56(y56Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                o78 o78Var = y56Var.M0;
                if (o78Var != null) {
                    o78Var.invalidate();
                    break;
                }
                break;
            case 3:
                o78 o78Var2 = y56Var.M0;
                if (o78Var2 != null) {
                    o78Var2.invalidate();
                    break;
                }
                break;
            case 4:
                y56Var.f0();
                break;
            default:
                boolean z = hh8.e(y56Var.r1).k;
                int i = 0;
                while (true) {
                    List list = a21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        a21 a21Var = (a21) list.get(i);
                        int l = z ? a21Var.l() : a21Var.d();
                        String m = a21Var.m();
                        ga5 ga5Var = new ga5(y56Var, a21Var, l, (byte) 4);
                        w56 w56Var = new w56(y56Var, y56Var.getContext());
                        w56Var.setIcon(l);
                        w56Var.setText(m);
                        w56Var.setSelected(false);
                        w56Var.setOnClickListener(new uf5(ga5Var, (byte) 19));
                        w56Var.setOnLongClickListener(new yt(y56Var, (byte) 5));
                        y56Var.u1.a(w56Var, o6f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
