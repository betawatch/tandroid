// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk6 b;

    public /* synthetic */ dk6(fk6 fk6Var, byte b) {
        this.a = b;
        this.b = fk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                m7 m7Var = fk6Var.c;
                m7Var.requestFocus();
                String str = fk6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = m7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = fk6Var.L.length() + i;
                    m7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), m7Var.getText().length());
                    break;
                } else {
                    m7Var.setSelection(0, m7Var.getText().length());
                    break;
                }
                break;
            case 1:
                fk6Var.p(true);
                break;
            case 2:
                fk6Var.n(false);
                break;
            default:
                m7 m7Var2 = fk6Var.c;
                if (m7Var2 != null) {
                    m7Var2.requestFocus();
                    m7Var2.setSelection(m7Var2.length());
                    pl.G3(m7Var2);
                    break;
                }
                break;
        }
    }
}
