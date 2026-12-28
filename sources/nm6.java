// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm6 b;

    public /* synthetic */ nm6(qm6 qm6Var, byte b) {
        this.a = b;
        this.b = qm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = qm6Var.c;
                l7Var.requestFocus();
                String str = qm6Var.O;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = qm6Var.O.length() + i;
                    l7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), l7Var.getText().length());
                    break;
                } else {
                    l7Var.setSelection(0, l7Var.getText().length());
                    break;
                }
                break;
            case 1:
                qm6Var.q(true);
                break;
            case 2:
                qm6Var.n(false);
                break;
            default:
                l7 l7Var2 = qm6Var.c;
                if (l7Var2 != null) {
                    l7Var2.requestFocus();
                    l7Var2.setSelection(l7Var2.length());
                    nm.J3(l7Var2);
                    break;
                }
                break;
        }
    }
}
