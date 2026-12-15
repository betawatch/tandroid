// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k88 implements vd, a13 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s98 b;

    public /* synthetic */ k88(s98 s98Var, byte b) {
        this.a = b;
        this.b = s98Var;
    }

    @Override // a13
    public final void m(x03 x03Var) {
        byte b = this.a;
        s98 s98Var = this.b;
        switch (b) {
            case 2:
                s98Var.Z[5].setText(x03Var.a);
                s98Var.s = x03Var.d;
                break;
            default:
                s98Var.Z[0].setText(x03Var.a);
                if (s98Var.V0.indexOf(x03Var.a) != -1) {
                    s98Var.a1 = true;
                    String str = (String) s98Var.W0.get(x03Var.a);
                    s98Var.Z[1].setText(str);
                    String str2 = (String) s98Var.Y0.get(str);
                    s98Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    s98Var.a1 = false;
                }
                bm.g3(new h88(s98Var, (byte) 3), 300L);
                s98Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = s98Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        s98 s98Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    s98Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                s98Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                s98Var.r1();
                break;
            case 4:
                s98Var.s1();
                break;
        }
    }
}
