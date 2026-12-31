// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj6 b;

    public /* synthetic */ sj6(vj6 vj6Var, byte b) {
        this.a = b;
        this.b = vj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = vj6Var.c;
                n7Var.requestFocus();
                String str = vj6Var.O;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = vj6Var.O.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                vj6Var.p(true);
                break;
            case 2:
                vj6Var.n(false);
                break;
            default:
                n7 n7Var2 = vj6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    pm.J3(n7Var2);
                    break;
                }
                break;
        }
    }
}
