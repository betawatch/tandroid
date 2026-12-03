// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t48 implements md, g03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a68 b;

    public /* synthetic */ t48(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override // g03
    public final void k(d03 d03Var) {
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 2:
                a68Var.Z[5].setText(d03Var.a);
                a68Var.s = d03Var.d;
                break;
            default:
                a68Var.Z[0].setText(d03Var.a);
                if (a68Var.V0.indexOf(d03Var.a) != -1) {
                    a68Var.a1 = true;
                    String str = (String) a68Var.W0.get(d03Var.a);
                    a68Var.Z[1].setText(str);
                    String str2 = (String) a68Var.Y0.get(str);
                    a68Var.Z[2].setHintText(str2 != null ? str2.replace('X', (char) 8211) : null);
                    a68Var.a1 = false;
                }
                ol.e3(new q48(a68Var, (byte) 3), 300L);
                a68Var.Z[2].requestFocus();
                EditTextBoldCursor editTextBoldCursor = a68Var.Z[2];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    a68Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 1:
                a68Var.finishFragment();
                break;
            case 2:
            case 3:
            default:
                a68Var.q1();
                break;
            case 4:
                a68Var.r1();
                break;
        }
    }
}
