// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm6 b;

    public /* synthetic */ lm6(nm6 nm6Var, byte b) {
        this.a = b;
        this.b = nm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm6 nm6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = nm6Var.c;
                n7Var.requestFocus();
                String str = nm6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = nm6Var.L.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                nm6Var.p(true);
                break;
            case 2:
                nm6Var.n(false);
                break;
            default:
                n7 n7Var2 = nm6Var.c;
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
