// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e68 implements nd, g03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k78 b;

    public /* synthetic */ e68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override // g03
    public final void F(d03 d03Var) {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 2:
                k78Var.Z[5].setText(d03Var.a);
                k78Var.s = d03Var.d;
                break;
            default:
                k78Var.Z[0].setText(d03Var.a);
                if (k78Var.V0.indexOf(d03Var.a) != -1) {
                    k78Var.a1 = true;
                    String str = (String) k78Var.W0.get(d03Var.a);
                    k78Var.Z[1].setText(str);
                    String str2 = (String) k78Var.Y0.get(str);
                    k78Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    k78Var.a1 = false;
                }
                pl.f3(new b68(k78Var, (byte) 3), 300L);
                k78Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = k78Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    k78Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                k78Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                k78Var.q1();
                break;
            case 4:
                k78Var.r1();
                break;
        }
    }
}
