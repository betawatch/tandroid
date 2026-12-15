// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m88 implements vd, a13 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ m88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // a13
    public final void m(x03 x03Var) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 2:
                u98Var.Z[5].setText(x03Var.a);
                u98Var.s = x03Var.d;
                break;
            default:
                u98Var.Z[0].setText(x03Var.a);
                if (u98Var.V0.indexOf(x03Var.a) != -1) {
                    u98Var.a1 = true;
                    String str = (String) u98Var.W0.get(x03Var.a);
                    u98Var.Z[1].setText(str);
                    String str2 = (String) u98Var.Y0.get(str);
                    u98Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    u98Var.a1 = false;
                }
                bm.g3(new j88(u98Var, (byte) 3), 300L);
                u98Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = u98Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    u98Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                u98Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                u98Var.r1();
                break;
            case 4:
                u98Var.s1();
                break;
        }
    }
}
