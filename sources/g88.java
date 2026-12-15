// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g88 implements vd, a13 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o98 b;

    public /* synthetic */ g88(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override // a13
    public final void m(x03 x03Var) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 2:
                o98Var.Z[5].setText(x03Var.a);
                o98Var.s = x03Var.d;
                break;
            default:
                o98Var.Z[0].setText(x03Var.a);
                if (o98Var.V0.indexOf(x03Var.a) != -1) {
                    o98Var.a1 = true;
                    String str = (String) o98Var.W0.get(x03Var.a);
                    o98Var.Z[1].setText(str);
                    String str2 = (String) o98Var.Y0.get(str);
                    o98Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    o98Var.a1 = false;
                }
                bm.g3(new d88(o98Var, (byte) 3), 300L);
                o98Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = o98Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    o98Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                o98Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                o98Var.r1();
                break;
            case 4:
                o98Var.s1();
                break;
        }
    }
}
