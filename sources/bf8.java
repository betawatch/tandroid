// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf8 implements wd, f23 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg8 b;

    public /* synthetic */ bf8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    lg8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                lg8Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                lg8Var.y1();
                break;
            case 4:
                lg8Var.z1();
                break;
        }
    }

    @Override // f23
    public final void q0(c23 c23Var) {
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 2:
                lg8Var.c0[5].setText(c23Var.a);
                lg8Var.s = c23Var.d;
                break;
            default:
                lg8Var.c0[0].setText(c23Var.a);
                if (lg8Var.Y0.indexOf(c23Var.a) != -1) {
                    lg8Var.d1 = true;
                    String str = (String) lg8Var.Z0.get(c23Var.a);
                    lg8Var.c0[1].setText(str);
                    String str2 = (String) lg8Var.b1.get(str);
                    lg8Var.c0[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    lg8Var.d1 = false;
                }
                cm.g3(new ye8(lg8Var, (byte) 3), 300L);
                lg8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = lg8Var.c0[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }
}
