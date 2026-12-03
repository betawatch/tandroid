// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tj6 b;

    public /* synthetic */ rj6(tj6 tj6Var, byte b) {
        this.a = b;
        this.b = tj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tj6 tj6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = tj6Var.c;
                l7Var.requestFocus();
                String str = tj6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = tj6Var.L.length() + i;
                    l7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), l7Var.getText().length());
                    break;
                } else {
                    l7Var.setSelection(0, l7Var.getText().length());
                    break;
                }
                break;
            case 1:
                tj6Var.p(true);
                break;
            case 2:
                tj6Var.n(false);
                break;
            default:
                l7 l7Var2 = tj6Var.c;
                if (l7Var2 != null) {
                    l7Var2.requestFocus();
                    l7Var2.setSelection(l7Var2.length());
                    ol.F3(l7Var2);
                    break;
                }
                break;
        }
    }
}
