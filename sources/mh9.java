// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class mh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni9 b;
    public final /* synthetic */ em0 c;

    public /* synthetic */ mh9(ni9 ni9Var, em0 em0Var, byte b) {
        this.a = b;
        this.b = ni9Var;
        this.c = em0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        em0 em0Var = this.c;
        ni9 ni9Var = this.b;
        switch (b) {
            case 0:
                ni9Var.i3(em0Var);
                break;
            case 1:
                ni9Var.i3(em0Var);
                break;
            case 2:
                ni9Var.h3(em0Var, true);
                break;
            case 3:
                ni9Var.h3(em0Var, false);
                break;
            case 4:
                ni9Var.h3(em0Var, true);
                break;
            case 5:
                ni9Var.i3(em0Var);
                break;
            case 6:
                ni9Var.g3(em0Var, false);
                break;
            case 7:
                ni9Var.g3(em0Var, true);
                break;
            case 8:
                ni9Var.g3(em0Var, true);
                break;
            case 9:
                ni9Var.i3(em0Var);
                break;
            case 10:
                ni9Var.h3(em0Var, false);
                break;
            case 11:
                ni9Var.g3(em0Var, true);
                break;
            case 12:
                View L1 = ni9Var.L1(em0Var);
                if (L1 instanceof wl9) {
                    wl9 wl9Var = (wl9) L1;
                    wl9Var.A();
                    wl9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 13:
                KeyEvent.Callback L12 = ni9Var.L1(em0Var);
                if (L12 instanceof ete) {
                    ni9Var.y3.a0(0, 0, (ete) L12);
                    break;
                }
                break;
            case 14:
                KeyEvent.Callback L13 = ni9Var.L1(em0Var);
                if (L13 instanceof ete) {
                    ni9Var.y3.a0(0, L13 instanceof wl9 ? ((wl9) L13).getEditText().length() : 0, (ete) L13);
                    break;
                }
                break;
            case 15:
                ni9Var.k3(em0Var);
                break;
            case 16:
                ni9Var.i3(em0Var);
                break;
            case 17:
                ni9Var.j3(em0Var);
                break;
            case 18:
                View L14 = ni9Var.L1(em0Var);
                if (L14 instanceof zf9) {
                    ((zf9) L14).d.P();
                    break;
                }
                break;
            case 19:
                ni9Var.j3(em0Var);
                break;
            case 20:
                View L15 = ni9Var.L1(em0Var);
                if (!(L15 instanceof wl9)) {
                    if (L15 instanceof nl9) {
                        nl9 nl9Var = (nl9) L15;
                        if (nl9Var.getGrid().getChildCount() > 0) {
                            View childAt = nl9Var.getGrid().getChildAt(0);
                            if (childAt instanceof ql9) {
                                ((ql9) childAt).a.P();
                                break;
                            }
                        }
                    }
                } else {
                    wl9 wl9Var2 = (wl9) L15;
                    wl9Var2.A();
                    wl9Var2.getEditText().setSelection(wl9Var2.getEditText().length());
                    break;
                }
                break;
            case 21:
                View L16 = ni9Var.L1(em0Var);
                if (L16 instanceof wl9) {
                    wl9 wl9Var3 = (wl9) L16;
                    wl9Var3.A();
                    wl9Var3.getEditText().setSelection(0);
                    break;
                }
                break;
            case 22:
                ni9Var.m5(em0Var, "");
                break;
            case 23:
                ni9Var.j3(em0Var);
                break;
            case 24:
                View L17 = ni9Var.L1(em0Var);
                if (L17 instanceof wl9) {
                    wl9 wl9Var4 = (wl9) L17;
                    wl9Var4.A();
                    wl9Var4.getEditText().setSelection(0);
                    break;
                }
                break;
            case 25:
                ni9Var.i3(em0Var);
                break;
            case 26:
                ni9Var.i3(em0Var);
                break;
            case 27:
                ni9Var.i3(em0Var);
                break;
            case 28:
                ni9Var.i3(em0Var);
                break;
            default:
                ni9Var.i3(em0Var);
                break;
        }
    }
}
