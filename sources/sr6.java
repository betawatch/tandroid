// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur6 b;

    public /* synthetic */ sr6(ur6 ur6Var, byte b) {
        this.a = b;
        this.b = ur6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ur6 ur6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = ur6Var.c;
                n7Var.requestFocus();
                String str = ur6Var.O;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = ur6Var.O.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                ur6Var.p(true);
                break;
            case 2:
                ur6Var.n(false);
                break;
            default:
                n7 n7Var2 = ur6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    cm.H3(n7Var2);
                    break;
                }
                break;
        }
    }
}
