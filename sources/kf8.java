// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf8 implements ve, y23 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg8 b;

    public /* synthetic */ kf8(rg8 rg8Var, byte b) {
        this.a = b;
        this.b = rg8Var;
    }

    @Override // y23
    public final void D0(v23 v23Var) {
        byte b = this.a;
        rg8 rg8Var = this.b;
        switch (b) {
            case 2:
                rg8Var.c0[5].setText(v23Var.a);
                rg8Var.s = v23Var.d;
                break;
            default:
                rg8Var.c0[0].setText(v23Var.a);
                if (rg8Var.Y0.indexOf(v23Var.a) != -1) {
                    rg8Var.d1 = true;
                    String str = (String) rg8Var.Z0.get(v23Var.a);
                    rg8Var.c0[1].setText(str);
                    String str2 = (String) rg8Var.b1.get(str);
                    rg8Var.c0[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    rg8Var.d1 = false;
                }
                an.i3(new hf8(rg8Var, (byte) 3), 300L);
                rg8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = rg8Var.c0[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        rg8 rg8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rg8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 1:
                rg8Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                rg8Var.y1();
                break;
            case 4:
                rg8Var.z1();
                break;
        }
    }
}
