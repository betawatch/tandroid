// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th6 b;

    public /* synthetic */ rh6(th6 th6Var, byte b) {
        this.a = b;
        this.b = th6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        th6 th6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = th6Var.c;
                l7Var.requestFocus();
                String str = th6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = th6Var.L.length() + i;
                    l7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), l7Var.getText().length());
                    break;
                } else {
                    l7Var.setSelection(0, l7Var.getText().length());
                    break;
                }
                break;
            case 1:
                th6Var.p(true);
                break;
            case 2:
                th6Var.n(false);
                break;
            default:
                l7 l7Var2 = th6Var.c;
                if (l7Var2 != null) {
                    l7Var2.requestFocus();
                    l7Var2.setSelection(l7Var2.length());
                    hm.E3(l7Var2);
                    break;
                }
                break;
        }
    }
}
