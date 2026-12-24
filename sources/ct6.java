// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ct6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft6 b;

    public /* synthetic */ ct6(ft6 ft6Var, byte b) {
        this.a = b;
        this.b = ft6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ft6 ft6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = ft6Var.c;
                n7Var.requestFocus();
                String str = ft6Var.O;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = ft6Var.O.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                ft6Var.p(true);
                break;
            case 2:
                ft6Var.n(false);
                break;
            default:
                n7 n7Var2 = ft6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    cn.I3(n7Var2);
                    break;
                }
                break;
        }
    }
}
