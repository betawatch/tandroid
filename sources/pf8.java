// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf8 implements we, f33 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg8 b;

    public /* synthetic */ pf8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override // f33
    public final void n0(c33 c33Var) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 2:
                wg8Var.c0[5].setText(c33Var.a);
                wg8Var.s = c33Var.d;
                break;
            default:
                wg8Var.c0[0].setText(c33Var.a);
                if (wg8Var.Y0.indexOf(c33Var.a) != -1) {
                    wg8Var.d1 = true;
                    String str = (String) wg8Var.Z0.get(c33Var.a);
                    wg8Var.c0[1].setText(str);
                    String str2 = (String) wg8Var.b1.get(str);
                    wg8Var.c0[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    wg8Var.d1 = false;
                }
                cn.h3(new mf8(wg8Var, (byte) 3), 300L);
                wg8Var.c0[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = wg8Var.c0[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    wg8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                wg8Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                wg8Var.y1();
                break;
            case 4:
                wg8Var.z1();
                break;
        }
    }
}
