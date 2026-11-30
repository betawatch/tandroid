// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci6 b;

    public /* synthetic */ ai6(ci6 ci6Var, byte b) {
        this.a = b;
        this.b = ci6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ci6 ci6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = ci6Var.c;
                l7Var.requestFocus();
                String str = ci6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = ci6Var.L.length() + i;
                    l7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), l7Var.getText().length());
                    break;
                } else {
                    l7Var.setSelection(0, l7Var.getText().length());
                    break;
                }
                break;
            case 1:
                ci6Var.p(true);
                break;
            case 2:
                ci6Var.n(false);
                break;
            default:
                l7 l7Var2 = ci6Var.c;
                if (l7Var2 != null) {
                    l7Var2.requestFocus();
                    l7Var2.setSelection(l7Var2.length());
                    hl.F3(l7Var2);
                    break;
                }
                break;
        }
    }
}
