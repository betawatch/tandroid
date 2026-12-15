// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm6 b;

    public /* synthetic */ km6(mm6 mm6Var, byte b) {
        this.a = b;
        this.b = mm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mm6 mm6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = mm6Var.c;
                n7Var.requestFocus();
                String str = mm6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = mm6Var.L.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                mm6Var.p(true);
                break;
            case 2:
                mm6Var.n(false);
                break;
            default:
                n7 n7Var2 = mm6Var.c;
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
