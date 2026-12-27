// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg8 implements ve, z23 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh8 b;

    public /* synthetic */ kg8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override // z23
    public final void D0(w23 w23Var) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 2:
                rh8Var.c0[5].setText(w23Var.a);
                rh8Var.s = w23Var.d;
                break;
            default:
                rh8Var.c0[0].setText(w23Var.a);
                if (rh8Var.Y0.indexOf(w23Var.a) != -1) {
                    rh8Var.d1 = true;
                    String str = (String) rh8Var.Z0.get(w23Var.a);
                    rh8Var.c0[1].setText(str);
                    String str2 = (String) rh8Var.b1.get(str);
                    rh8Var.c0[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    rh8Var.d1 = false;
                }
                an.i3(new hg8(rh8Var, (byte) 3), 300L);
                rh8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = rh8Var.c0[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rh8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                rh8Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                rh8Var.y1();
                break;
            case 4:
                rh8Var.z1();
                break;
        }
    }
}
