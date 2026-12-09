// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q78 implements vd, q03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w88 b;

    public /* synthetic */ q78(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override // q03
    public final void G(n03 n03Var) {
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 2:
                w88Var.Z[5].setText(n03Var.a);
                w88Var.s = n03Var.d;
                break;
            default:
                w88Var.Z[0].setText(n03Var.a);
                if (w88Var.V0.indexOf(n03Var.a) != -1) {
                    w88Var.a1 = true;
                    String str = (String) w88Var.W0.get(n03Var.a);
                    w88Var.Z[1].setText(str);
                    String str2 = (String) w88Var.Y0.get(str);
                    w88Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    w88Var.a1 = false;
                }
                bm.g3(new n78(w88Var, (byte) 3), 300L);
                w88Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = w88Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    w88Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                w88Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                w88Var.q1();
                break;
            case 4:
                w88Var.r1();
                break;
        }
    }
}
