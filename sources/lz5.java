// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g06 b;

    public /* synthetic */ lz5(g06 g06Var, byte b) {
        this.a = b;
        this.b = g06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        g06 g06Var = this.b;
        switch (b) {
            case 0:
                nue nueVar = g06Var.E0;
                if (nueVar != null) {
                    g06Var.E0 = null;
                    g06Var.removeView(nueVar);
                    break;
                }
                break;
            case 1:
                if (g06Var.i0 != null) {
                    g06Var.k0.postRunnable(new lz5(g06Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                t08 t08Var = g06Var.P0;
                if (t08Var != null) {
                    t08Var.invalidate();
                    break;
                }
                break;
            case 3:
                t08 t08Var2 = g06Var.P0;
                if (t08Var2 != null) {
                    t08Var2.invalidate();
                    break;
                }
                break;
            case 4:
                g06Var.e0();
                break;
            default:
                boolean z = r98.e(g06Var.u1).k;
                int i = 0;
                while (true) {
                    List list = w11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        w11 w11Var = (w11) list.get(i);
                        int l = z ? w11Var.l() : w11Var.d();
                        String m = w11Var.m();
                        x65 x65Var = new x65(g06Var, w11Var, l, b2);
                        e06 e06Var = new e06(g06Var, g06Var.getContext());
                        e06Var.setIcon(l);
                        e06Var.setText(m);
                        e06Var.setSelected(false);
                        e06Var.setOnClickListener(new gz4(x65Var, (byte) 21));
                        e06Var.setOnLongClickListener(new lu(g06Var, (byte) 6));
                        g06Var.x1.a(e06Var, f2i.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
