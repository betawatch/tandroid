// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j88 implements vd, a13 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r98 b;

    public /* synthetic */ j88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override // a13
    public final void m(x03 x03Var) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 2:
                r98Var.Z[5].setText(x03Var.a);
                r98Var.s = x03Var.d;
                break;
            default:
                r98Var.Z[0].setText(x03Var.a);
                if (r98Var.V0.indexOf(x03Var.a) != -1) {
                    r98Var.a1 = true;
                    String str = (String) r98Var.W0.get(x03Var.a);
                    r98Var.Z[1].setText(str);
                    String str2 = (String) r98Var.Y0.get(str);
                    r98Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    r98Var.a1 = false;
                }
                bm.g3(new g88(r98Var, (byte) 3), 300L);
                r98Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = r98Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    r98Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 1:
                r98Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                r98Var.r1();
                break;
            case 4:
                r98Var.s1();
                break;
        }
    }
}
