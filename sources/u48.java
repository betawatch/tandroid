// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u48 implements nd, h03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ u48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // h03
    public final void k(e03 e03Var) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 2:
                b68Var.Z[5].setText(e03Var.a);
                b68Var.s = e03Var.d;
                break;
            default:
                b68Var.Z[0].setText(e03Var.a);
                if (b68Var.V0.indexOf(e03Var.a) != -1) {
                    b68Var.a1 = true;
                    String str = (String) b68Var.W0.get(e03Var.a);
                    b68Var.Z[1].setText(str);
                    String str2 = (String) b68Var.Y0.get(str);
                    b68Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    b68Var.a1 = false;
                }
                pl.f3(new r48(b68Var, (byte) 3), 300L);
                b68Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = b68Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    b68Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                b68Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                b68Var.q1();
                break;
            case 4:
                b68Var.r1();
                break;
        }
    }
}
