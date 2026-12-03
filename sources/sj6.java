// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj6 b;

    public /* synthetic */ sj6(uj6 uj6Var, byte b) {
        this.a = b;
        this.b = uj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uj6 uj6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = uj6Var.c;
                l7Var.requestFocus();
                String str = uj6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = uj6Var.L.length() + i;
                    l7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), l7Var.getText().length());
                    break;
                } else {
                    l7Var.setSelection(0, l7Var.getText().length());
                    break;
                }
                break;
            case 1:
                uj6Var.p(true);
                break;
            case 2:
                uj6Var.n(false);
                break;
            default:
                l7 l7Var2 = uj6Var.c;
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
