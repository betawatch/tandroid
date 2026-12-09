// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl6 b;

    public /* synthetic */ nl6(pl6 pl6Var, byte b) {
        this.a = b;
        this.b = pl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pl6 pl6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = pl6Var.c;
                n7Var.requestFocus();
                String str = pl6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = pl6Var.L.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                pl6Var.p(true);
                break;
            case 2:
                pl6Var.n(false);
                break;
            default:
                n7 n7Var2 = pl6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    bm.H3(n7Var2);
                    break;
                }
                break;
        }
    }
}
