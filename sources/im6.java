// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ km6 b;

    public /* synthetic */ im6(km6 km6Var, byte b) {
        this.a = b;
        this.b = km6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        km6 km6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = km6Var.c;
                n7Var.requestFocus();
                String str = km6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = km6Var.L.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                km6Var.p(true);
                break;
            case 2:
                km6Var.n(false);
                break;
            default:
                n7 n7Var2 = km6Var.c;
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
