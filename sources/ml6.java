// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol6 b;

    public /* synthetic */ ml6(ol6 ol6Var, byte b) {
        this.a = b;
        this.b = ol6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ol6 ol6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = ol6Var.c;
                n7Var.requestFocus();
                String str = ol6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = ol6Var.L.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                ol6Var.p(true);
                break;
            case 2:
                ol6Var.n(false);
                break;
            default:
                n7 n7Var2 = ol6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    am.H3(n7Var2);
                    break;
                }
                break;
        }
    }
}
